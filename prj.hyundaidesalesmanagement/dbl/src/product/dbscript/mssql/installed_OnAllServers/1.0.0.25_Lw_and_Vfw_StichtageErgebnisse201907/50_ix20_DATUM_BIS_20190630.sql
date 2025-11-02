
begin tran 

update MODELL_SET
set DATUM_BIS = '2019-06-30'
where ID_MODELL_SET = 
(select ms.ID_MODELL_SET
from MODELL_SET ms
       left outer join MODELL_GRUPPE_IN_MODELL_SET mg on (mg.ID_MODELL_SET = ms.ID_MODELL_SET)
       left outer join MODELL_IN_MODELL_SET m on (m.ID_MODELL_GRUPPE_IN_MODELL_SET = mg.ID_MODELL_GRUPPE_IN_MODELL_SET)
	   left outer join MODELL_SET_LW mslw on (ms.ID_MODELL_SET = mslw.ID_MODELL_SET)
  where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE 
                                from MODELL_SET_GRUPPE 
                                where JAHR = 2019 and NUTZUNG_TYP = 'LW') 
		and ms.NAME = 'ix20' 
		)

commit

-- exec up_INFO_MODELL_SET_LW_DEFINITION
