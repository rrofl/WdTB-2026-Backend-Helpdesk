package pl.wsb.helpdesk.assignment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.wsb.helpdesk.assignment.dto.TechnicianWorkloadDTO;
import pl.wsb.helpdesk.assignment.entity.TicketAssignment;
import pl.wsb.helpdesk.assignment.exception.TicketAssignmentException;
import pl.wsb.helpdesk.assignment.mapping.TechnicianWorkloadMapping;
import pl.wsb.helpdesk.assignment.repository.TechnicianWorkload;
import pl.wsb.helpdesk.assignment.repository.TicketAssignmentRepository;

import java.util.List;

@Service
public class TicketAssignmentService {

    @Autowired
    private TicketAssignmentRepository ticketAssignmentRepository;

    public List<TechnicianWorkloadDTO> getTechnicianWorkload()
    {
        List<TechnicianWorkload> workload = this.ticketAssignmentRepository.technicianWorkload();
        return TechnicianWorkloadMapping.from(workload);
    }

    public TicketAssignment save(TicketAssignment ticketAssignment)
    {
        try
        {
            this.ticketAssignmentRepository.save(ticketAssignment);
        }
        catch (Exception e) {
            throw new TicketAssignmentException("Failed to save ticket assigment");
        }

        return ticketAssignment;
    }
}
