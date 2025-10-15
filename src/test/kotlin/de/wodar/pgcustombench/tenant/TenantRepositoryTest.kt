package de.wodar.pgcustombench.tenant

import de.wodar.pgcustombench.TestcontainersConfiguration
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.transaction.support.TransactionTemplate
import kotlin.test.assertEquals

@Import(TestcontainersConfiguration::class)
@SpringBootTest
class TenantRepositoryTest(
    @Autowired private val tenantRepository: TenantRepository,
    @Autowired private val transactionTemplate: TransactionTemplate
) {

    @Test
    fun `insert tenant and find`() {
        val tenant = Tenant("Some Customer")

        transactionTemplate.execute {
            tenantRepository.save(tenant)
        }

        transactionTemplate.execute {
            val retrievedTenantId = tenantRepository.findAll().first().id!!
            val retrievedTenant = tenantRepository.findById(retrievedTenantId).get()
            assertEquals(tenant.customerName, retrievedTenant.customerName)
        }
    }
}