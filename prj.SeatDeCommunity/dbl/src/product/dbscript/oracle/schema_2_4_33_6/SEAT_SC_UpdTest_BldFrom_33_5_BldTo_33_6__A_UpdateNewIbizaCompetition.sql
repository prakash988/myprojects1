/*
  Updates slot machine  (for testing)

  (c) 2017 Baader Computer, Simon Kohout
*/


update dsc_competition set display_end_date=to_date('2020-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where competition_id=49;

commit;