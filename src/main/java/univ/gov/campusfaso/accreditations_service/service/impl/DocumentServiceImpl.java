package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dao.entity.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatut;
import univ.gov.campusfaso.accreditations_service.dao.repository.*;
import univ.gov.campusfaso.accreditations_service.dto.*;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.DocumentService;
import univ.gov.campusfaso.accreditations_service.utils.DateFormatter;
import univ.gov.campusfaso.accreditations_service.utils.DtoNullException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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
	private final DtoNullException dtoNullException;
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
		dtoNullException.dtoNull(createDocumentDTO);
		
		Optional<Long> idDemande = Optional.ofNullable(createDocumentDTO.getDemandeAccreditation())
										   .map(DemandeAccreditationDTO::getIdDemandeAccreditation);
		System.out.println(idDemande);
		
		Optional<Long> idNotification = Optional.ofNullable(createDocumentDTO.getNotification())
												.map(NotificationDTO::getIdNotification);
		
		Optional<Long> idDossierSuivi = Optional.ofNullable(createDocumentDTO.getDossierSuivi())
												.map(DossierSuiviDTO::getIdDossierSuivi);
		
		Long idTypeDocument = createDocumentDTO.getTypeDocument().getIdTypeDocument();
		typeDocumentRepository.findById(idTypeDocument)
				.orElseThrow(() -> new ResourceNotFoundException("Type document not found with id:" + idTypeDocument));
		
		if (!idDemande.isPresent() && !idNotification.isPresent()) {
			dossierSuiviRepository.findById(idDossierSuivi.get())
					.orElseThrow(() -> new ResourceNotFoundException("Dossier suivi not found with id: " + idDossierSuivi));
			System.out.println(2);
			
		} else if (!idDemande.isPresent() && !idDossierSuivi.isPresent()) {
			notificationRepository.findById(idNotification.get())
					.orElseThrow(() -> new ResourceNotFoundException("Notification not found with id" + idNotification));
			
		} else {
			demandeAccreditationRepository.findById(idDemande.get())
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
		document = documentRepository.save(document);
		return mapToDTO(document);
	}
	
	/**
	 * @param files
	 * @param metadata
	 * @param uploadDirname
	 * @return
	 * @throws IOException
	 */
	@Override
	public List<DocumentDTO> saveDocument(Object object, MultipartFile[] files,
										  Map<String, String> metadata,
										  String uploadDirname) throws IOException {
		
		List<DocumentDTO> responses = new ArrayList<>();
		
		for (MultipartFile file : files) {
			String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());
			System.out.println(originalFilename);
			if (!metadata.containsKey(originalFilename)) {
				throw new IOException("Missing metadata for file: " + originalFilename);
			}
			
			String type = metadata.get(originalFilename);
			System.out.println(type);
			// Save the file
			Path filePath = Paths.get(uploadDirname, originalFilename);
			System.out.println(filePath);
			try {
				Files.createDirectories(filePath.getParent()); // Crée les répertoires parents si nécessaire
				// Copie le fichier avec gestion automatique des ressources
				try (InputStream inputStream = file.getInputStream()) {
					Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
				}
				
				// Build DTO response
				DocumentDTO documentDTO = new DocumentDTO();
				
				//on définira le document appartient à quel élément(demande, notif, dossierSuivi)
				if (object.getClass() == DemandeAccreditationDTO.class) {
					DemandeAccreditationDTO demandeAccreditationDTO = mapper.map(object, DemandeAccreditationDTO.class);
					documentDTO.setDemandeAccreditation(demandeAccreditationDTO);
				} else if (object.getClass() == DossierSuiviDTO.class) {
					DossierSuiviDTO dossierSuiviDTO = mapper.map(object, DossierSuiviDTO.class);
					documentDTO.setDossierSuivi(dossierSuiviDTO);
				} else {
					NotificationDTO notificationDTO = mapper.map(object, NotificationDTO.class);
					documentDTO.setNotification(notificationDTO);
				}
				documentDTO.setNomDocument(originalFilename);
				TypeDocument typeDocument = typeDocumentRepository.findTypeDocumentByLibelleTypeDocument(type);
				TypeDocumentDTO typeDocumentDTO = mapper.map(typeDocument, TypeDocumentDTO.class);
				documentDTO.setTypeDocument(typeDocumentDTO);
				
				//lien à modifier
				documentDTO.setLienDocument(/*EndpointConfig.DOCUMENT + "/download/" +*/ originalFilename);
				
				//on appelle la fonction create
				documentDTO = create(documentDTO);
				responses.add(documentDTO);
			} catch (IOException e) {
				// Gérer l'exception ici (par exemple logger l'erreur)
				throw new IOException("Error saving file: " + originalFilename, e);
			}
		}
		
		return responses;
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
