-- This script initializes a BENUTZER Job.
-- 22.1.2019 Ladislav Nagy according to a previous script from Roman Kunovsky


begin transaction;

declare @ID_BENUTZER_JOB int;

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (NULL, 'System', 'Job', 'job',   '356a192b7913b04c54574d18c28d46e6395428ab');

set @ID_BENUTZER_JOB = @@IDENTITY;


declare @ID_ROLLE_SYS_ADM int;
select @ID_ROLLE_SYS_ADM = ID_ROLLE from ROLLE where PROGRAM_CODE = 'SYS_ADM';


insert into BENUTZER_ROLLE (ID_BENUTZER, ID_ROLLE)
values (@ID_BENUTZER_JOB, @ID_ROLLE_SYS_ADM);
  
commit;

-- select * from BENUTZER_ROLLE