/*
  This script update competition "Seat arona and ibiza challenge"

  (c) 2017 Baader Computer, Simon Kohout
*/


UPDATE DSC_COMPETITION set
EVALUATION_START_DATE=to_date('2017-09-12 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
EVALUATION_END_DATE=to_date('2017-12-11 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
WHERE COMPETITION_ID=50;

UPDATE DSC_SALES_COMPETITION set
SELLING_START_DATE=to_date('2017-09-12 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SELLING_END_DATE=to_date('2017-12-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
SALE_REGISTRATION_START_DATE=to_date('2017-09-12 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SALE_REGISTRATION_END_DATE=to_date('2017-12-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
WHERE COMPETITION_ID=50;

UPDATE DSC_SALE_EVALUATION_PERIOD set
SELLING_START_DATE=to_date('2017-09-12 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SELLING_END_DATE=to_date('2017-12-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
SALE_REGISTRATION_START_DATE=to_date('2017-09-12 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SALE_REGISTRATION_END_DATE=to_date('2017-12-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
WHERE SALE_EVALUATION_PERIOD_ID=5000101;

UPDATE DSC_SALE_EVALUATION_PERIOD set
SELLING_START_DATE=to_date('2017-09-12 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SELLING_END_DATE=to_date('2017-12-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
SALE_REGISTRATION_START_DATE=to_date('2017-09-12 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SALE_REGISTRATION_END_DATE=to_date('2017-12-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
WHERE SALE_EVALUATION_PERIOD_ID=5000201;


commit;
