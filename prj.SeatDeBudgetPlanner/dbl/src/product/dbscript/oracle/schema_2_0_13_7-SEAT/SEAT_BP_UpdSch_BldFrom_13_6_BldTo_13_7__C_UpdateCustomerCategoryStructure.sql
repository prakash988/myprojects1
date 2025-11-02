/*
  Updates the customer category

  (c) 2022 Baader Computer, Roman Kunovsky
*/

declare

  loc_structure_15000_exists int;

begin

update LCU_CC_STRUCTURE_ITEM
set IS_INTERNAL = 1
where CC_STRUCTURE_ID = 15000 and CUSTOMER_CATEGORY_ID in (79, 80, 81, 82, 83, 84, 85, 86, 87, 123,
  88, 89, 90, 91, 92, 93, 94, 95, 96, 37,
  49, 18);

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
    126,
    'EKA_ON_PRIVAT',
    'Privatkunden - EKA - Online'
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
    15126,
    126,
    65,
    1,
    1,
    0,
    1,
    to_date('2022-04-25 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    to_date('2099-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    24,
    null,
    null,
    11
  );

end if;

commit;

end;



