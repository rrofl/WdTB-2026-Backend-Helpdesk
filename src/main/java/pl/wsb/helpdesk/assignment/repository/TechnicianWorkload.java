package pl.wsb.helpdesk.assignment.repository;

import java.math.BigDecimal;

/**
 * Projekcja: wiersz zestawienia „obciążenie serwisantów” (P3). To nie encja, tylko widok wyniku zapytania;
 * Spring Data wypełnia gettery wartościami kolumn o tych samych aliasach.
 */
public interface TechnicianWorkload {

    String getTechnicianName();

    long getAssignments();

    BigDecimal getTotalHours();
}
