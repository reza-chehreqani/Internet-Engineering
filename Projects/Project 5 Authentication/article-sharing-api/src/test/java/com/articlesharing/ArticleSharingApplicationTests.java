package com.articlesharing;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ArticleSharingApplicationTests {

	@Autowired
	MockMvc mockMvc;

	ObjectMapper mapper = new ObjectMapper();

	static String article1Id;
	static String article2Id;

	@Test
	@Order(1)
	void createFirstArticle() throws Exception {

		String json = """
        {
          "title":"Spring Boot Intro",
          "abstractText":"This article explains spring boot basics.",
          "content":"Very long content for spring boot article..."
        }
        """;

		String response = mockMvc.perform(post("/api/articles")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").exists())
				.andReturn().getResponse().getContentAsString();

		article1Id = mapper.readTree(response).get("id").asString();
	}

	@Test
	@Order(2)
	void createSecondArticle_withReference() throws Exception {

		String json = """
        {
          "title":"Advanced Spring",
          "abstractText":"Deep dive spring article.",
          "content":"Very long advanced content................",
          "references":["%s"]
        }
        """.formatted(article1Id);

		String response = mockMvc.perform(post("/api/articles")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andReturn().getResponse().getContentAsString();

		article2Id = mapper.readTree(response).get("id").asString();
	}

	@Test
	@Order(3)
	void duplicateTitle_shouldReturn409() throws Exception {

		String json = """
        {
          "title":"Spring Boot Intro",
          "abstractText":"duplicate",
          "content":"duplicate content long enough..."
        }
        """;

		mockMvc.perform(post("/api/articles")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isConflict());
	}

	@Test
	@Order(4)
	void getArticle_shouldContainReferences() throws Exception {

		mockMvc.perform(get("/api/articles/" + article2Id))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.references[0].id").value(article1Id));
	}

	@Test
	@Order(5)
	void home_shouldSortByReferenceCount() throws Exception {

		mockMvc.perform(get("/api/articles"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].id").value(article1Id));
	}

	@Test
	@Order(6)
	void search_shouldReturnResults() throws Exception {

		mockMvc.perform(get("/api/articles?q=spring"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].title").exists());
	}

	@Test
	@Order(7)
	void invalidRequest_shouldReturn400() throws Exception {

		String json = """
        {
          "title":"",
          "abstractText":"short",
          "content":"tiny"
        }
        """;

		mockMvc.perform(post("/api/articles")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest());
	}
}
