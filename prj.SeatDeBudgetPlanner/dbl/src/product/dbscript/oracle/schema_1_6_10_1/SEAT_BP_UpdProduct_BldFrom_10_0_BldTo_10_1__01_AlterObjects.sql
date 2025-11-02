/*
  Alter objects for productive environment

  (c) 2012 Baader Computer, Roman Kunovsky
*/

create or replace force view V_ESR_DWH_VOLUME_FIGURE ("MONTH", "YEAR", "CAR_MODEL_CODE", "CAR_MODEL_NAME", "CUSTOMER_CATEGORY_CODE", "DATA_SOURCE_TYPE", "SERIAL_MODEL_PORTION", "SPECIAL_MODEL_PORTION", "VALUE") as
  select
    MONAT            AS MONTH,
    JAHR             AS YEAR,
    MODELLGRUPPE     AS CAR_MODEL_CODE,
    MODELLGRUPPE_BEZ AS CAR_MODEL_NAME,
    case KUNDENKATEGORIE
      when 'UNBEKANNT' then 'UNKNOWN'
      else KUNDENKATEGORIE
    end as CUSTOMER_CATEGORY_CODE,  
    case KENNZAHL
      when 'AEI' then 'AE'
      when 'VVFW' then 'VA'
      when 'PRODUKTION' then 'PR'
      else KENNZAHL
    end as DATA_SOURCE_TYPE,
    KENNZAHL_WERT_SERIE  AS SERIAL_MODEL_PORTION,
    KENNZAHL_WERT_SONDER AS SPECIAL_MODEL_PORTION,
    KENNZAHL_WERT_GESAMT AS VALUE
  from dwh_mart_budgetplaner.volumen@dwhprod;
/

create or replace force view V_ESR_DWH_STOCK_STATUS("MONTH", "YEAR", "CAR_MODEL_CODE", "CAR_MODEL_NAME", "IS_ASSIGNED_TO_DEALER", "IS_SOLD", "STOCK_TYPE", "SERIAL_MODEL_PORTION", "SPECIAL_MODEL_PORTION", "VALUE") as
  select 
    MONAT                as MONTH,
    JAHR                 as YEAR,
    MODELLGRUPPE         as CAR_MODEL_CODE,
    MODELLGRUPPE_BEZ     as CAR_MODEL_NAME,
    HAENDLER_ZUGEORDNET  as IS_ASSIGNED_TO_DEALER,
    VERKAUFT             as IS_SOLD,
    case KENNZAHL
      when 'ILB' then 'I'
      when 'HLB' then 'D'
      else KENNZAHL
    end as STOCK_TYPE,
    KENNZAHL_WERT_SERIE  AS SERIAL_MODEL_PORTION,
    KENNZAHL_WERT_SONDER AS SPECIAL_MODEL_PORTION,
    KENNZAHL_WERT_GESAMT AS VALUE
  from dwh_mart_budgetplaner.bestand@dwhprod;
/

drop view V_DWH_VOLUMEN;
/

drop view V_DWH_LAGERBESTAND;
/