/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

update DSC_SALES_COMPETITION
set SALESMAN_REG_START_DATE = SELLING_START_DATE,
SALESMAN_REG_END_DATE = to_date('2011-01-31', 'yyyy-mm-dd');

commit;


