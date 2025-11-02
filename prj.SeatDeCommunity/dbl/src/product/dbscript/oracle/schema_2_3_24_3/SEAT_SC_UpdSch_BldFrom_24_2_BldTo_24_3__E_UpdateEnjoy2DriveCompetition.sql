/*
  This script updates new salesman competition "Enjoyneering 2013"

  (c) 2013 Baader Computer, Jiri Pergl
*/

update DSC_SALES_COMPETITION
set SALESMAN_REG_END_DATE = to_date('2013-02-27 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), 
    SELLING_END_DATE = to_date('2013-02-27 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), 
    SALE_REGISTRATION_END_DATE = to_date('2013-02-27 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 12;

commit;