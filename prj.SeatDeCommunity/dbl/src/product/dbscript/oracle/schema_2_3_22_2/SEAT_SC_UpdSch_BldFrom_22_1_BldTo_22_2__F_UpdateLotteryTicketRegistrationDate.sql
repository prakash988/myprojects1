/*
  Update trophy end registration date
  (c) 2012 Baader Computer, Jiri Pergl
*/

update DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE = to_date('2012-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_SE_GROUP_ID = 800104;
update DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE = to_date('2012-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_SE_GROUP_ID = 800105;
update DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE = to_date('2012-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_SE_GROUP_ID = 800106;
update DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE = to_date('2012-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_SE_GROUP_ID = 800204;

commit;

 -- rollback;

