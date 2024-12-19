package univ.gov.campusfaso.accreditations_service.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeEtablissement;

public interface TypeEtablissementRepository extends JpaRepository<TypeEtablissement, Long> {
}
