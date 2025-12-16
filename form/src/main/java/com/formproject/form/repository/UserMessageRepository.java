package com.formproject.form.repository;

import com.formproject.form.model.UserMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserMessageRepository extends JpaRepository<UserMessage,Integer> {
}
