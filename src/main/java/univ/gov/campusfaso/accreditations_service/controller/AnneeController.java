package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.dto.AnneeDTO;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.service.AnneeService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class AnneeController {

    private final AnneeService anneeService;


    @GetMapping(EndpointConfig.ANNEE)
    public ResponseEntity<List<AnneeDTO>> getAllAnnees() {
        List<AnneeDTO> annees = anneeService.findAll();
        return ResponseEntity.ok(annees);
    }

    @GetMapping(EndpointConfig.ANNEE+"/{id}")
    public ResponseEntity<AnneeDTO> getAnneeById(@PathVariable Long id) {
        AnneeDTO annee = anneeService.findById(id);
        return ResponseEntity.ok(annee);
    }

    @PostMapping(EndpointConfig.ANNEE)
    public ResponseEntity<AnneeDTO> createAnnee(@RequestBody AnneeDTO createAnneeDTO) {
        AnneeDTO createdAnnee = anneeService.create(createAnneeDTO);
        return new ResponseEntity<>(createdAnnee, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.ANNEE+"/{id}")
    public ResponseEntity<AnneeDTO> updateAnnee(@PathVariable Long id, @RequestBody AnneeDTO updateAnneeDTO) {
        AnneeDTO updatedAnnee = anneeService.update(id, updateAnneeDTO);
        return ResponseEntity.ok(updatedAnnee);
    }

    @DeleteMapping(EndpointConfig.ANNEE+"/{id}")
    public ResponseEntity<Void> deleteAnnee(@PathVariable Long id) {
        anneeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
