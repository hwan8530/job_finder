package com.hwan8530.jobfinder.core.posting;

import java.util.Objects;

public record Posting(String source, String sourceId, String company, String title, String url,
                      Place place, Deadline deadline, Experience experience, Body body,
                      boolean headhunter, boolean devCategory) {
  public Posting {
    Objects.requireNonNull(source);
    Objects.requireNonNull(sourceId);
    Objects.requireNonNull(company);
    Objects.requireNonNull(title);
    Objects.requireNonNull(url);
    place = place == null? Place.NOWHERE : place;
    experience = experience == null? Experience.ANY : experience;
    body = body == null? Body.NOCONTENT : body;
  }

  public String key() {
    return source+":"+sourceId;
  }
}
