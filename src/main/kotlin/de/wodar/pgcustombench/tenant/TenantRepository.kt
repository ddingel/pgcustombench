package de.wodar.pgcustombench.tenant

import org.springframework.data.repository.CrudRepository

interface TenantRepository : CrudRepository<Tenant, TenantId> {
}