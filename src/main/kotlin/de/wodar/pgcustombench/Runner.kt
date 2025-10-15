package de.wodar.pgcustombench

import com.github.javafaker.Faker
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.ApplicationListener
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor
import org.springframework.stereotype.Component

@Component
class Runner(
    private val taskExecutor: ThreadPoolTaskExecutor,
    private val dataGenerationService: DataGenerationService
) : ApplicationListener<ApplicationReadyEvent> {
    override fun onApplicationEvent(event: ApplicationReadyEvent) {
        // graping the first one
        taskExecutor.execute {
            val faker = Faker()
            while (true) {
                taskExecutor.execute { dataGenerationService.generateNewTenantWithDocumentsAndTags(faker.number().numberBetween(10, 10000000)) }
                Thread.sleep(500)
            }
        }
    }
}