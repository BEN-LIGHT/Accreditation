package univ.gov.campusfaso.accreditations_service.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import univ.gov.campusfaso.accreditations_service.dao.entity.Document;
import univ.gov.campusfaso.accreditations_service.dao.entity.Notification;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
