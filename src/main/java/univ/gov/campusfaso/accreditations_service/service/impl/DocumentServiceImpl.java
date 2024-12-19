package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.Document;
import univ.gov.campusfaso.accreditations_service.dao.repository.DocumentRepository;
import univ.gov.campusfaso.accreditations_service.dto.DocumentDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.DocumentService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;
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
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("document not found with id: " + id));
        return mapToDTO(doc);
    }

    @Override
    public DocumentDTO create(DocumentDTO dto) {
        Document document = mapper.map(dto, Document.class);
        return mapToDTO(documentRepository.save(document));
    }

    @Override
    public DocumentDTO update(Long id, DocumentDTO dto) {
        if (!documentRepository.existsById(id)) {
            throw new ResourceNotFoundException("document not found with id: " + id);
        }
        Document document = mapper.map(dto, Document.class);
       return mapToDTO(documentRepository.save(document));
    }

    @Override
    public void delete(Long id) {
        Document ty = documentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Document not found with id: " + id));
        documentRepository.delete(ty);
    }

    private DocumentDTO mapToDTO(Document document) {
        DocumentDTO dto = new DocumentDTO();
        dto.setIdDocument(document.getIdDocument());
        dto.setLienDocument(document.getLienDocument());
        dto.setNomDocument(document.getNomDocument());
        dto.setDateDepot(document.getDateDepot());
        dto.setTypeDocument(document.getTypeDocument());
        return dto;
    }
}
