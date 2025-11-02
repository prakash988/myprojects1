/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_user ADD password_encryption_type Char(1) 
        CONSTRAINT password_encryption_type_check CHECK (password_encryption_type in ('L', 'J'))
go


begin transaction
go

update dsy_user
set password_encryption_type = 'L';

commit
go


ALTER TABLE dsy_user ALTER COLUMN password_encryption_type Char(1) NOT NULL
go 

