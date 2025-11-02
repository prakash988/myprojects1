/*
  Establishing of the new customer category structure XI.

  (c) 2019 Baader Computer, Roman Kunovsky
*/

update LCU_CC_STRUCTURE_ITEM
set ACTIVE = 1, IS_PUBLISHED = 1
where CC_STRUCTURE_ID = 11000 and (CUSTOMER_CATEGORY_ID in (6, 11, 23, 52) or PARENT_CUSTOMER_CATEGORY_ID in (6, 11, 23, 52));

commit;

