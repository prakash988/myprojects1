/*
  Alter database objects

  (c) 2019 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dca_car_bonus_application ADD original_bank_product_number Varchar(30) NULL
go

ALTER TABLE dca_car_bonus_application DROP CONSTRAINT check_dca_car_bonus_application_3
go

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT check_dca_car_bonus_application_3 CHECK ((financing_type = 'N' and bank_product_number is null and original_bank_product_number is null and financing_provider_id is null) or
(financing_type = 'B' and bank_product_number is not null and financing_provider_id is null) or
(financing_type = 'F' and bank_product_number is null and original_bank_product_number is null and financing_provider_id is not null) or
(financing_type = 'O' and bank_product_number is null and original_bank_product_number is null and financing_provider_id is null)
)
go

