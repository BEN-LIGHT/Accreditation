package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeDocument;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeNotification;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class NotificationDTO {
    private Long idNotification;

    private String message;

    private Instant dateEnvoi;

    private String dateEnvoiString;

    private TypeNotificationDTO typeNotification;

}
