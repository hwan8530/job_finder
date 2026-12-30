package com.hwan8530.jobfinder.collectors;

import static org.assertj.core.api.Assertions.*;

import com.hwan8530.jobfinder.collector.SamplePostingSource;
import com.hwan8530.jobfinder.core.posting.Posting;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SamplePostingSourceTest {
  private final SamplePostingSource samplePostingSource = new SamplePostingSource();

  @Test
  @DisplayName("SamplePostingSource의 name 메소드 테스트")
  void testGetName() {
    String name = samplePostingSource.name();
    assertThat(name).isEqualTo("SamplePostingSource");
  }

  @Test
  @DisplayName("SamplePostingSource의 collect 메소드 테스트")
  void testGetCollect() {
    // collect 함수 자체가 resource의 json 파일을 읽도록 되어 있음
    List<Posting> postings = samplePostingSource.collect();
    assertThat(postings.size()).isEqualTo(3);

    Posting posting = postings.getFirst();
    assertThat(posting.source()).isEqualTo("sample");
    assertThat(posting.title()).isEqualTo("BE SAMPLE");
    assertThat(posting.body().employment()).isEqualTo("정규직");
    assertThat(posting.place().location()).isEqualTo("서울특별시 구로구");
  }
}