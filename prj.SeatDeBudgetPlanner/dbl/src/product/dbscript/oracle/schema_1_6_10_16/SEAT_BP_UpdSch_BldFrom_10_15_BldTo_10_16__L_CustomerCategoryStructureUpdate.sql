/*
  Update of the customer category structure XI. 

  (c) 2020 Baader Computer, Roman Kunovsky
*/

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_CODE,
  CUSTOMER_CATEGORY_NAME  
)
values (
  102,
  'AGKSTAREUROPAS',
  'Starcar Europa-Service - GKA'
);

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_CODE,
  CUSTOMER_CATEGORY_NAME  
)
values (
  103,
  'AGKEUROLEASING',
  'Euro-Leasing - GKA'
);

insert into LCU_CC_STRUCTURE_ITEM (
  CC_STRUCTURE_ID,
  CC_STRUCTURE_ITEM_ID,
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  IS_PUBLISHED,
  ACTIVE,
  SORT_ORDER,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE
)
values (
  11000,
  11102,
  102,
  101,
  1,
  1,
  355,
  null,
  null
);

insert into LCU_CC_STRUCTURE_ITEM (
  CC_STRUCTURE_ID,
  CC_STRUCTURE_ITEM_ID,
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  IS_PUBLISHED,
  ACTIVE,
  SORT_ORDER,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE
)
values (
  11000,
  11103,
  103,
  101,
  1,
  1,
  356,
  null,
  null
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
  where ccs.cc_structure_id = 11000
  order by ccs.CC_STRUCTURE_ID, ccsi.SORT_ORDER;


select *
from lcu_customer_category cc
where not exists (select 1 from LCU_CC_STRUCTURE_ITEM ccsi where ccsi.CC_STRUCTURE_ID = 11000 and ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID);

select *
from v_customer_category_structure
where cc_structure_id = 11000;
*/

commit;

