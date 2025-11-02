/*
  Updates trophy definition

  (c) 2019 Baader Computer, Simon Kohout
*/

update DSC_TROPHY_SE_GROUP set trophy_active_until= to_date('2020-01-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where trophy_id in(6100,6110);
commit;