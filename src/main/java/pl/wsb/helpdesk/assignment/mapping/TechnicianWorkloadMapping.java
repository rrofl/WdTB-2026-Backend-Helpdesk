package pl.wsb.helpdesk.assignment.mapping;

import org.springframework.stereotype.Service;
import pl.wsb.helpdesk.assignment.dto.TechnicianWorkloadDTO;
import pl.wsb.helpdesk.assignment.repository.TechnicianWorkload;

import java.util.List;

@Service
public class TechnicianWorkloadMapping {
    public static List<TechnicianWorkloadDTO> from(List<TechnicianWorkload> technicianWorkloadList) {
        return technicianWorkloadList
                .stream()
                .map(TechnicianWorkloadMapping::from)
                .toList();
    }

    public static TechnicianWorkloadDTO from(TechnicianWorkload tw) {
        return new TechnicianWorkloadDTO(tw.getTechnicianName(), tw.getAssignments(), tw.getTotalHours());
    }
}
