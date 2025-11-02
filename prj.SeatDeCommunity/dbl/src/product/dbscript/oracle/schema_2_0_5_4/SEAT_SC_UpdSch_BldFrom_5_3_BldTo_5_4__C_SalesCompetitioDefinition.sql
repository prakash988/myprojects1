/*
  Modification of the sales competition definition

  (c) 2010 Baader Computer, Roman Kunovsky
*/

update DSC_SALES_COMPETITION
set SELLING_START_DATE = to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss');

commit;

