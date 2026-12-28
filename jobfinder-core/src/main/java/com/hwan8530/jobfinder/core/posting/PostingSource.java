package com.hwan8530.jobfinder.core.posting;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface PostingSource {
  String name();
  List<Posting> collect();

  double DELAY = 0.4;
}
