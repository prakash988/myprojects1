/*
  Updates the customer category structure

  (c) 2017 Baader Computer, Roman Kunovsky
*/

update LCU_CC_STRUCTURE
set VALID_SINCE = to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    VALID_UNTIL = to_date('2011-01-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 1000;

update LCU_CC_STRUCTURE
set VALID_SINCE = to_date('2011-01-07 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    VALID_UNTIL = to_date('2011-04-11 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 2000;

update LCU_CC_STRUCTURE
set VALID_SINCE = to_date('2011-04-12 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    VALID_UNTIL = to_date('2011-11-26 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 3000;

update LCU_CC_STRUCTURE
set VALID_SINCE = to_date('2011-11-27 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    VALID_UNTIL = to_date('2012-01-22 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 4000;

update LCU_CC_STRUCTURE
set VALID_SINCE = to_date('2012-01-23 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    VALID_UNTIL = to_date('2014-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 5000;

update LCU_CC_STRUCTURE
set VALID_SINCE = to_date('2014-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    VALID_UNTIL = to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 6000;

update LCU_CC_STRUCTURE
set VALID_SINCE = to_date('2016-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    VALID_UNTIL = to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 7000;

update LCU_CC_STRUCTURE
set VALID_SINCE = to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    VALID_UNTIL = to_date('2040-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 8000;

commit;