package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.PromoteurDTO;
import univ.gov.campusfaso.accreditations_service.service.PromoteurService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class PromoteurController {

    private final PromoteurService promoteurService;


    @GetMapping(EndpointConfig.PROMOTEUR)
    public ResponseEntity<List<PromoteurDTO>> getAllPromoteurs() {
        List<PromoteurDTO> ty = promoteurService.findAll();
        return ResponseEntity.ok(ty);
    }

    @GetMapping(EndpointConfig.PROMOTEUR+"/{id}")
    public ResponseEntity<PromoteurDTO> getPromoteurById(@PathVariable Long id) {
        PromoteurDTO pro = promoteurService.findById(id);
        return ResponseEntity.ok(pro);
    }

    @PostMapping(EndpointConfig.PROMOTEUR)
    public ResponseEntity<PromoteurDTO> createPromateur(@RequestBody PromoteurDTO promoteurDTO) {
        PromoteurDTO ty = promoteurService.create(promoteurDTO);
        return new ResponseEntity<>(ty, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.PROMOTEUR+"/{id}")
    public ResponseEntity<PromoteurDTO> updatePromoteur(@PathVariable Long id, @RequestBody PromoteurDTO promoteurDTO) {
        PromoteurDTO ty = promoteurService.update(id, promoteurDTO);
        return ResponseEntity.ok(ty);
    }

    @DeleteMapping(EndpointConfig.PROMOTEUR+"/{id}")
    public ResponseEntity<Void> deletePromoteur(@PathVariable Long id) {
        promoteurService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
