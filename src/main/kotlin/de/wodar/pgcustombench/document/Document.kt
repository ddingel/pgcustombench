package de.wodar.pgcustombench.document

import de.wodar.pgcustombench.tenant.TenantId
import org.springframework.data.annotation.Id
import org.springframework.data.annotation.ReadOnlyProperty
import org.springframework.data.relational.core.mapping.Table
import java.util.*

typealias DocumentId = Long

typealias TagKey = String
typealias TagValue = String

typealias Tags = Map<TagKey, TagValue>

@Table("documents")
data class Document(
    val tenantId: TenantId,
    val amount: Long,
    val tags: Tags
) {
    @Id
    var id: DocumentId? = null

    @ReadOnlyProperty
    var externalId: UUID? = null
}