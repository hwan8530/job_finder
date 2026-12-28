package com.hwan8530.jobfinder.posting;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Getter;

@Entity
@Table(name = "postings")
@Getter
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
  @Column(name="deadline")
  private LocalDate deadLine;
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
  private LocalDate statusAt;
  private String note;
}
