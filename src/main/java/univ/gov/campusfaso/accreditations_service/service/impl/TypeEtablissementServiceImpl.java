package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeEtablissement;
import univ.gov.campusfaso.accreditations_service.dao.repository.TypeEtablissementRepository;
import univ.gov.campusfaso.accreditations_service.dto.TypeEtablissementDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.TypeEtablissementService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TypeEtablissementServiceImpl implements TypeEtablissementService {

    private final TypeEtablissementRepository typeEtablissementRepository;
    private final Mapper mapper;

    @Override
    public List<TypeEtablissementDTO> findAll() {
        return typeEtablissementRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public TypeEtablissementDTO findById(Long id) {
        TypeEtablissement ty = typeEtablissementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Type etablissement not found with id: " + id));
        return mapToDTO(ty);
    }

    @Override
    public TypeEtablissementDTO create(TypeEtablissementDTO typeEtablissementDTO) {
        TypeEtablissement typeEtablissement = mapper.map(typeEtablissementDTO, TypeEtablissement.class);
        return mapToDTO(typeEtablissementRepository.save(typeEtablissement));
    }

    @Override
    public TypeEtablissementDTO update(Long id, TypeEtablissementDTO typeEtablissementDTO) {
        TypeEtablissement typeEtablissement = typeEtablissementRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("type etablissement not found with id: " + id));
        typeEtablissement.setLibelleTypeEtablissement(typeEtablissementDTO.getLibelleTypeEtablissement());
        return mapToDTO(typeEtablissementRepository.save(typeEtablissement));
    }

    @Override
    public void delete(Long id) {
        TypeEtablissement ty = typeEtablissementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("type etablissement not found with id: " + id));
        typeEtablissementRepository.delete(ty);
    }

    private TypeEtablissementDTO mapToDTO(TypeEtablissement typeEtablissement) {
        TypeEtablissementDTO dto = new TypeEtablissementDTO();
        dto.setIdTypeEtablissement(typeEtablissement.getIdTypeEtablissement());
        dto.setLibelleTypeEtablissement(typeEtablissement.getLibelleTypeEtablissement());
        return dto;
    }
}
