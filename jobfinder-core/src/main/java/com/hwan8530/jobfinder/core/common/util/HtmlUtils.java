package com.hwan8530.jobfinder.core.common.util;

import java.util.Optional;
import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.safety.Safelist;

public final class HtmlUtils {
  private HtmlUtils() {} // 인스턴스 방지

  private static final Pattern HORIZONTAL_WHITESPACE = Pattern.compile("[ \\t\\r\\f\\u000B]+");

  public static String stripHtml(String s) {
    if (s == null || s.isEmpty())
      return "";

    String text = s;
    if (s.contains("<") && s.contains(">")) {
      Document.OutputSettings settings = new Document.OutputSettings().prettyPrint(false);
      text = Jsoup.clean(s, "", Safelist.none(), settings);
      text = Jsoup.parse(text).wholeText();
    }

    return HORIZONTAL_WHITESPACE.matcher(text).replaceAll(" ").strip();
  }
}
