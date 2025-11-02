/*
  Updates customer categories

  (c) 2012 Baader Computer, Roman Kunovsky
*/
  
update LCU_CC_STRUCTURE_ITEM
set SORT_ORDER = 1
where CC_STRUCTURE_ITEM_ID = 5076;
  
commit;