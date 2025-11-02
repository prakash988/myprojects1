/*
  Updates the customer category

  (c) 2023 Baader Computer, Roman Kunovsky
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
    133,
    'RACOBBWP',
    'Wucherpfennig und Krohn ohne Buy Back'
  );

  insert into LCU_CC_STRUCTURE_ITEM (
    CC_STRUCTURE_ID,
    CC_STRUCTURE_ITEM_ID,
    CUSTOMER_CATEGORY_ID,
    PARENT_CUSTOMER_CATEGORY_ID,
    IS_PUBLISHED,
    IS_INTERNAL,
    IS_DEFAULT_PLANNING_CC,
    IS_DEMO_CAR_CUSTOMER_CATEGORY,
    ACTIVE,
    VALID_SINCE,
    VALID_UNTIL,
    SORT_ORDER,
    CUSTOMER_CATEGORY_NAME,
    CUSTOMER_CATEGORY_CODE,
    CUSTOMER_CLUSTER_ID,
	CREATED_BY,
	CREATED_AT,
	CHANGED_BY,
	CHANGED_AT
  )
  values (
    15000,
    15133,
    133,
    98,
    1,
    1,
    0,
    0,
    1,
    to_date('2023-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    to_date('2099-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    448,
    null,
    null,
    31,
	500,
    to_date('2023-10-05 15:30:00', 'yyyy-mm-dd hh24:mi:ss'),
	500,
    to_date('2023-10-05 15:30:00', 'yyyy-mm-dd hh24:mi:ss')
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



