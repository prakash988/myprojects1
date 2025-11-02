/*
  This script changes the trophy start date for both the Gold October and the Gold November trophies

  (c) 2011 Baader Computer, Jiri Pergl
*/

update DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_START_DATE = to_date('2011-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where TROPHY_ID = 700;

update DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_START_DATE = to_date('2011-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where TROPHY_ID = 800;

commit;