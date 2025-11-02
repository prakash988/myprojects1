/*
  Update of the customer category structure VIII.

  (c) 2016 Baader Computer, Roman Kunovsky
*/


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
  8000, 
  8005, 
  5, 
  58,
  1,
  115,
  'Aktionsfahrzeuge',
  'EASYO'
);

/*
select *
from v_customer_category_structure
where cc_structure_id = 8000;
*/

commit;

