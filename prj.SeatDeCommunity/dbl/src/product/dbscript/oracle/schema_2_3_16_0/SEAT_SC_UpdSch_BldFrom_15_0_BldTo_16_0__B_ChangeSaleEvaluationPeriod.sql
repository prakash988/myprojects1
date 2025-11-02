/*
  This script updates the basis data

  (c) 2011 Baader Computer, Jiri Pergl
*/

update DSC_SALE_EVALUATION_PERIOD set SALE_REGISTRATION_END_DATE = TO_DATE('2012-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), SELLING_END_DATE = TO_DATE('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where SALE_EVALUATION_PERIOD_ID in(100102, 100202);
delete from DSC_SALE_EVALUATION_PERIOD where SALE_EVALUATION_PERIOD_ID in(100103, 100203);


commit;
