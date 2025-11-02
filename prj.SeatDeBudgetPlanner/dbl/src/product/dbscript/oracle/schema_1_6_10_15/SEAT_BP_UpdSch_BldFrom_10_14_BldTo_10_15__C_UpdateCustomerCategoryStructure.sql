/*
  Update of the new customer category structure X.

  (c) 2018 Baader Computer, Roman Kunovsky
*/

update LCU_CC_STRUCTURE 
set VALID_UNTIL =  to_date('2018-01-25 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 8000;

update LCU_CC_STRUCTURE_ITEM
set ACTIVE = 0, IS_PUBLISHED = 1
where CC_STRUCTURE_ITEM_ID in (10005, 10053);

commit;

