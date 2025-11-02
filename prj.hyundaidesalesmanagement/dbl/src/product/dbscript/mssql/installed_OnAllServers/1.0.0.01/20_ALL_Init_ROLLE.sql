-- This script inits the tables.
-- 22.1.2019, Ladislav Nagy according to a previous script from Roman Kunovsky


begin transaction
go


-- User roles -----------------------------

insert into ROLLE (PROGRAM_CODE, BEZEICHNUNG)
values ('SYS_ADM', 'System administrator');

insert into ROLLE (PROGRAM_CODE, BEZEICHNUNG)
values ('ID-ADM', 'Innendienst_Admin');

insert into ROLLE (PROGRAM_CODE, BEZEICHNUNG)
values ('ID-LES', 'Innendienst_Lesen');

insert into ROLLE (PROGRAM_CODE, BEZEICHNUNG)
values ('DL', 'Distriktleiter');

insert into ROLLE (PROGRAM_CODE, BEZEICHNUNG)
values ('RGL', 'RGL Regionalleiter');

insert into ROLLE (PROGRAM_CODE, BEZEICHNUNG)
values ('HDL', 'Händler');

commit;

-- select * from ROLLE