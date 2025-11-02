/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer_user ADD is_consent_to_personal_data_processing_given Bit NULL
go

ALTER TABLE dcu_customer_user ADD consent_to_personal_data_processing_given_by Int NULL
go

ALTER TABLE dcu_customer_user ADD consent_to_personal_data_processing_given_at Datetime2(3) NULL
go

begin transaction
go

update dcu_customer_user
set is_consent_to_personal_data_processing_given = 0
go

commit
go

ALTER TABLE dcu_customer_user ALTER COLUMN is_consent_to_personal_data_processing_given Bit NOT NULL
go

ALTER TABLE dcu_customer_user ADD CONSTRAINT check_dcu_customer_user_1 CHECK ((is_consent_to_personal_data_processing_given = 0 and consent_to_personal_data_processing_given_by is null and consent_to_personal_data_processing_given_at is null) or
(is_consent_to_personal_data_processing_given = 1 and consent_to_personal_data_processing_given_by is not null and consent_to_personal_data_processing_given_at is not null)  )
go

CREATE INDEX idx_dcu_customer_user_5 ON dcu_customer_user (consent_to_personal_data_processing_given_by)
go

ALTER TABLE dcu_customer_user ADD CONSTRAINT rel_dcu_customer_user_5 FOREIGN KEY (consent_to_personal_data_processing_given_by) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

