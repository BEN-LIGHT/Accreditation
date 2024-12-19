package univ.gov.campusfaso.accreditations_service.dao.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="notification")
public class Notification extends AbstractAuditingEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notification")
    private Long idNotification;

    @Column(name = "message")
    private String message;

    @Column(name = "date_envoi")
    private Instant dateEnvoi;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_type_notification")
    private TypeNotification typeNotification;
}
