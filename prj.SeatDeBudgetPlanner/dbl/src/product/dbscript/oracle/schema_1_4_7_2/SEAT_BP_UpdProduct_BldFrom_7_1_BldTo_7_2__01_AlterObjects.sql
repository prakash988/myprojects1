/*
  Alter objects for productive environment

  (c) 2011 Baader Computer, Roman Kunovsky
*/

create or replace view V_ESR_DWH_ORDER_STATUS as
  select 
    MONAT as MONTH,
    JAHR as YEAR,
    CARLINE_CODE as CAR_MODEL_CODE,
    CARLINE_NAME as CAR_MODEL_NAME,
    KUNDENKATEGORIE as CUSTOMER_CATEGORY_CODE,
    AUFTRAGSSTATUS as ORDER_STATUS,
    SGW as SCHEDULED_WEEK_YEAR,
    case HDL_ZUGEORDNET
      when 'ja' then 1
      when 'nein' then 0
    end as IS_ASSIGNED_TO_DEALER,
    case VERKAUFT_UNVERKAUFT
      when 'verkauft' then 1
      when 'unverkauft' then 0
    end as IS_SOLD,
    KENNZAHL_WERT_SERIE as SERIAL_MODEL_PORTION,
    KENNZAHL_WERT_SONDER as SPECIAL_MODEL_PORTION,
    KENNZAHL_WERT_GESAMT as VALUE
  from V_DWH_BESTELLBESTAND;
/  
  
create or replace view V_ESR_DWH_STOCK_STATUS as 
  select 
    MONAT as MONTH,
    JAHR as YEAR,
    CARLINE_CODE as CAR_MODEL_CODE,
    CARLINE_NAME as CAR_MODEL_NAME,
    case KENNZAHL 
      when 'ILB' then 'I'
      when 'HLB' then 'D'
    end STOCK_TYPE,
    case HAENDLER_ZUGEORDNET
      when 'ja' then 1
      when 'nein' then 0
    end as IS_ASSIGNED_TO_DEALER,
    case VERKAUFT_UNVERKAUFT
      when 'verkauft' then 1
      when 'unverkauft' then 0
    end as IS_SOLD,
    KENNZAHL_WERT_SERIE as SERIAL_MODEL_PORTION,
    KENNZAHL_WERT_SONDER as SPECIAL_MODEL_PORTION,
    KENNZAHL_WERT_GESAMT as VALUE
  from V_DWH_LAGERBESTAND;
/