/*
Test view V_SC_DEALER_SALES_TARGET.

(c) 2009 Baader Computer, Roman Kunovsky
*/

create or replace force view V_SC_DEALER_SALES_TARGET (
  DEALER_NUMBER,
  DEALER_LONG_NAME,
  DEALER_SHORT_NAME,
  YEAR,
  ANNUAL_SALES_TARGET
) as

select '44563', 'Baader Computer', 'BC', 2009, 1500
from dual
union
select '47309', 'Amond Kladno', 'Amond', 2009, 2500
from dual;
/

CREATE OR REPLACE SYNONYM "VSC_GS_DEALER_SALES_TARGET" FOR "V_SC_DEALER_SALES_TARGET";
/




