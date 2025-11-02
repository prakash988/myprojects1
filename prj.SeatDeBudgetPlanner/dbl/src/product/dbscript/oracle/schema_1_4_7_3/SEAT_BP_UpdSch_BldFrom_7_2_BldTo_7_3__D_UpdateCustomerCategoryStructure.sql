/*
  Updates customer category structure

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update LCU_CC_STRUCTURE_ITEM
set CUSTOMER_CATEGORY_NAME = 'Konzerngesellschaften'
where CC_STRUCTURE_ITEM_ID = 3038;

commit;