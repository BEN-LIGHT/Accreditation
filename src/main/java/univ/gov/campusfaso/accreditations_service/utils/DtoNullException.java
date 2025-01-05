package univ.gov.campusfaso.accreditations_service.utils;

import org.springframework.stereotype.Component;

@Component
public class DtoNullException {
	public void dtoNull(Object object) {
		if (object == null) {
			throw new IllegalArgumentException("La DTO ne peut pas être null.");
		}
	}
}
