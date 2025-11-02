/*
  Establishing of the new customer category structure VI.

  (c) 2014 Baader Computer, Roman Kunovsky
*/


/* Update customer categories  */

update LCU_CUSTOMER_CATEGORY 
set CUSTOMER_CATEGORY_NAME = 'VW Leasing mit Buy Back'
where CUSTOMER_CATEGORY_ID = 86;

update LCU_CUSTOMER_CATEGORY 
set CUSTOMER_CATEGORY_NAME = 'VW Leasing ohne Buy Back'
where CUSTOMER_CATEGORY_ID = 95;


update LCU_CC_STRUCTURE_ITEM
set CUSTOMER_CATEGORY_NAME = 'Autoverm. mit BB - nicht zug.'
where CC_STRUCTURE_ID = 6000 and CUSTOMER_CATEGORY_ID = 35;

update LCU_CC_STRUCTURE_ITEM
set CUSTOMER_CATEGORY_NAME = 'Autoverm. ohne BB - nicht zug.'
where CC_STRUCTURE_ID = 6000 and CUSTOMER_CATEGORY_ID = 36;

commit;

