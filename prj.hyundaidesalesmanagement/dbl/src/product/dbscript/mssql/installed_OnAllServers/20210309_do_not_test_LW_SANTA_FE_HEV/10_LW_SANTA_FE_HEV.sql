/*
exec up_INFO_MODELL_SET_LW_DEFINITION 2021

select * 
from MODELL_SET_TEST_PERIODE
where ID_MODELL_SET in (
	select ID_MODELL_SET
	from MODELL_SET
	where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE where NUTZUNG_TYP = 'LW' and JAHR = 2021)
		  and NAME = 'SANTA FE HEV'
)
-- 1 row expected  from 15.1.2021 till 31.12.2021
*/

begin tran

update MODELL_SET_TEST_PERIODE 
set DATUM_BIS = '2021-03-07'
where ID_MODELL_SET = (select ID_MODELL_SET
						from MODELL_SET
						where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE where NUTZUNG_TYP = 'LW' and JAHR = 2021)
							  and NAME = 'SANTA FE HEV'
					  )
  
insert into MODELL_SET_TEST_PERIODE (ID_MODELL_SET, DATUM_VON, DATUM_BIS)
select ID_MODELL_SET, '2021-04-01', '2021-12-31'
from MODELL_SET
where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE where NUTZUNG_TYP = 'LW' and JAHR = 2021)
      and NAME = 'SANTA FE HEV'

/*

select * 
from MODELL_SET_TEST_PERIODE
where ID_MODELL_SET in (
	select ID_MODELL_SET
	from MODELL_SET
	where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE where NUTZUNG_TYP = 'LW' and JAHR = 2021)
		  and NAME = 'SANTA FE HEV'
)

-- 2 row expected  
*/

-- commit