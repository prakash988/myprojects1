/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


CREATE TABLE dca_car_bonus_application_advertising_subsidy_export
(
 car_bonus_application_advertising_subsidy_export_id Int NOT NULL,
 car_bonus_application_id Int NOT NULL,
 external_system_log_id Int NOT NULL,
 advertising_subsidy_type Char(1) NOT NULL
        CONSTRAINT advertising_subsidy_type_check_2 CHECK (advertising_subsidy_type in ('P', 'E')),
 advertising_subsidy Numeric(10,2) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dca_car_bonus_application_advertising_subsidy_export_1 ON dca_car_bonus_application_advertising_subsidy_export (car_bonus_application_id)
go

CREATE INDEX idx_dca_car_bonus_application_advertising_subsidy_export_2 ON dca_car_bonus_application_advertising_subsidy_export (external_system_log_id)
go

ALTER TABLE dca_car_bonus_application_advertising_subsidy_export ADD CONSTRAINT pk_dca_car_bonus_application_advertising_subsidy_export PRIMARY KEY (car_bonus_application_advertising_subsidy_export_id)
go

ALTER TABLE dca_car_bonus_application_advertising_subsidy_export ADD CONSTRAINT ak_dca_car_bonus_application_advertising_subsidy_export_1 UNIQUE (car_bonus_application_id,external_system_log_id)
go

CREATE TRIGGER tiu_dca_car_bonus_application_advertising_subsidy_export
  ON dca_car_bonus_application_advertising_subsidy_export
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dca_car_bonus_application_advertising_subsidy_export SET change_date = CURRENT_TIMESTAMP FROM dca_car_bonus_application_advertising_subsidy_export as entity     INNER JOIN inserted as i ON entity.car_bonus_application_advertising_subsidy_export_id = i.car_bonus_application_advertising_subsidy_export_id END
go



begin transaction
go

insert into dca_car_bonus_application_advertising_subsidy_export (
  car_bonus_application_advertising_subsidy_export_id,
  car_bonus_application_id,
  external_system_log_id,
  advertising_subsidy_type,
  advertising_subsidy
)
select cba.car_bonus_application_id, cba.car_bonus_application_id, cba.advertising_subsidy_export_log_id, coalesce(co.advertising_subsidy_type, 'E'), coalesce(ccmb.advertising_subsidy, 0)
from dca_car_bonus_application cba
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id) 
     join dcu_contract co on (co.contract_id = cp.contract_id)
where cba.advertising_subsidy_export_log_id is not null;

insert into dsy_table_sequence (
sequence_name,
sequence_value
)
values (
  's_dca_car_bonus_application_advertising_subsidy_export',
  1000000
);

update dsy_table_sequence
set sequence_value = (select coalesce(max(car_bonus_application_advertising_subsidy_export_id) + 1, 1000000) from dca_car_bonus_application_advertising_subsidy_export)
where sequence_name = 's_dca_car_bonus_application_advertising_subsidy_export';


commit
go



ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_8
go


ALTER TABLE dca_car_bonus_application DROP COLUMN advertising_subsidy_export_log_id
go



ALTER TABLE dca_car_bonus_application ADD advertising_subsidy_export_required Bit
go

begin transaction
go

update dca_car_bonus_application
set advertising_subsidy_export_required = 0
go

commit
go

ALTER TABLE dca_car_bonus_application ALTER COLUMN advertising_subsidy_export_required Bit NOT NULL
go



ALTER TABLE dca_car_bonus_application_advertising_subsidy_export ADD CONSTRAINT rel_dca_car_bonus_application_advertising_subsidy_export_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id)
go
ALTER TABLE dca_car_bonus_application_advertising_subsidy_export ADD CONSTRAINT rel_dca_car_bonus_application_advertising_subsidy_export_2 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id)
go
