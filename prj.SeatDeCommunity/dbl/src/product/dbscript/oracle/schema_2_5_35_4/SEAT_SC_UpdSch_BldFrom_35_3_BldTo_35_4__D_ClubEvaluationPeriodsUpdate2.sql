/*
  This script update evaluation periods

  (c) 2023 Baader Computer, Simon Kohout
*/

update DSC_SALE_EVALUATION_PERIOD set SALE_REGISTRATION_END_DATE= to_date('2024-01-10 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),SELLING_END_DATE= to_date('2023-02-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID in (6100101,6100201,6200101,6200201);

update DSC_SALE_EVALUATION_PERIOD set SALE_REGISTRATION_START_DATE= to_date('2023-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),SELLING_START_DATE= to_date('2023-02-08 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID in (6100102,6100202,6200102,6200202);

commit;