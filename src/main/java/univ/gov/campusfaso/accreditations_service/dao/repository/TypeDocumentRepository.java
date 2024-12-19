package univ.gov.campusfaso.accreditations_service.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import univ.gov.campusfaso.accreditations_service.dao.entity.Document;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeDocument;

public interface TypeDocumentRepository extends JpaRepository<TypeDocument, Long> {
}
