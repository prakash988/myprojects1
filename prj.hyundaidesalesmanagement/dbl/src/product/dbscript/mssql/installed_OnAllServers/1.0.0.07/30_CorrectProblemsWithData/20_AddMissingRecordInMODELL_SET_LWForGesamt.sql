-- There is a missing a record MODELL_SET_LW for "Gesamt (inkl. frei wählbar)" in 2019.
-- This script adds it.
-- 21.3.2019, Ladislav Nagy

begin tran

insert into MODELL_SET_LW (ID_MODELL_SET, MAX_ALTER_IN_TAGEN, TYP)
select ID_MODELL_SET, null, 'G'
from MODELL_SET
where ID_MODELL_SET_ALS_HAUPT is null  -- Gesamt (inkl. frei wählbar)
      and ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE where NUTZUNG_TYP = 'LW' and JAHR = 2019)

commit


/*
select * from MODELL_SET_LW
select * from MODELL_SET
select * from MODELL_SET_GRUPPE

select * from MODELL_GRUPPE_IN_MODELL_SET where ID_MODELL_SET = 1

*/