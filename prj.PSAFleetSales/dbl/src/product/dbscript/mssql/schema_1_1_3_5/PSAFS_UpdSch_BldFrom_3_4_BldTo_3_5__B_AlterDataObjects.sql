/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_user ADD phone Varchar(20) NULL
go


DROP INDEX idx_dcu_customer_user_3 ON dcu_customer_user
go

ALTER TABLE dcu_customer_user ALTER COLUMN salutation_id Int NOT NULL
go

CREATE INDEX idx_dcu_customer_user_3 ON dcu_customer_user (salutation_id)
go

ALTER TABLE dcu_customer_user ALTER COLUMN street Nvarchar(50) NOT NULL
go


ALTER TABLE dcu_customer_user ALTER COLUMN street_number Varchar(20) NOT NULL
go


ALTER TABLE dcu_customer_user ALTER COLUMN city Nvarchar(50) NOT NULL
go


ALTER TABLE dcu_customer_user ALTER COLUMN zip Varchar(10) NOT NULL
go


