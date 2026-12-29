package com.mentorly.interview.midlevel.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

/** Question 4, weak: the same table with EAGER. It looks like a fix, and the N+1 is still there. */
@Entity
@Immutable
@Table(name = "account")
public class EagerAccount {

    @Id
    private String customerId;

    @OneToMany(fetch = FetchType.EAGER)
    @JoinColumn(name = "account_customer_id")
    private List<Movement> movements = new ArrayList<>();

    protected EagerAccount() {
    }

    public List<Movement> getMovements() {
        return movements;
    }
}
