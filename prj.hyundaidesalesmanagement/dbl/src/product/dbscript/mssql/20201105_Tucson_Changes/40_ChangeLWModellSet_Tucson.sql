-- exec up_INFO_MODELL_SET_LW_DEFINITION

begin tran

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
