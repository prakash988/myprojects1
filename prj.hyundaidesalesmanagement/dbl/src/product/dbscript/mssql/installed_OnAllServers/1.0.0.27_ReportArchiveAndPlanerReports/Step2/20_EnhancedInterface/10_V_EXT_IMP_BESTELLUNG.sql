-- This script adds 3 new columns.
-- 12.9.2019, Ladislav Nagy


alter VIEW V_EXT_IMP_BESTELLUNG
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
  [Fakturdatum] as /*F*/FAKTURA_DATUM/*/F*/,     
  [Auftrag Storniert am] as /*F*/BESTELLUNG_STORNO_DATUM/*/F*/, -- Date when the order (Bestellung) was cancelled 
  [Rechnung Storniert am] as /*F*/FAKTURA_STORNO_DATUM/*/F*/, -- Date when the invoice (Faktura) was cancelled
  [Rücknahme am] as /*F*/KFZ_RUECKNAHME_DATUM/*/F*/, -- Date when the car was returned back to the importer (e.g. at dealers that cancelled their contract)
  [1st_REGI_TYPE_CODE] as /*F*/ZULASSUNG_TYP_CODE/*/F*/,
  [1st_REGI_DATE] as /*F*/ZULASSUNG_DATUM/*/F*/,
  [1st_REGI_SYSTEM_DATE] as /*F*/ZULASSUNG_ERFASSUNG_DATUM/*/F*/,
  [2nd_REGI_TYPE_CODE] as /*F*/VFW_ENDKUNDE_ZULASSUNG_TYP_CODE/*/F*/,
  [2nd_REGI_DATE] as /*F*/VFW_ENDKUNDE_ZULASSUNG_DATUM/*/F*/,
  [2nd_REGI_SYSTEM_DATE] as /*F*/VFW_ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM/*/F*/,
  case when [Faktura-Händler] is not null 
            or (select sum(Menge) 
                from [imp].[Fahrzeughistorie] h 
			    where h.Bestellnummer = e.Bestellnummer 
			          and h.[Key Factor] = 'KF210') = 1 
	   then convert(bit,0) 
	   else convert(bit,1) 
  end as /*F*/IST_STORNIERT/*/F*/,
  (select MAX(Datum)
   from [imp].[Fahrzeughistorie] h 
   where h.Bestellnummer = e.Bestellnummer ) as /*F*/DWH_MAX_FAHRZEUGHISTORIE_DATUM/*/F*/,  
  /*F*/DATE_INS/*/F*/,
  /*F*/DATE_UPD/*/F*/,
  /*F*/DATE_DEL/*/F*/,
  /*F*/DATE_CHG/*/F*/
from [imp].[BESTELLUNGEN_TOTAL] e
 
go