/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP INDEX uidx_lca_car_model_version_2;
DROP INDEX uidx_lca_car_model_version_3;
DROP INDEX uidx_lca_car_model_version_4;

CREATE UNIQUE INDEX uidx_lca_car_model_version_2 ON lca_car_model_version (car_model_trn_id,external_car_model_version_id)
WHERE car_model_trn_id is not null
;


DROP INDEX uidx_lca_car_model_option_2;
DROP INDEX uidx_lca_car_model_option_3;
DROP INDEX uidx_lca_car_model_option_4;

CREATE UNIQUE INDEX uidx_lca_car_model_option_2 ON lca_car_model_option (car_model_trn_id)
WHERE car_model_trn_id is not null
;

CREATE INDEX IF NOT EXISTS idx_dcu_customer_person_6 ON dcu_customer_person (customer_id,first_name,last_name);
