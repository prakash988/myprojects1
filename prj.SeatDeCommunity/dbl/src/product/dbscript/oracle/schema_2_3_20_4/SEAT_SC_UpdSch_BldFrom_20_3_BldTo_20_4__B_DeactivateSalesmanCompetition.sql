/*
  Deactivate salesman SDEC2011 competition
  (c) 2011 Baader Computer, Jiri Pergl
*/


/* deactivate competition */
update DSC_COMPETITION 
set DISPLAY_END_DATE = to_date('2011-12-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
EVALUATION_ACTIVE = 0
where COMPETITION_ID = 6;


/* deactivate system msg */

update LSY_SYSTEM_MESSAGE
set ACTIVE = 0;

/* activate old system msg */
update LSY_SYSTEM_MESSAGE
set ACTIVE = 1 where SYSTEM_MESSAGE_ID = 4;

commit;