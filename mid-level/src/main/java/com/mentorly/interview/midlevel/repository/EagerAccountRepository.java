package com.mentorly.interview.midlevel.repository;

import com.mentorly.interview.midlevel.entity.EagerAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EagerAccountRepository extends JpaRepository<EagerAccount, String> {
}
