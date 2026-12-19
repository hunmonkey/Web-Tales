package org.tales.interfaces.mvc

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.tales.interfaces.api.rest.WithMockCustomUser

@SpringBootTest
@AutoConfigureMockMvc(printOnlyOnFailure = false)
class ResourceNotFoundControllerTest(
  @Autowired private val mockMvc: MockMvc,
) {
  @Test
  @WithMockCustomUser
  fun `when getting an unknown API endpoint then 404 is returned`() {
    mockMvc
      .get("/api/v1/doesnotexist")
      .andExpect {
        status { isNotFound() }
      }
  }

  @Test
  @WithMockCustomUser
  fun `when getting an unknown OPDS endpoint then 404 is returned`() {
    mockMvc
      .get("/opds/v2/doesnotexist")
      .andExpect {
        status { isNotFound() }
      }
  }

  @Test
  @WithMockCustomUser
  fun `when getting an unknown SSE endpoint then 404 is returned`() {
    mockMvc
      .get("/sse/v1/doesnotexist")
      .andExpect {
        status { isNotFound() }
      }
  }

  @Test
  @WithMockCustomUser
  fun `when getting a page outside the API then hardening headers are set by the web layer`() {
    // Only the handler mapping matters here, so the file does not have to exist.
    mockMvc
      .get("/css/missing.css")
      .andExpect {
        header { string("X-Content-Type-Options", "nosniff") }
        header { string("X-Frame-Options", "SAMEORIGIN") }
        header { string("Referrer-Policy", "same-origin") }
      }

    // API responses get theirs from the security filter chain, which sets no referrer policy.
    mockMvc
      .get("/api/v1/doesnotexist")
      .andExpect {
        header { string("X-Content-Type-Options", "nosniff") }
        header { doesNotExist("Referrer-Policy") }
      }
  }

  @Test
  @WithMockCustomUser
  fun `when getting an unknown endpoint then it is forwarded to index`() {
    mockMvc
      .get("/book/0DBTWY6S0KNX9")
      .andExpect {
        status { isOk() }
        forwardedUrl("/")
      }
  }
}
