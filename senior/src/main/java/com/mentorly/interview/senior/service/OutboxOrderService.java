package com.mentorly.interview.senior.service;

import com.mentorly.interview.senior.entity.OutboxEvent;
import com.mentorly.interview.senior.entity.PurchaseOrder;
import com.mentorly.interview.senior.repository.OutboxEventRepository;
import com.mentorly.interview.senior.repository.PurchaseOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Question 4, strong: one transaction, two rows. The relay sends the event later. */
@Service
public class OutboxOrderService {

    private final PurchaseOrderRepository orders;
    private final OutboxEventRepository outbox;

    public OutboxOrderService(PurchaseOrderRepository orders, OutboxEventRepository outbox) {
        this.orders = orders;
        this.outbox = outbox;
    }

    @Transactional
    public void place(String product) {
        orders.save(new PurchaseOrder(product));
        outbox.save(new OutboxEvent("Order placed: " + product));
    }
}
