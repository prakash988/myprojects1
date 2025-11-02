/*
  This script generates new database objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update DSC_SALESMAN_GROUP_DEF
set TOP_SALESMEN_MIN_POINTS = 1
where SALE_EVALUATION_GROUP_ID in (9001, 9002);

commit;