-- There was a mistake in the script 80_TEST_Init_BENUTZER.sql 
-- Two SSO_BENUTZER were assigned to on BENUTZER record.
-- This script corrects that problem.
-- 04.02.2019 Ladislav Nagy 


begin transaction;

update SSO_BENUTZER 
set ID_BENUTZER = (select ID_BENUTZER from BENUTZER where NACHNAME = 'Brown')
where NACHNAME = 'Brown'

update BENUTZER 
set ID_HAENDLER = (select ID_HAENDLER from HAENDLER where NUMMER = '1008')
where NACHNAME = 'Salesman'

commit;
-- rollback

-- select * from BENUTZER
-- select * from SSO_BENUTZER
-- select * from HAENDLER
-- select * from V_BD_BENUTZER
