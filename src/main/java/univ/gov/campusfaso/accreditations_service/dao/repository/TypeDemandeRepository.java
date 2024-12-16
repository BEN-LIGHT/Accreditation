package univ.gov.campusfaso.accreditations_service.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeDemande;

public interface TypeDemandeRepository extends JpaRepository<TypeDemande, Long> {
}
