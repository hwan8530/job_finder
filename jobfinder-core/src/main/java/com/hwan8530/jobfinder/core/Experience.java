package com.hwan8530.jobfinder.core;

public record Experience(Double min_exp, Double max_exp) {
  public static final Experience ANY = new Experience(null, null);

}
