package org.castello.utils;

/**
 * Normalise une chaîne pour servir de clé de déduplication, en reproduisant la comparaison
 * de la collation MySQL {@code utf8mb4_general_ci} : suppression des accents, minuscules, trim.
 */
public class StringNormalizer {
    public StringNormalizer() {
    }

    /**
     * Normalise une chaîne (sans accents, minuscules, sans espaces de bord).
     * @param s la chaîne à normaliser
     * @return la clé normalisée
     */
    public String normaliser(String s) {
        // 1) NFD : détache l'accent de sa lettre  ->  "é" devient "e" + "´"
        String decompose = java.text.Normalizer.normalize(s.trim(), java.text.Normalizer.Form.NFD);

        // 2) \p{M} = tout accent isolé  ->  on les supprime tous  ->  "e´" devient "e"
        String sansAccents = decompose.replaceAll("\\p{M}", "");

        // 3) minuscules en mode "neutre" (même résultat sur toutes les machines)
        return sansAccents.toLowerCase(java.util.Locale.ROOT);
    }
}
