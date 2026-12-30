package com.hwan8530.jobfinder.posting;

import com.hwan8530.jobfinder.core.common.util.SigMaker;
import com.hwan8530.jobfinder.core.posting.Posting;
import com.hwan8530.jobfinder.posting.PostingDTO.PostingTitle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class PostingService {
  private final PostingRepository postingRepository;
  private final SigMaker sigMaker;

  public List<PostingTitle> getAllPostingTitle() {
    ArrayList<PostingTitle> postingTitleArrayList = new ArrayList<>();
    for (PostingEntity posting : postingRepository.findAll()) {
      postingTitleArrayList.add(PostingTitle.from(posting));
    }
    return postingTitleArrayList;
  }

  public Page<PostingTitle> getPostingList(Pageable pageable) {
    return postingRepository.findAll(pageable).map(PostingTitle::from);
  }

  @Transactional
  public void saveAll(List<Posting> list) {
    for (Posting p : list) {
      Optional<PostingEntity> oe = postingRepository.findByPostingKey(p.key());
      PostingEntity pe;
      if(oe.isEmpty()) {
        pe = PostingEntity.from(p, sigMaker.makeSig(p.company(), p.title()));
      }
      else {
        pe = oe.get();
        pe.updateFrom(p);
      }
      postingRepository.save(pe);
    }
  }
}
