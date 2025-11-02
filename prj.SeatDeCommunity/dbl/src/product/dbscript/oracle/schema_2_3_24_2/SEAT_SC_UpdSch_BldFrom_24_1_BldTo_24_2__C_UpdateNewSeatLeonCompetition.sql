/*
  This script updates the NEW SEAT LOTTERY competition

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_SALES_COMPETITION
set SALESMAN_REG_END_DATE = to_date('2012-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 9;


commit;
