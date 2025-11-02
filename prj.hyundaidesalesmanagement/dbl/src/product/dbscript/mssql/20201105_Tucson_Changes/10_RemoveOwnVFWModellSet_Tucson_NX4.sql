-- exec up_INFO_MODELL_SET_VFW_DEFINITION

begin tran

delete from MODELL_IN_MODELL_SET 
where ID_MODELL_GRUPPE_IN_MODELL_SET in ( 
			select mg.ID_MODELL_GRUPPE_IN_MODELL_SET
			from MODELL_GRUPPE_IN_MODELL_SET mg
				 join MODELL_SET ms on (ms.ID_MODELL_SET = mg.ID_MODELL_SET)
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW'
				  and ms.NAME = 'Tucson (NX4)'
   	  )

/*
select mims.* from MODELL_IN_MODELL_SET mims where ID_MODELL_GRUPPE_IN_MODELL_SET in ( 
			select mg.ID_MODELL_GRUPPE_IN_MODELL_SET
			from MODELL_GRUPPE_IN_MODELL_SET mg
				 join MODELL_SET ms on (ms.ID_MODELL_SET = mg.ID_MODELL_SET)
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW'
				  and ms.NAME = 'Tucson (NX4)'
   	  )
*/

delete from MODELL_GRUPPE_IN_MODELL_SET 
where ID_MODELL_SET in ( 
			select ms.ID_MODELL_SET
			from MODELL_SET ms 
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW'
				  and ms.NAME = 'Tucson (NX4)'
   	  )

/*
select * 
from MODELL_GRUPPE_IN_MODELL_SET mg 
where ID_MODELL_SET in ( 
			select ms.ID_MODELL_SET
			from MODELL_SET ms 
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW'
				  and ms.NAME = 'Tucson (NX4)'
   	  )
*/


delete 
-- select *
from PLANER_AUSNAHMEGENEHMIGUNG 
where ID_MODELL_SET = (select ms.ID_MODELL_SET
						from MODELL_SET ms
						where ID_MODELL_SET_GRUPPE = (select msg.ID_MODELL_SET_GRUPPE
													  from MODELL_SET_GRUPPE msg
													  where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW')
							  and NAME = 'Tucson (NX4)'
                       ) 
    -- OPTIONAL TEST
    and BEGRUENDUNG = 'Generierte Ausnahmegenehmigung für 18.3.2020 - 30.04.2020.'

/*
delete 
-- select *
from PLANER_AUSNAHMEGENEHMIGUNG 
where ID_MODELL_SET = (select ms.ID_MODELL_SET
						from MODELL_SET ms
						where ID_MODELL_SET_GRUPPE = (select msg.ID_MODELL_SET_GRUPPE
													  from MODELL_SET_GRUPPE msg
													  where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW')
							  and NAME = 'Tucson (NX4)'
                       ) 
    and BEGRUENDUNG <> 'Generierte Ausnahmegenehmigung für 18.3.2020 - 30.04.2020.'
*/

/*
select *
from MODELL_SET ms
where ID_MODELL_SET_GRUPPE = (select msg.ID_MODELL_SET_GRUPPE
								from MODELL_SET_GRUPPE msg
								where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW')
		and NAME = 'Tucson (NX4)'
*/

delete from MODELL_SET_TEST_PERIODE
where ID_MODELL_SET in ( 
			select ms.ID_MODELL_SET
			from MODELL_SET ms 
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW'
				  and ms.NAME = 'Tucson (NX4)'
   	  )

delete from MODELL_SET_VFW
where ID_MODELL_SET in ( 
			select ms.ID_MODELL_SET
			from MODELL_SET ms 
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW'
				  and ms.NAME = 'Tucson (NX4)'
   	  )

delete from MODELL_SET_MIN_ANZAHL
where ID_MODELL_SET in ( 
			select ms.ID_MODELL_SET
			from MODELL_SET ms 
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW'
				  and ms.NAME = 'Tucson (NX4)'
   	  )

delete from MODELL_SET 
where ID_MODELL_SET_GRUPPE = (select msg.ID_MODELL_SET_GRUPPE
			                  from MODELL_SET_GRUPPE msg
							  where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW')
	  and NAME = 'Tucson (NX4)'

/*
select *
from MODELL_SET ms 
where ID_MODELL_SET_GRUPPE = (select msg.ID_MODELL_SET_GRUPPE
			                  from MODELL_SET_GRUPPE msg
							  where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW')
	  and ms.NAME = 'Tucson (NX4)'
*/



insert into MODELL_IN_MODELL_SET (ID_MODELL_GRUPPE_IN_MODELL_SET, MODELL_NAME, DATUM_GUELTIG_BIS)
select ID_MODELL_GRUPPE_IN_MODELL_SET, 'Tucson NX4', null
from MODELL_GRUPPE_IN_MODELL_SET mg 
where ID_MODELL_SET in ( 
			select ms.ID_MODELL_SET
			from MODELL_SET ms 
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'VFW'
				  and ms.NAME = 'Tucson'
   	  )
	  and mg.MODELL_GRUPPE_NAME = 'Tucson'


-- select * from MODELL_IN_MODELL_SET


-- rollback
-- commit	  	  	  

