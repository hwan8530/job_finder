package com.hwan8530.jobfinder.core.posting;

import java.util.List;

public interface PostingSource {
  String name();
  List<Posting> collect();
}
