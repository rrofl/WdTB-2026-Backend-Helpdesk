package pl.wsb.helpdesk.technician.mapping;

import org.springframework.stereotype.Service;
import pl.wsb.helpdesk.technician.dto.TechnicianDTO;
import pl.wsb.helpdesk.technician.entity.Technician;

import java.util.List;

@Service
public class TechnicianMapping {
    public static List<TechnicianDTO> from(List<Technician> technicianWorkloadList) {
        return technicianWorkloadList
                .stream()
                .map(TechnicianMapping::from)
                .toList();
    }

    public static TechnicianDTO from(Technician t) {
        return new TechnicianDTO(t.getFullName(), t.getPhone(), t.getSpecialization(), t.getHiredOn());
    }
}
