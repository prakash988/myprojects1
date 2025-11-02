create VIEW [dbo].[V_BD_MEINE_FAHRZEUGE]
AS /*select_statement*/
select 
  b./*F*/ID_BESTELLUNG/*/F*/,
  r_akt.NAME/*F*/REGION_NAME/*/F*/, 
  d_akt.CODE/*F*/DISTRIKT_CODE/*/F*/, 
  hh_akt.NUMMER as /*F*/HAUPT_HAENDLER_NUMMER/*/F*/,                 
  hh_akt.NAME_1 as /*F*/HAUPT_HAENDLER_NAME/*/F*/,       
  h_akt.NUMMER as /*F*/HAENDLER_NUMMER/*/F*/, 
  h_akt.NAME_1 as /*F*/HAENDLER_NAME/*/F*/,       
  b./*F*/FGN/*/F*/,
  b./*F*/BESTELLUNG_NUMMER/*/F*/,
  convert(nvarchar(100), 'KONA') /*F*/MODELL_GRUPPE_NAME/*/F*/,         -- TODO create field or calculate
  convert(nvarchar(100), 'KONA Hybrid') /*F*/MODELL_NAME/*/F*/,         -- TODO create field or calculate
  b./*F*/MODELL_BEZEICHNUNG/*/F*/,
  convert(nvarchar(100), 'J9') /*F*/MODELL_CODE/*/F*/,
  b./*F*/FSC_CODE/*/F*/,
  2019 /*F*/MODELL_JAHR/*/F*/,  -- TODO create field or calculate
  convert(nvarchar(100), 'PREMIUM') /*F*/AUSSTATTUNG_VARIANTE/*/F*/,
  convert(nvarchar(100), 'Tangerine Comet / Phantom Blac') /*F*/FARBE_NAME_AUSSEN/*/F*/,
  convert(nvarchar(100), 'Black') /*F*/FARBE_NAME_INNEN/*/F*/,
  convert(nvarchar(100), 'Benzin') /*F*/KRAFTSTOFFART/*/F*/,
  convert(nvarchar(100), '2.2 CRDi') /*F*/MOTORISIERUNG/*/F*/,
  convert(nvarchar(100), '6 Gang A/T 4WD') /*F*/GETRIEBE/*/F*/,
  convert(nvarchar(255), 'Sicherheits-Paket, Sitz-Komfort-Paket, Park-Paket, Panoramadach') /*F*/AUSSTATTUNG/*/F*/,
  convert(nvarchar(100), 'Dealer Stock Order') /*F*/AUFTRAGSART/*/F*/,
  convert(char(1), 'B') as /*F*/PHASE_BESTELLUNG/*/F*/,      -- TODO Bestellt, Fakturiert, Zugelassen, Storniert
  convert(nvarchar(30), 'Ankunft Händler') as /*F*/STATUS/*/F*/,
  BESTELLUNG_DATUM /*F*/STATUS_DATUM_VON/*/F*/,     -- TODO create a new field
  b./*F*/BESTELLUNG_DATUM/*/F*/,
  h_best.NUMMER /*F*/HAENDLER_NUMMER_ALS_BESTELLUNG/*/F*/,
  h_best.NAME_1 /*F*/HAENDLER_NAME_ALS_BESTELLUNG/*/F*/,
  BESTELLUNG_DATUM /*F*/ALLOKATION_DATUM/*/F*/,     -- TODO create a new field
  case when b.BESTELLUNG_STORNO_DATUM is not null 
       then convert(bit, 1) 
       else convert(bit, 0) 
    end as /*F*/IST_BESTELLUNG_STORNIERT/*/F*/,       -- TODO store the value in IST_STORNIERT
  b./*F*/BESTELLUNG_STORNO_DATUM/*/F*/,
  b./*F*/PRODUKTION_DATUM/*/F*/,
  BESTELLUNG_DATUM /*F*/ANKUNFT_IMPORTEUR_DATUM/*/F*/,   -- TODO create a new field
  BESTELLUNG_DATUM /*F*/ANKUNFT_HAENDLER_DATUM/*/F*/,    -- TODO create a new field
  b./*F*/FAKTURA_DATUM/*/F*/,
  convert (Numeric(10,0), 123) /*F*/STANDTAGE_SEIT_FAKTURA/*/F*/,                     -- TODO implement
  convert(nvarchar(20), '<= 90 Tage') /*F*/STANDTAGE_KLASSE_SEIT_FAKTURA/*/F*/,       -- TODO implement
  h_fakt.NUMMER /*F*/HAENDLER_NUMMER_ALS_FAKTURA/*/F*/,
  h_fakt.NAME_1 /*F*/HAENDLER_NAME_ALS_FAKTURA/*/F*/,
  convert(varchar(20), '9100869435b') /*F*/RECHNUNG_NUMMER/*/F*/,
  convert (Numeric(12,2), 12345.67) /*F*/UPE/*/F*/,
  convert (Numeric(12,2), 10123.45) /*F*/HEP/*/F*/,
  case when b.FAKTURA_STORNO_DATUM is not null or b.KFZ_RUECKNAHME_DATUM is not null
       then convert(bit, 1) 
       else convert(bit, 0) 
    end as /*F*/IST_FAKTURA_STORNIERT_ODER_RUECKNAHME/*/F*/,       -- TODO store the value in IST_STORNIERT
  b./*F*/FAKTURA_STORNO_DATUM/*/F*/,
  b./*F*/KFZ_RUECKNAHME_DATUM/*/F*/,
  BESTELLUNG_DATUM /*F*/KUNDENVERTRAG_DATUM/*/F*/,             -- TODO create a new field
  BESTELLUNG_DATUM /*F*/KUNDENVERTRAG_ERFASSUNG_DATUM/*/F*/,    -- TODO create a new field
  b./*F*/ZULASSUNG_DATUM/*/F*/,
  b./*F*/ZULASSUNG_ERFASSUNG_DATUM/*/F*/,
  h_zul.NUMMER /*F*/HAENDLER_NUMMER_ALS_ZULASSUNG/*/F*/,
  h_zul.NAME_1 /*F*/HAENDLER_NAME_ALS_ZULASSUNG/*/F*/,
  b.ZULASSUNG_TYP_CODE /*F*/VERKAUFSTYP_CODE/*/F*/,             -- TODO rename the field
  convert(nvarchar(30), 'Endkundenverkauf privat')  /*F*/VERKAUFSTYP_NAME/*/F*/,
  convert(varchar(20), 'B-BG 145') /*F*/KFZ_KENNZEICHEN/*/F*/,
  convert(nvarchar(100), 'Müller, Max') /*F*/KUNDE_NAME/*/F*/,
  convert(varchar(20), '3821082') /*F*/GROSSKUNDE_NUMMER/*/F*/,
  b.VFW_ENDKUNDE_ZULASSUNG_DATUM /*F*/ENDKUNDE_ZULASSUNG_DATUM/*/F*/,
  b.VFW_ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM /*F*/ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM/*/F*/,
  b.VFW_ENDKUNDE_ZULASSUNG_TYP_CODE /*F*/ENDKUNDE_VERKAUFSTYP_CODE/*/F*/,
  convert(nvarchar(30), 'Endkundenverkauf privat') /*F*/ENDKUNDE_VERKAUFSTYP_NAME/*/F*/,
  convert (Numeric(10,0), 123) /*F*/ALTER_SEIT_HAENDLER_ZULASSUNG/*/F*/,                    -- TODO implement
  convert(nvarchar(20), '<= 90 Tage') /*F*/ALTER_KLASSE_SEIT_HAENDLER_ZULASSUNG/*/F*/,       -- TODO implement
  convert (Numeric(10,0), 123) /*F*/STANDTAGE_SEIT_HAENDLER_ANKUNFT/*/F*/     -- TODO implement
from BESTELLUNG b
  left outer join HAENDLER h_akt on (h_akt.ID_HAENDLER = b.ID_HAENDLER_ALS_BESTELLUNG)    -- TODO AKT INSTEAD OF BEST
  left outer join DISTRIKT d_akt on (d_akt.ID_DISTRIKT = h_akt.ID_DISTRIKT) 
  left outer join REGION r_akt on (r_akt.ID_REGION = d_akt.ID_REGION) 
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg_akt on (hihg_akt.ID_HAENDLER = h_akt.ID_HAENDLER and hihg_akt.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh_akt on (hh_akt.ID_HAENDLER = hihg_akt.ID_HAENDLER_ALS_HAUPT_STATISTIK) 
  left outer join HAENDLER h_best on (h_best.ID_HAENDLER = b.ID_HAENDLER_ALS_BESTELLUNG)
  left outer join HAENDLER h_fakt on (h_best.ID_HAENDLER = b.ID_HAENDLER_ALS_FAKTURA)
  left outer join HAENDLER h_zul on (h_zul.ID_HAENDLER = b.ID_HAENDLER_ALS_ZULASSUNG)

GO


