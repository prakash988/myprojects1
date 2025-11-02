/*
  Update of the customer category structure XII.

  (c) 2021 Baader Computer, Roman Kunovsky
*/

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_CODE,
  CUSTOMER_CATEGORY_NAME  
)
values (
  108,
  'HDL TW_OLD',
  'Taktische Zulassungen (alt 1)'
);

insert into LCU_CC_STRUCTURE_ITEM (
  CC_STRUCTURE_ID,
  CC_STRUCTURE_ITEM_ID,
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  IS_PUBLISHED,
  ACTIVE,
  SORT_ORDER,
  CUSTOMER_CATEGORY_CODE,
  CUSTOMER_CATEGORY_NAME
)
values (
  12000,
  12108,
  108,
  58,
  1,
  0,
  113,
  'HDL TW',
  'Taktische Zulassungen (alt 1)'
);

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_CODE,
  CUSTOMER_CATEGORY_NAME  
)
values (
  109,
  'DEMOCAR+_OLD',
  'Taktische Zulassungen (alt 2)'
);

insert into LCU_CC_STRUCTURE_ITEM (
  CC_STRUCTURE_ID,
  CC_STRUCTURE_ITEM_ID,
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  IS_PUBLISHED,
  ACTIVE,
  SORT_ORDER,
  CUSTOMER_CATEGORY_CODE,
  CUSTOMER_CATEGORY_NAME
)
values (
  12000,
  12109,
  109,
  58,
  1,
  0,
  115,
  'DEMOCAR+',
  'Taktische Zulassungen (alt 2)'
);


/*
 select 
    ccs.CC_STRUCTURE_ID,
   -- ccs.ACTIVE as IS_ACTIVE,
    ccsi.ACTIVE,
    ccsi.IS_PUBLISHED,
    ccsi.SORT_ORDER,
--    ccs.CREATE_DATE,
    cc.CUSTOMER_CATEGORY_ID,
    ccsi.PARENT_CUSTOMER_CATEGORY_ID,
    coalesce(ccsi.CUSTOMER_CATEGORY_NAME, cc.CUSTOMER_CATEGORY_NAME) AS CUSTOMER_CATEGORY_NAME,
    coalesce(ccsi.CUSTOMER_CATEGORY_CODE, cc.CUSTOMER_CATEGORY_CODE) AS CUSTOMER_CATEGORY_CODE
  from LCU_CC_STRUCTURE ccs  
       join LCU_CC_STRUCTURE_ITEM ccsi on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
       join LCU_CUSTOMER_CATEGORY cc on (ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID) 
  where ccs.cc_structure_id = 12000
  order by ccs.CC_STRUCTURE_ID, ccsi.SORT_ORDER;

select *
from lcu_customer_category cc
where not exists (select 1 from LCU_CC_STRUCTURE_ITEM ccsi where ccsi.CC_STRUCTURE_ID = 12000 and ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID);

select *
from v_customer_category_structure
where cc_structure_id = 11000;
*/
 
--rollback;
commit;

