package org.castello.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public class DateParser {
    public DateParser() {}

    private static final DateTimeFormatter FORMAT_NAISSANCE =
            DateTimeFormatter.ofPattern("MMMM d yyyy", Locale.ENGLISH);   // mois anglais

    public LocalDate parseDate(String brut) {
        if (brut == null || brut.trim().isEmpty()) return null;   // ~9000 personnes sans date
        try {
            return LocalDate.parse(brut.trim(), FORMAT_NAISSANCE);
        } catch (DateTimeParseException e) {
            return null;   // format inattendu → null plutôt que planter
        }
    }
}
