/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer ADD email_changed_by Int NULL
go

 ALTER TABLE dcu_customer ADD email_changed_at Datetime2(3) NULL
 go

CREATE INDEX idx_dcu_customer_14 ON dcu_customer (email_changed_by)
go



ALTER TABLE dcu_customer_person ADD email_changed_by Int NULL
go

ALTER TABLE dcu_customer_person ADD email_changed_at Datetime2(3) NULL
go

CREATE INDEX idx_dcu_customer_person_4 ON dcu_customer_person (email_changed_by)
go



ALTER TABLE ecu_external_customer ADD business_customer_number Varchar(10) NULL
go



ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_14 FOREIGN KEY (email_changed_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_4 FOREIGN KEY (email_changed_by) REFERENCES dsy_user (user_id)
go
