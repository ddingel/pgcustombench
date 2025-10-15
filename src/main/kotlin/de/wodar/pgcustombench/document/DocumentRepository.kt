package de.wodar.pgcustombench.document

import org.springframework.data.repository.CrudRepository

interface DocumentRepository : CrudRepository<Document, Long> {
}