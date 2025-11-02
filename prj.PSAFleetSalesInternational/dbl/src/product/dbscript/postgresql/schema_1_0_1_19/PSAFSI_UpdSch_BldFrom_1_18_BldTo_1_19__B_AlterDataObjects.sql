/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_car_model_trn ADD is_deleted Boolean;

begin transaction;

update dpr_protocol_car_model_trn 
set is_deleted = false; 

commit;

ALTER TABLE dpr_protocol_car_model_trn ALTER COLUMN is_deleted SET NOT NULL;

ALTER TABLE dpr_protocol_car_model_trn ADD CONSTRAINT check_dpr_protocol_car_model_trn_2 CHECK ((protocol_car_model_id is not null) or (is_deleted = false));

