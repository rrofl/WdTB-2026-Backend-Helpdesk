package pl.wsb.helpdesk.assignment.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.helpdesk.assignment.entity.TicketAssignment;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * P1: zapytanie pochodne przez relację {@code TicketAssignment.technician}.
 * Dane z {@code src/main/resources/data.sql}.
 */
@DataJpaTest
class P1TicketAssignmentRepositoryTest {

    @Autowired
    private TicketAssignmentRepository ticketAssignmentRepository;

    @Test
    @DisplayName("P1 Przydziały do zgłoszeń techników o podanej specjalizacji, od najnowszego")
    void p1AssignmentsOfSpecialization() {
        List<TicketAssignment> found =
                ticketAssignmentRepository.findByTechnician_SpecializationOrderByAssignedAtDesc("Sieci i VPN");

        assertThat(found).hasSize(2);
        assertThat(found).extracting(TicketAssignment::getAssignedAt)
                .isSortedAccordingTo(Comparator.<LocalDateTime>reverseOrder());
        assertThat(found).extracting(a -> a.getTechnician().getFullName())
                .containsOnly("Karim Hassan");
    }
}