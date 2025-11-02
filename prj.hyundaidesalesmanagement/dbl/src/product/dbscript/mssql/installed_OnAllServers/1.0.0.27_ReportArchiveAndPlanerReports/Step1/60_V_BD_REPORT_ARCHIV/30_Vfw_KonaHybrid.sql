-- This script postpones start of KONA Hybrid test in VFW-Planer from 1.9.2019 to 1.10.2019.
-- (wish from Mr. Pfennig from 5.9.2019)
-- 6.9.2019, Ladislav Nagy



/*
exec up_INFO_MODELL_SET_VFW_DEFINITION

select * 
from MODELL_SET
where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE where JAHR = 2019 and NUTZUNG_TYP = 'VFW')
      and NAME = 'KONA Hybrid'
      and DATUM_VON = '2019-09-01'

*/

begin tran

update MODELL_SET
set DATUM_VON = '2019-10-01'
where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE where JAHR = 2019 and NUTZUNG_TYP = 'VFW')
      and NAME = 'KONA Hybrid'
      and DATUM_VON = '2019-09-01'

commit
