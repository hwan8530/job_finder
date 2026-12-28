package com.hwan8530.jobfinder.posting;

import com.hwan8530.jobfinder.posting.PostingDTO.PostingTitle;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PostingController {
  private final PostingService postingservice;

  @GetMapping("/list")
  public ResponseEntity<List<PostingTitle>> getAll() {
    return ResponseEntity.ok(postingservice.getAllPostingTitle());
  }

}
