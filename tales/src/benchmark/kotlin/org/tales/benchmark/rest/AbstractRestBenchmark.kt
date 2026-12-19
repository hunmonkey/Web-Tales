package org.tales.benchmark.rest

import org.openjdk.jmh.annotations.Level
import org.openjdk.jmh.annotations.Setup
import org.springframework.beans.factory.annotation.Autowired
import org.tales.benchmark.AbstractBenchmark
import org.tales.domain.persistence.TalesUserRepository
import org.tales.infrastructure.security.TalesPrincipal
import org.tales.interfaces.api.rest.BookController
import org.tales.interfaces.api.rest.SeriesController

internal const val DEFAULT_PAGE_SIZE = 20

@Suppress("SpringJavaInjectionPointsAutowiringInspection")
abstract class AbstractRestBenchmark : AbstractBenchmark() {
  @Autowired
  protected lateinit var userRepository: TalesUserRepository

  @Autowired
  protected lateinit var seriesController: SeriesController

  @Autowired
  protected lateinit var bookController: BookController

  protected lateinit var principal: TalesPrincipal

  @Setup(Level.Trial)
  open fun prepareData() {
    principal =
      TalesPrincipal(
        userRepository.findByEmailIgnoreCaseOrNull("admin@example.org")
          ?: throw IllegalStateException("no user found"),
      )
  }
}
