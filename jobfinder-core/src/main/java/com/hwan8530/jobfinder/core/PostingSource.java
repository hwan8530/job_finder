package com.hwan8530.jobfinder.core;

import java.util.List;

public interface PostingSource {
  String name();
  List<Posting> collect();
}
