/*
  Update trophy start date info
  (c) 2012 Baader Computer, Jiri Pergl
*/

update DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_START_DATE = to_date('2012-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), TROPHY_EVALUATION_START_DATE = to_date('2012-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') 
where TROPHY_SE_GROUP_ID in(800104,800105,800106,800204);

commit;

 -- rollback;

