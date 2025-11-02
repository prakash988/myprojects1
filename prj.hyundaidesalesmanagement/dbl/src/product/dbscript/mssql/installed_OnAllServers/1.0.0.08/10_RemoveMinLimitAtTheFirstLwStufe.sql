-- select * from MODELL_SET_GRUPPE_JVZ_STUFE

begin tran 
update MODELL_SET_GRUPPE_JVZ_STUFE
set JVZ_VON = NULL
where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE
                              from MODELL_SET_GRUPPE
							  where NUTZUNG_TYP = 'LW' and JAHR = 2019)
  and JVZ_VON = 50 and JVZ_BIS = 54

commit

