package de.wodar.pgcustombench

import com.github.javafaker.Faker
import de.wodar.pgcustombench.document.Document
import de.wodar.pgcustombench.document.DocumentRepository
import de.wodar.pgcustombench.tenant.Tenant
import de.wodar.pgcustombench.tenant.TenantRepository
import org.springframework.stereotype.Service

@Service
class DataGenerationService(
    private val tenantRepository: TenantRepository,
    private val documentRepository: DocumentRepository
) {
    fun generateNewTenantWithDocumentsAndTags(numberOfDocuments: Int) {
        val faker = Faker()
        val newTenant = Tenant(faker.name().fullName())

        val newTenantId = tenantRepository.save(newTenant).id!!

        for (i in 0 until numberOfDocuments) {

            val tagSet = mutableMapOf(
                "beer" to faker.beer().name(),
                "lotr" to faker.lordOfTheRings().character(),
                "hp" to faker.harryPotter().character(),
                "color" to faker.color().name(),
                "country" to faker.country().name(),
                "internet" to faker.internet().url(),
                "book" to faker.book().author(),
                "hacker" to faker.hacker().noun(),
                "lebowski" to faker.lebowski().character()
            )

            val numberOfTagsToRemove = faker.number().randomDigitNotZero() - 1
            for (i in 0 until numberOfTagsToRemove) {
                tagSet.remove(tagSet.keys.first())
            }


            val newDocument = Document(
                newTenantId,
                faker.number().randomNumber(),
                tagSet
            )
            documentRepository.save(newDocument)
        }
    }
}