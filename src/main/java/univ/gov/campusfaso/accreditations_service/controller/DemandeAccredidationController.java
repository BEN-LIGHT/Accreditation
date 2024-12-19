package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.DemandeAccreditationDTO;
import univ.gov.campusfaso.accreditations_service.service.DemandeAccreditationService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class DemandeAccredidationController {

    private final DemandeAccreditationService demandeAccreditationService;

    @GetMapping(EndpointConfig.DEMANDE_ACCREDITATION)
    public ResponseEntity<List<DemandeAccreditationDTO>> getAllDemandeAccreditations() {
        List<DemandeAccreditationDTO> dem = demandeAccreditationService.findAll();
        return ResponseEntity.ok(dem);
    }

    @GetMapping(EndpointConfig.DEMANDE_ACCREDITATION+"/{id}")
    public ResponseEntity<DemandeAccreditationDTO> getDemandeAccreditationById(@PathVariable Long id) {
        DemandeAccreditationDTO dem = demandeAccreditationService.findById(id);
        return ResponseEntity.ok(dem);
    }

    @PostMapping(EndpointConfig.DEMANDE_ACCREDITATION)
    public ResponseEntity<DemandeAccreditationDTO> createDemandeAccreditation(@RequestBody DemandeAccreditationDTO demandeAccreditationDTO) {
        DemandeAccreditationDTO dem = demandeAccreditationService.create(demandeAccreditationDTO);
        return new ResponseEntity<>(dem, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.DEMANDE_ACCREDITATION+"/{id}")
    public ResponseEntity<DemandeAccreditationDTO> updateDemandeAccreditation(@PathVariable Long id, @RequestBody DemandeAccreditationDTO demandeAccreditationDTO) {
        DemandeAccreditationDTO dem = demandeAccreditationService.update(id, demandeAccreditationDTO);
        return ResponseEntity.ok(dem);
    }

    @DeleteMapping(EndpointConfig.DEMANDE_ACCREDITATION+"/{id}")
    public ResponseEntity<Void> deleteDemandeAccreditation(@PathVariable Long id) {
        demandeAccreditationService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
