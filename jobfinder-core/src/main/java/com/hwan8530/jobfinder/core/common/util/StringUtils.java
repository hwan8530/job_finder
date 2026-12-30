package com.hwan8530.jobfinder.core.common.util;

import java.util.List;
import java.util.regex.Pattern;

public class StringUtils {
  protected static final int FLAGS = Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE | Pattern.UNICODE_CHARACTER_CLASS;
  private static final Pattern SIG_NOISE = Pattern.compile("채용|모집|경력직?|신입|정규직|계약직|담당자?|구인|급구|\\d+\\s*년\\s*(이상|↑|~\\s*\\d+\\s*년)?|"
      + "\\d+\\s*명|사원|대리|과장|차장|서울|경기|본사|우대|가능|\\bjunior\\b|\\bsenior\\b|\\bsr\\b|\\bjr\\b", FLAGS);
  private static final List<Synonym> SIG_SYN = List.of(
      new Synonym(Pattern.compile("back-?end|백앤드", FLAGS), "백엔드"),
      new Synonym(Pattern.compile("server", FLAGS), "서버"),
      new Synonym(Pattern.compile("developer|engineer|엔지니어|개발자", FLAGS),"개발"),
      new Synonym(Pattern.compile("자바", FLAGS),"java"),
      new Synonym(Pattern.compile("파이썬", FLAGS), "python"),
      new Synonym(Pattern.compile("golang", FLAGS), "go"),
      new Synonym(Pattern.compile("software|소프트웨어|\\bsw\\b", FLAGS), "sw")
  );

  public static String normTitle(String title) {
    if (title == null || title.isEmpty())
      return "";
    return title.replaceAll("[\\[\\]()【】\\s/·,_-]|채용|모집|경력|정규직", "").toLowerCase();
  }

  public static String replaceSIG_SYN(String s) {
    for (Synonym syn : SIG_SYN) {
      s = syn.pattern().matcher(s).replaceAll(syn.replacement());
    }
    return s;
  }

  public static String replaceSIG_NOISE(String s) {
    s = SIG_NOISE.matcher(s).replaceAll(" ");
    return s;
  }

  private record Synonym(Pattern pattern, String replacement) {}

}
