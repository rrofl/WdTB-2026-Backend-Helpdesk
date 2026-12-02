package pl.wsb.helpdesk.category.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.helpdesk.category.entity.Category;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * P2: zapytanie JPQL z JOIN (bez GROUP BY).
 * Dane z {@code src/main/resources/data.sql}.
 */
@DataJpaTest
class P2CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    @DisplayName("P2 Kategorie, w których jest co najmniej jedno zgłoszenie o statusie OPEN, każda raz")
    void p2CategoriesWithOpenTickets() {
        List<Category> found = categoryRepository.findCategoriesWithOpenedStatusesTickets();

        assertThat(found).hasSize(1);
        assertThat(found).extracting(Category::getName).containsExactly("Sieć i VPN");
    }
}