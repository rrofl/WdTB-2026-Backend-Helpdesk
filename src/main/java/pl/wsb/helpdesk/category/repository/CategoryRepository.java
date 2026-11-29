package pl.wsb.helpdesk.category.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.helpdesk.category.entity.Category;

import java.util.List;

/**
 * Repozytorium kategorii zgłoszeń.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query("""
            select distinct c
            from Ticket t join t.category c
            where t.status = 'OPEN'
            """)
    List<Category> findCategoriesWithOpenedStatusesTickets();
}
