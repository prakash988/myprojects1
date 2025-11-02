/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dpr_protocol_modification_descriptor_car_model DROP CONSTRAINT ak_dpr_protocol_modification_descriptor_car_model_1;

ALTER TABLE dpr_protocol_modification_descriptor_car_model
  ALTER COLUMN replacing_car_model_id DROP NOT NULL
;

CREATE UNIQUE INDEX uidx_dpr_protocol_modification_descriptor_car_model_1 ON dpr_protocol_modification_descriptor_car_model (protocol_modification_descriptor_id,original_car_model_id,replacing_car_model_id);
