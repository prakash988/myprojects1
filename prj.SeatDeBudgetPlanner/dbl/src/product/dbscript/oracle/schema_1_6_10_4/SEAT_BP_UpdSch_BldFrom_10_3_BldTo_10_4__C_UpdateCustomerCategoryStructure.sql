/*
  Update customer category structure

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update LCU_CC_STRUCTURE_ITEM 
set SORT_ORDER = 405
where CC_STRUCTURE_ITEM_ID = 5049;

update LCU_CC_STRUCTURE_ITEM 
set SORT_ORDER = 26
where CC_STRUCTURE_ITEM_ID = 5053;


commit;

