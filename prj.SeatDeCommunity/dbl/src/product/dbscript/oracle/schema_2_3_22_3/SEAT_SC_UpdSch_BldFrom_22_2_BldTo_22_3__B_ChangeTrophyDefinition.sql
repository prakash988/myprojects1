/*
  This script updates trophy definition for "SOMMER-SPRINT 2012"

  (c) 2012 Baader Computer, Jiri Pergl
*/
update DSC_TROPHY set TROPHY_IMAGE_CODE = 'CAR_IBIZA_ST' 
  where TROPHY_ID in (1000, 1010);
update DSC_CAR_TROPHY set VALID_CAR_LINE_CODES = '6J8' 
  where TROPHY_ID in (1000, 1010);
update DSC_TROPHY_STEP set TROPHY_STEP_NAME = replace(TROPHY_STEP_NAME, 'MII', 'IBIZA ST'), POINTS=40
  where TROPHY_ID in (1000, 1010);
update DSC_TROPHY_SE_GROUP set TROPHY_EVALUATION_START_DATE = to_date('2012-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), TROPHY_EVALUATION_END_DATE = to_date('2012-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
SALE_REGISTRATION_START_DATE = to_date('2012-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), SALE_REGISTRATION_END_DATE= to_date('2012-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
  where TROPHY_ID in(1000, 1010, 1100, 1110, 1200, 1210);
commit;
--  rollback;