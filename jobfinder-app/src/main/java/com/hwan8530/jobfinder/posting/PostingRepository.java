package com.hwan8530.jobfinder.posting;

import com.hwan8530.jobfinder.core.posting.Posting;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostingRepository extends JpaRepository<PostingEntity, Long> {

  Optional<PostingEntity> findByPostingKey(String postingKey);

}
