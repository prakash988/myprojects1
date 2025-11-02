/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_system_configuration ADD usage_of_expired_customer_contract_in_days Int NULL
go

ALTER TABLE dsy_system_configuration ADD opt_in_email_response_in_days Int NULL
go

begin transaction
go

update dsy_system_configuration
set usage_of_expired_customer_contract_in_days = 365, opt_in_email_response_in_days = 45
go

commit
go

ALTER TABLE dsy_system_configuration ALTER COLUMN usage_of_expired_customer_contract_in_days Int NOT NULL
go

ALTER TABLE dsy_system_configuration ALTER COLUMN opt_in_email_response_in_days Int NOT NULL
go



ALTER TABLE dca_car_bonus_application ADD car_bonus_application_export_log_id Int NULL
go

ALTER TABLE dca_car_bonus_application ADD advertising_subsidy_export_log_id Int NULL
go

ALTER TABLE dca_car_bonus_application DROP COLUMN sent_to_external_system_at
go

ALTER TABLE dca_car_bonus_application ADD car_bonus_application_number Varchar(10) NULL
go

begin transaction
go

update dca_car_bonus_application
set car_bonus_application_number = car_bonus_application_id
go

commit
go

ALTER TABLE dca_car_bonus_application ALTER COLUMN car_bonus_application_number Varchar(10) NOT NULL
go


