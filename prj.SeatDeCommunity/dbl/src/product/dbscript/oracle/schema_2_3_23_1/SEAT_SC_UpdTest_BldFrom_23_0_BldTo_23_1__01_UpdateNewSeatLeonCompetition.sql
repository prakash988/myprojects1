/*
  This script update the NEW SEAT LEON competition definition for the test purposes

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION
set DISPLAY_START_DATE = to_date('2012-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 9;


update DSC_SALES_COMPETITION 
set 
  SALE_REGISTRATION_START_DATE = to_date('2012-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_START_DATE = to_date('2012-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SALESMAN_REG_START_DATE = to_date('2012-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 9;


commit;

