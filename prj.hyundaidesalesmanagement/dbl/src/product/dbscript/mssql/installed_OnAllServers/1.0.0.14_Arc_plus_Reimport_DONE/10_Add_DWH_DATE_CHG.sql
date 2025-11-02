-- This script adds the field DWH_DATE_CHG into our 4 tables.
-- 24.4.2019


alter table BESTELLUNG
add DWH_DATE_CHG Datetime NULL;

alter table HAENDLER
add DWH_DATE_CHG Datetime NULL;

alter table HAENDLER_MVZ
add DWH_DATE_CHG Datetime NULL;

alter table MODELL_MATRIX
add DWH_DATE_CHG Datetime NULL;


-- sp_help MODELL_MATRIX