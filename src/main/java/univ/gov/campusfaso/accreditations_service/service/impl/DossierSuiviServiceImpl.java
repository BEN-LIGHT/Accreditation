package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.DossierSuivi;
import univ.gov.campusfaso.accreditations_service.dao.repository.AnneeRepository;
import univ.gov.campusfaso.accreditations_service.dao.repository.DossierSuiviRepository;
import univ.gov.campusfaso.accreditations_service.dao.repository.EtablissementRepository;
import univ.gov.campusfaso.accreditations_service.dto.DossierSuiviDTO;
import univ.gov.campusfaso.accreditations_service.service.DossierSuiviService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DossierSuiviServiceImpl implements DossierSuiviService {
    private final DossierSuiviRepository dossierSuiviRepository;
    private final AnneeRepository anneeRepository;
    private final EtablissementRepository etablissementRepository;
    @Override
    public List<DossierSuiviDTO> findAll() {

        return dossierSuiviRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DossierSuiviDTO findById(Long id) {
        return null;
    }

    @Override
    public DossierSuiviDTO create(DossierSuiviDTO DossierSuiviDTO) {
        return null;
    }

    @Override
    public DossierSuiviDTO update(Long id, DossierSuiviDTO updateDossierSuiviDTO) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }

    private DossierSuiviDTO mapToDTO(DossierSuivi dossierSuivi) {
        DossierSuiviDTO dto = new DossierSuiviDTO();

        dto.setIdDossierSuivi(dossierSuivi.getIdDossierSuivi());
        dto.setDescription(dossierSuivi.getDescriptionDossierSuivi());
        dto.setLibelleDossierSuivi(dossierSuivi.getLibelleDossierSuivi());
        dto.setIdAnnee(dossierSuivi.getAnnee().getIdAnnee());
        dto.setIdEtablissement(dossierSuivi.getEtablissement().getIdEtablissement());
        return dto;
    }
}
