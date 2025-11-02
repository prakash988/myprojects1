ALTER VIEW [dbo].[V_EXT_IMP_BESTELLUNG]
 AS
  select 
  [Aktuell zugeordneter Händler] as /*F*/HAENDLER_NUMMER_ALS_AKTUELL/*/F*/, 
  [Bestellt durch] as /*F*/HAENDLER_NUMMER_ALS_BESTELLUNG/*/F*/, 
  [Faktura-Händler] as /*F*/HAENDLER_NUMMER_ALS_FAKTURA/*/F*/, 
  [Retail-Händler] as /*F*/HAENDLER_NUMMER_ALS_ZULASSUNG/*/F*/, 
  [FSC Code] as /*F*/FSC_CODE/*/F*/,
  [Modellgruppe JVZ] as /*F*/MODELL_GRUPPE_NAME/*/F*/,
  [Modellcode] as /*F*/MODELL_CODE/*/F*/,
  [Modell] as /*F*/MODELL_NAME/*/F*/,
  [Modellbezeichnung] as /*F*/MODELL_BEZEICHNUNG/*/F*/,
  [Modelljahr] as /*F*/MODELL_JAHR/*/F*/,
  [Trim Level] as /*F*/AUSSTATTUNG_VARIANTE/*/F*/,
  [Kraftstoffart] as /*F*/KRAFTSTOFFART/*/F*/,
  [Motorisierung] as /*F*/MOTORISIERUNG/*/F*/,
  [Getriebe] as /*F*/GETRIEBE/*/F*/,
  [Ausstattung] as /*F*/AUSSTATTUNG/*/F*/,
  [Farbe] as /*F*/FARBE_NAME_AUSSEN/*/F*/,
  [Interieur] as /*F*/FARBE_NAME_INNEN/*/F*/,
  [Produktionsdatum] as /*F*/PRODUKTION_DATUM/*/F*/,
  [VIN] as /*F*/FGN/*/F*/,
  [Bestellnummer] as /*F*/BESTELLUNG_NUMMER/*/F*/,   
  [Bestellt am] as /*F*/BESTELLUNG_DATUM/*/F*/,
  [Order Type] as /*F*/AUFTRAGSART/*/F*/,
  [Status der Bestellung] as /*F*/STATUS/*/F*/,
  [Status vom] as /*F*/STATUS_DATUM_VON/*/F*/,
  [Allokation am] as /*F*/ALLOKATION_DATUM/*/F*/,
  [Wunschlieferdatum] as /*F*/WUNSCH_LIEFER_DATUM/*/F*/,
  case when [Faktura-Händler] is not null 
            or (select sum(Menge) 
                from [imp].[Fahrzeughistorie] h 
			    where h.Bestellnummer = e.Bestellnummer 
			          and h.[Key Factor] = 'KF210') = 1 
	   then convert(bit,0) 
	   else convert(bit,1) 
  end as /*F*/IST_STORNIERT/*/F*/,
  [Auftrag Storniert am] as /*F*/BESTELLUNG_STORNO_DATUM/*/F*/, -- Date when the order (Bestellung) was cancelled 
  [Ankunft Importeur am] as /*F*/ANKUNFT_IMPORTEUR_DATUM/*/F*/,
  [Ankunft Händler am] as /*F*/ANKUNFT_HAENDLER_DATUM/*/F*/,
  [Rechnungsnummer] as /*F*/RECHNUNG_NUMMER/*/F*/,
  [Fakturdatum] as /*F*/FAKTURA_DATUM/*/F*/,     
  [HEP] as /*F*/HEP/*/F*/,
  [UPE] as /*F*/UPE/*/F*/,
  [Rechnung Storniert am] as /*F*/FAKTURA_STORNO_DATUM/*/F*/, -- Date when the invoice (Faktura) was cancelled
  [Rücknahme am] as /*F*/KFZ_RUECKNAHME_DATUM/*/F*/, -- Date when the car was returned back to the importer (e.g. at dealers that cancelled their contract)
  [Kundenvertragsdatum] as /*F*/KUNDENVERTRAG_DATUM/*/F*/,
  [Kundenvertrag erfasst am] as /*F*/KUNDENVERTRAG_ERFASSUNG_DATUM/*/F*/,
  [Vertragsart] as /*F*/KUNDENVERTRAG_ART/*/F*/,
  [1st_REGI_DATE] as /*F*/ZULASSUNG_DATUM/*/F*/,
  [1st_REGI_SYSTEM_DATE] as /*F*/ZULASSUNG_ERFASSUNG_DATUM/*/F*/,
  [1st_REGI_TYPE_CODE] as /*F*/ZULASSUNG_VERKAUFSTYP_CODE/*/F*/,
  [1st_REGI_TYPE_DESC] as /*F*/ZULASSUNG_VERKAUFSTYP_NAME/*/F*/,
  [Kennzeichen] as /*F*/KFZ_KENNZEICHEN/*/F*/,
  [Verkäufer ID] as /*F*/VERKAEUFER_ID/*/F*/,
  [Verkäufer Name] as /*F*/VERKAEUFER_NAME/*/F*/,
  [Endkunde] as /*F*/ENDKUNDE_NAME/*/F*/,
  [Großkundennummer] as /*F*/GROSSKUNDE_NUMMER/*/F*/,
  [2nd_REGI_DATE] as /*F*/ENDKUNDE_ZULASSUNG_DATUM/*/F*/,
  [2nd_REGI_SYSTEM_DATE] as /*F*/ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM/*/F*/,
  [2nd_REGI_TYPE_CODE] as /*F*/ENDKUNDE_ZULASSUNG_VERKAUFSTYP_CODE/*/F*/,
  [2nd_REGI_TYPE_DESC] as /*F*/ENDKUNDE_ZULASSUNG_VERKAUFSTYP_NAME/*/F*/,
  (select MAX(Datum)
   from [imp].[Fahrzeughistorie] h 
   where h.Bestellnummer = e.Bestellnummer ) as /*F*/DWH_MAX_FAHRZEUGHISTORIE_DATUM/*/F*/,  
  /*F*/DATE_INS/*/F*/,
  /*F*/DATE_UPD/*/F*/,
  /*F*/DATE_DEL/*/F*/,
  /*F*/DATE_CHG/*/F*/,
  [Planned Reg. Date VIN] as /*F*/PLANNED_REG_DATE_VIN/*/F*/,
