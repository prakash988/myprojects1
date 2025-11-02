/*
  Generates test DWH orders status data

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update TPL_DWH_ORDER_STATUS
set SCHEDULED_WEEK_YEAR = 0
where SCHEDULED_WEEK_YEAR is null;

update TPL_DWH_ORDER_STATUS
set ORDER_STATUS = 200
where SCHEDULED_WEEK_YEAR = 0 and ORDER_STATUS in (280, 300);

commit;
/

