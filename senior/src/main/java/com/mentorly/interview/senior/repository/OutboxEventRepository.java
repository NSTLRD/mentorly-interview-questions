package com.mentorly.interview.senior.repository;

import java.util.List;

import com.mentorly.interview.senior.entity.OutboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OutboxEventRepository extends JpaRepository<OutboxEvent, Long> {

    List<OutboxEvent> findTop50ByPublishedAtIsNullOrderById();
}
