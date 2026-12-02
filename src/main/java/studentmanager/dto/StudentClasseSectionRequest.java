package studentmanager.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class StudentClasseSectionRequest {
    private UUID studentId;
    private UUID studentClasseId;
    private String status;
    private String note;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private UUID userId;
}