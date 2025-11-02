

begin tran 

update MODELL_SET_LW
set MAX_ALTER_IN_TAGEN = 270
where ID_MODELL_SET in 
  (select ID_MODELL_SET
   from MODELL_SET ms
        join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
   where msg.JAHR = 2019 and msg.NUTZUNG_TYP = 'LW'
         and ms.NAME in ('H-1')
  )


commit
-- rollback

-- exec up_Info_Modell_set_Lw_Definition
-- 22 rows
-- exec up_Info_Modell_set_Vfw_Definition
-- 19 rows

-- select * from MODELL_SET where NAME in ('H-1')