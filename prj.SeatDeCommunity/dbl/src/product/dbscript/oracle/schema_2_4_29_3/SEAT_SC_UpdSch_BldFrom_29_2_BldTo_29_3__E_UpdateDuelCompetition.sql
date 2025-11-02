/*
 Update duel competiton

  (c) 2014 Baader Computer, Jiri Pergl
*/

update dsc_competition set evaluation_end_date = to_date('2015-04-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where competition_id = 22;
update dsc_sales_competition set sale_registration_end_date = to_date('2015-03-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), salesman_reg_end_date = to_date('2015-03-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), selling_end_date = to_date('2015-03-29 23:59:59', 'yyyy-mm-dd hh24:mi:ss')  where competition_id = 22;
update dsc_sale_evaluation_period set sale_registration_end_date = to_date('2015-03-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), selling_end_date = to_date('2015-03-29 23:59:59', 'yyyy-mm-dd hh24:mi:ss')  where sale_evaluation_period_id in(2200101, 2200201);

update dsc_duel_race set duel_match_group_number = 1 where duel_race_id in (101, 102);
update dsc_duel_race set duel_match_group_number = 2 where duel_race_id = 103;
update dsc_duel_race set duel_race_start_date = to_date('2014-12-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2014-12-28 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '52', duel_match_group_number = 2 where duel_race_id = 104;
update dsc_duel_race set duel_race_start_date = to_date('2014-12-29 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '01', duel_match_group_number = 3 where duel_race_id = 105;
update dsc_duel_race set duel_race_start_date = to_date('2015-01-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-01-11 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '02', duel_match_group_number = 3 where duel_race_id = 106;
update dsc_duel_race set duel_race_start_date = to_date('2015-01-12 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-01-18 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '03', duel_match_group_number = 4 where duel_race_id = 107;
update dsc_duel_race set duel_race_start_date = to_date('2015-01-19 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-01-25 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '04', duel_match_group_number = 4 where duel_race_id = 108;
update dsc_duel_race set duel_race_start_date = to_date('2015-02-02 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-02-08 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '06', duel_match_group_number = 5 where duel_race_id = 109;
update dsc_duel_race set duel_race_start_date = to_date('2015-02-09 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-02-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '07', duel_match_group_number = 5 where duel_race_id = 110;
update dsc_duel_race set duel_race_start_date = to_date('2015-02-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-02-22 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '08', duel_match_group_number = 6 where duel_race_id = 111;
update dsc_duel_race set duel_race_start_date = to_date('2015-02-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-03-01 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '09', duel_match_group_number = 6 where duel_race_id = 112;
update dsc_duel_race set duel_race_start_date = to_date('2015-03-02 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-03-08 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '10', duel_match_group_number = 7 where duel_race_id = 113;
update dsc_duel_race set duel_race_start_date = to_date('2015-03-09 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-03-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '11', duel_match_group_number = 7 where duel_race_id = 114;
update dsc_duel_race set duel_race_start_date = to_date('2015-03-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-03-22 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '12', duel_match_group_number = 8 where duel_race_id = 115;
update dsc_duel_race set duel_race_start_date = to_date('2015-03-23 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), duel_race_end_date = to_date('2015-03-29 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), duel_race_name = '13', duel_match_group_number = 8 where duel_race_id = 116;

commit;
