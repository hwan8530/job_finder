package com.hwan8530.jobfinder.core.common.util;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DateUtils {
  private static final Pattern DATE_PATTERN = Pattern.compile("(\\d{4})[-./](\\d{1,2})[-./](\\d{1,2})");

  private DateUtils() {} // 인스턴스화 방지

  public static Optional<LocalDate> parseIsoDate(String s) {
    if (s.isBlank())
      return Optional.empty();

    try {
      return Optional.of(LocalDate.parse(s, DateTimeFormatter.ISO_DATE_TIME));
    } catch (DateTimeParseException e) {
      // 정규식 폴백
      Matcher m = DATE_PATTERN.matcher(s);
      if (m.find()) {
        try {
          return Optional.of(
              LocalDate.of(
                  Integer.parseInt(m.group(1)),
                  Integer.parseInt(m.group(2)),
                  Integer.parseInt(m.group(3))
              )
          );
        } catch (DateTimeException e2) {
          return Optional.empty();
        }
      }
    }
    return Optional.empty();
  }
}
