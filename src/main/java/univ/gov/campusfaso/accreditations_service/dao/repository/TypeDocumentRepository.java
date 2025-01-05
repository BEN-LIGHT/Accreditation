package univ.gov.campusfaso.accreditations_service.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import univ.gov.campusfaso.accreditations_service.dao.entity.Document;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeDocument;

public interface TypeDocumentRepository extends JpaRepository<TypeDocument, Long> {
	@Query("select t from TypeDocument t where t.libelleTypeDocument like 'piece_jointe'")
	TypeDocument findTypeDocumentByLibelleTypeDocument();
	
}
