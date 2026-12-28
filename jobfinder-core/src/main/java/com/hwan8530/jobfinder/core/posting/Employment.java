package com.hwan8530.jobfinder.core.posting;

import java.util.Arrays;

public enum Employment {
  REGULAR("regular", "정규직"),
  CONTRACT("contract", "계약직"),
  INTERN("intern", "인턴"),
  FREELANCER("freelancer", "프리랜서"),
  PART_TIME("part_time", "파트타임"),
  DISPATCH("dispatch", "파견");

  private final String code;
  private final String label;

  Employment(String code, String label) {
    this.code = code;
    this.label = label;
  }

  public static String getLabelByCode(String code) {
    return Arrays.stream(values())
        .filter(e -> e.getCode().equals(code))
        .findFirst()
        .map(Employment::getLabel)
        .orElse("기타");
  }

  private String getCode() {
    return this.code;
  }

  private String getLabel() {
    return this.label;
  }
}
