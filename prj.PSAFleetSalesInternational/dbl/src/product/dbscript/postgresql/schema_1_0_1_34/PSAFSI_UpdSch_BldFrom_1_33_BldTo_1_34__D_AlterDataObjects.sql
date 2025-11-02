/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dcu_customer_leaser ADD is_deleted Boolean;

begin transaction;

update dcu_customer_leaser
set is_deleted = false;

commit;

ALTER TABLE dcu_customer_leaser ALTER COLUMN is_deleted SET NOT NULL;


ALTER TABLE dpr_protocol_leaser ADD is_deleted Boolean;

begin transaction;

update dpr_protocol_leaser
set is_deleted = false;

commit;

ALTER TABLE dpr_protocol_leaser ALTER COLUMN is_deleted SET NOT NULL;


ALTER TABLE dpr_protocol_dealer_access ADD is_deleted Boolean;

begin transaction;

update dpr_protocol_dealer_access
set is_deleted = false;

commit;

ALTER TABLE dpr_protocol_dealer_access ALTER COLUMN is_deleted SET NOT NULL;



