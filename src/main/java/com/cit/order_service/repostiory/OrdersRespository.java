package com.cit.order_service.repostiory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cit.order_service.entity.Orders;
@Repository
public interface OrdersRespository extends JpaRepository<Orders,Long>{
	
}