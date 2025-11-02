-- ##################################################################################################
-- Update last record of MODELL_SET_GRUPPE_JVZ_STUFE for VFW planer - from value 700 to value 701
-- 12.07.2019, Stefan Felber
-- ##################################################################################################

begin tran

-- select * from MODELL_SET_GRUPPE_JVZ_STUFE
-- select * from ARC_MODELL_SET_GRUPPE_JVZ_STUFE order by CHANGE_NR desc

UPDATE MODELL_SET_GRUPPE_JVZ_STUFE set JVZ_VON = 701 where ID_MODELL_SET_GRUPPE = 2 and JVZ_VON = 700 and JVZ_BIS is NULL 

SELECT * from MODELL_SET_GRUPPE_JVZ_STUFE where ID_MODELL_SET_GRUPPE = 2 

commit
