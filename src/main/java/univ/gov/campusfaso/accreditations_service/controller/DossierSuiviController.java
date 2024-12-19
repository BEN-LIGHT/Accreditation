package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.DossierSuiviDTO;
import univ.gov.campusfaso.accreditations_service.service.DossierSuiviService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class DossierSuiviController {
    private final DossierSuiviService dossierSuiviService;

    @GetMapping(EndpointConfig.DOSSIER_SUIVI)
    public ResponseEntity<List<DossierSuiviDTO>> getAllDossierSuivis() {
        List<DossierSuiviDTO> dem = dossierSuiviService.findAll();
        return ResponseEntity.ok(dem);
    }

    @GetMapping(EndpointConfig.DOSSIER_SUIVI+"/{id}")
    public ResponseEntity<DossierSuiviDTO> getDossierSuiviById(@PathVariable Long id) {
        DossierSuiviDTO dem = dossierSuiviService.findById(id);
        return ResponseEntity.ok(dem);
    }

    @PostMapping(EndpointConfig.DOSSIER_SUIVI)
    public ResponseEntity<DossierSuiviDTO> createDossierSuivi(@RequestBody DossierSuiviDTO dossierSuiviDTO) {
        DossierSuiviDTO dem = dossierSuiviService.create(dossierSuiviDTO);
        return new ResponseEntity<>(dem, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.DOSSIER_SUIVI+"/{id}")
    public ResponseEntity<DossierSuiviDTO> updateDossierSuivi(@PathVariable Long id, @RequestBody DossierSuiviDTO dossierSuiviDTO) {
        DossierSuiviDTO dem = dossierSuiviService.update(id, dossierSuiviDTO);
        return ResponseEntity.ok(dem);
    }

    @DeleteMapping(EndpointConfig.DOSSIER_SUIVI+"/{id}")
    public ResponseEntity<Void> deleteDossierSuivi(@PathVariable Long id) {
        dossierSuiviService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
