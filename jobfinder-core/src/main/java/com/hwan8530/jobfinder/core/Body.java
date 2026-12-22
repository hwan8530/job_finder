package com.hwan8530.jobfinder.core;

public record Body(String employment, String tasks, String requirements, String preferred, String extra) {
  public static final Body NOCONTENT = new Body("", "", "", "", "");
}
