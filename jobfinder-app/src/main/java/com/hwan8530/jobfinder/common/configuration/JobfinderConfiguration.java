package com.hwan8530.jobfinder.common.configuration;

import com.hwan8530.jobfinder.common.property.JobfinderProperties;
import com.hwan8530.jobfinder.core.common.util.CompanyNormalizer;
import com.hwan8530.jobfinder.core.common.util.SigMaker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JobfinderConfiguration {
  @Bean
  public SigMaker sigMaker(JobfinderProperties jp) {
    return new SigMaker(new CompanyNormalizer(jp.companyAlias()));
  }
}
