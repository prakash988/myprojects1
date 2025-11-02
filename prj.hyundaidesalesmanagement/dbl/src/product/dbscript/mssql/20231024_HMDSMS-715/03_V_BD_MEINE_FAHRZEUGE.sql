ALTER VIEW [dbo].[V_BD_MEINE_FAHRZEUGE]
AS /*select_statement*/
select 
  b./*F*/ID_BESTELLUNG/*/F*/,
  b./*F*/ID_HAENDLER_ALS_AKTUELL/*/F*/,
  r_akt.NAME as /*F*/REGION_NAME/*/F*/, 
  d_akt.CODE as /*F*/DISTRIKT_CODE/*/F*/,
  -- ID_HAENDLER_ALS_AKTUELL is filled only at the produced cars (= cars with FGN)
  -- That is why we calculate the following 5 fields to be able to show and to count
  -- also cars that have not been produced yet.          
  case when h_akt.ID_HAENDLER is not null 
       then h_akt.ID_HAENDLER
       when h_akt.ID_HAENDLER is null and b.FGN is null
       then h_best.ID_HAENDLER
       else null
  end as /*F*/ID_HAENDLER/*/F*/,         
  case when h_akt.ID_HAENDLER is not null 
       then hh_akt.NUMMER
       when h_akt.ID_HAENDLER is null and b.FGN is null
       then hh_best.NUMMER
       else null
  end as /*F*/HAUPT_HAENDLER_NUMMER/*/F*/,                 
  case when h_akt.ID_HAENDLER is not null 
       then hh_akt.NAME_1
       when h_akt.ID_HAENDLER is null and b.FGN is null
       then hh_best.NAME_1
       else null
  end as /*F*/HAUPT_HAENDLER_NAME/*/F*/,
  case when h_akt.ID_HAENDLER is not null 
       then hhp_akt.NUMMER
       when h_akt.ID_HAENDLER is null and b.FGN is null
       then hhp_best.NUMMER
       else null
  end as /*F*/HAUPT_POOLING_HAENDLER_NUMMER/*/F*/,                 
  case when h_akt.ID_HAENDLER is not null 
       then hhp_akt.NAME_1
       when h_akt.ID_HAENDLER is null and b.FGN is null
       then hhp_best.NAME_1
       else null
  end as /*F*/HAUPT_POOLING_HAENDLER_NAME/*/F*/,
  case when h_akt.ID_HAENDLER is not null 
       then h_akt.NUMMER
       when h_akt.ID_HAENDLER is null and b.FGN is null
       then h_best.NUMMER
       else null
  end as /*F*/HAENDLER_NUMMER/*/F*/, 
  case when h_akt.ID_HAENDLER is not null 
       then h_akt.NAME_1 
       when h_akt.ID_HAENDLER is null and b.FGN is null
       then h_best.NAME_1
       else null
  end as /*F*/HAENDLER_NAME/*/F*/,              
  b./*F*/FGN/*/F*/,
  b./*F*/BESTELLUNG_NUMMER/*/F*/,
  b./*F*/MODELL_GRUPPE_NAME/*/F*/,         
  b./*F*/MODELL_NAME/*/F*/,         -- TODO create field or calculate
  b./*F*/MODELL_BEZEICHNUNG/*/F*/,
  b./*F*/MODELL_CODE/*/F*/,
  b./*F*/FSC_CODE/*/F*/,
  b./*F*/MODELL_JAHR/*/F*/, 
  b./*F*/AUSSTATTUNG_VARIANTE/*/F*/,
  b./*F*/FARBE_NAME_AUSSEN/*/F*/,
  b./*F*/FARBE_NAME_INNEN/*/F*/,
  b./*F*/KRAFTSTOFFART/*/F*/,
  b./*F*/MOTORISIERUNG/*/F*/,
  b./*F*/GETRIEBE/*/F*/,
  b./*F*/AUSSTATTUNG/*/F*/,
  b./*F*/AUFTRAGSART/*/F*/,
  case when (b.BESTELLUNG_STORNO_DATUM is not null) 
            -- The last not canceled, not produced Bestellung comes from 12.4.2018.
            -- It is a temporary solution before we get Storno info also for old Bestellungen.
            or (b.BESTELLUNG_DATUM < '2018-04-12' and b.FAKTURA_DATUM is null and b.PRODUKTION_DATUM is null) then convert(char(1), 'S') -- Storniert
       when ZULASSUNG_DATUM is not null and ID_HAENDLER_ALS_ZULASSUNG is not null then convert(char(1), 'Z') -- Zugelassen
       when FAKTURA_DATUM is not null and FAKTURA_STORNO_DATUM is null and KFZ_RUECKNAHME_DATUM is null then convert(char(1), 'F') -- Fakturiert
       else convert(char(1), 'B') -- Bestellt
  end as /*F*/PHASE_BESTELLUNG/*/F*/,      
  b./*F*/STATUS/*/F*/,
  b./*F*/STATUS_DATUM_VON/*/F*/,     
  b./*F*/BESTELLUNG_DATUM/*/F*/,
  h_best.NUMMER /*F*/HAENDLER_NUMMER_ALS_BESTELLUNG/*/F*/,
  h_best.NAME_1 /*F*/HAENDLER_NAME_ALS_BESTELLUNG/*/F*/,
  b./*F*/ALLOKATION_DATUM/*/F*/,     -- TODO create a new field
  case when (b.BESTELLUNG_STORNO_DATUM is not null) 
            -- The last not canceled, not produced Bestellung comes from 12.4.2018.
            -- It is a temporary solution before we get Storno info also for old Bestellungen.
            or (b.BESTELLUNG_DATUM < '2018-04-12' and b.FAKTURA_DATUM is null and b.PRODUKTION_DATUM is null) 
       then convert(bit, 1) 
       else convert(bit, 0) 
  end as /*F*/IST_BESTELLUNG_STORNIERT/*/F*/,       -- TODO store the value in IST_STORNIERT
  b./*F*/BESTELLUNG_STORNO_DATUM/*/F*/,
  b./*F*/PRODUKTION_DATUM/*/F*/,
  b./*F*/ANKUNFT_IMPORTEUR_DATUM/*/F*/,   
  b./*F*/ANKUNFT_HAENDLER_DATUM/*/F*/,    
  b./*F*/FAKTURA_DATUM/*/F*/,
  case when FAKTURA_DATUM is null then null
       else DATEDIFF (day, FAKTURA_DATUM, coalesce(ZULASSUNG_DATUM, getdate()))
  end as /*F*/STANDTAGE_SEIT_FAKTURA/*/F*/,                     
  case when FAKTURA_DATUM is null then null
       when DATEDIFF (day, FAKTURA_DATUM, coalesce(ZULASSUNG_DATUM, getdate())) <= 90 then '<= 90 Tage'
       when DATEDIFF (day, FAKTURA_DATUM, coalesce(ZULASSUNG_DATUM, getdate())) <= 180 then '91-180 Tage'
       else '> 180 Tage'
  end as /*F*/STANDTAGE_KLASSE_SEIT_FAKTURA/*/F*/,       -- TODO return enum
  h_fakt.NUMMER as /*F*/HAENDLER_NUMMER_ALS_FAKTURA/*/F*/,
  h_fakt.NAME_1 as /*F*/HAENDLER_NAME_ALS_FAKTURA/*/F*/,
  b./*F*/RECHNUNG_NUMMER/*/F*/,
  b./*F*/UPE/*/F*/,
  b./*F*/HEP/*/F*/,
  case when b.FAKTURA_STORNO_DATUM is not null or b.KFZ_RUECKNAHME_DATUM is not null
       then convert(bit, 1) 
       else convert(bit, 0) 
    end as /*F*/IST_FAKTURA_STORNIERT_ODER_RUECKNAHME/*/F*/,       -- TODO store the value in IST_STORNIERT
  b./*F*/FAKTURA_STORNO_DATUM/*/F*/,
  b./*F*/KFZ_RUECKNAHME_DATUM/*/F*/,
  b./*F*/KUNDENVERTRAG_DATUM/*/F*/,             
  b./*F*/KUNDENVERTRAG_ERFASSUNG_DATUM/*/F*/,    
  b./*F*/ZULASSUNG_DATUM/*/F*/,
  b./*F*/ZULASSUNG_ERFASSUNG_DATUM/*/F*/,
  h_zul.NUMMER as /*F*/HAENDLER_NUMMER_ALS_ZULASSUNG/*/F*/,
  h_zul.NAME_1 as /*F*/HAENDLER_NAME_ALS_ZULASSUNG/*/F*/,
  b.ZULASSUNG_VERKAUFSTYP_CODE as /*F*/VERKAUFSTYP_CODE/*/F*/,             -- TODO rename the field
  b.ZULASSUNG_VERKAUFSTYP_NAME as /*F*/VERKAUFSTYP_NAME/*/F*/,             -- TODO rename the field
  b./*F*/KFZ_KENNZEICHEN/*/F*/,
  b./*F*/ENDKUNDE_NAME/*/F*/,
  b./*F*/GROSSKUNDE_NUMMER/*/F*/,
  b.ENDKUNDE_ZULASSUNG_DATUM /*F*/ENDKUNDE_ZULASSUNG_DATUM/*/F*/,
  b.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM /*F*/ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM/*/F*/,
  b.ENDKUNDE_ZULASSUNG_VERKAUFSTYP_CODE /*F*/ENDKUNDE_VERKAUFSTYP_CODE/*/F*/,              -- TODO rename the field
  b.ENDKUNDE_ZULASSUNG_VERKAUFSTYP_NAME /*F*/ENDKUNDE_VERKAUFSTYP_NAME/*/F*/,              -- TODO rename the field
  case when (b.ZULASSUNG_DATUM is null) or (b.ZULASSUNG_VERKAUFSTYP_CODE not in ('A2', 'A3', 'A4', 'A5')) then null
       else DATEDIFF (day, ZULASSUNG_DATUM, coalesce(ENDKUNDE_ZULASSUNG_DATUM, getdate()))
  end as /*F*/ALTER_SEIT_HAENDLER_ZULASSUNG/*/F*/, 
  case when (b.ZULASSUNG_DATUM is null) or (b.ZULASSUNG_VERKAUFSTYP_CODE not in ('A2', 'A3', 'A4', 'A5')) then null
       when DATEDIFF (day, ZULASSUNG_DATUM, coalesce(ENDKUNDE_ZULASSUNG_DATUM, getdate())) <= 90 then '<= 90 Tage'
       when DATEDIFF (day, ZULASSUNG_DATUM, coalesce(ENDKUNDE_ZULASSUNG_DATUM, getdate())) <= 180 then '91-180 Tage'
       else '> 180 Tage'
  end as /*F*/ALTER_KLASSE_SEIT_HAENDLER_ZULASSUNG/*/F*/,       
  case when ANKUNFT_HAENDLER_DATUM is null then null
       else DATEDIFF (day, ANKUNFT_HAENDLER_DATUM, coalesce(ENDKUNDE_ZULASSUNG_DATUM, getdate()))
  end as /*F*/STANDTAGE_SEIT_HAENDLER_ANKUNFT/*/F*/,     -- TODO implement
  b./*F*/WUNSCH_LIEFER_DATUM/*/F*/,
  b./*F*/KUNDENVERTRAG_ART/*/F*/, 
  b./*F*/VERKAEUFER_ID/*/F*/, 
  b./*F*/VERKAEUFER_NAME/*/F*/,
  case when h_akt.ID_HAENDLER is not null 
       then hh_akt.ID_HAENDLER
       when h_akt.ID_HAENDLER is null and b.FGN is null
       then hh_best.ID_HAENDLER
       else null
  end as /*F*/ID_HAUPT_HAENDLER/*/F*/,
  r_akt./*F*/ID_REGION/*/F*/,
  d_akt./*F*/ID_DISTRIKT/*/F*/,
  b./*F*/BLUELINK_STATUS/*/F*/,
  b./*F*/BANKNAME/*/F*/,
  b./*F*/PLANNED_REG_DATE_VIN/*/F*/,
