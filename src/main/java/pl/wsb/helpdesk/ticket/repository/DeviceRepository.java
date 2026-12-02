package pl.wsb.helpdesk.ticket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.helpdesk.ticket.entity.Device;

import java.util.List;
import java.util.Optional;

/**
 * Repozytorium urządzeń zgłoszonych do serwisu.
 * Nazwa {@code findByTicket_Title} przechodzi przez relację {@code Device.ticket}
 * do kolumny {@code tickets.title}.
 */
public interface DeviceRepository extends JpaRepository<Device, Long> {

    Optional<Device> findBySerialNumber(String serialNumber);

    List<Device> findByTicket_Title(String title);
}
