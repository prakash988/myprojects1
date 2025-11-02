/*
  Update of the customer category structure

  (c) 2022 Baader Computer, Roman Kunovsky
*/


update LCU_CC_STRUCTURE_ITEM
set IS_INTERNAL = 1
where CC_STRUCTURE_ID = 15000 and CUSTOMER_CATEGORY_ID = 120;

commit;