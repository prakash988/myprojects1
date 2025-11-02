/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_profitability_study_car_model ADD specific_degradation_percentage Numeric(5,2);
ALTER TABLE dpr_profitability_study_car_model ADD service_contract_maintenance_amount Numeric(10,2);
ALTER TABLE dpr_profitability_study_car_model ADD warranty_conditions_amount Numeric(10,2);

begin transaction;

update dpr_profitability_study_car_model
set specific_degradation_percentage = specific_degradation;

commit;

ALTER TABLE dpr_profitability_study_car_model DROP COLUMN specific_degradation;
ALTER TABLE dpr_profitability_study_car_model DROP COLUMN service_contract_maintenance;
ALTER TABLE dpr_profitability_study_car_model DROP COLUMN warranty_conditions;


