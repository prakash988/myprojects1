/*
  Inserts default data

  (c) 2012 Baader Computer, Roman Kunovsky
*/

insert into LPL_UPE_CC_CONTEXT (
  UPE_CC_CONTEXT_ID,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  ACTIVE,
  IS_DEFAULT
)
values (
  5010,
  5000,
  76,
  1,
  1
);


commit;
