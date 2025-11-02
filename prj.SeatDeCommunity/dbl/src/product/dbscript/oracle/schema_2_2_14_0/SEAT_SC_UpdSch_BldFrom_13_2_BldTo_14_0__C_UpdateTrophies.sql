/*
  This script updates trophy definitions

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY_SE_GROUP
set SALE_REGISTRATION_END_DATE = TROPHY_EVALUATION_END_DATE, SALE_REGISTRATION_START_DATE = TROPHY_EVALUATION_START_DATE;

update DSC_TROPHY_SE_GROUP
set SALE_REGISTRATION_END_DATE = to_date('2011-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where (TROPHY_ID = 200) and (SALE_EVALUATION_GROUP_ID in (1001, 1002));

commit;