/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


CREATE TABLE dcu_customer_person_responsible_person
(
 customer_person_responsible_person_id Int NOT NULL,
 customer_person_id Int NOT NULL,
 user_id Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_person_responsible_person_1 ON dcu_customer_person_responsible_person (customer_person_id)
go

CREATE INDEX idx_dcu_customer_person_responsible_person_2 ON dcu_customer_person_responsible_person (user_id)
go

ALTER TABLE dcu_customer_person_responsible_person ADD CONSTRAINT pk_dcu_customer_person_responsible_person PRIMARY KEY (customer_person_responsible_person_id)
go

ALTER TABLE dcu_customer_person_responsible_person ADD CONSTRAINT ak_dcu_customer_person_responsible_person_1 UNIQUE (customer_person_id,user_id)
go

CREATE TRIGGER tiu_dcu_customer_person_responsible_person
  ON dcu_customer_person_responsible_person
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_person_responsible_person SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_person_responsible_person as entity     INNER JOIN inserted as i ON entity.customer_person_responsible_person_id = i.customer_person_responsible_person_id END
go

ALTER TABLE dcu_customer_person_responsible_person ADD CONSTRAINT rel_dcu_customer_person_responsible_person_1 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id)
go
ALTER TABLE dcu_customer_person_responsible_person ADD CONSTRAINT rel_dcu_customer_person_responsible_person_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id)
go
