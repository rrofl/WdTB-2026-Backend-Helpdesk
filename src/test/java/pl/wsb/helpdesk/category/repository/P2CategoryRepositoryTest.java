package pl.wsb.helpdesk.category.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.util.Assert;
import pl.wsb.helpdesk.assignment.entity.TicketAssignment;
import pl.wsb.helpdesk.category.entity.Category;

import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class P2CategoryRepositoryTest {

    @Autowired
    CategoryRepository categoryRepository;

    @Test
    void findCategoriesWithOpenedStatusesTickets()
    {
        List<Category> found = categoryRepository.findCategoriesWithOpenedStatusesTickets();

        assertThat(found).hasSize(1);
    }
}