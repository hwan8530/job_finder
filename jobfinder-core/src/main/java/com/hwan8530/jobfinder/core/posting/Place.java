package com.hwan8530.jobfinder.core.posting;

public record Place(String location, String address, Double lng, Double lat) {
  public static final Place NOWHERE = new Place("", "", null, null);

}
