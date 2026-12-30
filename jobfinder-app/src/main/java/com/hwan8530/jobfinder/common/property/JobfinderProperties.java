package com.hwan8530.jobfinder.common.property;

import java.util.Map;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "jobfinder")
public record JobfinderProperties(Map<String, String> companyAlias) {
  public JobfinderProperties { companyAlias = companyAlias == null ? Map.of() : companyAlias;}
}
