SELECT 'SELECT SETVAL('||'''s_'||t.table_name||''',  coalesce((select max('||SUBSTRING(t.table_name,5)||'_id'||')+1 from '|| t.table_name || ' where '|| SUBSTRING(t.table_name,5) || '_id>1000000), 1000000), false);'
  FROM information_schema.tables as t
 WHERE table_schema='public'
   AND table_type='BASE TABLE';