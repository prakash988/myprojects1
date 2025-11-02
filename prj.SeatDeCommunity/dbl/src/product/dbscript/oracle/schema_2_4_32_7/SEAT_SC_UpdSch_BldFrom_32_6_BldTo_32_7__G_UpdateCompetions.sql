/*
  This script updates the competition sort order

  (c) 2017 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION
set SORT_ORDER = 9999
where COMPETITION_ID = 49;

update DSC_COMPETITION
set SORT_ORDER = 1
where COMPETITION_ID = 48;

update DSC_COMPETITION
set SORT_ORDER = 2
where COMPETITION_ID = 49;


commit;
