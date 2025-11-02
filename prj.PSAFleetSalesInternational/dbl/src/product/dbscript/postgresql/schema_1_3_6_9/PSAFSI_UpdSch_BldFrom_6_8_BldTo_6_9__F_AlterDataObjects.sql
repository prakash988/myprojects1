/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP INDEX uidx_lca_car_model_option_1;
DROP INDEX uidx_lca_car_model_option_2;


CREATE UNIQUE INDEX uidx_lca_car_model_option_1 ON lca_car_model_option (car_model_id,external_car_model_option_id)
WHERE car_model_id is not null
;

CREATE UNIQUE INDEX uidx_lca_car_model_option_2 ON lca_car_model_option (car_model_trn_id,external_car_model_option_id)
WHERE car_model_trn_id is not null
;