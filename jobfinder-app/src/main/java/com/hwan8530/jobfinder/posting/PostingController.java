package com.hwan8530.jobfinder.posting;

import com.hwan8530.jobfinder.posting.PostingDTO.PostingTitle;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PostingController {
  private final PostingService postingservice;

  @GetMapping("/postings")
  public ResponseEntity<Page<PostingTitle>> getPostings(
      @RequestParam(value = "page", defaultValue = "0")int page,
      @RequestParam(value = "size", defaultValue = "20")int size,
      Pageable pageable) {
    return ResponseEntity.ok(postingservice.getPostingList(pageable));
  }

}
