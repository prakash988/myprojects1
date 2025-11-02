/*
  Updates of the customer category codes

  (c) 2016 Baader Computer, Roman Kunovsky
*/

update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_CODE = 'HDLAKTIO'
where CUSTOMER_CATEGORY_ID = 60;


commit;
