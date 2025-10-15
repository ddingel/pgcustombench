package de.wodar.pgcustombench.document

import de.wodar.pgcustombench.TestcontainersConfiguration
import de.wodar.pgcustombench.tenant.Tenant
import de.wodar.pgcustombench.tenant.TenantRepository
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.transaction.support.TransactionTemplate
import kotlin.test.assertEquals

@Import(TestcontainersConfiguration::class)
@SpringBootTest
class DocumentRepositoryTest(
    @Autowired private val tenantRepository: TenantRepository,
    @Autowired private val transactionTemplate: TransactionTemplate,
    @Autowired private val documentRepository: DocumentRepository
) {

    @Test
    fun `insert tenant and documents`() {
        val tenant = Tenant("Some Customer")

        transactionTemplate.execute {
            tenantRepository.save(tenant)
        }

        transactionTemplate.execute {
            val retrievedTenantId = tenantRepository.findAll().first().id!!

            val document = Document(retrievedTenantId, 10, mapOf("a" to "b"))

            documentRepository.save(document)
        }

        transactionTemplate.execute {
            val docId = documentRepository.findAll().first().id!!
            val externalDoc = documentRepository.findById(docId).get()
            assertEquals(10, externalDoc.amount)
        }
    }
}