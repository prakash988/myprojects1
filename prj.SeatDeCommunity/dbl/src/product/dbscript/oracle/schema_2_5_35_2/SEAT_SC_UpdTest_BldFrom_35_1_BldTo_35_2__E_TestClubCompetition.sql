/*
  Fix test competition

  (c) 2020 Baader Computer, Simon Kohout
*/

update dsc_competition set display_end_date=to_date('2022-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),evaluation_end_date=to_date('2022-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where competition_id=56;

update DSC_SALES_COMPETITION set
                                 SALE_REGISTRATION_END_DATE=to_date('2022-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                                 SELLING_END_DATE=to_date('2022-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                                 SALESMAN_REG_END_DATE=to_date('2022-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID=56;

update DSC_SALE_EVALUATION_PERIOD set
                                      SALE_REGISTRATION_END_DATE=to_date('2022-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                                      SELLING_END_DATE=to_date('2022-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID=5600101;

update DSC_SALE_EVALUATION_PERIOD set
                                      SALE_REGISTRATION_END_DATE=to_date('2022-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                                      SELLING_END_DATE=to_date('2022-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID=5600201;


commit;