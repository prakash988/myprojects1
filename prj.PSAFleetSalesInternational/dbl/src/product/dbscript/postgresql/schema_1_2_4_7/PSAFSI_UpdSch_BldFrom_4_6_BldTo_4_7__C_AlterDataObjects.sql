/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dpr_protocol_authorization_discount ADD CONSTRAINT ak_dpr_protocol_authorization_discount_1 UNIQUE (protocol_authorization_car_model_id,promo_code_id,discount_value_type);