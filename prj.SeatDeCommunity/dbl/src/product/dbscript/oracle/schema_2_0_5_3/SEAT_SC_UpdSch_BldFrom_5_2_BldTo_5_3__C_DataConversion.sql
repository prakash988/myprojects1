/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

update DSC_SALES_COMPETITION
set SELLING_START_DATE = SALE_REGISTRATION_START_DATE,
SELLING_END_DATE = SALE_REGISTRATION_END_DATE,
SALE_EVALUATION_ACTIVE = 1;

commit;


