package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeDocument;
import univ.gov.campusfaso.accreditations_service.dao.repository.TypeDocumentRepository;
import univ.gov.campusfaso.accreditations_service.dto.TypeDocumentDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.TypeDocumentService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TypeDocumentServiceImpl implements TypeDocumentService {

    private final TypeDocumentRepository typeDocumentRepository;
    private final Mapper mapper;

    @Override
    public List<TypeDocumentDTO> findAll() {
        return typeDocumentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public TypeDocumentDTO findById(Long id) {
        TypeDocument ty = typeDocumentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Annee not found with id: " + id));
        return mapToDTO(ty);
    }

    @Override
    public TypeDocumentDTO create(TypeDocumentDTO typeDocumentDTO) {
        TypeDocument typeDocument = mapper.map(typeDocumentDTO, TypeDocument.class);
        return mapToDTO(typeDocumentRepository.save(typeDocument));
    }

    @Override
    public TypeDocumentDTO update(Long id, TypeDocumentDTO typeDocumentDTO) {
        TypeDocument typeDocument = typeDocumentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("type document not found with id: " + id));
        typeDocument.setLibelleTypeDocument(typeDocumentDTO.getLibelleTypeDocument());
        return mapToDTO(typeDocumentRepository.save(typeDocument));
    }

    @Override
    public void delete(Long id) {
        TypeDocument ty = typeDocumentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("type document not found with id: " + id));
        typeDocumentRepository.delete(ty);
    }

    private TypeDocumentDTO mapToDTO(TypeDocument typeDocument) {
        TypeDocumentDTO dto = new TypeDocumentDTO();
        dto.setIdTypeDocument(typeDocument.getIdTypeDocument());
        dto.setLibelleTypeDocument(typeDocument.getLibelleTypeDocument());
        return dto;
    }
}
