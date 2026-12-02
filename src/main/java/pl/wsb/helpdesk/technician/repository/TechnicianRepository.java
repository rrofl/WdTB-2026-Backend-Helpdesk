package pl.wsb.helpdesk.technician.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.helpdesk.technician.entity.Technician;

import java.util.List;

/**
 * Repozytorium serwisantów helpdesku.
 * Nazwa {@code findByAccount_Email} przechodzi przez relację {@code Technician.account}
 * do kolumny {@code user_account.email}.
 */
public interface TechnicianRepository extends JpaRepository<Technician, Long> {

    List<Technician> findBySpecialization(String specialization);

    List<Technician> findByAccount_Email(String email);
}
