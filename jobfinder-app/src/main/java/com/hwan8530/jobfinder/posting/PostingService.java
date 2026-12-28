package com.hwan8530.jobfinder.posting;

import com.hwan8530.jobfinder.posting.PostingDTO.PostingTitle;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostingService {
  private final PostingRepository postingRepository;

  public List<PostingTitle> getAllPostingTitle() {
    ArrayList<PostingTitle> postingTitleArrayList = new ArrayList<>();
    for (PostingEntity posting : postingRepository.findAll()) {
      postingTitleArrayList.add(PostingTitle.from(posting));
    }
    return postingTitleArrayList;
  }
}