CREATE TABLE dsy_external_system_log
(
 external_system_log_id Int NOT NULL,
 external_system_id Int NOT NULL,
 operation_type Char(1) NOT NULL
        CONSTRAINT external_system_operation_type_check CHECK (operation_type in ('I', 'E')),
 performed_by Int NOT NULL,
 performed_at Datetime2(3) NOT NULL,
 data_export_type Varchar(10) NULL
        CONSTRAINT external_system_data_export_type_check CHECK (data_export_type in ('ECBA', 'EAS')),
 processed_record_count Int NULL,
 document_id Int NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dsy_external_system_log_1 ON dsy_external_system_log (external_system_id)
go

CREATE INDEX idx_dsy_external_system_log_2 ON dsy_external_system_log (performed_by)
go

CREATE INDEX idx_dsy_external_system_log_3 ON dsy_external_system_log (document_id)
go

ALTER TABLE dsy_external_system_log ADD CONSTRAINT pk_dsy_external_system_log PRIMARY KEY (external_system_log_id)
go

CREATE TRIGGER tiu_dsy_external_system_log
  ON dsy_external_system_log
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_external_system_log SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM dsy_external_system_log as entity     INNER JOIN inserted as i ON entity.external_system_log_id = i.external_system_log_id END
go



CREATE TABLE dca_car_bonus_application_number_sequence
(
 car_bonus_application_number_sequence_id Int NOT NULL,
 mandant_id Int NOT NULL,
 next_car_bonus_application_number Varchar(10) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dca_car_bonus_application_number_sequence_1 ON dca_car_bonus_application_number_sequence (mandant_id)
go

ALTER TABLE dca_car_bonus_application_number_sequence ADD CONSTRAINT pk_dca_car_bonus_application_number_sequence PRIMARY KEY (car_bonus_application_number_sequence_id)
go

CREATE TRIGGER tiu_dca_car_bonus_application_number_sequence
  ON dca_car_bonus_application_number_sequence
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dca_car_bonus_application_number_sequence SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM dca_car_bonus_application_number_sequence as entity     INNER JOIN inserted as i ON entity.car_bonus_application_number_sequence_id = i.car_bonus_application_number_sequence_id END
go



CREATE TABLE dcu_customer_opt_in_email
(
 customer_opt_in_email_id Int NOT NULL,
 customer_id Int NOT NULL,
 email_id Int NOT NULL,
 sent_by Int NOT NULL,
 sent_at Datetime2(3) NOT NULL,
 email Varchar(100) NOT NULL,
 email_support_type Char(1) NOT NULL
        CONSTRAINT email_support_type_check_3 CHECK (email_support_type in ('N', 'R', 'C')),
 response_received_at Datetime2(3) NULL,
 canceled_at Datetime2(3) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL,
  CONSTRAINT check_dcu_customer_opt_in_email_1 CHECK ((response_received_at is null or canceled_at is null))
)
go

CREATE INDEX idx_dcu_customer_opt_in_email_1 ON dcu_customer_opt_in_email (customer_id)
go

CREATE INDEX idx_dcu_customer_opt_in_email_2 ON dcu_customer_opt_in_email (email_id)
go

CREATE INDEX idx_dcu_customer_opt_in_email_3 ON dcu_customer_opt_in_email (sent_by)
go

ALTER TABLE dcu_customer_opt_in_email ADD CONSTRAINT pk_dcu_customer_opt_in_email PRIMARY KEY (customer_opt_in_email_id)
go

ALTER TABLE dcu_customer_opt_in_email ADD CONSTRAINT ak_dcu_customer_opt_in_email_1 UNIQUE (customer_id,email_id)
go

CREATE TRIGGER tiu_dcu_customer_opt_in_email
  ON dcu_customer_opt_in_email
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_opt_in_email SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM dcu_customer_opt_in_email as entity     INNER JOIN inserted as i ON entity.customer_opt_in_email_id = i.customer_opt_in_email_id END
go



CREATE TABLE dcu_customer_person_opt_in_email
(
 customer_person_opt_in_email_id Int NOT NULL,
 customer_person_id Int NOT NULL,
 email_id Int NOT NULL,
 sent_by Int NOT NULL,
 sent_at Datetime2(3) NOT NULL,
 email Varchar(100) NOT NULL,
 email_support_type Char(1) NOT NULL
        CONSTRAINT email_support_type_check_4 CHECK (email_support_type in ('N', 'R', 'C')),
 response_received_at Datetime2(3) NULL,
 canceled_at Datetime2(3) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL,
  CONSTRAINT check_dcu_customer_person_opt_in_email_1 CHECK ((response_received_at is null or canceled_at is null))
)
go

CREATE INDEX idx_dcu_customer_person_opt_in_email_1 ON dcu_customer_person_opt_in_email (customer_person_id)
go

CREATE INDEX idx_dcu_customer_person_opt_in_email_2 ON dcu_customer_person_opt_in_email (email_id)
go

CREATE INDEX idx_dcu_customer_person_opt_in_email_3 ON dcu_customer_person_opt_in_email (sent_by)
go

ALTER TABLE dcu_customer_person_opt_in_email ADD CONSTRAINT pk_dcu_customer_person_opt_in_email PRIMARY KEY (customer_person_opt_in_email_id)
go

CREATE TRIGGER tiu_dcu_customer_person_opt_in_email
  ON dcu_customer_person_opt_in_email
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_person_opt_in_email SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM dcu_customer_person_opt_in_email as entity     INNER JOIN inserted as i ON entity.customer_person_opt_in_email_id = i.customer_person_opt_in_email_id END
go


ALTER FUNCTION resolveCarBonusApplicationState (@aCarBonusApplicationId bigint)
RETURNS Char(1)
BEGIN
  DECLARE @carBonusApplicationExportLogId bigint;     
  DECLARE @amount Numeric(10,2);     
  DECLARE @state char(1);     

  select @amount = sum(cbap.amount)
  from dca_car_bonus_application_payment cbap
  where cbap.car_bonus_application_id = @aCarBonusApplicationId;

  if ((@amount is null) or (@amount = 0)) begin

    select @carBonusApplicationExportLogId = cba.car_bonus_application_export_log_id
    from dca_car_bonus_application cba
    where cba.car_bonus_application_id = @aCarBonusApplicationId;

    if (@carBonusApplicationExportLogId is null) 
      SET @state = 'A';
    else     
      SET @state = 'T';
  end else  
    SET @state = 'P';

  return @state;
END
go

CREATE VIEW v_external_system_log_for_grid
 AS
  select 
  esl.external_system_log_id as external_system_log_id,
  esl.external_system_id as external_system_id,
  esl.operation_type as operation_type,
  dbo.resolveDisplayName(u.first_name, u.last_name) as performed_by_user_name,
  esl.performed_at as performed_at,
  esl.data_export_type as data_export_type,
  esl.processed_record_count as processed_record_count,
  esl.document_id as document_id
  
from dsy_external_system_log esl
     join dsy_user u on (u.user_id = esl.performed_by)

go

ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id)
go
ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_2 FOREIGN KEY (performed_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_3 FOREIGN KEY (document_id) REFERENCES dre_document (document_id)
go
ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_7 FOREIGN KEY (car_bonus_application_export_log_id) REFERENCES dsy_external_system_log (external_system_log_id)
go
ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_8 FOREIGN KEY (advertising_subsidy_export_log_id) REFERENCES dsy_external_system_log (external_system_log_id)
go
ALTER TABLE dca_car_bonus_application_number_sequence ADD CONSTRAINT rel_dca_car_bonus_application_number_sequence_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dcu_customer_opt_in_email ADD CONSTRAINT rel_dcu_customer_opt_in_email_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_opt_in_email ADD CONSTRAINT rel_dcu_customer_opt_in_email_2 FOREIGN KEY (email_id) REFERENCES dsy_email (email_id)
go
ALTER TABLE dcu_customer_opt_in_email ADD CONSTRAINT rel_dcu_customer_opt_in_email_3 FOREIGN KEY (sent_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dcu_customer_person_opt_in_email ADD CONSTRAINT rel_dcu_customer_person_opt_in_email_1 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id)
go
ALTER TABLE dcu_customer_person_opt_in_email ADD CONSTRAINT rel_dcu_customer_person_opt_in_email_2 FOREIGN KEY (email_id) REFERENCES dsy_email (email_id)
go
ALTER TABLE dcu_customer_person_opt_in_email ADD CONSTRAINT rel_dcu_customer_person_opt_in_email_3 FOREIGN KEY (sent_by) REFERENCES dsy_user (user_id)
go
