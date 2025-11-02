/*
  Update customer category structure

  (c) 2012 Baader Computer, Roman Kunovsky
*/


/* New customer categories  */
insert into LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID, CUSTOMER_CATEGORY_NAME, CUSTOMER_CATEGORY_CODE) values (77, 'Nicht gesetzt', 'NS');

/* New customer categories  */
insert into LCU_CC_STRUCTURE_ITEM (
  CC_STRUCTURE_ID,
  CC_STRUCTURE_ITEM_ID,
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  ACTIVE,
  SORT_ORDER,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE
)
values (
  5000, 
  5077, 
  77, 
  null,
  0,
  910,
  null,
  null
);


commit;

