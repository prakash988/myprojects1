

begin tran 

update MODELL_SET_VFW
set MAX_ALTER_IN_TAGEN = 540
where ID_MODELL_SET in 
  (select ID_MODELL_SET
   from MODELL_SET ms
        join MODELL_SET_GRUPPE msg on (ms.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
   where msg.JAHR = 2019 and msg.NUTZUNG_TYP = 'VFW'
         and ms.NAME in ('Santa Fe', 'Santa Fe SEVEN')
  )


commit
-- rollback

-- exec up_Info_Modell_set_Lw_Definition
-- 22 rows
-- exec up_Info_Modell_set_Vfw_Definition
-- 19 rows
