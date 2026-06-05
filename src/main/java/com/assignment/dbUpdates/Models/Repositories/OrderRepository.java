package com.assignment.dbUpdates.Models.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assignment.dbUpdates.Models.POJO.orders;

public interface OrderRepository extends JpaRepository<orders,Integer> {

}
