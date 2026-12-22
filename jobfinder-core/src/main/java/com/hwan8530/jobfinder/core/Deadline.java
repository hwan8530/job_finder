package com.hwan8530.jobfinder.core;

import java.time.LocalDate;
import java.util.Optional;

public record Deadline(LocalDate deadline, boolean always_open) {
  public static final Deadline ALWAYS = new Deadline(null, true);

  Optional<LocalDate> getDeadLine() {
    return Optional.ofNullable(deadline);
  }
}
