package com.dcl.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.TicketService.TicketService;
import com.dcl.entity.Ticket;
import com.dcl.repo.TicketRepository;
import com.dcl.request.TicketRequest;
import com.dcl.response.TicketResponse;
@Service
public class TicketServiceimpl implements TicketService{
    @Autowired
    private TicketRepository trepo;
	@Override
	public TicketResponse bookTicket(TicketRequest request) {
		// TODO Auto-generated method stub
		Ticket t = new Ticket();
		t.setPassengerId(request.getPassengerId());
		t.setPassengerName(request.getPassengerName());
		t.setDestination(request.getTo());
		t.setSource(request.getFrom());
		t.setAmount(request.getAmount());
		t.setTrainNum(request.getTrainNum());
		t.setJourneyDate(request.getJourneyDate());
		t.setStatus("Confirmed");
		t = trepo.save(t);
		TicketResponse response = new TicketResponse();
		response.setAmount(t.getAmount());
		response.setFrom(t.getSource());
		response.setJourneyDate(t.getJourneyDate());
		response.setPassengerId(t.getPassengerId());
		response.setPassengerName(t.getPassengerName());
		response.setStatus(t.getStatus());
		response.setTicketId(t.getTicketId());
		response.setTo(t.getDestination());
		response.setTrainNum(t.getTrainNum());
		return response;
	}

	@Override
	public TicketResponse getTicket(Integer id) {
		// TODO Auto-generated method stub
		Ticket t = new Ticket();
		t = trepo.findById(id).orElse(null);
		TicketResponse response = new TicketResponse();
		response.setAmount(t.getAmount());
		response.setFrom(t.getSource());
		response.setJourneyDate(t.getJourneyDate());
		response.setPassengerId(t.getPassengerId());
		response.setPassengerName(t.getPassengerName());
		response.setStatus(t.getStatus());
		response.setTicketId(t.getTicketId());
		response.setTo(t.getDestination());
		response.setTrainNum(t.getTrainNum());
		return response;
		
		
		
	}

	

}
