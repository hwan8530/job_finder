package com.hwan8530.jobfinder.core.posting;

import java.time.LocalDate;
import java.util.Optional;

public record Deadline(LocalDate deadline, boolean alwaysOpen) {
  public static final Deadline ALWAYS = new Deadline(null, true);

  Optional<LocalDate> getDeadLine() {
    return Optional.ofNullable(deadline);
  }
}
