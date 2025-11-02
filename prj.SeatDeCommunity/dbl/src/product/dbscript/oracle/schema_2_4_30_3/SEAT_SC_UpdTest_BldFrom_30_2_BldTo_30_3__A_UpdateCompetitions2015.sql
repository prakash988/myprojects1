/*
  Updates summer competitions 2015

  (c) 2014 Baader Computer, Roman Kunovsky
*/

/*
update dsc_competition 
set evaluation_start_date = to_date('2015-06-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), 
    display_start_date = to_date('2015-06-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id in (26, 27, 28, 30);

update dsc_sales_competition 
set SALE_REGISTRATION_START_DATE = to_date('2015-06-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-06-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    salesman_reg_start_date = to_date('2015-06-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id in (26, 27, 28, 30);

update DSC_SALE_EVALUATION_PERIOD
set SALE_REGISTRATION_START_DATE = to_date('2015-06-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SELLING_START_DATE = to_date('2015-06-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID in (26001, 26002, 27001, 27002, 28001, 28002, 30001, 30002);


commit;
*/