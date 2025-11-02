/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_car_model DROP CONSTRAINT check_dpr_protocol_car_model_3;

begin transaction;

update dpr_protocol_car_model
set discount_type = 'O'
where discount_type is null;

commit;

ALTER TABLE dpr_protocol_car_model ALTER COLUMN discount_type SET NOT NULL;

ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT check_dpr_protocol_car_model_3 CHECK ((discount is null and dealer_rest_margin is null and dealer_rest_margin_amount is null) or
(discount is not null and (dealer_rest_margin is null or dealer_rest_margin_amount is null)));


ALTER TABLE dpr_protocol_car_model_history DROP CONSTRAINT check_dpr_protocol_car_model_history_3;

begin transaction;

update dpr_protocol_car_model_history
set discount_type = 'O'
where discount_type is null;

commit;

ALTER TABLE dpr_protocol_car_model_history ALTER COLUMN discount_type SET NOT NULL;

ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT check_dpr_protocol_car_model_history_3 CHECK ((discount is null and dealer_rest_margin is null and dealer_rest_margin_amount is null) or
(discount is not null and (dealer_rest_margin is null or dealer_rest_margin_amount is null)));





