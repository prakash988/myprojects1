-- This script creates view V_EXT_MODELL_MATRIX and adds 4 technical fields into the existing V_EXT_IMP_* views.

-- DROP VIEW V_EXT_MODELL_MATRIX

CREATE VIEW V_EXT_IMP_MODELL_MATRIX
 AS
  select
  [FSC Code] as /*F*/FSC_CODE/*/F*/, 
  [Modell Gruppe] as /*F*/MODELL_GRUPPE_NAME/*/F*/,
  [Modell] as /*F*/MODELL_NAME/*/F*/,
  /*F*/DATE_INS/*/F*/,
  /*F*/DATE_UPD/*/F*/,
  /*F*/DATE_DEL/*/F*/,
  /*F*/DATE_CHG/*/F*/  
from [imp].[MODELL_MATRIX] e
go


ALTER VIEW V_EXT_IMP_BESTELLUNG
 AS
      select 
  [Bestellt durch] as /*F*/HAENDLER_NUMMER_ALS_BESTELLUNG/*/F*/, 
  [Faktura-Händler] as /*F*/HAENDLER_NUMMER_ALS_FAKTURA/*/F*/, 
  [Retail-Händler] as /*F*/HAENDLER_NUMMER_ALS_ZULASSUNG/*/F*/, 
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
  [2nd_REGI_SYSTEM_DATE] as /*F*/VFW_ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM/*/F*/,
  /*F*/DATE_INS/*/F*/,
  /*F*/DATE_UPD/*/F*/,
  /*F*/DATE_DEL/*/F*/,
  /*F*/DATE_CHG/*/F*/
from [imp].[BESTELLUNGEN_TOTAL] e
 
go


ALTER VIEW V_EXT_IMP_HAENDLER
 AS
  select 
  [Haupthändler Legal] as /*F*/HAENDLER_NUMMER_ALS_HAUPT_LEGAL/*/F*/,
  [Haupthändler Statistik] as /*F*/HAENDLER_NUMMER_ALS_HAUPT_STATISTIK/*/F*/,
  [Distrikt] as /*F*/DISTRIKT_CODE/*/F*/,
  [HändlerartCode] as /*F*/HAENDLER_ART_CODE/*/F*/,  
  [Händlerart] as /*F*/HAENDLER_ART_BEZEICHNUNG/*/F*/, 
  [Händler] as /*F*/NUMMER/*/F*/, 
  [SAP Nr.] as /*F*/SAP_NUMMER/*/F*/,   
  [Name1] as /*F*/NAME_1/*/F*/,
  [Name2] as /*F*/NAME_2/*/F*/,
  [Name3] as /*F*/NAME_3/*/F*/,
  [Sales Eröffnung zum] as /*F*/SALES_EROEFFNUNG_DATUM/*/F*/,
  [Sales Kündigung zum] as /*F*/SALES_KUENDIGUNG_DATUM/*/F*/, 
  [Ort] as /*F*/ORT/*/F*/, 
  case [Aktiv] when 'J' then 1 when 'N' then 0 else null end as /*F*/IST_AKTIV/*/F*/,
  /*F*/DATE_INS/*/F*/,
  /*F*/DATE_UPD/*/F*/,
  /*F*/DATE_DEL/*/F*/,
  /*F*/DATE_CHG/*/F*/  
from [imp].[HÄNDLERSTAMM] e
 
go


ALTER VIEW V_EXT_IMP_HAENDLER_MVZ
 AS
  select 
  [Händler] as /*F*/HAENDLER_NUMMER/*/F*/, 
  [Jahr] as /*F*/JAHR/*/F*/,   
  [Monat] as /*F*/MONAT/*/F*/,
  [MVZ] as /*F*/MVZ/*/F*/,
  /*F*/DATE_INS/*/F*/,
  /*F*/DATE_UPD/*/F*/,
  /*F*/DATE_DEL/*/F*/,
  /*F*/DATE_CHG/*/F*/ 
from [imp].[JVZ_MONTHLY] e
 
go