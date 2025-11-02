/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE esy_external_bank_product ADD
 bank_product_deletion_type Char(1) NULL
        CONSTRAINT external_bank_product_deletion_type CHECK (bank_product_deletion_type in ('S', 'C'))

begin transaction
go

update esy_external_bank_product
set bank_product_deletion_type = case when invoice_date is not null or update_enabled = 0 then 'S' else 'C' end
where deleted = 1;


commit
go


ALTER TABLE esy_external_bank_product ADD CONSTRAINT check_esy_external_bank_product_1 CHECK ((deleted = 0 and bank_product_deletion_type is null) or
(deleted = 1 and bank_product_deletion_type is not null))
go

