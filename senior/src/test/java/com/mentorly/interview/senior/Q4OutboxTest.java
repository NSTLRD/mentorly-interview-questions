package com.mentorly.interview.senior;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import java.util.ArrayList;
import java.util.List;

import com.mentorly.interview.senior.client.EventBroker;
import com.mentorly.interview.senior.entity.OutboxEvent;
import com.mentorly.interview.senior.repository.OutboxEventRepository;
import com.mentorly.interview.senior.repository.PurchaseOrderRepository;
import com.mentorly.interview.senior.service.EmailConsumer;
import com.mentorly.interview.senior.service.OutboxOrderService;
import com.mentorly.interview.senior.service.OutboxRelay;
import com.mentorly.interview.senior.service.SaveThenSendOrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:orders")
class Q4OutboxTest {

    /** A broker that we can switch off, or stop right after it accepts a message. */
    static class FakeBroker implements EventBroker {

        final List<String> received = new ArrayList<>();
        final EmailConsumer consumer = new EmailConsumer();
        boolean down;
        boolean appStopsAfterSending;

        @Override
        public void send(long eventId, String payload) {
            if (down) {
                throw new IllegalStateException("broker is down");
            }
            received.add(payload);
            consumer.receive(eventId, payload);
            if (appStopsAfterSending) {
                throw new IllegalStateException("the app stopped here");
            }
        }
    }

    @TestConfiguration
    static class Brokers {
        @Bean
        @Primary
        FakeBroker fakeBroker() {
            return new FakeBroker();
        }
    }

    @Autowired FakeBroker broker;
    @Autowired PurchaseOrderRepository orders;
    @Autowired OutboxEventRepository outbox;
    @Autowired SaveThenSendOrderService saveThenSend;
    @Autowired OutboxOrderService outboxOrders;
    @Autowired OutboxRelay relay;

    @BeforeEach
    void setUp() {
        orders.deleteAll();
        outbox.deleteAll();
        broker.received.clear();
        broker.down = false;
        broker.appStopsAfterSending = false;
    }

    @Test
    void savingAndThenSendingCanLoseTheEvent() {
        broker.down = true;
        assertThatIllegalStateException().isThrownBy(() -> saveThenSend.place("Coffee machine"));

        broker.down = false;
        relay.publishPending();

        assertThat(orders.count()).isEqualTo(1);
        assertThat(broker.received).isEmpty();
    }

    @Test
    void theOutboxSendsTheEventWhenTheBrokerComesBack() {
        broker.down = true;
        outboxOrders.place("Coffee machine");
        assertThatIllegalStateException().isThrownBy(relay::publishPending);

        broker.down = false;
        relay.publishPending();
        relay.publishPending();

        assertThat(orders.count()).isEqualTo(1);
        assertThat(broker.received).containsExactly("Order placed: Coffee machine");
    }

    @Test
    void theSameEventCanArriveTwiceAndTheConsumerHandlesItOnce() {
        outboxOrders.place("Laptop");
        broker.appStopsAfterSending = true;
        assertThatIllegalStateException().isThrownBy(relay::publishPending);

        broker.appStopsAfterSending = false;
        relay.publishPending();

        assertThat(broker.received).hasSize(2);
        assertThat(broker.consumer.sentEmails()).filteredOn(email -> email.contains("Laptop")).hasSize(1);
    }

    @Test
    void aPublishedEventIsNotPendingAnymore() {
        outboxOrders.place("Desk");
        relay.publishPending();

        List<OutboxEvent> pending = outbox.findTop50ByPublishedAtIsNullOrderById();
        assertThat(pending).isEmpty();
    }
}
