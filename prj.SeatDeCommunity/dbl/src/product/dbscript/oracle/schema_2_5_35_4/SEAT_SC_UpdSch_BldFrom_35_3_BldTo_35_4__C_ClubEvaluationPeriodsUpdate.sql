/*
  This script update evaluation periods

  (c) 2023 Baader Computer, Simon Kohout
*/
/*CUPRA CLUB */

update DSC_SALE_EVALUATION_PERIOD set SALE_REGISTRATION_END_DATE= to_date('2023-02-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID=6100101;

update DSC_SALE_EVALUATION_PERIOD set SALE_REGISTRATION_END_DATE= to_date('2023-02-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID=6100201;

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  MAX_SALE_REGISTRATION_DELAY
)
values (
 6100102,
 61001,
 to_date('2023-02-08 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2024-01-10 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2023-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2023-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 40
 );
 
 insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  MAX_SALE_REGISTRATION_DELAY
)
values (
 6100202,
 61002,
 to_date('2023-02-08 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2024-01-10 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2023-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2023-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 40
 );


/*SEAT CLUB */

update DSC_SALE_EVALUATION_PERIOD set SALE_REGISTRATION_END_DATE= to_date('2023-02-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID=6200101;

update DSC_SALE_EVALUATION_PERIOD set SALE_REGISTRATION_END_DATE= to_date('2023-02-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID=6200201;

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  MAX_SALE_REGISTRATION_DELAY
)
values (
 6200102,
 62001,
 to_date('2023-02-08 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2024-01-10 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2023-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2023-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 40
 );
 
 insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  MAX_SALE_REGISTRATION_DELAY
)
values (
 6200202,
 62002,
 to_date('2023-02-08 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2024-01-10 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2023-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2023-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 40
 );

commit;