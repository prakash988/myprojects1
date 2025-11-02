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
  
  update LCU_CC_STRUCTURE_ITEM
  set VALID_UNTIL = to_date('2023-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'), ACTIVE = 0
  where CC_STRUCTURE_ID = 15000 and CUSTOMER_CATEGORY_ID in (73, 5, 81, 84, 86, 87, 89, 90, 91, 93, 95, 96);
  
  update LCU_CC_STRUCTURE_ITEM
  set SORT_ORDER = case CUSTOMER_CATEGORY_ID 
    when 37 then 450
    when 96 then 445
    when 95 then 440
    when 94 then 435
    when 93 then 430
    when 92 then 425
    when 91 then 420
    when 90 then 415
    when 89 then 410
    when 88 then 405
    when 98 then 400
    when 123 then 388
    end
  where  CC_STRUCTURE_ID = 15000 and CUSTOMER_CATEGORY_ID in (37, 96, 95, 94, 93, 92, 91, 90, 89, 88, 98, 123);
  
  
  insert into LCU_CUSTOMER_CATEGORY (
    CUSTOMER_CATEGORY_ID,
    CUSTOMER_CATEGORY_CODE,
    CUSTOMER_CATEGORY_NAME
  )
  values (
    129,
    'RACBBWP',
    'Wucherpfennig und Krohn mit Buy Back'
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
    15129,
    129,
    97,
    1,
    1,
    0,
    1,
    to_date('2023-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    to_date('2099-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    390,
    null,
    null,
    31
  );

  insert into LCU_CUSTOMER_CATEGORY (
    CUSTOMER_CATEGORY_ID,
    CUSTOMER_CATEGORY_CODE,
    CUSTOMER_CATEGORY_NAME
  )
  values (
    130,
    'RACBBRU',
    'Russmann mit Buy Back'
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
    15130,
    130,
    97,
    1,
    1,
    0,
    1,
    to_date('2023-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    to_date('2099-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    391,
    null,
    null,
    31
  );

  insert into LCU_CUSTOMER_CATEGORY (
    CUSTOMER_CATEGORY_ID,
    CUSTOMER_CATEGORY_CODE,
    CUSTOMER_CATEGORY_NAME
  )
  values (
    131,
    'RACBBPR',
    'Probility mit Buy Back'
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
    15131,
    131,
    97,
    1,
    1,
    0,
    1,
    to_date('2023-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    to_date('2099-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    393,
    null,
    null,
    31
  );

  insert into LCU_CUSTOMER_CATEGORY (
    CUSTOMER_CATEGORY_ID,
    CUSTOMER_CATEGORY_CODE,
    CUSTOMER_CATEGORY_NAME
  )
  values (
    132,
    'RACOBBOK',
    'OK! Group ohne Buy-Back'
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
    15132,
    132,
    98,
    1,
    1,
    0,
    1,
    to_date('2023-02-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    to_date('2099-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    447,
    null,
    null,
    31
  );


end if;

commit;

end;


/*
select *
from v_customer_category_structure
where cc_structure_id = 15000 
order by sort_order;

*/



