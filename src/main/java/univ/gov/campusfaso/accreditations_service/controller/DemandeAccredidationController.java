package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.CreateDemandeDTO;
import univ.gov.campusfaso.accreditations_service.dto.DemandeAccreditationDTO;
import univ.gov.campusfaso.accreditations_service.exception.DocumentIncompletException;
import univ.gov.campusfaso.accreditations_service.exception.DtoNullException;
import univ.gov.campusfaso.accreditations_service.exception.FileNotSupportedException;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.DemandeAccreditationService;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX + EndpointConfig.DEMANDE_ACCREDITATION)
@Slf4j
public class DemandeAccredidationController {

    private final DemandeAccreditationService demandeAccreditationService;

    @GetMapping()
    public ResponseEntity<List<DemandeAccreditationDTO>> getAllDemandeAccreditations() {
        List<DemandeAccreditationDTO> demandeAccreditationDTOS = demandeAccreditationService.findAll();
        return ResponseEntity.ok(demandeAccreditationDTOS);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DemandeAccreditationDTO> getDemandeAccreditationById(@PathVariable Long id) throws ResourceNotFoundException, DtoNullException {
        DemandeAccreditationDTO demandeAccreditationDTO = demandeAccreditationService.findById(id);
        return ResponseEntity.ok(demandeAccreditationDTO);
    }

    @PostMapping("/depot")
    public ResponseEntity<String> createDemandeAccreditation(
            @RequestPart("createDemandeAccreditationDTO") CreateDemandeDTO createDemandeAccreditationDTO,
            @RequestPart("documentsJoints") MultipartFile[] documentsJoints,
            @RequestPart("metadata") Map<String, String> metadata,
            HttpServletRequest request) throws IOException, DocumentIncompletException, FileNotSupportedException, ResourceNotFoundException, DtoNullException {
        if (createDemandeAccreditationDTO == null) {
            return ResponseEntity.badRequest().body("Il y a des informations manquantes.");
        }

        if (documentsJoints == null || documentsJoints.length == 0) {
            return ResponseEntity.badRequest().body("Aucun document joint n'a été envoyé.");
        }

        if (metadata == null || metadata.isEmpty()) {
            return ResponseEntity.badRequest().body("Les métadonnées sont manquantes.");
        }

        for (MultipartFile file : documentsJoints) {
            String typeDocument = metadata.get(file.getOriginalFilename());
            System.out.println(typeDocument);
            if (typeDocument == null) {
                return ResponseEntity.badRequest().body(
                        "Aucune métadonnée trouvée pour le fichier : " + file.getOriginalFilename()
                );
            }
        }
        String creationOk = demandeAccreditationService.createDemandeAccreditation(createDemandeAccreditationDTO, documentsJoints, metadata, request);
        return new ResponseEntity<>(creationOk, HttpStatus.CREATED);
    }

    @PostMapping("/simpleCreation")
    public ResponseEntity<DemandeAccreditationDTO> createDemandeAccreditationSimple(@RequestBody DemandeAccreditationDTO createDemandeAccreditationDTO) throws ResourceNotFoundException, DtoNullException {
        DemandeAccreditationDTO demandeAccreditationDTO = demandeAccreditationService.createSimple(createDemandeAccreditationDTO);
        return new ResponseEntity<>(demandeAccreditationDTO, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DemandeAccreditationDTO> updateDemandeAccreditation(@PathVariable Long id, @RequestBody DemandeAccreditationDTO updateDemandeAccreditationDTO) throws ResourceNotFoundException, DtoNullException {
        DemandeAccreditationDTO demandeAccreditationDTO = demandeAccreditationService.update(id, updateDemandeAccreditationDTO);
        return ResponseEntity.ok(demandeAccreditationDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDemandeAccreditation(@PathVariable Long id) throws ResourceNotFoundException {
        demandeAccreditationService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
