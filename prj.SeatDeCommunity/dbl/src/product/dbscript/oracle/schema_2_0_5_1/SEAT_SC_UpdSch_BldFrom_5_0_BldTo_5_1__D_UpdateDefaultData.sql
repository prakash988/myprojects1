/*
  This script inserts default data

  (c) 2010 Baader Computer, Roman Kunovsky
*/

update LSC_AGREEMENT 
set AGREEMENT_CODE = '2010_12_17'
where AGREEMENT_ID = 1;

update DSC_SALES_COMPETITION
set COMPETITION_TYPE = 'S'
where SALES_COMPETITION_ID = 2;

commit;
