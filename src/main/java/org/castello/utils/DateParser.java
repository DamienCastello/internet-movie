package org.castello.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

/** Convertit les dates de naissance du JSON (ex. « March 15 1954 ») en {@link java.time.LocalDate}. */
public class DateParser {
    public DateParser() {}

    private static final DateTimeFormatter FORMAT_NAISSANCE =
            DateTimeFormatter.ofPattern("MMMM d yyyy", Locale.ENGLISH);   // mois anglais

    /**
     * Parse une date au format anglais « MMMM d yyyy ».
     * @param brut la date brute issue du JSON (peut être nulle ou vide)
     * @return la date convertie, ou {@code null} si absente ou non reconnue
     */
    public LocalDate parseDate(String brut) {
        if (brut == null || brut.trim().isEmpty()) return null;   // ~9000 personnes sans date
        try {
            return LocalDate.parse(brut.trim(), FORMAT_NAISSANCE);
        } catch (DateTimeParseException e) {
            return null;   // format inattendu → null plutôt que planter
        }
    }
}
