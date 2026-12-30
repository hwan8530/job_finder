package com.hwan8530.jobfinder.posting;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostingRepository extends JpaRepository<PostingEntity, Long> {

  Optional<PostingEntity> findByPostingKey(String postingKey);

}
