/*
  Updates test stock balancing planning sheets

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DPL_PLANNING_SHEET
set STATE = 'I'
where PLANNING_SHEET_ID = 5901;

commit;