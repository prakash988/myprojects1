/*
  This script updates the new competition "DUEL 2016"

  (c) 2016 Baader Computer, Roman Kunovsky
*/

update DSC_SALES_COMPETITION 
set SELLING_START_DATE = to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID in (43, 44, 45, 46, 47);


update DSC_SALE_EVALUATION_PERIOD 
set SELLING_START_DATE = to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_GROUP_ID in (43001, 43002, 44001, 44002, 45001, 45002, 46001, 46002, 47001, 47002);


commit;
