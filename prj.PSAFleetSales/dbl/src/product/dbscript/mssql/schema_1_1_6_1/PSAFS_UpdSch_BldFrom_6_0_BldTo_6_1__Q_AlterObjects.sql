/*
  Alter objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/


DROP INDEX idx_dca_car_bonus_application_4 ON dca_car_bonus_application
go

ALTER TABLE dca_car_bonus_application alter column contract_car_model_bonus_id Int NOT NULL
go

CREATE INDEX idx_dca_car_bonus_application_4 ON dca_car_bonus_application (contract_car_model_bonus_id)
go
