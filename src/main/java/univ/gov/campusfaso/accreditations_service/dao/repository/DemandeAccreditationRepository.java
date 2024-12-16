package univ.gov.campusfaso.accreditations_service.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import univ.gov.campusfaso.accreditations_service.dao.entity.DemandeAccreditation;

public interface DemandeAccreditationRepository extends JpaRepository<DemandeAccreditation, Long> {
}
