package univ.gov.campusfaso.accreditations_service.exception;

import com.github.dozermapper.core.MappingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CustomExceptionHandler {
	
	@ExceptionHandler(FileNotSupportedException.class)
	public ResponseEntity<String> handleFileNotSupportedException(FileNotSupportedException e) {
		return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
	}
	
	@ExceptionHandler(DtoNullException.class)
	public ResponseEntity<String> handleDtoNullException(DtoNullException e) {
		return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
	}
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erreur : " + e.getMessage());
	}
	
	@ExceptionHandler(MappingException.class)
	public ResponseEntity<String> handleMappingException(MappingException e) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur : " + e.getMessage());
	}
}
