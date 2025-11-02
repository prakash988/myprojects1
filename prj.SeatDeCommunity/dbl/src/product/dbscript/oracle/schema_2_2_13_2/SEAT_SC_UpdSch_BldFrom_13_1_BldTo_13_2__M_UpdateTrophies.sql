/*
  New trophy definition

  (c) 2011 Baader Computer, Roman Kunovsky
*/


update DSC_TROPHY_SE_GROUP
set TROPHY_EVALUATION_END_DATE = to_date('2011-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where (TROPHY_ID = 200) and (SALE_EVALUATION_GROUP_ID in (1001, 1002));

update DSC_TROPHY_SE_GROUP
set TROPHY_EVALUATION_START_DATE = to_date('2011-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where (TROPHY_ID = 220) and (SALE_EVALUATION_GROUP_ID in (1001, 1002));

commit;


