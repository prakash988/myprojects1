-- exec up_INFO_MODELL_SET_LW_DEFINITION

-- select * from MODELL_IN_MODELL_SET where MODELL_NAME like 'Tucson%'
-- delete from MODELL_IN_MODELL_SET where ID_MODELL_SET_MODELL_RESTRIKTION = 135

begin tran


delete from MODELL_IN_MODELL_SET 
where ID_MODELL_GRUPPE_IN_MODELL_SET in ( 
			select mg.ID_MODELL_GRUPPE_IN_MODELL_SET
			from MODELL_GRUPPE_IN_MODELL_SET mg
				 join MODELL_SET ms on (ms.ID_MODELL_SET = mg.ID_MODELL_SET)
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'LW'
				  and ms.NAME = 'Tucson'
   	  )
     and MODELL_NAME in ('Tucson NX4', 'Tucson Hybrid NX4')

/*
select mims.* from MODELL_IN_MODELL_SET mims where ID_MODELL_GRUPPE_IN_MODELL_SET in ( 
			select mg.ID_MODELL_GRUPPE_IN_MODELL_SET
			from MODELL_GRUPPE_IN_MODELL_SET mg
				 join MODELL_SET ms on (ms.ID_MODELL_SET = mg.ID_MODELL_SET)
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'LW'
				  and ms.NAME = 'Tucson (NX4)'
   	  )
*/



insert into MODELL_IN_MODELL_SET (ID_MODELL_GRUPPE_IN_MODELL_SET, MODELL_NAME, DATUM_GUELTIG_BIS)
select ID_MODELL_GRUPPE_IN_MODELL_SET, 'Tucson NX4', null
from MODELL_GRUPPE_IN_MODELL_SET mg 
where ID_MODELL_SET in ( 
			select ms.ID_MODELL_SET
			from MODELL_SET ms 
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'LW'
				  and ms.NAME = 'Tucson'
   	  )
	  and mg.MODELL_GRUPPE_NAME = 'Tucson'

insert into MODELL_IN_MODELL_SET (ID_MODELL_GRUPPE_IN_MODELL_SET, MODELL_NAME, DATUM_GUELTIG_BIS)
select ID_MODELL_GRUPPE_IN_MODELL_SET, 'Tucson Hybrid NX4', null
from MODELL_GRUPPE_IN_MODELL_SET mg 
where ID_MODELL_SET in ( 
			select ms.ID_MODELL_SET
			from MODELL_SET ms 
				 join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
			where msg.JAHR = 2020 and msg.NUTZUNG_TYP = 'LW'
				  and ms.NAME = 'Tucson'
   	  )
	  and mg.MODELL_GRUPPE_NAME = 'Tucson'


-- select * from MODELL_IN_MODELL_SET

-- commit	  	  	  

-- rollback