[Planned Reg. Type VIN] as /*F*/PLANNED_REG_TYPE_VIN/*/F*/,
[Planned Reg ASAP Flag VIN] as /*F*/PLANNED_REG_ASAP_FLAG_VIN/*/F*/,
[Planned Reg. Date Order] as /*F*/PLANNED_REG_DATE_ORDER/*/F*/,
[Planned Reg. Type Order] as /*F*/PLANNED_REG_TYPE_ORDER/*/F*/,
[Planned Reg ASAP Flag Order] as /*F*/PLANNED_REG_ASAP_FLAG_ORDER/*/F*/,
[Requested Delivery Date] as /*F*/REQUESTED_DELIVERY_DATE/*/F*/,
[Vehicle Location Description] as /*F*/VEHICLE_LOCATION_DESCRIPTION/*/F*/,
[Primary Status] as /*F*/PRIMARY_STATUS/*/F*/,
[Primary Status Description] as /*F*/PRIMARY_STATUS_DESCRIPTION/*/F*/,
[Secondary Status] as /*F*/SECONDARY_STATUS/*/F*/,
[Secondary Status Description] as /*F*/SECONDARY_STATUS_DESCRIPTION/*/F*/,
[ETA Date] as /*F*/ETA_DATE/*/F*/,
[Production Status] as /*F*/PRODUCTION_STATUS/*/F*/,
[Ext. Color Code] as /*F*/EXT_COLOR_CODE/*/F*/,
[Int. Color Code] as /*F*/INT_COLOR_CODE/*/F*/
from [imp].[BESTELLUNGEN_TOTAL] e
GO