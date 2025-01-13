package univ.gov.campusfaso.accreditations_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class DtoNullException extends RuntimeException {
	public void dtoNull(Object object) {
		if (object == null) {
			throw new IllegalArgumentException("La DTO ne peut pas être null.");
		}
	}
}
