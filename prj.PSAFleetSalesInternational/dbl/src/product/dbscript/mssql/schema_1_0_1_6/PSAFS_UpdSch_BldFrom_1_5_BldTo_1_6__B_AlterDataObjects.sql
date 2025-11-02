/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dco_contact ADD responsible_user_id Int NULL
go

ALTER TABLE dco_contact ADD is_unreachable Bit NULL
go

EXEC sp_rename 'dco_contact.contact_by', 'contact_created_by', 'COLUMN';
go

EXEC sp_rename 'dco_contact.contact_at', 'contact_created_at', 'COLUMN';
go

begin transaction

update dco_contact
set responsible_user_id = contact_created_by, is_unreachable = 0
go

commit;

ALTER TABLE dco_contact ALTER COLUMN responsible_user_id Int NOT NULL
go

ALTER TABLE dco_contact ALTER COLUMN is_unreachable Bit NOT NULL
go



CREATE INDEX idx_dco_contact_5 ON dco_contact (responsible_user_id)
go

ALTER TABLE dco_contact ADD CONSTRAINT rel_dco_contact_5 FOREIGN KEY (responsible_user_id) REFERENCES dsy_user (user_id)
go




ALTER TABLE dcu_customer ADD customer_care_type Char(1) NULL
        CONSTRAINT customer_care_type_check CHECK (customer_care_type in ('D', 'K'))
go


begin transaction

update dcu_customer
set customer_care_type = 'D'

commit;

ALTER TABLE dcu_customer ALTER COLUMN customer_care_type Char(1) NOT NULL
go

