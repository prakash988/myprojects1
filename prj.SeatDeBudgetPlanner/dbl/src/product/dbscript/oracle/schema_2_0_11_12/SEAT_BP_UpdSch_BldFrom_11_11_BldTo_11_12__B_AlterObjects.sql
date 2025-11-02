/*
  Alter objects

  (c) 2020 Baader Computer, Roman Kunovsky
*/

ALTER TABLE LPA_PROMOTE_ACTION_TYPE ADD ACTIVE Number(1,0)
/

update LPA_PROMOTE_ACTION_TYPE
set ACTIVE = case when PROMOTE_ACTION_TYPE_NAME = 'Preisausgleich' then 0 else 1 end;

commit;

ALTER TABLE LPA_PROMOTE_ACTION_TYPE MODIFY ACTIVE Number(1,0) NOT NULL
/



