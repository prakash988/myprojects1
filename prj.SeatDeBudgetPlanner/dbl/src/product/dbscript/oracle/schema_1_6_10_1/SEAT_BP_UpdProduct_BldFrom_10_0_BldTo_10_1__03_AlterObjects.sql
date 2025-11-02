/*
  Alter objects for productive environment

  (c) 2012 Baader Computer, Roman Kunovsky
*/

create or replace force view V_ESR_DWH_ORDER_STATUS("MONTH", "YEAR", "CAR_MODEL_CODE", "CAR_MODEL_NAME", "CUSTOMER_CATEGORY_CODE", "IS_ASSIGNED_TO_DEALER", "IS_SOLD", "ORDER_STATUS", "SCHEDULED_WEEK_YEAR", "SERIAL_MODEL_PORTION", "SPECIAL_MODEL_PORTION", "VALUE") as
  select 
    MONAT                as MONTH,
    JAHR                 as YEAR,
    MODELLGRUPPE         as CAR_MODEL_CODE,
    MODELLGRUPPE_BEZ     as CAR_MODEL_NAME,
    KUNDENKATEGORIE      as CUSTOMER_CATEGORY_CODE,
    HAENDLER_ZUGEORDNET  as IS_ASSIGNED_TO_DEALER,
    VERKAUFT             as IS_SOLD,
    AUFTRAGSSTATUS       as ORDER_STATUS,
    case
      when trim(SCHAUGLASWOCHE) is null then 0
      when length(trim(SCHAUGLASWOCHE)) <> 6 then 0
      else to_number(trim(SCHAUGLASWOCHE))
    end                  as SCHEDULED_WEEK_YEAR,
    KENNZAHL_WERT_SERIE  as SERIAL_MODEL_PORTION,
    KENNZAHL_WERT_SONDER as SPECIAL_MODEL_PORTION,
    KENNZAHL_WERT_GESAMT as VALUE
  from dwh_mart_budgetplaner.bestand@dwhprod
  where KENNZAHL = 'BB';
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
    sum(KENNZAHL_WERT_SERIE)  AS SERIAL_MODEL_PORTION,
    sum(KENNZAHL_WERT_SONDER) AS SPECIAL_MODEL_PORTION,
    sum(KENNZAHL_WERT_GESAMT) AS VALUE
  from dwh_mart_budgetplaner.bestand@dwhprod
  where KENNZAHL in ('ILB', 'HLB')
  group by MONAT, JAHR, MODELLGRUPPE, MODELLGRUPPE_BEZ, HAENDLER_ZUGEORDNET, VERKAUFT, 
    case KENNZAHL
      when 'ILB' then 'I'
      when 'HLB' then 'D'
      else KENNZAHL
    end;
/

drop view V_DWH_AUFTRAGSBESTAND;
/

drop view V_DWH_BESTELLBESTAND;
/

