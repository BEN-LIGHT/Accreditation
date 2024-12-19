package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.TypeEtablissementDTO;
import univ.gov.campusfaso.accreditations_service.service.TypeEtablissementService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class TypeEtablissementController {

    private final TypeEtablissementService typeEtablissementService;


    @GetMapping(EndpointConfig.TYPE_ETABLISSEMENT)
    public ResponseEntity<List<TypeEtablissementDTO>> getAllTypeEtablissement() {
        List<TypeEtablissementDTO> ty = typeEtablissementService.findAll();
        return ResponseEntity.ok(ty);
    }

    @GetMapping(EndpointConfig.TYPE_ETABLISSEMENT+"/{id}")
    public ResponseEntity<TypeEtablissementDTO> getTypeEtablissementById(@PathVariable Long id) {
        TypeEtablissementDTO typeEtablissement = typeEtablissementService.findById(id);
        return ResponseEntity.ok(typeEtablissement);
    }

    @PostMapping(EndpointConfig.TYPE_ETABLISSEMENT)
    public ResponseEntity<TypeEtablissementDTO> createTypeEtablissement(@RequestBody TypeEtablissementDTO typeEtablissementDTO) {
        TypeEtablissementDTO ty = typeEtablissementService.create(typeEtablissementDTO);
        return new ResponseEntity<>(ty, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.TYPE_ETABLISSEMENT+"/{id}")
    public ResponseEntity<TypeEtablissementDTO> updateTypeEtablissement(@PathVariable Long id, @RequestBody TypeEtablissementDTO typeEtablissementDTO) {
        TypeEtablissementDTO ty = typeEtablissementService.update(id, typeEtablissementDTO);
        return ResponseEntity.ok(ty);
    }

    @DeleteMapping(EndpointConfig.TYPE_ETABLISSEMENT+"/{id}")
    public ResponseEntity<Void> deleteTypeRecherche(@PathVariable Long id) {
        typeEtablissementService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
