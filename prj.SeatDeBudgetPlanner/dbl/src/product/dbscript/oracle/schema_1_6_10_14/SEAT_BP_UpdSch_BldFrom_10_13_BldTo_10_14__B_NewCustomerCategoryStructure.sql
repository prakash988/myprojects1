/*
  Establishing of the new customer category structure X.

  (c) 2018 Baader Computer, Roman Kunovsky
*/

update LCU_CC_STRUCTURE 
set VALID_UNTIL =  to_date('2018-01-25 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where CC_STRUCTURE_ID = 10000;

/* New customer category structure */
insert into LCU_CC_STRUCTURE (CC_STRUCTURE_ID, ACTIVE, CC_STRUCTURE_NAME, CC_STRUCTURE_CODE, VALID_SINCE, VALID_UNTIL) 
values (10000, 0, 'X.', 'STRUCTURE_10', to_date('2018-01-26 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),  to_date('2040-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'));

/* Adopt the previous structure */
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
select 10000, 
  10000 + CUSTOMER_CATEGORY_ID, 
  CUSTOMER_CATEGORY_ID, 
  PARENT_CUSTOMER_CATEGORY_ID,
  ACTIVE,
  SORT_ORDER,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE
from LCU_CC_STRUCTURE_ITEM
where CC_STRUCTURE_ID = 8000;


/* Changes in the new customer category structure */

update LCU_CC_STRUCTURE_ITEM
set ACTIVE = 0, SORT_ORDER = 60 
where CC_STRUCTURE_ID = 10000 and CUSTOMER_CATEGORY_ID = 53;

update LCU_CC_STRUCTURE_ITEM
set ACTIVE = 0
where CC_STRUCTURE_ID = 10000 and CUSTOMER_CATEGORY_ID in (4, 5, 59);

update LCU_CC_STRUCTURE_ITEM
set CUSTOMER_CATEGORY_NAME = 'Taktische Zulassungen Aktion'
where CC_STRUCTURE_ID = 10000 and CUSTOMER_CATEGORY_ID = 60;

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE
)
values (
  73,
  'Taktische Zulassungen Flat',
  'HDLFLAT');
  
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
  10000, 
  10073, 
  73, 
  58,
  1,
  117,
  'Taktische Zulassungen Flat',
  'HDLFLAT'
);
  
insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE
)
values (
  99,
  'ServiceP',
  'GKSERVICEP');
  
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
  10000, 
  10099, 
  99, 
  61,
  1,
  245,
  'ServiceP',
  'GKSERVICEP'
);


/* Adopt the previous structure for customer category group items */

insert into LCU_CC_GROUP_ITEM_CONTEXT (
  CC_GROUP_ITEM_CONTEXT_ID,
  CC_GROUP_ITEM_ID,
  CC_STRUCTURE_ID,
  ACTIVE
)
select 
  CC_GROUP_ITEM_CONTEXT_ID + 10000, 
  CC_GROUP_ITEM_ID, 
  10000,
  ACTIVE
from LCU_CC_GROUP_ITEM_CONTEXT
where CC_STRUCTURE_ID = 8000;


/* Changing active structure within the system */

update LCU_CC_STRUCTURE 
set ACTIVE = 0 
where CC_STRUCTURE_ID <> 10000;

update LCU_CC_STRUCTURE 
set ACTIVE = 1 
where CC_STRUCTURE_ID = 10000;


/*
 select 
    ccs.CC_STRUCTURE_ID,
    ccs.ACTIVE as IS_ACTIVE,
    ccs.CREATE_DATE,
    cc.CUSTOMER_CATEGORY_ID,
    ccsi.PARENT_CUSTOMER_CATEGORY_ID,
    coalesce(ccsi.CUSTOMER_CATEGORY_NAME, cc.CUSTOMER_CATEGORY_NAME) AS CUSTOMER_CATEGORY_NAME,
    coalesce(ccsi.CUSTOMER_CATEGORY_CODE, cc.CUSTOMER_CATEGORY_CODE) AS CUSTOMER_CATEGORY_CODE,
    ccsi.SORT_ORDER,
    ccsi.ACTIVE
  from LCU_CC_STRUCTURE ccs  
       join LCU_CC_STRUCTURE_ITEM ccsi on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
       join LCU_CUSTOMER_CATEGORY cc on (ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID) 
  where ccs.cc_structure_id = 10000
  order by ccs.CC_STRUCTURE_ID, ccsi.SORT_ORDER;

*/

/*
select *
from v_customer_category_structure
where cc_structure_id = 10000;
*/

commit;

