-- exec up_INFO_MODELL_SET_VFW_DEFINITION

begin tran

update MODELL_IN_MODELL_SET 
set MODELL_NAME = 'Tucson Hybrid NX4'
where ID_MODELL_GRUPPE_IN_MODELL_SET in ( 
			select mg.ID_MODELL_GRUPPE_IN_MODELL_SET
			from MODELL_GRUPPE_IN_MODELL_SET mg
				 join MODELL_SET ms on (ms.ID_MODELL_SET = mg.ID_MODELL_SET)
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW'
				  and ms.NAME = 'Tucson Hybrid (NX4)'
   	  )
     and MODELL_NAME = 'Tucson Hybrid'

/*
select mims.* 
from MODELL_IN_MODELL_SET mims 
where ID_MODELL_GRUPPE_IN_MODELL_SET in ( 
			select mg.ID_MODELL_GRUPPE_IN_MODELL_SET
			from MODELL_GRUPPE_IN_MODELL_SET mg
				 join MODELL_SET ms on (ms.ID_MODELL_SET = mg.ID_MODELL_SET)
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW'
				  and ms.NAME = 'Tucson Hybrid (NX4)'
   	  )
*/


update MODELL_SET_TEST_PERIODE
set DATUM_VON = '2020-12-01'
where ID_MODELL_SET = (
						select ID_MODELL_SET
						from MODELL_SET
						where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE where NUTZUNG_TYP = 'VFW' and JAHR = 2020)
							  and NAME = 'Tucson Hybrid (NX4)'
						)
     and DATUM_BIS = '2020-12-31'

/*
select *
from MODELL_SET_TEST_PERIODE
where ID_MODELL_SET = (
						select ID_MODELL_SET
						from MODELL_SET
						where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE from MODELL_SET_GRUPPE where NUTZUNG_TYP = 'VFW' and JAHR = 2020)
							  and NAME = 'Tucson Hybrid (NX4)'
						)
						*/


-- rollback

-- commit	  	  	  
