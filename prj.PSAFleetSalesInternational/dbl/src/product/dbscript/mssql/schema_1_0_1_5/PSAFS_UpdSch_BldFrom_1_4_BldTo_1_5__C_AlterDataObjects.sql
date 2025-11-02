/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer_person ADD job_name Nvarchar(100) NULL
go

ALTER TABLE dcu_customer_person ADD is_driver Bit NOT NULL
go


ALTER TABLE dcu_customer_person DROP CONSTRAINT rel_dcu_customer_person_4
go

ALTER TABLE dcu_customer_person DROP CONSTRAINT rel_dcu_customer_person_3
go

DROP INDEX idx_dcu_customer_person_4 ON dcu_customer_person
go

DROP INDEX idx_dcu_customer_person_3 ON dcu_customer_person
go

ALTER TABLE dcu_customer_person DROP COLUMN job_id
go


CREATE INDEX idx_dcu_customer_person_3 ON dcu_customer_person (last_consent_to_personal_data_processing_id)
go

ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_3 FOREIGN KEY (last_consent_to_personal_data_processing_id) REFERENCES dcu_consent_to_personal_data_processing (consent_to_personal_data_processing_id)
go
