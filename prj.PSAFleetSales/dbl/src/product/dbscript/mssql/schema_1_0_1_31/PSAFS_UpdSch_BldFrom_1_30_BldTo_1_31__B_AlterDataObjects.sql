/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/


ALTER TABLE lcu_customer_interest_group ADD customer_interest_type Char(1) NULL
        CONSTRAINT customer_interest_type_check CHECK (customer_interest_type in ('C', 'P'))
go


begin transaction
go

update lcu_customer_interest_group
set customer_interest_type = 'P'
go

commit
go

ALTER TABLE lcu_customer_interest_group ALTER COLUMN customer_interest_type Char(1) NOT NULL
go




CREATE TABLE dcu_customer_customer_interest
(
 customer_customer_interest_id Int NOT NULL,
 customer_id Int NOT NULL,
 customer_interest_id Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_customer_interest_1 ON dcu_customer_customer_interest (customer_id)
go

CREATE INDEX idx_dcu_customer_customer_interest_2 ON dcu_customer_customer_interest (customer_interest_id)
go

ALTER TABLE dcu_customer_customer_interest ADD CONSTRAINT pk_dcu_customer_customer_interest PRIMARY KEY (customer_customer_interest_id)
go

ALTER TABLE dcu_customer_customer_interest ADD CONSTRAINT ak_dcu_customer_customer_selection_1 UNIQUE (customer_id,customer_interest_id)
go

CREATE TRIGGER tiu_dcu_customer_customer_interest
  ON dcu_customer_customer_interest
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_customer_interest SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM dcu_customer_customer_interest as entity     INNER JOIN inserted as i ON entity.customer_customer_interest_id = i.customer_customer_interest_id END
go



CREATE TABLE dcu_customer_selection
(
 customer_selection_id Int NOT NULL,
 mandant_id Int NOT NULL,
 customer_selection_name Nvarchar(100) NOT NULL,
 exported_by Int NULL,
 exported_at Datetime2(3) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_selection_1 ON dcu_customer_selection (mandant_id)
go

CREATE INDEX idx_dcu_customer_selection_2 ON dcu_customer_selection (exported_by)
go

ALTER TABLE dcu_customer_selection ADD CONSTRAINT pk_dcu_customer_selection PRIMARY KEY (customer_selection_id)
go

ALTER TABLE dcu_customer_selection ADD CONSTRAINT ak_dcu_customer_selection_1 UNIQUE (mandant_id,customer_selection_name)
go

CREATE TRIGGER tiu_dcu_customer_selection
  ON dcu_customer_selection
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_selection SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM dcu_customer_selection as entity     INNER JOIN inserted as i ON entity.customer_selection_id = i.customer_selection_id END
go



CREATE TABLE dcu_customer_selection_member
(
 customer_selection_member_id Int NOT NULL,
 customer_selection_id Int NOT NULL,
 customer_id Int NOT NULL,
 customer_person_id Int NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_selection_member_1 ON dcu_customer_selection_member (customer_selection_id)
go

CREATE INDEX idx_dcu_customer_selection_member_2 ON dcu_customer_selection_member (customer_id)
go

CREATE INDEX idx_dcu_customer_selection_member_3 ON dcu_customer_selection_member (customer_person_id)
go

CREATE UNIQUE INDEX uidx_dcu_customer_selection_member_1 ON dcu_customer_selection_member (customer_selection_id,customer_id,customer_person_id)
go

ALTER TABLE dcu_customer_selection_member ADD CONSTRAINT pk_dcu_customer_selection_member PRIMARY KEY (customer_selection_member_id)
go

CREATE TRIGGER tiu_dcu_customer_selection_member
  ON dcu_customer_selection_member
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dcu_customer_selection_member SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM dcu_customer_selection_member as entity     INNER JOIN inserted as i ON entity.customer_selection_member_id = i.customer_selection_member_id END
go


CREATE VIEW v_customer_interest_for_grid
 AS
  select
  ci.customer_interest_id as customer_interest_id,
  cig.mandant_id as mandant_id,
  cig.customer_interest_group_name as customer_interest_group_name,
  ci.customer_interest_name as customer_interest_name,
  cig.customer_interest_type as customer_interest_type,
  ci.active as active,            
  dbo.resolveDisplayName(u.first_name, u.last_name) as created_by_user_name,
  ci.create_date as created_at 
  
from lcu_customer_interest ci
     join lcu_customer_interest_group cig on (cig.customer_interest_group_id = ci.customer_interest_group_id)
     left outer join dsy_user u on (u.user_id = ci.create_user_id)
go


CREATE VIEW v_customer_selection_for_grid
 AS
  select
  cs.customer_selection_id as customer_selection_id,
  cs.mandant_id as mandant_id,
  cs.customer_selection_name as customer_selection_name,
  (select count(*) from dcu_customer_selection_member csm where csm.customer_selection_id = cs.customer_selection_id) as customer_count, 
  (select count(*) from dcu_customer_selection_member csm where csm.customer_selection_id = cs.customer_selection_id and csm.customer_person_id is not null) as customer_person_count,
  dbo.resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cs.create_date as created_at,   
  dbo.resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cs.change_date as changed_at,   
  dbo.resolveDisplayName(ce.first_name, ce.last_name) as exported_by_user_name,
  cs.exported_at as exported_at  
  
from dcu_customer_selection cs
     left outer join dsy_user cru on (cru.user_id = cs.create_user_id)
     left outer join dsy_user chu on (chu.user_id = cs.change_user_id)
     left outer join dsy_user ce on (ce.user_id = cs.exported_by)          

go



ALTER TABLE dcu_customer_customer_interest ADD CONSTRAINT rel_dcu_customer_customer_interest_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_customer_interest ADD CONSTRAINT rel_dcu_customer_customer_interest_2 FOREIGN KEY (customer_interest_id) REFERENCES lcu_customer_interest (customer_interest_id)
go
ALTER TABLE dcu_customer_selection ADD CONSTRAINT rel_dcu_customer_selection_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dcu_customer_selection_member ADD CONSTRAINT rel_dcu_customer_selection_member_1 FOREIGN KEY (customer_selection_id) REFERENCES dcu_customer_selection (customer_selection_id)
go
ALTER TABLE dcu_customer_selection_member ADD CONSTRAINT rel_dcu_customer_selection_member_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_selection_member ADD CONSTRAINT rel_dcu_customer_selection_member_3 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id)
go
ALTER TABLE dcu_customer_selection ADD CONSTRAINT rel_dcu_customer_selection_2 FOREIGN KEY (exported_by) REFERENCES dsy_user (user_id)
go