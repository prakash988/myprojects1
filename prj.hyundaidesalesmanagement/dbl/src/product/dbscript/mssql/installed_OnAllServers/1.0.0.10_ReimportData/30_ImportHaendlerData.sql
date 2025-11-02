-- Check consistency firstly
/*
select DISTRIKT_CODE from V_EXT_IMP_HAENDLER e where not exists (select * from DISTRIKT d where d.CODE = e.DISTRIKT_CODE)
-- 0 rows

select HAENDLER_ART_CODE, count(distinct HAENDLER_ART_BEZEICHNUNG) 
from V_EXT_IMP_HAENDLER  
group by HAENDLER_ART_CODE 
having count(distinct HAENDLER_ART_BEZEICHNUNG) > 1
-- 0 rows
*/


begin tran

-- select * from HAENDLER_ART

insert into HAENDLER_ART (CODE, BEZEICHNUNG, IST_NEUWAGEN)
select distinct HAENDLER_ART_CODE, HAENDLER_ART_BEZEICHNUNG,
       case when HAENDLER_ART_BEZEICHNUNG like '%V+S' or HAENDLER_ART_BEZEICHNUNG like '%V' then 1 else 0 end
from V_EXT_IMP_HAENDLER

-- select * from HAENDLER_ART

/*
old script
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Filialbetrieb  V+S', 1 )
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Filialbetrieb S', 0)
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Filialbetrieb V', 1)
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Händlerbetrieb V', 1)
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Händlerbetrieb V+S', 1)
insert into HAENDLER_ART (BEZEICHNUNG, IST_NEUWAGEN) values ('Servicebetrieb', 0)
*/

set identity_insert HAENDLER on
go

-- select * from HAENDLER
insert into HAENDLER (ID_HAENDLER, ID_DISTRIKT, 
 ID_HAENDLER_ART, NUMMER, SAP_NUMMER,
 NAME_1, NAME_2, NAME_3, SALES_EROEFFNUNG_DATUM, SALES_KUENDIGUNG_DATUM,
 ORT, IST_AKTIV)
select 10000 + NUMMER, (select ID_DISTRIKT from DISTRIKT d where d.CODE = e.DISTRIKT_CODE),
 (select ID_HAENDLER_ART from HAENDLER_ART a where a.CODE = e.HAENDLER_ART_CODE),
 NUMMER, SAP_NUMMER,
 NAME_1, NAME_2, NAME_3, SALES_EROEFFNUNG_DATUM, SALES_KUENDIGUNG_DATUM,
 ORT, IST_AKTIV
from V_EXT_IMP_HAENDLER e

-- select * from V_EXT_IMP_HAENDLER where IST_AKTIV is null
-- select distinct HAENDLER_ART_CODE from V_EXT_IMP_HAENDLER


insert into HAENDLER_IN_HAENDLER_GRUPPE (ID_HAENDLER, JAHR, ID_HAENDLER_ALS_HAUPT_LEGAL, ID_HAENDLER_ALS_HAUPT_STATISTIK)
select h.ID_HAENDLER, 2019, legal.ID_HAENDLER, stat.ID_HAENDLER
from V_EXT_IMP_HAENDLER e
     join HAENDLER h on (e.NUMMER = h.NUMMER)
	 left outer join HAENDLER legal on (e.HAENDLER_NUMMER_ALS_HAUPT_LEGAL = legal.NUMMER)
	 left outer join HAENDLER stat on (e.HAENDLER_NUMMER_ALS_HAUPT_STATISTIK = stat.NUMMER)
-- select * from HAENDLER_IN_HAENDLER_GRUPPE



-- select * from HAENDLER_MVZ
-- 0 rows

insert into HAENDLER_MVZ (ID_HAENDLER, JAHR, MONAT, MVZ)
select h.ID_HAENDLER, e.JAHR, e. MONAT, e.MVZ
from V_EXT_IMP_HAENDLER_MVZ e
     join HAENDLER h on (e.HAENDLER_NUMMER = h.NUMMER)
-- 25.380 rows


-- select * from HAENDLER_MVZ
-- 0 rows

/*
select m.ID_HAENDLER, m.JAHR, SUM(m.MVZ), count(*)
from HAENDLER_MVZ m
group by m.ID_HAENDLER, m.JAHR
having count(*) <> 12
*/

insert into HAENDLER_JVZ (ID_HAENDLER, JAHR, JVZ)
select m.ID_HAENDLER, m.JAHR, SUM(m.MVZ)
from HAENDLER_MVZ m
group by m.ID_HAENDLER, m.JAHR
order by m.JAHR asc, m.ID_HAENDLER asc
-- 2.115 rows = 25.380 / 12


commit