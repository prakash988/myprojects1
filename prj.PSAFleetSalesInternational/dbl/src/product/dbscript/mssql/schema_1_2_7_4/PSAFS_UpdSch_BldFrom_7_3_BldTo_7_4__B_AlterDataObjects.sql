/*
  Alter database objects

  (c) 2019 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_system_configuration ADD last_dialog_import_at Datetime2(3)
go

begin transaction
go

update dsy_system_configuration
set last_dialog_import_at = '2019-01-01 00:00:00.000';

commit
go

ALTER TABLE dsy_system_configuration ALTER COLUMN last_dialog_import_at Datetime2(3) NOT NULL
go



CREATE TABLE eca_external_car_lcdv_code
(
 external_car_lcdv_code_id Int NOT NULL,
 mandant_id Int NOT NULL,
 car_model_version_name Nvarchar(100) NOT NULL,
 lcdv_code Varchar(16) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_lcdv_code_1 ON eca_external_car_lcdv_code (mandant_id)
go

ALTER TABLE eca_external_car_lcdv_code ADD CONSTRAINT pk_eca_external_car_lcdv_code PRIMARY KEY (external_car_lcdv_code_id)
go

ALTER TABLE eca_external_car_lcdv_code ADD CONSTRAINT ak_eca_external_car_lcdv_code_1 UNIQUE (mandant_id,car_model_version_name,lcdv_code)
go

CREATE TRIGGER tiu_eca_external_car_lcdv_code
  ON eca_external_car_lcdv_code
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_lcdv_code SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_lcdv_code as entity     INNER JOIN inserted as i ON entity.external_car_lcdv_code_id = i.external_car_lcdv_code_id END
go


ALTER TABLE eca_external_car_lcdv_code ADD CONSTRAINT rel_eca_external_car_lcdv_code_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

