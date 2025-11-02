/*
Test view V_SC_SOLD_CARS.

(c) 2009 Baader Computer, Roman Kunovsky
*/
create or replace force view V_SC_SOLD_CARS (
  COMMISSION_NUMBER, 
  COMMISSION_YEAR,
  VIN,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  CAR_LINE_NAME,
  CUSTOMER_NAME_1,
  CUSTOMER_NAME_2,
  CUSTOMER_CATEGORY,
  DEALER_NUMBER,
  SELLING_DATE,
  UPE_INVOICE,
  UPE_CATALOG
) as

select '123456', 2009, '12345678901234567', '1P1', 'Test', 'Test', 'Novák', 'Petr', 'PRIVAT', '44563', to_date('2009-05-05', 'yyyy-mm-dd'), null, 23546.54
from dual;
/

CREATE OR REPLACE SYNONYM "VSC_GS_SOLD_CARS" FOR "V_SC_SOLD_CARS";
/




