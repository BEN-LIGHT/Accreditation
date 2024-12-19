package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.EtablissementDTO;
import univ.gov.campusfaso.accreditations_service.service.EtablissementService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class EtablissementController {

    private final EtablissementService etablissementService;


    @GetMapping(EndpointConfig.ETABLISSEMENT)
    public ResponseEntity<List<EtablissementDTO>> getAllEtablissement() {
        List<EtablissementDTO> ty = etablissementService.findAll();
        return ResponseEntity.ok(ty);
    }

    @GetMapping(EndpointConfig.ETABLISSEMENT+"/{id}")
    public ResponseEntity<EtablissementDTO> getEtablissementById(@PathVariable Long id) {
        EtablissementDTO etablissement = etablissementService.findById(id);
        return ResponseEntity.ok(etablissement);
    }

    @PostMapping(EndpointConfig.ETABLISSEMENT)
    public ResponseEntity<EtablissementDTO> createEtablissement(@RequestBody EtablissementDTO etablissementDTO) {
        EtablissementDTO ty = etablissementService.create(etablissementDTO);
        return new ResponseEntity<>(ty, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.ETABLISSEMENT+"/{id}")
    public ResponseEntity<EtablissementDTO> updateEtablissement(@PathVariable Long id, @RequestBody EtablissementDTO etablissementDTO) {
        EtablissementDTO ty = etablissementService.update(id, etablissementDTO);
        return ResponseEntity.ok(ty);
    }

    @DeleteMapping(EndpointConfig.ETABLISSEMENT+"/{id}")
    public ResponseEntity<Void> deleteEtablissement(@PathVariable Long id) {
        etablissementService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
