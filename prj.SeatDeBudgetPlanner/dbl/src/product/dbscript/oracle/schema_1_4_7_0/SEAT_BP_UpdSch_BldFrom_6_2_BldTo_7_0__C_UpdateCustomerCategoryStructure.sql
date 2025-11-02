/*
  Updates car models

  (c) 2011 Baader Computer, Roman Kunovsky
*/

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE
)
values (
  64,
  'Konzernmitarbeiter FS AG',
  'FSPRIVAT'
);

insert into LCU_CC_STRUCTURE_ITEM (
  CC_STRUCTURE_ITEM_ID,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  ACTIVE,
  SORT_ORDER
)
values (
  3064,
  3000,
  64,
  1,
  1,
  25
);

commit;