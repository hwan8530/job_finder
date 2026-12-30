package com.hwan8530.jobfinder.core.common.util;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class CompanyNormalizer {
  private static final Pattern BRACKET_PATTERN = Pattern.compile("[\\(\\[](.*?)[\\)\\]]", StringUtils.FLAGS);

  private final Map<String, String> aliases;
  public CompanyNormalizer(Map<String, String> aliases) {
    this.aliases = Map.copyOf(aliases);
  }

  public String normCompany(String company) {
    if (company == null || company.isEmpty())
      return "";
    company = company.replaceAll("\\(주\\)|㈜|주식회사|\\(유\\)|유한회사|\\(재\\)", "").toLowerCase();
    company = company.replaceAll("\\([^)]*\\)|\\b(inc|corp|co|ltd)\\b\\.?|\\s|[.,]", "");
    return aliases.getOrDefault(company, company);
  }

  public Set<String> extractBraket(String company) {
    Set<String> names = new HashSet<>();
    String co = normCompany(company);
    names.add(co);
    if (company != null && !company.isEmpty()) {
      BRACKET_PATTERN.matcher(company)
          .results()
          .map(mr -> normCompany(mr.group(1)))
          .forEach(names::add);
    }

    return names;
  }

  public String filterName(String s, String company) {
    Set<String> names = extractBraket(company);
    List<String> filteredNames = names.stream()
        .filter(name -> name != null && name.length() >= 2)
        .sorted(Comparator.comparingInt(String::length).reversed())
        .toList();
    for (String name : filteredNames) {
      s = s.replace(name, " ");
    }
    return s;
  }
}
