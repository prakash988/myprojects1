/*
  Updates slot machine  (for testing)

  (c) 2017 Baader Computer, Simon Kohout
*/

update dsc_lottery_period set valid_since=to_date('2017-11-28 00:00:00', 'yyyy-mm-dd hh24:mi:ss') where lottery_period_id=402;


commit;