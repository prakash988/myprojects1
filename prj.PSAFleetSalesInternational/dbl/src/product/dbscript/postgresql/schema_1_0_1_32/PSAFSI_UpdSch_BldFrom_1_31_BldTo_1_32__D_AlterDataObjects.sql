/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lcu_customer_origin_group ADD customer_care_type Character(1) 
        CONSTRAINT customer_care_type_check CHECK (customer_care_type in ('D', 'K'));
		
begin transaction;

update lcu_customer_origin_group
set customer_care_type = case when is_dealer_group = true then 'D' else 'K' end;

commit;

ALTER TABLE lcu_customer_origin_group ALTER COLUMN customer_care_type SET NOT NULL;

ALTER TABLE lcu_customer_origin_group DROP COLUMN is_dealer_group;

