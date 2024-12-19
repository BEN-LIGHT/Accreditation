package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeRecherche;
import univ.gov.campusfaso.accreditations_service.dao.repository.TypeRechercheRepository;
import univ.gov.campusfaso.accreditations_service.dto.TypeRechercheDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.TypeRechercheService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TypeRechercheServiceImpl implements TypeRechercheService {

    private final TypeRechercheRepository typeRechercheRepository;
    private final Mapper mapper;

    @Override
    public List<TypeRechercheDTO> findAll() {
        return typeRechercheRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public TypeRechercheDTO findById(Long id) {
        TypeRecherche ty = typeRechercheRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Type recherche not found with id: " + id));
        return mapToDTO(ty);
    }

    @Override
    public TypeRechercheDTO create(TypeRechercheDTO typeNotificationDTO) {
        TypeRecherche typeRecherche = mapper.map(typeNotificationDTO, TypeRecherche.class);
        return mapToDTO(typeRechercheRepository.save(typeRecherche));
    }

    @Override
    public TypeRechercheDTO update(Long id, TypeRechercheDTO typeNotificationDTO) {
        TypeRecherche typeRecherche = typeRechercheRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("type recherche not found with id: " + id));
        typeRecherche.setLibelleTypeRecherche(typeNotificationDTO.getLibelleTypeRecherche());
        return mapToDTO(typeRechercheRepository.save(typeRecherche));
    }

    @Override
    public void delete(Long id) {
        TypeRecherche ty = typeRechercheRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("type recherche not found with id: " + id));
        typeRechercheRepository.delete(ty);
    }

    private TypeRechercheDTO mapToDTO(TypeRecherche typeRecherche) {
        TypeRechercheDTO dto = new TypeRechercheDTO();
        dto.setIdTypeRecherche(typeRecherche.getIdTypeRecherche());
        dto.setLibelleTypeRecherche(typeRecherche.getLibelleTypeRecherche());
        return dto;
    }
}
