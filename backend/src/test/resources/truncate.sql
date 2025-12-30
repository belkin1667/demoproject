-- AICODE-NOTE: Dynamic database cleanup script for tests
-- This version automatically finds and truncates all tables except Liquibase metadata
-- Uses DO block to actually execute the TRUNCATE statements

DO
'
DECLARE
    user_tables CURSOR FOR
        select string_agg(table_name, '', '') as tables FROM (select 1 as key, table_schema || ''.'' || table_name as table_name
        from information_schema.tables
        where table_schema = ''public''
            and table_type = ''BASE TABLE''
            and table_name not in (''databasechangelog'', ''databasechangeloglock'')) as ktn GROUP BY key;
BEGIN
FOR stmt IN user_tables LOOP
    EXECUTE ''TRUNCATE TABLE '' || stmt.tables || '' CASCADE; '';
    END LOOP;
END;
' LANGUAGE plpgsql;
