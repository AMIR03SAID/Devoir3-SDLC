package inpt.master.data.ai.modelregistry.web;

import org.springframework.context.i18n.LocaleContextHolder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/** Format des dates selon la langue : fr = 27/12/2026 14:05:09 ; en = 12/27/2026 02:05:09 PM. */
public final class DateFmt {
    private static final DateTimeFormatter FR_DT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss", Locale.FRENCH);
    private static final DateTimeFormatter EN_DT = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a", Locale.ENGLISH);
    private static final DateTimeFormatter FR_D = DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale.FRENCH);
    private static final DateTimeFormatter EN_D = DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.ENGLISH);

    private DateFmt() {}

    private static boolean fr() { return "fr".equals(LocaleContextHolder.getLocale().getLanguage()); }

    public static String dateTime(LocalDateTime t) { return t == null ? null : (fr() ? FR_DT : EN_DT).format(t); }

    public static String date(LocalDate d) { return d == null ? null : (fr() ? FR_D : EN_D).format(d); }
}
