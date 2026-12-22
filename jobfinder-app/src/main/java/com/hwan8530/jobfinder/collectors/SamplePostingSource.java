package com.hwan8530.jobfinder.collectors;

import com.hwan8530.jobfinder.core.Body;
import com.hwan8530.jobfinder.core.Experience;
import com.hwan8530.jobfinder.core.Place;
import com.hwan8530.jobfinder.core.Posting;
import com.hwan8530.jobfinder.core.PostingSource;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Component
@Profile("sample")
public class SamplePostingSource implements PostingSource {

  @Override
  public String name() {
    return SamplePostingSource.class.getSimpleName();
  }

  @Override
  public List<Posting> collect() {
    String path = "sample/sample.json";
    try(InputStream is = getClass().getClassLoader().getResourceAsStream(path)) {
      if (is == null)
        throw new IllegalStateException("리소스 파일을 찾을 수 없음. : "+path);

      String jsonString = new String(is.readAllBytes(), StandardCharsets.UTF_8);
      ObjectMapper mapper = new ObjectMapper();
      JsonNode jsonNode = mapper.readTree(jsonString);
      if (jsonNode.isEmpty())
        return Collections.emptyList();

      ArrayList<Posting> postings = new ArrayList<>();
      JsonNode arrayNode = jsonNode.path("data");
      if (!arrayNode.isArray())
        return Collections.emptyList();

      for (int i = 0; i < arrayNode.size(); i++) {
        JsonNode currentNode = arrayNode.get(i);
        Posting posting = jsonNodeToPosting(currentNode);
        postings.add(posting);
      }
      return postings;
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
    return null;
  }

  private Posting jsonNodeToPosting(JsonNode jsonNode) {
    String source = jsonNode.path("source").asString();
    String sourceId = jsonNode.path("sourceId").asString();
    String company = jsonNode.path("company").asString();
    String title = jsonNode.path("title").asString();
    String url = jsonNode.path("url").asString();

    Place place = new Place(jsonNode.path("location").asString(), jsonNode.path("address").asString(), null, null);
    Body body = new Body(jsonNode.path("employment").asString(), jsonNode.path("tasks").asString(), jsonNode.path("requirements").asString(), jsonNode.path("preferred").asString(), jsonNode.path("extra").asString());

    return new Posting(source, sourceId, company, title, url, place, null, null, body, false, true);

  }
}
