package pl.wsb.helpdesk.assignment.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.helpdesk.assignment.entity.TicketAssignment;
import pl.wsb.rules.examples.cafe.booking.entity.Reservation;

import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1TicketAssignmentRepositoryTest {

    @Autowired
    TicketAssignmentRepository ticketAssignmentRepository;

    @Test
    void findByTechnician_FullName() {
    }

    @Test
    void findByTicket_Status() {
    }

    @Test
    void findByTechnician_SpecializationOrderByAssignedAt() {
        List<TicketAssignment> found = ticketAssignmentRepository.findByTechnician_SpecializationOrderByAssignedAtDesc("Sieci i VPN");

        assertThat(found).hasSize(2);
        assertThat(found).extracting(TicketAssignment::getAssignedAt).isSortedAccordingTo(Comparator.reverseOrder());
    }
}