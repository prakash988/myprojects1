/*
  Establishing of the new customer category structure VI.

  (c) 2014 Baader Computer, Roman Kunovsky
*/

/* Update customer categories  */
update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_NAME = 'Autoverm. ohne Buy Back'
where CUSTOMER_CATEGORY_ID = 98;


commit;

