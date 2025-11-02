-- This script inits the tables.
-- 27.1.2019, Ladislav Nagy


begin transaction
go

insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (1, null, 'FOAdministratoren')
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (2, null, 'Geschäftsführung')
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (3, null, 'Verkaufsmanager') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (4, null, 'Verkaufsleiter')
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (5, null, 'Verkäufer') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (6, null, 'Servicemanager') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (7, null, 'Serviceleiter') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (8, null, 'Service Mitarbeiter') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (9, null, 'Teile & Zubehör') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (10, null, 'Händlerweb') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (11, null, 'LCV-Geschäftsführung') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (12, null, 'LCV-Verkaufsmanager') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (13, null, 'LCV-Verkaufsleiter') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (14, null, 'LCV-Verkäufer') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (15, null, 'LCV-Servicemanager') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (16, null, 'LCV-Serviceleiter') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (17, null, 'LCV-Service Mitarbeiter') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (18, null, 'LCV-Teile & Zubehör') 
insert into SSO_ROLLE (SSO_ID, PROGRAM_CODE, BEZEICHNUNG) values (19, null, 'Marketing')

commit;

-- select * from SSO_ROLLE
