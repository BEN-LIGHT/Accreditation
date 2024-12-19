package univ.gov.campusfaso.accreditations_service.service;

import univ.gov.campusfaso.accreditations_service.dto.DocumentDTO;

import java.util.List;

public interface DocumentService {
    List<DocumentDTO> findAll();
    DocumentDTO findById(Long id);
    DocumentDTO create(DocumentDTO documentDTO);
    DocumentDTO update(Long id, DocumentDTO documentDTO);
    void delete(Long id);
}
