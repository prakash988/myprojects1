
update dsc_competition set display_end_date = to_date('2014-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), evaluation_end_date = to_date('2014-08-01 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where competition_id = 20;
update dsc_sales_competition set salesman_reg_end_date = to_date('2014-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), sale_registration_end_date =  to_date('2014-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), selling_end_date = to_date('2014-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where competition_id = 20;
update dsc_sale_evaluation_period set sale_registration_end_date = to_date('2014-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), selling_end_date = to_date('2014-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where sale_evaluation_group_id in(20001, 20002);
update dsc_trophy_se_group set trophy_evaluation_end_date = to_date('2014-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), sale_registration_end_date = to_date('2014-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where sale_evaluation_group_id in(20001, 20002);

commit;