/*
  This script updates competition definitions

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION
set DISPLAY_END_DATE = to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID in (2,3,5);

update DSC_SALES_COMPETITION
set SALE_REGISTRATION_END_DATE = to_date('2011-05-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID in (2,3);

commit;