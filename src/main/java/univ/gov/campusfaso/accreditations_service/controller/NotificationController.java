package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.NotificationDTO;
import univ.gov.campusfaso.accreditations_service.exception.DtoNullException;
import univ.gov.campusfaso.accreditations_service.exception.FileNotSupportedException;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.NotificationService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX + EndpointConfig.NOTIFICATION)
@Slf4j
public class NotificationController {
	
	private final NotificationService notificationService;
	
	
	@GetMapping()
	public ResponseEntity<List<NotificationDTO>> getAllNotifications() {
		List<NotificationDTO> notificationDTOS = notificationService.findAll();
		return ResponseEntity.ok(notificationDTOS);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<NotificationDTO> getNotificationById(@PathVariable Long id) throws ResourceNotFoundException, DtoNullException {
		NotificationDTO notificationDTO = notificationService.findById(id);
		return ResponseEntity.ok(notificationDTO);
	}
	
	@PostMapping()
	public ResponseEntity<NotificationDTO> createNotification(@RequestBody NotificationDTO createNotificationDTO) throws ResourceNotFoundException, DtoNullException, FileNotSupportedException {
		NotificationDTO notificationDTO = notificationService.create(createNotificationDTO);
		return new ResponseEntity<>(notificationDTO, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<NotificationDTO> updateNotification(@PathVariable Long id, @RequestBody NotificationDTO updateNotificationDTO) throws ResourceNotFoundException, DtoNullException, FileNotSupportedException {
		NotificationDTO notificationDTO = notificationService.update(id, updateNotificationDTO);
		return ResponseEntity.ok(notificationDTO);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteNotification(@PathVariable Long id) throws ResourceNotFoundException {
		notificationService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
