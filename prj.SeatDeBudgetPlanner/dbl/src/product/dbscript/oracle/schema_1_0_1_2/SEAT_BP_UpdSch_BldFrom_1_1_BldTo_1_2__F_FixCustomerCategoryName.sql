/* 
  http://issues.sharp.bcpraha.com/browse/SEABP-50  
  
  Fix customer category "Direkte" name
*/

update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_NAME = 'Direkte'
where CUSTOMER_CATEGORY_CODE = 'CC3000';

commit;
