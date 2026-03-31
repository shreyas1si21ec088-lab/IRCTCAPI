package com.dcl.TicketService;

import com.dcl.request.TicketRequest;
import com.dcl.response.TicketResponse;

public interface TicketService {
public TicketResponse bookTicket(TicketRequest request);
public TicketResponse getTicket(Integer id);
}
