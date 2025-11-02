/*
  Update customer category structure

  (c) 2012 Baader Computer, Roman Kunovsky
*/


/* New customer categories  */
insert into LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID, CUSTOMER_CATEGORY_NAME, CUSTOMER_CATEGORY_CODE) values (76, 'Allgemein', 'CCA_GENERAL');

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
  5076, 
  76, 
  null,
  0,
  560,
  null,
  null
);


/* Definition of the alias items */

insert into LCU_CC_ALIAS (
  CUSTOMER_CATEGORY_ID,
  IS_PARENT_CUSTOMER_CATEGORY
)
values (
  76,
  0
);


insert into LCU_CC_ALIAS_ITEM (
  CC_ALIAS_ITEM_ID,
  CUSTOMER_CATEGORY_ALIAS_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  7601,
  76,
  70 /* Handel */
);



commit;

