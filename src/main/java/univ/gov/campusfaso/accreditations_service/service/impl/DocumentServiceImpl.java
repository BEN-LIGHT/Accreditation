package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatut;
import univ.gov.campusfaso.accreditations_service.dao.repository.*;
import univ.gov.campusfaso.accreditations_service.dto.DocumentDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.DocumentService;
import univ.gov.campusfaso.accreditations_service.utils.DateFormatter;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {
	
	private final DocumentRepository documentRepository;
	private final DossierSuiviRepository dossierSuiviRepository;
	private final NotificationRepository notificationRepository;
	private final DemandeAccreditationRepository demandeAccreditationRepository;
	private final TypeDocumentRepository typeDocumentRepository;
	private final DateFormatter dateFormatter;
	private final Mapper mapper;
	
	@Override
	public List<DocumentDTO> findAll() {
		return documentRepository.findAll()
					   .stream()
					   .map(this::mapToDTO)
					   .collect(Collectors.toList());
	}
	
	@Override
	public DocumentDTO findById(Long id) {
		Document document = documentRepository.findById(id)
							   .orElseThrow(() -> new ResourceNotFoundException("document not found with id: " + id));
		return mapToDTO(document);
	}
	
	@Override
	public DocumentDTO create(DocumentDTO createDocumentDTO) {
		Long idDemande = createDocumentDTO.getDemandeAccreditationDTO().getIdDemandeAccreditation();
		Long idNotification = createDocumentDTO.getNotificationDTO().getIdNotification();
		Long idDossierSuivi = createDocumentDTO.getDossierSuiviDTO().getIdDossierSuivi();
		Long idTypeDocument = createDocumentDTO.getTypeDocument().getIdTypeDocument();
		
		typeDocumentRepository.findById(idTypeDocument)
											.orElseThrow(() -> new ResourceNotFoundException("Type document not found with id:" + idTypeDocument));
		
		if (idDemande == null && idNotification == null) {
			dossierSuiviRepository.findById(idDossierSuivi)
					.orElseThrow(() -> new ResourceNotFoundException("Dossier suivi not found with id: " + idDossierSuivi));
		} else if (idDemande == null && idDossierSuivi == null) {
			 notificationRepository.findById(idNotification)
					 .orElseThrow(() -> new ResourceNotFoundException("Notification not found with id" + idNotification));
		} else {
		demandeAccreditationRepository.findById(idDemande)
					.orElseThrow(() -> new ResourceNotFoundException("Demande not found with id" + idDemande));
		
		}
		Document document = mapper.map(createDocumentDTO, Document.class);
		document = documentRepository.save(document);
		return mapper.map(document, DocumentDTO.class);
		
	}
	
	@Override
	public DocumentDTO update(Long id, DocumentDTO documentDTO) {
		if (!documentRepository.existsById(id) || documentDTO.getIdDocument() != id) {
			throw new ResourceNotFoundException("document not found with id: " + id);
		}
		Document document = mapper.map(documentDTO, Document.class);
		document = documentRepository.save(document)
		return mapToDTO(document);
	}
	
	@Override
	public void delete(Long id) {
		Document document = documentRepository.findById(id)
							  .orElseThrow(() -> new ResourceNotFoundException("Document not found with id: " + id));
		document.setStatut(new Statut(EStatut.INACTIF));
		document.setLastModifiedDate(Instant.now());
		documentRepository.save(document);
	}
	
	private DocumentDTO mapToDTO(Document document) {
		DocumentDTO dto = new DocumentDTO();
		if (document != null) {
			dto = mapper.map(document, DocumentDTO.class);
			String date = dateFormatter.getInstantDateString(dto.getDateDepot());
			dto.setDateDepotString(date);
		}
		return dto;
	}
}
