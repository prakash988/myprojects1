/*
  Change sort order of Unbekannt customer category 

  (c) 2010 Baader Computer, Eric Massague
*/
update LCU_CC_STRUCTURE_ITEM set SORT_ORDER = 900 where CUSTOMER_CATEGORY_ID = 50 and CC_STRUCTURE_ID = 3000;

commit;
