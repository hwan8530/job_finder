package com.hwan8530.jobfinder.core.posting;

public record Experience(Double min, Double max) {
  public static final Experience ANY = new Experience(null, null);

}
