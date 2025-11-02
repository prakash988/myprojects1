/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_external_system_log ADD operation_state Character(2) 
        CONSTRAINT external_system_operation_state_check CHECK (operation_state in ('PR', 'PF', 'AS', 'AR', 'AF'));

begin transaction;

update dsy_external_system_log 
set operation_state = 'PF';

commit;


ALTER TABLE dsy_external_system_log ALTER COLUMN operation_state SET NOT NULL;

 