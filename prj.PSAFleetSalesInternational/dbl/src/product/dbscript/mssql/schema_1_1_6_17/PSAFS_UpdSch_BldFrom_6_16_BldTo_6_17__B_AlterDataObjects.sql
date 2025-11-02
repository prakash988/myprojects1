/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/


ALTER TABLE lsy_financing_provider DROP CONSTRAINT ak_lsy_financing_provider_1
go

ALTER TABLE lsy_financing_provider ADD financing_provider_context Char(1) 
        CONSTRAINT financing_provider_context_check CHECK (financing_provider_context in ('C', 'A'))
go

begin transaction
go

update lsy_financing_provider
set financing_provider_context = 'C';
go

commit
go

ALTER TABLE lsy_financing_provider ALTER COLUMN financing_provider_context Char(1) NOT NULL
go

ALTER TABLE lsy_financing_provider ADD CONSTRAINT ak_lsy_financing_provider_1 UNIQUE (mandant_id,financing_provider_context,financing_provider_name)
go




ALTER TABLE dca_car_bonus_application ADD lcdv_code Varchar(16) NULL
go

ALTER TABLE dca_car_bonus_application ADD financing_type Char(1) CONSTRAINT car_bonus_application_financing_type_check CHECK (financing_type in ('N', 'B', 'F', 'O'))
go

ALTER TABLE dca_car_bonus_application ADD bank_product_number Varchar(30) NULL
go

ALTER TABLE dca_car_bonus_application ADD financing_provider_id Int NULL
go

begin transaction
go

update dca_car_bonus_application
set financing_type = 'N';

commit
go

ALTER TABLE dca_car_bonus_application ALTER COLUMN financing_type Char(1) NOT NULL
go

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT check_dca_car_bonus_application_3 CHECK ((financing_type = 'N' and bank_product_number is null and financing_provider_id is null) or
(financing_type = 'B' and bank_product_number is not null and financing_provider_id is null) or
(financing_type = 'F' and bank_product_number is null and financing_provider_id is not null) or
(financing_type = 'O' and bank_product_number is null and financing_provider_id is null))

go


CREATE INDEX idx_dca_car_bonus_application_10 ON dca_car_bonus_application (financing_provider_id)
go


ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_10 FOREIGN KEY (financing_provider_id) REFERENCES lsy_financing_provider (financing_provider_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

