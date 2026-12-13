package pl.wsb.helpdesk.assignment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.wsb.helpdesk.assignment.dto.TechnicianWorkloadDTO;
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
}
