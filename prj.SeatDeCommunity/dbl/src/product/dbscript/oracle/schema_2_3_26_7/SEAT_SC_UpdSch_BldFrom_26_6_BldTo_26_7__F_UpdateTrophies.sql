/*
  Update evaluation end date

  (c) 2014 Baader Computer, Jiri Pergl
*/

update DSC_TROPHY_SE_GROUP 
set TROPHY_EVALUATION_START_DATE = to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    TROPHY_EVALUATION_END_DATE = to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID in (20001, 20002);


update DSC_TROPHY_STEP
set TROPHY_STEP_NAME = '3-FACHE PUNKTZAHL TOLEDO'
where TROPHY_STEP_ID = 4101;

update DSC_TROPHY_STEP
set TROPHY_STEP_NAME = '3-FACHE LOSE TOLEDO'
where TROPHY_STEP_ID = 4501;

commit;