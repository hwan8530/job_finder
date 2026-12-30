package com.hwan8530.jobfinder.core.common.util;

import static com.hwan8530.jobfinder.core.common.util.StringUtils.normTitle;
import static com.hwan8530.jobfinder.core.common.util.StringUtils.replaceSIG_NOISE;
import static com.hwan8530.jobfinder.core.common.util.StringUtils.replaceSIG_SYN;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class SigMaker {
  private final CompanyNormalizer cn;
  public SigMaker(CompanyNormalizer cn) {
    this.cn = cn;
  }

  // 수집처가 달라도 같은 공고면 같아지는 서명 '회사|제목 단어들' 을 만든다.
  // key는 수집처마다 다르지만 sig는 같다.
  public String makeSig(String company, String title) {
    String co = cn.normCompany(company);
    String t = title == null ? "" : title.toLowerCase();
    t = cn.filterName(t, company);
    t = replaceSIG_SYN(t);
    t = replaceSIG_NOISE(t);
    Set<String> toks = Arrays.stream(t.split("[^0-9a-z가-힣+#]+"))
        .filter(w -> w.length() >= 2 || "c".equals(w))
        .collect(Collectors.toCollection(TreeSet::new));

    String joined = toks.isEmpty() ? normTitle(title) : String.join(" ", toks);

    return co + "|" + joined;
  }

}
