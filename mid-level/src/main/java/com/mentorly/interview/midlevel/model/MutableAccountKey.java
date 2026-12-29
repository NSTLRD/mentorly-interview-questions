package com.mentorly.interview.midlevel.model;

import java.util.Objects;

/** Question 1, weak: the fields used by hashCode can change. */
public class MutableAccountKey {

    private String number;

    public MutableAccountKey(String number) {
        this.number = number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof MutableAccountKey key && Objects.equals(number, key.number);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }
}
