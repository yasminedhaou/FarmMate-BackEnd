package com.example.farmmate.Repositories.GEvent;

import com.example.farmmate.Entities.GEvent.PayementEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  PaymentRepositoryEvent extends JpaRepository<PayementEvent, Long> {

}
