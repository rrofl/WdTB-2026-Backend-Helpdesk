package pl.wsb.helpdesk.assignment.controller;

import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import pl.wsb.helpdesk.assignment.dto.TechnicianWorkloadDTO;
import pl.wsb.helpdesk.assignment.service.TicketAssignmentService;

import java.util.List;

@Controller
public class TicketAssignmentController {

    @Autowired
    private TicketAssignmentService ticketAssignmentService;

    @GetMapping
    public ResponseEntity<List<TechnicianWorkloadDTO>> getTechnicianAssigment()
    {
        List<TechnicianWorkloadDTO> workload = this.ticketAssignmentService.getTechnicianWorkload();

        return ResponseEntity.ok(workload);
    }
}
