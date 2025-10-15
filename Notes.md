EXPLAIN (ANALYZE, BUFFERS, VERBOSE, COSTS)
SELECT *
FROM documents
where tenant_id = 1
AND tags['a'] = 'b';