package com.dcl.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dcl.TicketService.TicketService;
import com.dcl.request.TicketRequest;
import com.dcl.response.TicketResponse;

@RestController
@RequestMapping("irctc")
public class TicketController {
	@Autowired
	private TicketService tservice;
    @PostMapping("/book")
	ResponseEntity<?> bookTicket(@RequestBody TicketRequest request){
		TicketResponse tr =  tservice.bookTicket(request);
		return ResponseEntity.ok(tr);
	}
    @GetMapping("/get/{id}")
    ResponseEntity<?> getTicket(@PathVariable Integer id){
    	TicketResponse tr = tservice.getTicket(id);
    	return ResponseEntity.ok(tr);
    }

}
