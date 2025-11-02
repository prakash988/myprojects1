/*
  Modification of customer category structure II.

  (c) 2010 Baader Computer, Roman Kunovsky
*/

update LCU_CC_GROUP 
set ACTIVE = 0
where CC_GROUP_ID = 1003;

insert into LCU_CC_GROUP_CONTEXT (
  CC_GROUP_CONTEXT_ID,
  CC_GROUP_ID,
  CC_STRUCTURE_ID,
  ACTIVE
)
values (
  1003,
  1003,
  1000,
  1
);

delete from LCU_CC_STRUCTURE_ITEM where CUSTOMER_CATEGORY_ID = 54 and CC_STRUCTURE_ID = 2000;

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10023,
  1002,
  5
);

insert into LCU_CC_GROUP_ITEM_CONTEXT (
  CC_GROUP_ITEM_CONTEXT_ID,
  CC_GROUP_ITEM_ID,
  CC_STRUCTURE_ID,
  ACTIVE
)
values (
  10023,
  10023,
  1000,
  0
);

insert into LCU_CC_GROUP_ITEM_CONTEXT (
  CC_GROUP_ITEM_CONTEXT_ID,
  CC_GROUP_ITEM_ID,
  CC_STRUCTURE_ID,
  ACTIVE
)
values (
  20021,
  10021,
  2000,
  0
);

update LCU_CC_STRUCTURE_ITEM set CUSTOMER_CATEGORY_NAME = 'Groﬂabnehmer' where CUSTOMER_CATEGORY_ID = 5 and CC_STRUCTURE_ID = 2000;

commit;