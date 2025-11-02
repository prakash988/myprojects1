/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE epr_external_protocol_car_model ADD external_protocol_car_model_type Character(1) 
        CONSTRAINT external_protocol_car_model_type_check CHECK (external_protocol_car_model_type in ('C', 'O'));

begin transaction;

update epr_external_protocol_car_model
set external_protocol_car_model_type = 'C';

commit;

ALTER TABLE epr_external_protocol_car_model ALTER COLUMN external_protocol_car_model_type SET NOT NULL;


DROP INDEX uidx_epr_external_protocol_car_model_1;

CREATE UNIQUE INDEX uidx_epr_external_protocol_car_model_1 ON epr_external_protocol_car_model (external_system_id,market_mandant_id,external_protocol_car_model_type,external_data_ident)
WHERE external_data_ident is not null
;

ALTER TABLE epr_external_protocol_car_model DROP CONSTRAINT ak_epr_external_protocol_car_model_1;

ALTER TABLE epr_external_protocol_car_model ADD CONSTRAINT ak_epr_external_protocol_car_model_1 UNIQUE (external_system_id,protocol_car_model_id,external_protocol_car_model_type);


ALTER TABLE lca_car_model_option ADD valid_since Timestamp(3);
ALTER TABLE lca_car_model_option ADD valid_until Timestamp(3);

