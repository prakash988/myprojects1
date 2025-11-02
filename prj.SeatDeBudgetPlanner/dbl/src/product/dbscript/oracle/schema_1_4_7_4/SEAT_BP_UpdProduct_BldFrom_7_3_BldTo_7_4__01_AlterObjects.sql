/*
  Alter objects for productive environment

  (c) 2011 Baader Computer, Roman Kunovsky
*/

CREATE OR REPLACE FORCE VIEW V_ESR_DWH_VOLUME_FIGURE 
("MONTH", "YEAR", "CAR_MODEL_CODE", "CAR_MODEL_NAME", "CUSTOMER_CATEGORY_CODE", "DATA_SOURCE_TYPE", "SERIAL_MODEL_PORTION", "SPECIAL_MODEL_PORTION", "VALUE") as
select 
  MONAT as MONTH,
  JAHR  as YEAR,
  CARLINE_CODE as CAR_MODEL_CODE,
  CARLINE_NAME as CAR_MODEL_NAME,
  trim(KUNDENKATEGORIE) as CUSTOMER_CATEGORY_CODE,
  case KENNZAHL
    when 'VFW-Abverkauf' then 'VA'
    when 'Produktion' then 'PR'
    else KENNZAHL
  end as DATA_SOURCE_TYPE,
  sum(KENNZAHL_WERT_SERIE) as SERIAL_MODEL_PORTION,
  sum(KENNZAHL_WERT_SONDER) as SPECIAL_MODEL_PORTION,
  sum(KENNZAHL_WERT_GESAMT) as VALUE
from V_DWH_VOLUMEN 
group by MONAT, JAHR, CARLINE_CODE, CARLINE_NAME, trim(KUNDENKATEGORIE), case KENNZAHL
    when 'VFW-Abverkauf' then 'VA'
    when 'Produktion' then 'PR'
    else KENNZAHL
  end;
/

create or replace view V_ESR_DWH_ORDER_STATUS as
  select 
    MONAT as MONTH,
    JAHR as YEAR,
    CARLINE_CODE as CAR_MODEL_CODE,
    CARLINE_NAME as CAR_MODEL_NAME,
    KUNDENKATEGORIE as CUSTOMER_CATEGORY_CODE,
    AUFTRAGSSTATUS as ORDER_STATUS,
    coalesce(SGW, 0) as SCHEDULED_WEEK_YEAR,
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
