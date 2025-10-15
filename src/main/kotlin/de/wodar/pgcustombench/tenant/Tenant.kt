package de.wodar.pgcustombench.tenant

import org.springframework.data.annotation.Id
import org.springframework.data.annotation.ReadOnlyProperty
import org.springframework.data.relational.core.mapping.Table
import java.util.UUID

typealias TenantId = Long

@Table("tenants")
data class Tenant(val customerName: String) {
    @Id
    var id: TenantId? = null

    @ReadOnlyProperty
    var externalId: UUID? = null

}