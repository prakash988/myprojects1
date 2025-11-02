-- SOURCE data contain an error in the column [Retail-Händler]
-- This special version of the view V_EXT_IMP_BESTELLUNG contains a temporary bug fix 
-- till HMD IT corrects the source data.
-- 19.03.2019, Ladislav Nagy


CREATE VIEW V_EXT_IMP_BESTELLUNG
 AS
      select 
  [Bestellt durch] as /*F*/HAENDLER_NUMMER_ALS_BESTELLUNG/*/F*/, 
  [Faktura-Händler] as /*F*/HAENDLER_NUMMER_ALS_FAKTURA/*/F*/, 
  cast([Retail-Händler] as varchar(4)) as /*F*/HAENDLER_NUMMER_ALS_ZULASSUNG/*/F*/, 
  [Bestellnummer] as /*F*/BESTELLUNG_NUMMER/*/F*/,   
  [Bestellt am] as /*F*/BESTELLUNG_DATUM/*/F*/,
  [FSC Code] as /*F*/FSC_CODE/*/F*/,
  [Modell] as /*F*/MODELL_NAME/*/F*/,
  [Modellbezeichnung] as /*F*/MODELL_BEZEICHNUNG/*/F*/,
  [Produktionsdatum] as /*F*/PRODUKTION_DATUM/*/F*/,
  [VIN] as /*F*/FGN/*/F*/,
  [1st_REGI_TYPE_CODE] as /*F*/ZULASSUNG_TYP_CODE/*/F*/,
  [1st_REGI_DATE] as /*F*/ZULASSUNG_DATUM/*/F*/,
  [1st_REGI_SYSTEM_DATE] as /*F*/ZULASSUNG_ERFASSUNG_DATUM/*/F*/,
  [2nd_REGI_TYPE_CODE] as /*F*/VFW_ENDKUNDE_ZULASSUNG_TYP_CODE/*/F*/,
  [2nd_REGI_DATE] as /*F*/VFW_ENDKUNDE_ZULASSUNG_DATUM/*/F*/,
  [2nd_REGI_SYSTEM_DATE] as /*F*/VFW_ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM/*/F*/
from [imp].[BESTELLUNGEN_TOTAL] e
 
go

-- select * from V_EXT_IMP_BESTELLUNG
-- select * from imp.BESTELLUNGEN_TOTAL
-- sp_help "imp.BESTELLUNGEN_TOTAL"
-- sp_help HAENDLER
-- select * from imp.HÄNDLERSTAMM order by Händler desc