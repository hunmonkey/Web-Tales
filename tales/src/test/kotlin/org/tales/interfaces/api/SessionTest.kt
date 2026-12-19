package org.tales.interfaces.api

import org.assertj.core.api.Assertions.assertThat
import org.hamcrest.Matchers.containsString
import org.junit.jupiter.api.AfterAll
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.HttpHeaders
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.tales.domain.model.TalesUser
import org.tales.domain.persistence.TalesUserRepository
import org.tales.domain.service.TalesUserLifecycle
import kotlin.time.Duration.Companion.days

@SpringBootTest
@AutoConfigureMockMvc(printOnlyOnFailure = false)
class SessionTest(
  @Autowired private val mockMvc: MockMvc,
  @Autowired private val userLifecycle: TalesUserLifecycle,
  @Autowired private val userRepository: TalesUserRepository,
  @Autowired private val sessionHeaderName: String,
) {
  private lateinit var user: TalesUser

  private val sessionCookieName = "TALES-SESSION"
  private val rememberMeCookieName = "tales-remember-me"
  private val defaultMaxAge = 7.days.inWholeSeconds.toInt()

  @BeforeAll
  fun setup() {
    user = TalesUser("user@example.org", "user")
    userLifecycle.createUser(user)
  }

  @AfterAll
  fun tearDown() {
    userRepository.findAll().forEach {
      userLifecycle.deleteUser(it)
    }
  }

  @Test
  fun `given valid basic credentials when hitting an endpoint then session cookie is returned`() {
    mockMvc
      .get("/api/v2/users/me") {
        with(httpBasic(user.email, user.password))
      }.andExpect {
        header {
          string(HttpHeaders.SET_COOKIE, containsString("$sessionCookieName="))
        }
        cookie {
          exists(sessionCookieName)
          httpOnly(sessionCookieName, true)
          maxAge(sessionCookieName, defaultMaxAge)
        }
      }
  }

  @Test
  fun `given remember-me parameter when hitting an endpoint then remember-me cookie is returned`() {
    mockMvc
      .get("/api/v2/users/me") {
        with(httpBasic(user.email, user.password))
        param("remember-me", "true")
      }.andExpect {
        header {
          string(HttpHeaders.SET_COOKIE, containsString("$rememberMeCookieName="))
        }
        cookie {
          exists(rememberMeCookieName)
          httpOnly(rememberMeCookieName, true)
        }
      }
  }

  @Test
  fun `given valid basic credentials when providing the auth header then session is returned in headers`() {
    mockMvc
      .get("/api/v2/users/me") {
        with(httpBasic(user.email, user.password))
        header(sessionHeaderName, "")
      }.andExpect {
        header {
          exists(sessionHeaderName)
        }
      }
  }

  @Test
  fun `given existing session when exchanging for cookies then session is returned in cookies`() {
    val sessionId =
      mockMvc
        .get("/api/v2/users/me") {
          with(httpBasic(user.email, user.password))
          header(sessionHeaderName, "")
        }.andReturn()
        .response
        .getHeader(this.sessionHeaderName)

    assertThat(sessionId).isNotNull

    mockMvc
      .get("/api/v1/login/set-cookie") {
        header(sessionHeaderName, sessionId!!)
      }.andExpect {
        header {
          string(HttpHeaders.SET_COOKIE, containsString("$sessionCookieName="))
          doesNotExist(sessionHeaderName)
        }
        cookie {
          exists(sessionCookieName)
          httpOnly(sessionCookieName, true)
        }
      }
  }

  @Test
  fun `given existing session when logging out then session cookie is cleared`() {
    val sessionId =
      mockMvc
        .get("/api/v2/users/me") {
          with(httpBasic(user.email, user.password))
          header(sessionHeaderName, "")
        }.andReturn()
        .response
        .getHeader(this.sessionHeaderName)

    assertThat(sessionId).isNotNull

    mockMvc
      .get("/api/logout") {
        header(sessionHeaderName, sessionId!!)
      }.andExpect {
        header {
          string(HttpHeaders.SET_COOKIE, containsString("$sessionCookieName=;"))
        }
        cookie {
          maxAge(sessionCookieName, 0)
        }
      }
  }
}
