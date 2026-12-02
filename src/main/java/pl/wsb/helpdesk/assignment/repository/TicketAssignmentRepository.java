package pl.wsb.helpdesk.assignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.helpdesk.assignment.entity.TicketAssignment;
import pl.wsb.helpdesk.ticket.entity.TicketStatus;

import java.util.List;

/**
 * Repozytorium przydziałów serwisantów do zgłoszeń.
 * Nazwa {@code findByTechnician_FullName} przechodzi przez relację {@code TicketAssignment.technician}
 * do kolumny {@code technicians.full_name}.
 */
public interface TicketAssignmentRepository extends JpaRepository<TicketAssignment, Long> {

    List<TicketAssignment> findByTechnician_FullName(String fullName);

    List<TicketAssignment> findByTicket_Status(TicketStatus status);

    // P1: zapytanie pochodne przez relację, z sortowaniem w nazwie metody
    List<TicketAssignment> findByTechnician_SpecializationOrderByAssignedAtDesc(String specialization);

    // P3: zestawienie GROUP BY; wynik to projekcja TechnicianWorkload, aliasy w select = nazwy getterów projekcji
    @Query("""
            select t.fullName as technicianName, count(a) as assignments, sum(a.hoursSpent) as totalHours
            from TicketAssignment a join a.technician t
            group by t.fullName
            order by sum(a.hoursSpent) desc
            """)
    List<TechnicianWorkload> technicianWorkload();
}
