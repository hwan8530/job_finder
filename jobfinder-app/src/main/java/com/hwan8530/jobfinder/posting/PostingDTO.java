package com.hwan8530.jobfinder.posting;

import java.util.List;

public class PostingDTO {
  public PostingDTO() {}

  public record GetPostingList(List<PostingTitle> postingList) {}

  public record PostingTitle(Long id, String title, String company_name){
    public static PostingTitle from(PostingEntity posting) {
      return new PostingTitle(
          posting.getId(),
          posting.getTitle(),
          posting.getCompany()
      );
    }
  }

}
