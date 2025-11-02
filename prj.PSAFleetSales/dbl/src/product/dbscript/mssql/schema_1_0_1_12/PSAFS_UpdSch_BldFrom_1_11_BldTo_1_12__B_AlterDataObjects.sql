/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/


DROP INDEX idx_dsy_dealer_person_2 ON dsy_dealer_person
go

ALTER TABLE dsy_dealer_person DROP CONSTRAINT rel_dsy_dealer_person_2
go

ALTER TABLE dsy_dealer_person ADD sso_user_id Int NULL
go

ALTER TABLE dsy_dealer_person DROP COLUMN user_id
go

CREATE INDEX idx_dsy_dealer_person_2 ON dsy_dealer_person (sso_user_id)
go




ALTER TABLE dcu_customer ALTER COLUMN street_number Varchar(20) NULL
go

ALTER TABLE dcu_customer DROP COLUMN employee_count_changed_at
go

ALTER TABLE dcu_customer ADD customer_address_changed_by Int NULL
go

ALTER TABLE dcu_customer ADD customer_address_changed_at Datetime2(3) NULL
go

ALTER TABLE dcu_customer ADD customer_profile_changed_by Int NULL
go

ALTER TABLE dcu_customer ADD customer_profile_changed_at Datetime2(3) NULL
go

ALTER TABLE dcu_customer ADD vehicle_profile_changed_by Int NULL
go

ALTER TABLE dcu_customer ADD vehicle_profile_changed_at Datetime2(3) NULL
go

CREATE INDEX idx_dcu_customer_10 ON dcu_customer (customer_address_changed_by)
go

CREATE INDEX idx_dcu_customer_11 ON dcu_customer (customer_profile_changed_by)
go

CREATE INDEX idx_dcu_customer_12 ON dcu_customer (vehicle_profile_changed_by)
go



ALTER TABLE lsy_financing_provider ADD mandant_id Int NOT NULL
go

CREATE INDEX idx_lsy_financing_provider_1 ON lsy_financing_provider (mandant_id)
go

ALTER TABLE lsy_financing_provider DROP CONSTRAINT ak_lsy_financing_provider_1
go

ALTER TABLE lsy_financing_provider ADD CONSTRAINT ak_lsy_financing_provider_1 UNIQUE (mandant_id,financing_provider_name)
go



CREATE TABLE esy_sso_user
(
 sso_user_id Int NOT NULL,
 user_ident Varchar(30) NOT NULL,
 mandant_id Int NOT NULL,
 user_id Int NULL,
 first_name Nvarchar(30) NOT NULL,
 last_name Nvarchar(50) NOT NULL,
 rrdi_number Varchar(10) NOT NULL,
 active Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go


CREATE INDEX idx_esy_sso_user_1 ON esy_sso_user (mandant_id)
go

CREATE INDEX idx_esy_sso_user_2 ON esy_sso_user (user_id)
go

ALTER TABLE esy_sso_user ADD CONSTRAINT pk_esy_sso_user PRIMARY KEY (sso_user_id)
go

ALTER TABLE esy_sso_user ADD CONSTRAINT ak_esy_sso_user_1 UNIQUE (user_ident,mandant_id)
go


ALTER TABLE dsy_dealer ALTER COLUMN street_number Varchar(20) NULL
go


ALTER TABLE dcu_customer_person ALTER COLUMN street_number Varchar(20) NULL
go


ALTER TABLE lsy_financing_provider ADD CONSTRAINT rel_lsy_financing_provider_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE esy_sso_user ADD CONSTRAINT rel_esy_sso_user_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE esy_sso_user ADD CONSTRAINT rel_esy_sso_user_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_10 FOREIGN KEY (customer_address_changed_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_11 FOREIGN KEY (customer_profile_changed_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_12 FOREIGN KEY (vehicle_profile_changed_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dsy_dealer_person ADD CONSTRAINT rel_dsy_dealer_person_2 FOREIGN KEY (sso_user_id) REFERENCES esy_sso_user (sso_user_id)
go


ALTER TABLE lcu_customer_origin_group ADD is_dealer_group Bit NULL
go

begin transaction
go

update lcu_customer_origin_group
set is_dealer_group = case when customer_origin_group_name = 'Lokal erfasst' then 1 else 0 end
go

commit
go

ALTER TABLE lcu_customer_origin_group ALTER COLUMN is_dealer_group Bit NOT NULL
go

