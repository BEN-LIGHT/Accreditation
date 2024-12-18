package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.Etablissement;
import univ.gov.campusfaso.accreditations_service.dao.entity.Promoteur;
import univ.gov.campusfaso.accreditations_service.dao.repository.EtablissementRepository;
import univ.gov.campusfaso.accreditations_service.dao.repository.PromoteurRepository;
import univ.gov.campusfaso.accreditations_service.dto.EtablissementDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.EtablissementService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EtablissementServiceImpl implements EtablissementService {

    private final EtablissementRepository etablissementRepository;
    private final PromoteurRepository promoteurRepository;
    @Override
    public List<EtablissementDTO> findAll() {
        return etablissementRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());

    }

    @Override
    public EtablissementDTO findById(Long id) {
        Etablissement etablissement = etablissementRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Etablissement nont found with id:" +id));
        return mapToDTO(etablissement);

    }

    @Override
    public EtablissementDTO create(EtablissementDTO createEtablissementDTO) {
        Promoteur promoteur = promoteurRepository.findById(createEtablissementDTO.getIdPromoteur())
                .orElseThrow(()-> new ResourceNotFoundException("Promoteur not found with id:" +createEtablissementDTO.getIdEtablissement()));

        Etablissement etablissement = new Etablissement();
        etablissement.setLibelleEtablissement(createEtablissementDTO.getLibelleEtablissement());
        etablissement.setDescriptionEtablissement(createEtablissementDTO.getDescriptionEtablissement());
        etablissement.setPromoteur(promoteur);

        return mapToDTO(etablissementRepository.save(etablissement));

    }

    @Override
    public EtablissementDTO update(Long id, EtablissementDTO updateEtablissementDTO) {
        Etablissement etablissement = etablissementRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Etablissent not found with id:" +id));
        etablissement.setLibelleEtablissement(updateEtablissementDTO.getLibelleEtablissement());
        etablissement.setDescriptionEtablissement(updateEtablissementDTO.getDescriptionEtablissement());
        return mapToDTO(etablissement);

    }

    @Override
    public void delete(Long id) {

    }

    private EtablissementDTO mapToDTO(Etablissement etablissement) {
        EtablissementDTO dto = new EtablissementDTO();

        dto.setIdEtablissement(etablissement.getIdEtablissement());
        dto.setDescriptionEtablissement(etablissement.getDescriptionEtablissement());
        dto.setLibelleEtablissement(etablissement.getLibelleEtablissement());
        dto.setIdPromoteur(etablissement.getPromoteur().getIdPromoteur() );
        return dto;
    }
}
