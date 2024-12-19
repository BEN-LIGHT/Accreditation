package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.DossierSuivi;
import univ.gov.campusfaso.accreditations_service.dao.entity.Etablissement;
import univ.gov.campusfaso.accreditations_service.dao.repository.DossierSuiviRepository;
import univ.gov.campusfaso.accreditations_service.dao.repository.EtablissementRepository;
import univ.gov.campusfaso.accreditations_service.dto.DossierSuiviDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.DossierSuiviService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DossierSuiviServiceImpl implements DossierSuiviService {
    private final DossierSuiviRepository dossierSuiviRepository;
    private final EtablissementRepository etablissementRepository;
    private final Mapper mapper;
    @Override
    public List<DossierSuiviDTO> findAll() {

        return dossierSuiviRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DossierSuiviDTO findById(Long id) {

        DossierSuivi dossierSuivi = dossierSuiviRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dossier not found with id:" +id));
        return mapToDTO(dossierSuivi);
    }

    @Override
    public DossierSuiviDTO create(DossierSuiviDTO createDossierSuiviDTO) {
         Long idEtablissement = createDossierSuiviDTO.getIdEtablissement();
        Etablissement etablissement = etablissementRepository.findById(idEtablissement)
                .orElseThrow(()-> new ResourceNotFoundException("Etablissement not found with id :" +idEtablissement));

        DossierSuivi dossierSuivi = mapper.map(createDossierSuiviDTO, DossierSuivi.class);
        dossierSuivi.setEtablissement(etablissement);

        return mapToDTO(dossierSuiviRepository.save(dossierSuivi));
    }

    @Override
    public DossierSuiviDTO update(Long id, DossierSuiviDTO updateDossierSuiviDTO) {
        DossierSuivi dossierSuivi = dossierSuiviRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Dossier not found with id:" + id));
        dossierSuivi.setLibelleDossierSuivi(updateDossierSuiviDTO.getLibelleDossierSuivi());
        dossierSuivi.setDescriptionDossierSuivi(updateDossierSuiviDTO.getDescription());

        return mapToDTO(dossierSuiviRepository.save(dossierSuivi));
    }

    @Override
    public void delete(Long id) {
        DossierSuivi d = dossierSuiviRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dossier suivi not found with id: " + id));
        dossierSuiviRepository.delete(d);

    }

    private DossierSuiviDTO mapToDTO(DossierSuivi dossierSuivi) {
        DossierSuiviDTO dto = new DossierSuiviDTO();

        dto.setIdDossierSuivi(dossierSuivi.getIdDossierSuivi());
        dto.setDescription(dossierSuivi.getDescriptionDossierSuivi());
        dto.setLibelleDossierSuivi(dossierSuivi.getLibelleDossierSuivi());
        dto.setIdEtablissement(dossierSuivi.getEtablissement().getIdEtablissement());
        return dto;
    }
}
