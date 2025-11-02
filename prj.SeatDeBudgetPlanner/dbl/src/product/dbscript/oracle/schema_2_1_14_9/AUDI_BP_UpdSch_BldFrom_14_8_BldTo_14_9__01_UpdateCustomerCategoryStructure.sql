/*
  Updates of the customer category structure I.

  (c) 2023 Baader Computer, Roman Kunovsky
*/

update LCU_CC_STRUCTURE_ITEM
set ACTIVE = 0, VALID_UNTIL = to_date('2023-09-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 1 and CUSTOMER_CATEGORY_ID = 41; 

update LCU_CC_STRUCTURE_ITEM
set ACTIVE = 0, VALID_UNTIL = to_date('2023-09-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 1 and CUSTOMER_CATEGORY_ID = 42; 

update LCU_CC_STRUCTURE_ITEM
set ACTIVE = 0, VALID_UNTIL = to_date('2023-09-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 1 and CUSTOMER_CATEGORY_ID = 43; 

update LCU_CC_STRUCTURE_ITEM
set CUSTOMER_CLUSTER_ID = 1
where CC_STRUCTURE_ID = 1 and CUSTOMER_CATEGORY_ID = 16; 

update LCU_CC_STRUCTURE_ITEM
set CUSTOMER_CLUSTER_ID = 11
where CC_STRUCTURE_ID = 1 and CUSTOMER_CATEGORY_ID = 45; 

update LCU_CC_STRUCTURE_ITEM
set ACTIVE = 0, VALID_UNTIL = to_date('2023-09-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 1 and CUSTOMER_CATEGORY_ID = 50; 

update LCU_CC_STRUCTURE_ITEM
set CUSTOMER_CLUSTER_ID = 1
where CC_STRUCTURE_ID = 1 and CUSTOMER_CATEGORY_ID = 54; 



insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_CODE,
  CUSTOMER_CATEGORY_NAME
)
values (
  55,
  'Fahr- und Sicherheitstraining',
  'Fahr- und Sicherheitstraining'
);
        
insert into LCU_CC_STRUCTURE_ITEM (
  CC_STRUCTURE_ID,
  CC_STRUCTURE_ITEM_ID,
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  IS_INTERNAL,
  IS_DEMO_CAR_CUSTOMER_CATEGORY,
  IS_PUBLISHED,
  ACTIVE,
  SORT_ORDER,
  CUSTOMER_CLUSTER_ID,
  IS_DEFAULT_PLANNING_CC,
  CREATED_BY,
  CREATED_AT,
  CHANGED_BY,
  CHANGED_AT
)
values (
  1, 
  1055, 
  55, 
  25,
  0,
  0,
  1,
  1,
  320,
  32,
  0,
  500,
  to_date('2023-09-05 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  500,
  to_date('2023-09-05 21:00:00', 'yyyy-mm-dd hh24:mi:ss'));
  
 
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

