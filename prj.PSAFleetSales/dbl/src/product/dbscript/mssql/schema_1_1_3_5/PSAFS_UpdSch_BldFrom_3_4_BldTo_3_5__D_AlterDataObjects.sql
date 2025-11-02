/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_system_configuration ADD max_diff_between_new_application_and_missing_external_car_in_days Int
go

begin transaction
go

update dsy_system_configuration
set max_diff_between_new_application_and_missing_external_car_in_days = 14
go

commit
go

ALTER TABLE dsy_system_configuration ALTER COLUMN max_diff_between_new_application_and_missing_external_car_in_days Int NOT NULL
go




CREATE TABLE dca_car_bonus_application_log
(
 car_bonus_application_log_id Int NOT NULL,
 car_bonus_application_id Int NOT NULL,
 reference_date Datetime2(3) NOT NULL,
 description Nvarchar(max) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dca_car_bonus_application_log_1 ON dca_car_bonus_application_log (car_bonus_application_id)
go

ALTER TABLE dca_car_bonus_application_log ADD CONSTRAINT pk_dca_car_bonus_application_log PRIMARY KEY (car_bonus_application_log_id)
go

CREATE TRIGGER tiu_dca_car_bonus_application_log
  ON dca_car_bonus_application_log
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dca_car_bonus_application_log SET change_date = CURRENT_TIMESTAMP FROM dca_car_bonus_application_log as entity     INNER JOIN inserted as i ON entity.car_bonus_application_log_id = i.car_bonus_application_log_id END
go

ALTER TABLE dca_car_bonus_application_log ADD CONSTRAINT rel_dca_car_bonus_application_log_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id)
go


CREATE UNIQUE INDEX uidx_eca_external_car_1 ON eca_external_car (mandant_id, vin) WHERE vin is not null
go
