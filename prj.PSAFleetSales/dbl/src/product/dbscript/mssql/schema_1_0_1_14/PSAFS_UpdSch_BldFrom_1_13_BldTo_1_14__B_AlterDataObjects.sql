/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_user ADD active Bit NULL
go

begin transaction
go

update dsy_user
set active = 1
go

commit
go

ALTER TABLE dsy_user ALTER COLUMN active Bit NOT NULL
go



ALTER TABLE dcu_customer ADD customer_dealer_access_type Char(1) NULL
        CONSTRAINT customer_dealer_access_type_check CHECK (customer_dealer_access_type in ('A', 'N', 'D'))
go


EXEC sp_rename 'dcu_consent_to_personal_data_processing.phone_allowed', 'phone_not_allowed', 'COLUMN';
go

EXEC sp_rename 'dcu_consent_to_personal_data_processing.mobile_allowed', 'mobile_not_allowed', 'COLUMN';
go

EXEC sp_rename 'dcu_consent_to_personal_data_processing.post_allowed', 'post_not_allowed', 'COLUMN';
go

EXEC sp_rename 'dcu_consent_to_personal_data_processing.email_allowed', 'email_not_allowed', 'COLUMN';
go

ALTER TABLE dcu_consent_to_personal_data_processing ADD undeliverable_address Bit NULL
go

ALTER TABLE dcu_consent_to_personal_data_processing ADD market_research_not_allowed Bit NULL
go

ALTER TABLE dcu_consent_to_personal_data_processing ADD incorrect_address Bit NULL
go

ALTER TABLE dcu_consent_to_personal_data_processing ADD customer_person_deceased Bit NULL
go

begin transaction
go

update dcu_consent_to_personal_data_processing
set phone_not_allowed = case when phone_not_allowed = 1 then 0 else 1 end,
    mobile_not_allowed = case when mobile_not_allowed = 1 then 0 else 1 end,
    post_not_allowed = case when post_not_allowed = 1 then 0 else 1 end,
    email_not_allowed = case when email_not_allowed = 1 then 0 else 1 end,
    undeliverable_address = 0,
    market_research_not_allowed = 0,
    incorrect_address = 0,
    customer_person_deceased = 0

go

commit
go

ALTER TABLE dcu_consent_to_personal_data_processing ALTER COLUMN undeliverable_address Bit NOT NULL
go

ALTER TABLE dcu_consent_to_personal_data_processing ALTER COLUMN market_research_not_allowed Bit NOT NULL
go

ALTER TABLE dcu_consent_to_personal_data_processing ALTER COLUMN incorrect_address Bit NOT NULL
go

ALTER TABLE dcu_consent_to_personal_data_processing ALTER COLUMN customer_person_deceased Bit NOT NULL
go



ALTER TABLE dcu_contract_history ADD contract_usage_type Varchar(10) NOT NULL
go


EXEC sp_rename 'dcu_contract_car_model_bonus.comment', 'car_model_comment', 'COLUMN';
go

ALTER TABLE dcu_contract_car_model_bonus ADD bonus_comment Nvarchar(max) NULL
go



CREATE TABLE dcu_customer_dealer_access
(
 customer_dealer_access_id Int NOT NULL,
 customer_id Int NOT NULL,
 dealer_id Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_dealer_access_1 ON dcu_customer_dealer_access (customer_id)
go

CREATE INDEX idx_dcu_customer_dealer_access_2 ON dcu_customer_dealer_access (dealer_id)
go

ALTER TABLE dcu_customer_dealer_access ADD CONSTRAINT pk_dcu_customer_dealer_access PRIMARY KEY (customer_dealer_access_id)
go

ALTER TABLE dcu_customer_dealer_access ADD CONSTRAINT ak_dcu_customer_dealer_access_1 UNIQUE (customer_id,dealer_id)
go



CREATE TABLE lcu_contract_type_user_role
(
 contract_type_user_role_id Int NOT NULL,
 contract_type_id Int NOT NULL,
 user_role_def_id Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_contract_type_user_role_1 ON lcu_contract_type_user_role (contract_type_id)
go

CREATE INDEX idx_lcu_contract_type_user_role_2 ON lcu_contract_type_user_role (user_role_def_id)
go

ALTER TABLE lcu_contract_type_user_role ADD CONSTRAINT pk_lcu_contract_type_user_role PRIMARY KEY (contract_type_user_role_id)
go

ALTER TABLE lcu_contract_type_user_role ADD CONSTRAINT ak_lcu_contract_type_user_role_1 UNIQUE (contract_type_id,user_role_def_id)
go



CREATE TABLE dcu_customer_business_number_sequence
(
 customer_business_number_sequence_id Int NOT NULL,
 mandant_id Int NOT NULL,
 next_customer_business_number Varchar(10) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE UNIQUE INDEX uidx_dcu_customer_business_number_sequence_1 ON dcu_customer_business_number_sequence (mandant_id)
go

ALTER TABLE dcu_customer_business_number_sequence ADD CONSTRAINT pk_customer_business_number_sequence PRIMARY KEY (customer_business_number_sequence_id)
go


ALTER TABLE dcu_customer_dealer_access ADD CONSTRAINT rel_dcu_customer_dealer_access_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_dealer_access ADD CONSTRAINT rel_dcu_customer_dealer_access_2 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id)
go
ALTER TABLE lcu_contract_type_user_role ADD CONSTRAINT rel_lcu_contract_type_user_role_1 FOREIGN KEY (contract_type_id) REFERENCES lcu_contract_type (contract_type_id)
go
ALTER TABLE lcu_contract_type_user_role ADD CONSTRAINT rel_lcu_contract_type_user_role_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id)
go
ALTER TABLE dcu_customer_business_number_sequence ADD CONSTRAINT rel_dcu_customer_business_number_sequence_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
