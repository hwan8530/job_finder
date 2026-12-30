package com.hwan8530.jobfinder.posting;

import com.hwan8530.jobfinder.core.posting.Posting;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "postings")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PostingEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "posting_key", unique = true)
  private String postingKey;
  private String sig;
  private String source;
  private String company;
  private String title;
  private String url;
  private String location;
  private LocalDate deadline;
  @Column(name = "first_seen")
  private LocalDate firstSeen;
  @Column(name = "first_reported")
  private LocalDate firstReported;
  @Column(name = "fit_score")
  private Integer fitScore;
  @Column(nullable = false)
  private String status;
  @Column(name = "status_by")
  private String statusBy;
  @Column(name = "status_at")
  private OffsetDateTime statusAt;
  private String note;

  public static PostingEntity from(Posting p, String sig) {
    PostingEntity pe = new PostingEntity();
    pe.postingKey = p.key();
    pe.sig = sig;
    pe.source = p.source();
    pe.company = p.company();
    pe.title = p.title();
    pe.url = p.url();
    pe.location = p.place().location();
    pe.deadline = p.deadline().deadline();
    pe.firstSeen = LocalDate.now();
    pe.firstReported = null;
    pe.fitScore = null;
    pe.status = "미작성";
    pe.statusBy = null;
    pe.statusAt = null;
    pe.note = "";

    return pe;
  }

  public void updateFrom(Posting p) {
    this.title = p.title();
    this.deadline = p.deadline().deadline();
    // note 도 업데이트 가능한 목록일텐데 이건 Postiong 어디에..?
  }
}
