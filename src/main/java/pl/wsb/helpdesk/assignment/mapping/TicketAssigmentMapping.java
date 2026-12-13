package pl.wsb.helpdesk.assignment.mapping;

import org.springframework.stereotype.Service;
import pl.wsb.helpdesk.assignment.dto.TechnicianWorkloadDTO;
import pl.wsb.helpdesk.assignment.dto.TickekAssignmentDTO;
import pl.wsb.helpdesk.assignment.entity.TicketAssignment;
import pl.wsb.helpdesk.assignment.repository.TechnicianWorkload;

import java.util.List;

public class TicketAssigmentMapping {
}

@Service
public class TicketAssigmentMapping {
    public static List<TickekAssignmentDTO> from(List<TicketAssignment> technicianWorkloadList) {
        return technicianWorkloadList
                .stream()
                .map(TechnicianWorkloadMapping::from)
                .toList();
    }

    public static TickekAssignmentDTO from(TicketAssignment ta) {
        return new TickekAssignmentDTO(ta.getAssignedAt());
    }
}