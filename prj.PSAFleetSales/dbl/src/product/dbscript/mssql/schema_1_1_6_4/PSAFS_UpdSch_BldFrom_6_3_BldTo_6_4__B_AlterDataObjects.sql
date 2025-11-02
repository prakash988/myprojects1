/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lsy_system_message ADD system_message_type Char(1) NULL
        CONSTRAINT system_message_type_check CHECK (system_message_type in ('D', 'P'))
go

begin transaction
go

update lsy_system_message
set system_message_type = 'D';

commit
go



ALTER TABLE lsy_system_message ALTER COLUMN system_message_type Char(1) NOT NULL
go


