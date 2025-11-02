/*
  Update of the new customer category structure V.

  (c) 2012 Baader Computer, Roman Kunovsky
*/


/* New customer categories  */
update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_NAME = 'Importeurslagerfahrzeuge' , CUSTOMER_CATEGORY_CODE = 'IMPLAGER'
where CUSTOMER_CATEGORY_ID = 67;

insert into LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID, CUSTOMER_CATEGORY_NAME, CUSTOMER_CATEGORY_CODE) values (69, 'Händlerlagerfahrzeuge', 'HDLLAGER');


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
  5069, 
  69, 
  null,
  1,
  237,
  null,
  null
);


commit;