b./*F*/PLANNED_REG_TYPE_VIN/*/F*/,
b./*F*/PLANNED_REG_ASAP_FLAG_VIN/*/F*/,
b./*F*/PLANNED_REG_DATE_ORDER/*/F*/,
b./*F*/PLANNED_REG_TYPE_ORDER/*/F*/,
b./*F*/PLANNED_REG_ASAP_FLAG_ORDER/*/F*/,
b./*F*/REQUESTED_DELIVERY_DATE/*/F*/,
b./*F*/VEHICLE_LOCATION_DESCRIPTION/*/F*/,
b./*F*/PRIMARY_STATUS/*/F*/,
b./*F*/PRIMARY_STATUS_DESCRIPTION/*/F*/,
b./*F*/SECONDARY_STATUS/*/F*/,
b./*F*/SECONDARY_STATUS_DESCRIPTION/*/F*/,
b./*F*/ETA_DATE/*/F*/,
b./*F*/PRODUCTION_STATUS/*/F*/,
b./*F*/EXT_COLOR_CODE/*/F*/,
b./*F*/INT_COLOR_CODE/*/F*/

from BESTELLUNG b
  left outer join HAENDLER h_akt on (h_akt.ID_HAENDLER = b.ID_HAENDLER_ALS_AKTUELL)    -- TODO AKT INSTEAD OF BEST
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg_akt on (hihg_akt.ID_HAENDLER = h_akt.ID_HAENDLER and hihg_akt.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh_akt on (hh_akt.ID_HAENDLER = hihg_akt.ID_HAENDLER_ALS_HAUPT_STATISTIK)
  left outer join HAENDLER hhp_akt on (hhp_akt.ID_HAENDLER = hihg_akt.ID_HAENDLER_ALS_HAUPT_POOLING) 
  left outer join HAENDLER h_best on (h_best.ID_HAENDLER = b.ID_HAENDLER_ALS_BESTELLUNG)
  left outer join HAENDLER_IN_HAENDLER_GRUPPE hihg_best on (hihg_best.ID_HAENDLER = h_best.ID_HAENDLER and hihg_best.JAHR = YEAR(GETDATE()))
  left outer join HAENDLER hh_best on (hh_best.ID_HAENDLER = hihg_best.ID_HAENDLER_ALS_HAUPT_STATISTIK) 
  left outer join HAENDLER hhp_best on (hhp_best.ID_HAENDLER = hihg_best.ID_HAENDLER_ALS_HAUPT_POOLING) 
  left outer join HAENDLER h_fakt on (h_fakt.ID_HAENDLER = b.ID_HAENDLER_ALS_FAKTURA)
  left outer join HAENDLER h_zul on (h_zul.ID_HAENDLER = b.ID_HAENDLER_ALS_ZULASSUNG)
  left outer join DISTRIKT d_akt on (d_akt.ID_DISTRIKT = case when h_akt.ID_HAENDLER is not null 
                                                              then h_akt.ID_DISTRIKT
                                                              when h_akt.ID_HAENDLER is null and b.FGN is null
                                                              then h_best.ID_DISTRIKT
                                                              else null
                                                         end) 
  left outer join REGION r_akt on (r_akt.ID_REGION = d_akt.ID_REGION)  
GO