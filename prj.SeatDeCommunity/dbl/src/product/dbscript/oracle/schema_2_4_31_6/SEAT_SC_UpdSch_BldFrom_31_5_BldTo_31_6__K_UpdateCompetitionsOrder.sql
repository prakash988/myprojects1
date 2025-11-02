/*
  This script update the order of the sales competitions

  (c) 2016 Baader Computer, Roman Kunovsky
*/

update DSC_COMPETITION 
set SORT_ORDER = 1001
where COMPETITION_ID = 43;

update DSC_COMPETITION 
set SORT_ORDER = 1002
where COMPETITION_ID = 40;

update DSC_COMPETITION 
set SORT_ORDER = 1003
where COMPETITION_ID = 39;



update DSC_COMPETITION 
set SORT_ORDER = 1
where COMPETITION_ID = 43;

update DSC_COMPETITION 
set SORT_ORDER = 2
where COMPETITION_ID = 40;

update DSC_COMPETITION 
set SORT_ORDER = 3
where COMPETITION_ID = 39;


commit;
