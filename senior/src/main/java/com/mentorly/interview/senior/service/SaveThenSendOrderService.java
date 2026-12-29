package com.mentorly.interview.senior.service;

import com.mentorly.interview.senior.client.EventBroker;
import com.mentorly.interview.senior.entity.PurchaseOrder;
import com.mentorly.interview.senior.repository.PurchaseOrderRepository;
import org.springframework.stereotype.Service;

/** Question 4, weak: if the app or the broker stops between the two lines, the event is lost. */
@Service
public class SaveThenSendOrderService {

    private final PurchaseOrderRepository orders;
    private final EventBroker broker;

    public SaveThenSendOrderService(PurchaseOrderRepository orders, EventBroker broker) {
        this.orders = orders;
        this.broker = broker;
    }

    public void place(String product) {
        PurchaseOrder order = orders.save(new PurchaseOrder(product));
        broker.send(order.getId(), "Order placed: " + product);
    }
}
