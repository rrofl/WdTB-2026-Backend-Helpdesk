package pl.wsb.helpdesk.assignment.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * P3: zestawienie GROUP BY zwracające projekcję {@link TechnicianWorkload}.
 * Dane z {@code src/main/resources/data.sql}.
 */
@DataJpaTest
class P3TicketAssignmentRepositoryTest {

    @Autowired
    private TicketAssignmentRepository ticketAssignmentRepository;

    @Test
    @DisplayName("P3 Liczba przydziałów i suma godzin pracy każdego technika, od największej sumy godzin")
    void p3TechnicianWorkload() {
        List<TechnicianWorkload> rows = ticketAssignmentRepository.technicianWorkload();

        assertThat(rows).hasSize(4);
        assertThat(rows).extracting(TechnicianWorkload::getTotalHours)
                .isSortedAccordingTo(Comparator.<BigDecimal>reverseOrder());
        assertThat(rows.get(0).getTechnicianName()).isEqualTo("Ola Kowalska");
        assertThat(rows.get(0).getAssignments()).isEqualTo(1L);
        assertThat(rows.get(0).getTotalHours()).isEqualByComparingTo("3.00");
    }
}
