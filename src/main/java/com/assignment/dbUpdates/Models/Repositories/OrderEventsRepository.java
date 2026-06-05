package com.assignment.dbUpdates.Models.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assignment.dbUpdates.Models.POJO.orderEvents;

public interface OrderEventsRepository extends JpaRepository<orderEvents,Integer>{
    List<orderEvents> findByIsProcessedFalse();
}
