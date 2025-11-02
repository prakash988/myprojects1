/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dpr_protocol_solicitation_analysis_car_model DROP CONSTRAINT ak_dpr_protocol_solicitation_analysis_car_model;

CREATE UNIQUE INDEX uidx_dpr_protocol_solicitation_analysis_car_model_1 ON dpr_protocol_solicitation_analysis_car_model (scoring_group_protocol_base_condition_id,protocol_base_condition_car_model_id,zm_sales_area_id,dealer_sales_area_id,dealer_id,dealer_person_id);
