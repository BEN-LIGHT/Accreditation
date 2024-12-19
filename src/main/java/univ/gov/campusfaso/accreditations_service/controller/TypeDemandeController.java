package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.TypeDemandeDTO;
import univ.gov.campusfaso.accreditations_service.service.TypeDemandeService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class TypeDemandeController {

    private final TypeDemandeService typeDemandeService;

    @GetMapping(EndpointConfig.TYPE_DEMANDE)
    public ResponseEntity<List<TypeDemandeDTO>> getAllTypeDemande() {
        List<TypeDemandeDTO> ty = typeDemandeService.findAll();
        return ResponseEntity.ok(ty);
    }

    @GetMapping(EndpointConfig.TYPE_DEMANDE+"/{id}")
    public ResponseEntity<TypeDemandeDTO> getTypeDemandeById(@PathVariable Long id) {
        TypeDemandeDTO ty = typeDemandeService.findById(id);
        return ResponseEntity.ok(ty);
    }

    @PostMapping(EndpointConfig.TYPE_DEMANDE)
    public ResponseEntity<TypeDemandeDTO> createTypeDemande(@RequestBody TypeDemandeDTO typeDemandeDTO) {
        TypeDemandeDTO ty = typeDemandeService.create(typeDemandeDTO);
        return new ResponseEntity<>(ty, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.TYPE_DEMANDE+"/{id}")
    public ResponseEntity<TypeDemandeDTO> updateTypeDemande(@PathVariable Long id, @RequestBody TypeDemandeDTO typeDemandeDTO) {
        TypeDemandeDTO ty = typeDemandeService.update(id, typeDemandeDTO);
        return ResponseEntity.ok(ty);
    }

    @DeleteMapping(EndpointConfig.TYPE_DEMANDE+"/{id}")
    public ResponseEntity<Void> deleteTypeDemande(@PathVariable Long id) {
        typeDemandeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
