/*
  New trophy definition

  (c) 2011 Baader Computer, Roman Kunovsky
*/


update DSC_TROPHY_SE_GROUP
set TROPHY_EVALUATION_END_DATE = to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where (TROPHY_ID in (510,520)) and (SALE_EVALUATION_GROUP_ID in (1001, 1002));

commit;


