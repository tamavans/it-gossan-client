package es.gossan.it.gossan.client;

import org.threeten.bp.LocalDateTime;
import org.threeten.bp.OffsetDateTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.format.DateTimeFormatter;

public class OffsetDateTimeUtils {

    private OffsetDateTimeUtils() {

    }

    public static OffsetDateTime parse(CharSequence text, String pattern) {
        if (text == null || text.equals(""))
            return null;

        return OffsetDateTime.of(LocalDateTime.parse(text, DateTimeFormatter.ofPattern(pattern).withZone(ZoneOffset.UTC)), ZoneOffset.UTC);
    }

    public static OffsetDateTime ofEpochMilliseconds(long epochMilliseconds) {
        return ofEpochSecond(epochMilliseconds / 1000);
    }

    public static OffsetDateTime ofEpochSecond(long epochSecond) {
        return OffsetDateTime.of(LocalDateTime.ofEpochSecond(epochSecond, 0, ZoneOffset.UTC), ZoneOffset.UTC);
    }

    public static long toEpochMilliseconds(OffsetDateTime offsetDateTime) {
        return offsetDateTime.toLocalDateTime().atZone(ZoneId.of("UTC")).toInstant().toEpochMilli();
    }

    public static long toEpochSecond(OffsetDateTime offsetDateTime) {
        return toEpochMilliseconds(offsetDateTime) / 1000;
    }

    public static OffsetDateTime of(int year, int month, int dayOfMonth, int hour, int minute, int second) {
        return OffsetDateTime.of(year, month, dayOfMonth, hour, minute, second, 0, ZoneOffset.UTC);
    }

    public static boolean equalIntervalo(OffsetDateTime fecDesde1, OffsetDateTime fecHasta1, OffsetDateTime fecDesde2, OffsetDateTime fecHasta2) {
        boolean equal = false;

        if (fecDesde1 == null && fecDesde2 == null) {
            equal = true;
        } else if (fecDesde1 != null && fecDesde2 == null) {
            equal = false;
        } else if (fecDesde1 == null) {
            equal = false;
        } else {
            equal = fecDesde1.equals(fecDesde2);
        }

        if (equal) {
            if (fecHasta1 == null && fecHasta2 == null) {
                equal = true;
            } else if (fecHasta1 != null && fecHasta2 == null) {
                equal = false;
            } else if (fecHasta1 == null) {
                equal = false;
            } else {
                equal = fecHasta1.equals(fecDesde2);
            }
        }

        return equal;
    }

    public static boolean overlapIntervalo(OffsetDateTime fecDesde1, OffsetDateTime fecHasta1, OffsetDateTime fecDesde2, OffsetDateTime fecHasta2) {
        if (fecHasta1 == null) {
            fecHasta1 = OffsetDateTimeUtils.of(4000, 1, 1, 0, 0, 0);
        }

        if (fecHasta2 == null) {
            fecHasta2 = OffsetDateTimeUtils.of(4000, 1, 1, 0, 0, 0);
        }

        return !(fecHasta2.compareTo(fecDesde1) <= 0 || fecDesde2.compareTo(fecHasta1) >= 0);
    }
}
