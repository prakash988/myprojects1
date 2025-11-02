/*
  This script changes Leon trophy end date

  (c) 2011 Baader Computer, Jiri Pergl
*/

update DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE = to_date('2011-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), TROPHY_EVALUATION_END_DATE = to_date('2011-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where TROPHY_ID in(600,610);

commit;