/*
  Updates the mandantory fields 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dcu_customer
set customer_business_type_id = (select min(cbt.customer_business_type_id) from lcu_customer_business_type cbt where cbt.customer_care_type = dcu_customer.customer_care_type and cbt.is_international = false and cbt.is_leaser = dcu_customer.is_leaser)
where customer_business_type_id is null;

update dcu_customer
set customer_category_id = 3
where customer_category_id is null;

update dcu_customer
set customer_traffic_light_id = 101
where customer_traffic_light_id is null;

commit;
