/*
  Updates duel comeptition

  (c) 2014 Baader Computer, Jiri Pergl
*/

update dsc_competition set evaluation_start_date = to_date('2014-11-27 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), display_start_date = to_date('2014-11-27 00:00:00', 'yyyy-mm-dd hh24:mi:ss') where competition_id = 22;
update dsc_sales_competition set salesman_reg_start_date = to_date('2014-11-27 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), salesman_reg_end_date = to_date('2015-01-25 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where competition_id = 22;
update dsc_salesman_group_def set top_salesmen_count = 5 where sale_evaluation_group_id in (22001, 22002);

commit;
