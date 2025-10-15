CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "hstore";

;-- CREATE EXTENSION IF NOT EXISTS "btree_gist";
CREATE EXTENSION IF NOT EXISTS "btree_gin";

CREATE TABLE tenants
(
    id            bigserial PRIMARY KEY,
    external_id   uuid NOT NULL DEFAULT uuid_generate_v4(),
    customer_name TEXT NOT NULL
);

CREATE TABLE documents
(
    id          bigserial PRIMARY KEY,
    external_id uuid NOT NULL DEFAULT uuid_generate_v4(),
    tenant_id   bigint NOT NULL references tenants (id) ON DELETE CASCADE,
    amount      bigint NOT NULL,
    tags        hstore NOT NULL
);

;-- CREATE INDEX document_tenant_tags ON documents USING GIN (tenant_id, tags);
;-- CREATE INDEX document_tenant_tags ON documents USING GIST (tenant_id, tags);