/*
  Updates the main customer person relations

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dcu_customer
set main_customer_person_id = (select cp.customer_person_id from dcu_customer_person cp where cp.customer_id = dcu_customer.customer_id and cp.is_main = true);

commit;