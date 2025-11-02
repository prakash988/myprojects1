/*
  This script updates new salesman competition "ENJOY2DRIVE 2014"

  (c) 2014 Baader Computer, Roman Kunovsky
*/


update DSC_COMPETITION 
set EVALUATION_START_DATE = to_date('2014-02-10 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 17;


update DSC_SALES_COMPETITION
set SALE_REGISTRATION_START_DATE = to_date('2014-02-10 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2014-02-10 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALESMAN_REG_START_DATE = to_date('2014-02-10 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 17;

update DSC_SALE_EVALUATION_PERIOD 
set SALE_REGISTRATION_START_DATE = to_date('2014-02-10 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2014-02-10 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID = 1700101;


commit;
