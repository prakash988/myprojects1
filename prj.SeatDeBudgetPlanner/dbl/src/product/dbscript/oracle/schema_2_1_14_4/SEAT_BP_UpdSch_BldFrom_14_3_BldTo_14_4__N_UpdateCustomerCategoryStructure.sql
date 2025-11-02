/*
  Updates the customer category

  (c) 2022 Baader Computer, Roman Kunovsky
*/

declare

  loc_structure_15000_exists int;

begin

begin
  select 1 into loc_structure_15000_exists from LCU_CC_STRUCTURE where CC_STRUCTURE_ID = 15000;
  exception
    when NO_DATA_FOUND then loc_structure_15000_exists := 0;
end;

if (loc_structure_15000_exists = 1) then
  
  insert into LCU_CUSTOMER_CATEGORY (
    CUSTOMER_CATEGORY_ID,
    CUSTOMER_CATEGORY_CODE,
    CUSTOMER_CATEGORY_NAME
  )
  values (
    127,
    'AGKPROBILITY',
    'Probility - GKA'
  );

  insert into LCU_CC_STRUCTURE_ITEM (
    CC_STRUCTURE_ID,
    CC_STRUCTURE_ITEM_ID,
    CUSTOMER_CATEGORY_ID,
    PARENT_CUSTOMER_CATEGORY_ID,
    IS_PUBLISHED,
    IS_INTERNAL,
    IS_DEFAULT_PLANNING_CC,
    ACTIVE,
    VALID_SINCE,
    VALID_UNTIL,
    SORT_ORDER,
    CUSTOMER_CATEGORY_NAME,
    CUSTOMER_CATEGORY_CODE,
    CUSTOMER_CLUSTER_ID
  )
  values (
    15000,
    15127,
    127,
    101,
    1,
    0,
    0,
    1,
    to_date('2023-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    to_date('2099-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    357,
    null,
    null,
    21
  );

  insert into LCU_CUSTOMER_CATEGORY (
    CUSTOMER_CATEGORY_ID,
    CUSTOMER_CATEGORY_CODE,
    CUSTOMER_CATEGORY_NAME
  )
  values (
    128,
    'AGKRUSSMANN',
    'Russmann - GKA'
  );

  insert into LCU_CC_STRUCTURE_ITEM (
    CC_STRUCTURE_ID,
    CC_STRUCTURE_ITEM_ID,
    CUSTOMER_CATEGORY_ID,
    PARENT_CUSTOMER_CATEGORY_ID,
    IS_PUBLISHED,
    IS_INTERNAL,
    IS_DEFAULT_PLANNING_CC,
    ACTIVE,
    VALID_SINCE,
    VALID_UNTIL,
    SORT_ORDER,
    CUSTOMER_CATEGORY_NAME,
    CUSTOMER_CATEGORY_CODE,
    CUSTOMER_CLUSTER_ID
  )
  values (
    15000,
    15128,
    128,
    101,
    1,
    0,
    0,
    1,
    to_date('2023-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    to_date('2099-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    358,
    null,
    null,
    21
  );

end if;

commit;

end;


