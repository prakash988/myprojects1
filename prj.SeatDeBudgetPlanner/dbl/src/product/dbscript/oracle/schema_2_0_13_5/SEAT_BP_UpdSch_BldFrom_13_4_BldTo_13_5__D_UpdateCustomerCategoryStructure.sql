/*
  Updates the customer category structure 

  (c) 2022 Baader Computer, Roman Kunovsky
*/


update LCU_CC_STRUCTURE_ITEM
set CUSTOMER_CLUSTER_ID = 3
where CC_STRUCTURE_ID = 15000 and CUSTOMER_CATEGORY_ID in (116, 117, 118);

commit;
