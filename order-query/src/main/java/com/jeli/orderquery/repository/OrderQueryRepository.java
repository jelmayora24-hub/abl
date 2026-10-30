package com.jeli.orderquery.repository;

import com.jeli.orderquery.model.OrderQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderQueryRepository extends JpaRepository<OrderQuery, Long> {
}
