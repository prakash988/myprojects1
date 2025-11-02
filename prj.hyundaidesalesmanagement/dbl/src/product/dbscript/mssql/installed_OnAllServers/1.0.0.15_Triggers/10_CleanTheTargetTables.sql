-- This script cleans the target tables.
-- 18.3.2019, Ladislav Nagy

begin tran

-- select * from BENUTZER
delete from BENUTZER where ID_HAENDLER is not null and LOGIN_NAME not in ('job', 'SALESMAN', 'SUPERVISOR', 'admin')
update BENUTZER set ID_HAENDLER = null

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

-- select * from PLANER_STICHTAG_PERIODE_ERGEBNIS
-- 0 rows
delete from PLANER_STICHTAG_PERIODE_ERGEBNIS

-- select * from PLANER_AKTUELLES_ERGEBNIS
-- 0 rows
delete from PLANER_AKTUELLES_ERGEBNIS

-- select * from BESTELLUNG
-- 0 rows
delete from BESTELLUNG

-- select * from HAENDLER
-- 2 rows
delete from HAENDLER

-- select * from HAENDLER_ART
delete from HAENDLER_ART


commit