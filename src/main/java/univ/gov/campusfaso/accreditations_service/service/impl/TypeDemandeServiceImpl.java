package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeDemande;
import univ.gov.campusfaso.accreditations_service.dao.repository.TypeDemandeRepository;
import univ.gov.campusfaso.accreditations_service.dto.TypeDemandeDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.TypeDemandeService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TypeDemandeServiceImpl implements TypeDemandeService {
    private final TypeDemandeRepository typeDemandeRepository;
    private final Mapper mapper;
    @Override
    public List<TypeDemandeDTO> findAll() {
        return typeDemandeRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TypeDemandeDTO findById(Long id) {
        TypeDemande typeDemande = typeDemandeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Type non trouvé with id:"+id));

        return mapToDTO(typeDemande);
    }

    @Override
    public TypeDemandeDTO create(TypeDemandeDTO createTypeDemandeDTO) {
        TypeDemande typeDemande = mapper.map(createTypeDemandeDTO, TypeDemande.class);
        typeDemande = typeDemandeRepository.save(typeDemande);

        return mapToDTO(typeDemande);
    }

    @Override
    public TypeDemandeDTO update(Long id, TypeDemandeDTO updateTypeDemandeDTO) {
        TypeDemande typeDemande = typeDemandeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Type non trouvé with id:" +id));
        typeDemande.setLibelleTypeDemande(updateTypeDemandeDTO.getLibelleTypeDemande());

        return mapToDTO(typeDemande);
    }

    @Override
    public void delete(Long id) {
        TypeDemande d = typeDemandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Type demande not found with id: " + id));
        typeDemandeRepository.delete(d);
    }

    private TypeDemandeDTO mapToDTO(TypeDemande typeDemande){
        TypeDemandeDTO dto = new TypeDemandeDTO();
        dto.setIdTypeDemande(typeDemande.getIdTypeDemande());
        dto.setLibelleTypeDemande(typeDemande.getLibelleTypeDemande());

        return dto;
    }
}
