/*
  This script update the NEW SEAT LEON competition definition for the test purposes

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY_SE_GROUP
set TROPHY_EVALUATION_START_DATE = to_date('2012-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_START_DATE = to_date('2012-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID in (9001, 9002);

commit;

