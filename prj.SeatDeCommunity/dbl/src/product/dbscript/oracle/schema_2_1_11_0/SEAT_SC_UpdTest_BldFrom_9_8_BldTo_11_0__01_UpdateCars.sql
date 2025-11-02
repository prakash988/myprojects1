/*
  This script generates new database objects

  (c) 2011 Baader Computer, Jiri Pergl
*/

update TSY_CAR set DEALER_NUMBER='42153', CATALOG_UPE=10000 where CAR_LINE_NAME='Ibiza ST' and SELLING_DATE >= date'2011-01-01';
commit;