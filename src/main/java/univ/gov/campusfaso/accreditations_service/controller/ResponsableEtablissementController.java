package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.ResponsableEtablissementDTO;
import univ.gov.campusfaso.accreditations_service.service.ResponsableEtablissementService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class ResponsableEtablissementController {

    private final ResponsableEtablissementService responsableEtablissementService;


    @GetMapping(EndpointConfig.RESPONSABLE_ETABLISSEMENT)
    public ResponseEntity<List<ResponsableEtablissementDTO>> getAllResponsableEtablissement() {
        List<ResponsableEtablissementDTO> ty = responsableEtablissementService.findAll();
        return ResponseEntity.ok(ty);
    }

    @GetMapping(EndpointConfig.RESPONSABLE_ETABLISSEMENT+"/{id}")
    public ResponseEntity<ResponsableEtablissementDTO> getResponsableEtablissementById(@PathVariable Long id) {
        ResponsableEtablissementDTO responsableEtablissementDTO = responsableEtablissementService.findById(id);
        return ResponseEntity.ok(responsableEtablissementDTO);
    }

    @PostMapping(EndpointConfig.RESPONSABLE_ETABLISSEMENT)
    public ResponseEntity<ResponsableEtablissementDTO> createResponsableEtablissement(@RequestBody ResponsableEtablissementDTO responsableEtablissementDTO) {
        ResponsableEtablissementDTO res = responsableEtablissementService.create(responsableEtablissementDTO);
        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.RESPONSABLE_ETABLISSEMENT+"/{id}")
    public ResponseEntity<ResponsableEtablissementDTO> updateResponsableEtablissement(@PathVariable Long id, @RequestBody ResponsableEtablissementDTO responsableEtablissementDTO) {
        ResponsableEtablissementDTO res = responsableEtablissementService.update(id, responsableEtablissementDTO);
        return ResponseEntity.ok(res);
    }

    @DeleteMapping(EndpointConfig.RESPONSABLE_ETABLISSEMENT+"/{id}")
    public ResponseEntity<Void> deleteResponsableEtablissement(@PathVariable Long id) {
        responsableEtablissementService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
