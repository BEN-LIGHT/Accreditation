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
import univ.gov.campusfaso.accreditations_service.utils.Mapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EtablissementServiceImpl implements EtablissementService {

    private final EtablissementRepository etablissementRepository;
    private final PromoteurRepository promoteurRepository;

    @Override
    public List<EtablissementDTO> findAll() {
        List<Etablissement> etablissements = etablissementRepository.findAll();
        return Mapper.mapEntityListToDtoList(etablissements, EtablissementDTO.class);

    }

    @Override
    public EtablissementDTO findById(Long id) {
        Etablissement etablissement = etablissementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Etablissement nont found with id:" + id));
        return Mapper.mapEntityToDto(etablissement, EtablissementDTO.class);

    }

    @Override
    public EtablissementDTO create(EtablissementDTO createEtablissementDTO) {
        Long idPromoteur = createEtablissementDTO.getIdPromoteur();
        Promoteur promoteur = promoteurRepository.findById(idPromoteur)
                .orElseThrow(() -> new ResourceNotFoundException("Promoteur not found with id:" + idPromoteur));

        Etablissement etablissement = Mapper.mapDtoToEntity(createEtablissementDTO, Etablissement.class);
        etablissement.setPromoteur(promoteur);
        etablissement = etablissementRepository.save(etablissement);

        return Mapper.mapEntityToDto(etablissement, EtablissementDTO.class);

    }

    @Override
    public EtablissementDTO update(Long id, EtablissementDTO updateEtablissementDTO) {
        Etablissement etablissement = etablissementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Etablissent not found with id:" + id));
        etablissement.setNomEtablissement(updateEtablissementDTO.getNomEtablissement());
        etablissement.setStatutJuridique(updateEtablissementDTO.getStatutJuridique());
        etablissement.setRegion(updateEtablissementDTO.getRegion());
        etablissement.setProvince(updateEtablissementDTO.getProvince());
        etablissement.setCommune(updateEtablissementDTO.getCommune());
        etablissement.setAdresse(updateEtablissementDTO.getAdresse());
        etablissement.setTelephone(updateEtablissementDTO.getTelephone());
        etablissement.setSiteWeb(updateEtablissementDTO.getSiteWeb());
        etablissement.setEmail(updateEtablissementDTO.getEmail());
        etablissement.setDateCreation(updateEtablissementDTO.getDateCreation());
        etablissement.setTypeRecherche(updateEtablissementDTO.getTypeRecherche());
        etablissement.setCheminArreteCreation(updateEtablissementDTO.getCheminArreteCreation());
        etablissement.setTypeEtablissement(updateEtablissementDTO.getTypeEtablissement());
        etablissement.setStatutEtablissement(updateEtablissementDTO.getStatutEtablissement());
        return Mapper.mapEntityToDto(etablissement, EtablissementDTO.class);

    }

    @Override
    public void delete(Long id) {
        Etablissement etablissement = etablissementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Etablissent not found with id:" + id));
        etablissement.setEstArchive(true);
        etablissementRepository.save(etablissement);

    }


}
