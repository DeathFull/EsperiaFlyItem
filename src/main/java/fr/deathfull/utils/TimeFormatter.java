package fr.deathfull.utils;

public class TimeFormatter {

  /**
   * Formate une durée en secondes en une chaîne de caractères lisible.
   * Exemples:
   * - 30 secondes -> "30 secondes"
   * - 90 secondes -> "1 minute et 30 secondes"
   * - 3665 secondes -> "1 heure, 1 minute et 5 secondes"
   *
   * @param seconds la durée en secondes
   * @return une chaîne de caractères formatée
   */
  public static String formatDuration(int seconds) {
    if (seconds < 0) {
      return "0 seconde";
    }

    int hours = seconds / 3600;
    int minutes = (seconds % 3600) / 60;
    int secs = seconds % 60;

    StringBuilder result = new StringBuilder();

    if (hours > 0) {
      result.append(hours).append(hours == 1 ? " heure" : " heures");
    }

    if (minutes > 0) {
      if (!result.isEmpty()) {
        result.append(secs > 0 ? ", " : " et ");
      }
      result.append(minutes).append(minutes == 1 ? " minute" : " minutes");
    }

    if (secs > 0) {
      if (!result.isEmpty()) {
        result.append(" et ");
      }
      result.append(secs).append(secs == 1 ? " seconde" : " secondes");
    }

    return !result.isEmpty() ? result.toString() : "0 seconde";
  }

  /**
   * Formate une durée en secondes de manière compacte.
   * Exemples:
   * - 30 secondes -> "30s"
   * - 90 secondes -> "1m 30s"
   * - 3665 secondes -> "1h 1m 5s"
   *
   * @param seconds la durée en secondes
   * @return une chaîne de caractères formatée de manière compacte
   */
  public static String formatDurationCompact(int seconds) {
    if (seconds < 0) {
      return "0s";
    }

    int hours = seconds / 3600;
    int minutes = (seconds % 3600) / 60;
    int secs = seconds % 60;

    StringBuilder result = new StringBuilder();

    if (hours > 0) {
      result.append(hours).append("h ");
    }

    if (minutes > 0) {
      result.append(minutes).append("m ");
    }

    if (secs > 0 || result.isEmpty()) {
      result.append(secs).append("s");
    }

    return result.toString().trim();
  }
}

