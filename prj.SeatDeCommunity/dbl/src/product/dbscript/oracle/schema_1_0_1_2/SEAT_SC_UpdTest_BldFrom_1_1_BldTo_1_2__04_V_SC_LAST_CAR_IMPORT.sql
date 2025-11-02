/*
Test view V_SC_LAST_CAR_IMPORT.

(c) 2009 Baader Computer, Roman Kunovsky
*/

create or replace force view V_SC_LAST_CAR_IMPORT (
  LAST_IMPORT
) as

select to_date('2009-05-05 10:15:23', 'yyyy-mm-dd HH:mi:ss')
from dual;
/

CREATE OR REPLACE SYNONYM "VSC_GS_LAST_CAR_IMPORT" FOR "V_SC_LAST_CAR_IMPORT";
/




