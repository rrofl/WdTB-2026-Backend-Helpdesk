package pl.wsb.helpdesk.technician.dto;

import jakarta.persistence.*;
import pl.wsb.helpdesk.account.domain.UserAccount;
import pl.wsb.helpdesk.assignment.entity.TicketAssignment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TechnicianDTO {

    private String fullName;

    private String phone;

    private String specialization;

    private LocalDate hiredOn;

    public TechnicianDTO(String fullName, String phone, String specialization, LocalDate hiredOn) {
        this.fullName = fullName;
        this.phone = phone;
        this.specialization = specialization;
        this.hiredOn = hiredOn;
    }
}
