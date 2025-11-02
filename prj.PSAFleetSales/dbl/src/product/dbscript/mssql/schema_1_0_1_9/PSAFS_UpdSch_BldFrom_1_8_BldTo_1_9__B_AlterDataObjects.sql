/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_dealer ADD main_dealer_id Int NULL
go

ALTER TABLE dsy_dealer ADD is_mandant_dealer Bit NULL
go

ALTER TABLE dsy_dealer ADD is_owned_by_mandant Bit NULL
go

begin transaction

update dsy_dealer
set is_mandant_dealer = 0, is_owned_by_mandant = 0
go

commit
go

ALTER TABLE dsy_dealer ALTER COLUMN is_mandant_dealer Bit NOT NULL
go

ALTER TABLE dsy_dealer ALTER COLUMN is_owned_by_mandant Bit NOT NULL
go


CREATE INDEX idx_dsy_dealer_5 ON dsy_dealer (main_dealer_id)
go



CREATE TABLE dcu_contract
(
 contract_id Int NOT NULL,
 last_contract_history_id Int NULL,
 customer_id Int NOT NULL,
 dealer_id Int NOT NULL,
 valid_since Datetime2(3) NOT NULL,
 valid_until Datetime2(3) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_contract_1 ON dcu_contract (customer_id)
go

CREATE INDEX idx_dcu_contract_2 ON dcu_contract (dealer_id)
go

CREATE INDEX idx_dcu_contract_3 ON dcu_contract (last_contract_history_id)
go

ALTER TABLE dcu_contract ADD CONSTRAINT pk_dcu_contract PRIMARY KEY (contract_id)
go



CREATE TABLE lcu_contract_type
(
 contract_type_id Int NOT NULL,
 contract_type_group_id Int NOT NULL,
 contract_type_code Varchar(30) NOT NULL,
 contract_type_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_contract_type_1 ON lcu_contract_type (contract_type_group_id)
go

ALTER TABLE lcu_contract_type ADD CONSTRAINT pk_lcu_contract_type PRIMARY KEY (contract_type_id)
go

ALTER TABLE lcu_contract_type ADD CONSTRAINT ak_lcu_contract_type_1 UNIQUE (contract_type_group_id,contract_type_code)
go



CREATE TABLE lcu_contract_type_group
(
 contract_type_group_id Int NOT NULL,
 mandant_id Int NOT NULL,
 contract_type_group_code Varchar(30) NOT NULL,
 contract_type_group_name Nvarchar(50) NOT NULL,
 visible Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_contract_type_group_1 ON lcu_contract_type_group (mandant_id)
go

ALTER TABLE lcu_contract_type_group ADD CONSTRAINT pk_lcu_contract_type_group PRIMARY KEY (contract_type_group_id)
go

ALTER TABLE lcu_contract_type_group ADD CONSTRAINT ak_lcu_contract_type_group_1 UNIQUE (mandant_id,contract_type_group_code)
go



CREATE TABLE dcu_contract_history
(
 contract_history_id Int NOT NULL,
 contract_id Int NOT NULL,
 contract_type_id Int NOT NULL,
 contract_state Char(1) NOT NULL
        CONSTRAINT customer_contract_state_check CHECK (contract_state in ('P', 'R', 'B', 'K', 'U', 'L', 'A', 'E', 'F', 'C')),
 new_contract_not_required Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_contract_history_1 ON dcu_contract_history (contract_id)
go

CREATE INDEX idx_dcu_contract_history_2 ON dcu_contract_history (contract_type_id)
go

ALTER TABLE dcu_contract_history ADD CONSTRAINT pk_dcu_contract_history PRIMARY KEY (contract_history_id)
go



ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_5 FOREIGN KEY (main_dealer_id) REFERENCES dsy_dealer (dealer_id)
go
ALTER TABLE dcu_contract ADD CONSTRAINT rel_dcu_contract_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_contract ADD CONSTRAINT rel_dcu_contract_2 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id)
go
ALTER TABLE lcu_contract_type_group ADD CONSTRAINT rel_lcu_contract_type_group_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE lcu_contract_type ADD CONSTRAINT rel_lcu_contract_type_1 FOREIGN KEY (contract_type_group_id) REFERENCES lcu_contract_type_group (contract_type_group_id)
go
ALTER TABLE dcu_contract_history ADD CONSTRAINT rel_dcu_contract_history_1 FOREIGN KEY (contract_id) REFERENCES dcu_contract (contract_id)
go
ALTER TABLE dcu_contract ADD CONSTRAINT rel_dcu_contract_3 FOREIGN KEY (last_contract_history_id) REFERENCES dcu_contract_history (contract_history_id)
go
ALTER TABLE dcu_contract_history ADD CONSTRAINT rel_dcu_contract_history_2 FOREIGN KEY (contract_type_id) REFERENCES lcu_contract_type (contract_type_id)
go


