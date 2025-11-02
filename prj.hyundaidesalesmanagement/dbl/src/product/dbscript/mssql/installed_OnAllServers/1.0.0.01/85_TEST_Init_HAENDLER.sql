-- This script initializes a BENUTZER SUPERVISOR that is used for automated tests.
-- 22.1.2019 Ladislav Nagy according to a previous script from Roman Kunovsky


begin transaction;

SET IDENTITY_INSERT HAENDLER ON

insert into HAENDLER (ID_HAENDLER, ID_HAENDLER_ALS_HAUPT_LEGAL, ID_HAENDLER_ALS_HAUPT_STATISTIK,
 ID_DISTRIKT, 
 ID_HAENDLER_ART, 
 NUMMER, SAP_NUMMER, NAME_1, NAME_2, NAME_3,
 SALES_EROEFFNUNG_DATUM, SALES_KUENDIGUNG_DATUM, 
 ORT, AKTIV)
select 1008, 1008, 1008, 
 (select ID_DISTRIKT from DISTRIKT where CODE = '34'),
 (select ID_HAENDLER_ART from HAENDLER_ART where BEZEICHNUNG = 'Händlerbetrieb V+S'),
 1008, 'C07AB01008', 'Autohaus Hensel', 'Inh. Sigrid Hensel', null,
 convert(date, '1991-09-01', 23), null,
 'Löbau -Großdehsa', 1
  
insert into HAENDLER (ID_HAENDLER, ID_HAENDLER_ALS_HAUPT_LEGAL, ID_HAENDLER_ALS_HAUPT_STATISTIK,
 ID_DISTRIKT, 
 ID_HAENDLER_ART, 
 NUMMER, SAP_NUMMER, NAME_1, NAME_2, NAME_3,
 SALES_EROEFFNUNG_DATUM, SALES_KUENDIGUNG_DATUM, 
 ORT, AKTIV)
select 1396, 1008, 1008, 
 (select ID_DISTRIKT from DISTRIKT where CODE = '34'),
 (select ID_HAENDLER_ART from HAENDLER_ART where BEZEICHNUNG = 'Filialbetrieb  V+S'),
 1396, 'C07AB01396', 'Autohaus Hensel', 'Inh. Sigrid Hensel', null,
 convert(date, '1994-08-01', 23), null,
 'Löbau -Großdehsa', 1 

SET IDENTITY_INSERT HAENDLER OFF
           
commit;

-- select * from HAENDLER
-- delete from HAENDLER

