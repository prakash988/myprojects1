/*
  Updates the new customer category structure I.

  (c) 2022 Baader Computer, Roman Kunovsky
*/

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_CODE,
  CUSTOMER_CATEGORY_NAME
)
values (
  32,
  'GROSSKUNDE_EH',
  'Grosskunde_Eigenhandelsgeschäft (413550, 574450)'
);

delete from LCU_CC_STRUCTURE_ITEM
where CC_STRUCTURE_ITEM_ID in (1020, 1021);

        
insert into LCU_CC_STRUCTURE_ITEM (
  CC_STRUCTURE_ID,
  CC_STRUCTURE_ITEM_ID,
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  IS_INTERNAL,
  IS_PUBLISHED,
  ACTIVE,
  SORT_ORDER,
  CUSTOMER_CLUSTER_ID,
  IS_DEFAULT_PLANNING_CC
)
values (
  1, 
  1032, 
  32, 
  18,
  0,
  1,
  1,
  200,
  21,
  0);
  
 update LCU_CC_STRUCTURE_ITEM
 set CUSTOMER_CLUSTER_ID = 1
 where CC_STRUCTURE_ITEM_ID in (1023, 1024);
 
 /* 
 select 
    ccs.CC_STRUCTURE_ID,
   -- ccs.ACTIVE as IS_ACTIVE,
    ccsi.ACTIVE,
    ccsi.IS_PUBLISHED,
    ccsi.VALID_UNTIL,
    ccsi.SORT_ORDER,
--    ccs.CREATE_DATE,
    cc.CUSTOMER_CATEGORY_ID,
    ccsi.PARENT_CUSTOMER_CATEGORY_ID,
    coalesce(ccsi.CUSTOMER_CATEGORY_NAME, cc.CUSTOMER_CATEGORY_NAME) AS CUSTOMER_CATEGORY_NAME,
    coalesce(ccsi.CUSTOMER_CATEGORY_CODE, cc.CUSTOMER_CATEGORY_CODE) AS CUSTOMER_CATEGORY_CODE,
    ccsi.CUSTOMER_CLUSTER_ID,
    ccl.CUSTOMER_CLUSTER_NAME
  from LCU_CC_STRUCTURE ccs  
       join LCU_CC_STRUCTURE_ITEM ccsi on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
       join LCU_CUSTOMER_CATEGORY cc on (ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID) 
       left outer join LCU_CUSTOMER_CLUSTER ccl on (ccl.CUSTOMER_CLUSTER_ID = ccsi.CUSTOMER_CLUSTER_ID)
  where ccs.cc_structure_id = 1
  order by ccs.CC_STRUCTURE_ID, ccsi.SORT_ORDER;

select *
from lcu_customer_category cc
where not exists (select 1 from LCU_CC_STRUCTURE_ITEM ccsi where ccsi.CC_STRUCTURE_ID = 12000 and ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID);

select *
from v_customer_category_structure
where cc_structure_id = 1;
*/

commit;

