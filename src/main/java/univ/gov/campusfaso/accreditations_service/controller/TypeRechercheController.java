package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.TypeNotificationDTO;
import univ.gov.campusfaso.accreditations_service.dto.TypeRechercheDTO;
import univ.gov.campusfaso.accreditations_service.service.TypeNotificationService;
import univ.gov.campusfaso.accreditations_service.service.TypeRechercheService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class TypeRechercheController {

    private final TypeRechercheService typeRechercheService;


    @GetMapping(EndpointConfig.TYPE_RECHERCHE)
    public ResponseEntity<List<TypeRechercheDTO>> getAllTypeRecherche() {
        List<TypeRechercheDTO> ty = typeRechercheService.findAll();
        return ResponseEntity.ok(ty);
    }

    @GetMapping(EndpointConfig.TYPE_RECHERCHE+"/{id}")
    public ResponseEntity<TypeRechercheDTO> getTypeRechercheById(@PathVariable Long id) {
        TypeRechercheDTO typeRecherche = typeRechercheService.findById(id);
        return ResponseEntity.ok(typeRecherche);
    }

    @PostMapping(EndpointConfig.TYPE_RECHERCHE)
    public ResponseEntity<TypeRechercheDTO> createTypeRecherche(@RequestBody TypeRechercheDTO typeRecherche) {
        TypeRechercheDTO ty = typeRechercheService.create(typeRecherche);
        return new ResponseEntity<>(ty, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.TYPE_RECHERCHE+"/{id}")
    public ResponseEntity<TypeRechercheDTO> updateTypeRecherche(@PathVariable Long id, @RequestBody TypeRechercheDTO typeRechercheDTO) {
        TypeRechercheDTO ty = typeRechercheService.update(id, typeRechercheDTO);
        return ResponseEntity.ok(ty);
    }

    @DeleteMapping(EndpointConfig.TYPE_RECHERCHE+"/{id}")
    public ResponseEntity<Void> deleteTypeRecherche(@PathVariable Long id) {
        typeRechercheService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
