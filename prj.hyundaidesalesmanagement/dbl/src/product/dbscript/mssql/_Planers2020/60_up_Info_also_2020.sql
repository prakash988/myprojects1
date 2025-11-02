
alter PROCEDURE up_INFO_MODELL_SET_LW_DEFINITION
AS
BEGIN
  -- Overview of LW-ModellSet definitions

  select ms.SORTIERUNG_INDEX, ms.DATUM_VON, ms.DATUM_BIS, mslw.MAX_ALTER_IN_TAGEN, ms.NAME as MODELL_SET_NAME, mg.MODELL_GRUPPE_NAME, m.MODELL_NAME, 
         mg.ID_MODELL_GRUPPE_IN_MODELL_SET, m.ID_MODELL_SET_MODELL_RESTRIKTION, mslw.ID_MODELL_SET
  from MODELL_SET ms
       left outer join MODELL_GRUPPE_IN_MODELL_SET mg on (mg.ID_MODELL_SET = ms.ID_MODELL_SET)
       left outer join MODELL_IN_MODELL_SET m on (m.ID_MODELL_GRUPPE_IN_MODELL_SET = mg.ID_MODELL_GRUPPE_IN_MODELL_SET)
	   left outer join MODELL_SET_LW mslw on (ms.ID_MODELL_SET = mslw.ID_MODELL_SET)
  where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE 
                                from MODELL_SET_GRUPPE 
                                where JAHR = 2019 and NUTZUNG_TYP = 'LW') 
  order by SORTIERUNG_INDEX
    
  
  select ms.SORTIERUNG_INDEX, ms.DATUM_VON, ms.DATUM_BIS, mslw.MAX_ALTER_IN_TAGEN, ms.NAME as MODELL_SET_NAME, mg.MODELL_GRUPPE_NAME, m.MODELL_NAME, 
         mg.ID_MODELL_GRUPPE_IN_MODELL_SET, m.ID_MODELL_SET_MODELL_RESTRIKTION, mslw.ID_MODELL_SET
  from MODELL_SET ms
       left outer join MODELL_GRUPPE_IN_MODELL_SET mg on (mg.ID_MODELL_SET = ms.ID_MODELL_SET)
       left outer join MODELL_IN_MODELL_SET m on (m.ID_MODELL_GRUPPE_IN_MODELL_SET = mg.ID_MODELL_GRUPPE_IN_MODELL_SET)
	   left outer join MODELL_SET_LW mslw on (ms.ID_MODELL_SET = mslw.ID_MODELL_SET)
  where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE 
                                from MODELL_SET_GRUPPE 
                                where JAHR = 2020 and NUTZUNG_TYP = 'LW') 
  order by SORTIERUNG_INDEX

END
go


alter PROCEDURE up_INFO_MODELL_SET_VFW_DEFINITION
AS
BEGIN
  -- Overview of LW-ModellSet definitions

  select ms.SORTIERUNG_INDEX, ms.DATUM_VON, ms.DATUM_BIS, msvfw.MAX_ALTER_IN_TAGEN, msvfw.MAX_HALTEDAUER_IN_TAGEN, ms.NAME as MODELL_SET_NAME, mg.MODELL_GRUPPE_NAME, m.MODELL_NAME, 
         mg.ID_MODELL_GRUPPE_IN_MODELL_SET, m.ID_MODELL_SET_MODELL_RESTRIKTION, msvfw.ID_MODELL_SET
  from MODELL_SET ms
       left outer join MODELL_GRUPPE_IN_MODELL_SET mg on (mg.ID_MODELL_SET = ms.ID_MODELL_SET)
       left outer join MODELL_IN_MODELL_SET m on (m.ID_MODELL_GRUPPE_IN_MODELL_SET = mg.ID_MODELL_GRUPPE_IN_MODELL_SET)
	   left outer join MODELL_SET_VFW msvfw on (ms.ID_MODELL_SET = msvfw.ID_MODELL_SET)
  where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE 
                                from MODELL_SET_GRUPPE 
                                where JAHR = 2019 and NUTZUNG_TYP = 'VFW') 
  order by SORTIERUNG_INDEX

  select ms.SORTIERUNG_INDEX, ms.DATUM_VON, ms.DATUM_BIS, msvfw.MAX_ALTER_IN_TAGEN, msvfw.MAX_HALTEDAUER_IN_TAGEN, ms.NAME as MODELL_SET_NAME, mg.MODELL_GRUPPE_NAME, m.MODELL_NAME, 
         mg.ID_MODELL_GRUPPE_IN_MODELL_SET, m.ID_MODELL_SET_MODELL_RESTRIKTION, msvfw.ID_MODELL_SET
  from MODELL_SET ms
       left outer join MODELL_GRUPPE_IN_MODELL_SET mg on (mg.ID_MODELL_SET = ms.ID_MODELL_SET)
       left outer join MODELL_IN_MODELL_SET m on (m.ID_MODELL_GRUPPE_IN_MODELL_SET = mg.ID_MODELL_GRUPPE_IN_MODELL_SET)
	   left outer join MODELL_SET_VFW msvfw on (ms.ID_MODELL_SET = msvfw.ID_MODELL_SET)
  where ID_MODELL_SET_GRUPPE = (select ID_MODELL_SET_GRUPPE 
                                from MODELL_SET_GRUPPE 
                                where JAHR = 2020 and NUTZUNG_TYP = 'VFW') 
  order by SORTIERUNG_INDEX

END
go

-- exec up_INFO_MODELL_SET_LW_DEFINITION
-- exec up_INFO_MODELL_SET_VFW_DEFINITION
