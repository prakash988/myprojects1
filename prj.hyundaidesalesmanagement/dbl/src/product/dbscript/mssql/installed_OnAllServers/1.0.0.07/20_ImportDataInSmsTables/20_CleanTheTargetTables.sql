-- This script cleans the target tables.
-- 18.3.2019, Ladislav Nagy


-- select * from BENUTZER where ID_HAENDLER is not null
-- 1 rows
update BENUTZER set ID_HAENDLER = null /*where LOGIN_NAME = 'SALESMAN'*/
-- it is set after the import back at that one user


-- select * from HAENDLER_IN_HAENDLER_GRUPPE
-- 2 rows
delete from HAENDLER_IN_HAENDLER_GRUPPE

-- select * from HAENDLER_JVZ
-- 0 rows
delete from HAENDLER_JVZ

-- select * from HAENDLER_MVZ
-- 0 rows
delete from HAENDLER_MVZ

-- select * from HAENDLER_JVZ_EINSTUFUNG
-- 0 rows
delete from HAENDLER_JVZ_EINSTUFUNG 

-- select * from HAENDLER_JVZ_EINSTUFUNG_HISTORIE
-- 0 rows
delete from HAENDLER_JVZ_EINSTUFUNG_HISTORIE

-- select * from PLANER_AUSNAHMEGENEHMIGUNG
-- 0 rows
delete from PLANER_AUSNAHMEGENEHMIGUNG

-- select * from BESTELLUNG
-- 0 rows
delete from BESTELLUNG

-- select * from HAENDLER
-- 2 rows
delete from HAENDLER

