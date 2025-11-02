/*
  This script creates new CUPRA ATACE 2019 competition

  (c) 2018 Baader Computer, Simon Kohout
*/

update DSC_COMPETITION set
DISPLAY_START_DATE=to_date('2019-11-04 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
DISPLAY_END_DATE=to_date('2020-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
EVALUATION_START_DATE=to_date('2019-11-04 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
EVALUATION_END_DATE=to_date('2020-01-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss') 
where competition_id=55;

update DSC_SALES_COMPETITION set
SALE_REGISTRATION_START_DATE=to_date('2019-11-04 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SALE_REGISTRATION_END_DATE=to_date('2020-01-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
SELLING_START_DATE=to_date('2019-11-04 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SELLING_END_DATE=to_date('2019-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
SALESMAN_REG_START_DATE=to_date('2019-11-04 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SALESMAN_REG_END_DATE=to_date('2020-01-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID=55;


update DSC_SALE_EVALUATION_PERIOD set 
SALE_REGISTRATION_START_DATE=to_date('2019-11-04 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SALE_REGISTRATION_END_DATE=to_date('2020-01-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
SELLING_START_DATE=to_date('2019-11-04 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SELLING_END_DATE=to_date('2019-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID=5500101;

update DSC_SALE_EVALUATION_PERIOD set 
SALE_REGISTRATION_START_DATE=to_date('2019-11-04 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SALE_REGISTRATION_END_DATE=to_date('2020-01-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
SELLING_START_DATE=to_date('2019-11-04 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
SELLING_END_DATE=to_date('2019-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID=5500201;

update DSC_SALESMAN_GROUP_DEF set TOP_SALESMEN_COUNT=4 where SALESMAN_GROUP_DEF_ID in (550011,550012,550013,550014,550021);

commit;
