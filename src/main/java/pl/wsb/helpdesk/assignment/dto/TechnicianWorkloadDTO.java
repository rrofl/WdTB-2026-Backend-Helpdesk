package pl.wsb.helpdesk.assignment.dto;

import java.math.BigDecimal;

public class TechnicianWorkloadDTO {
    private final String TechnicianName;

    private final BigDecimal TotalHours;

    public TechnicianWorkloadDTO(String technicianName, long assignments, BigDecimal totalHours) {
        TechnicianName = technicianName;
        Assignments = assignments;
        TotalHours = totalHours;
    }
}
