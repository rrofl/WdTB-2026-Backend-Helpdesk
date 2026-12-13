package pl.wsb.helpdesk.assignment.dto;

import pl.wsb.helpdesk.assignment.entity.AssignmentRole;
import pl.wsb.helpdesk.technician.entity.Technician;
import pl.wsb.helpdesk.ticket.entity.Ticket;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TickekAssignmentDTO {
    private Long id;

    private AssignmentRole assignmentRole;

    private LocalDateTime assignedAt;

    private BigDecimal hoursSpent;

    private Ticket ticket;

    private Technician technician;

    public TickekAssignmentDTO(LocalDateTime assignedAt)
    {
        this.id = id;
        this.assignedAt = assignedAt;
        this.hoursSpent = hoursSpent;
        this.ticket = ticket;
        this.technician = technician;
    }
}
