package com.dcl.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dcl.entity.Ticket;
@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer> {

}
