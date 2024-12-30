package univ.gov.campusfaso.accreditations_service.utils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateFormatter {
    private static final String DEFAULT_FORMAT = "dd-MM-yyyy";

    //formateur de instantDate en string
    public String getInstantDateString(Instant date) {
        if (date == null) {
            return null;
        }
        // Créer un formatteur pour le format désiré
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DEFAULT_FORMAT);
        // Formater la date
        return formatter.format(date);
    }

    public String getLocalDateString(LocalDate date) {
        if (date == null) {
            return null;
        }
        // Créer un formatteur pour le format désiré
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // Formater la date
        return date.format(formatter);
    }
}
