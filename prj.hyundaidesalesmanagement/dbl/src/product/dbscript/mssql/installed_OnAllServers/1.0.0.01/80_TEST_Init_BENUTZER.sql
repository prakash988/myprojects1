-- This script initializes a BENUTZER SUPERVISOR that is used for automated tests.
-- 22.1.2019 Ladislav Nagy according to a previous script from Roman Kunovsky


begin transaction;

declare @ID_BENUTZER_HDL int;

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (NULL, 'John', 'Salesman', 'SALESMAN', '356a192b7913b04c54574d18c28d46e6395428ab');

set @ID_BENUTZER_HDL = @@IDENTITY;


declare @ID_ROLLE_HDL int;
select @ID_ROLLE_HDL = ID_ROLLE from ROLLE where PROGRAM_CODE = 'HDL';


insert into BENUTZER_ROLLE (ID_BENUTZER, ID_ROLLE)
values (@ID_BENUTZER_HDL, @ID_ROLLE_HDL);

insert into SSO_BENUTZER (ID_BENUTZER, GUID, USER_NAME, VORNAME, NACHNAME, HAENDLER_NUMMER, EMAIL, TELEFON, 
                          FUNKTION_CODE, FUNKTION_BEZEICHNUNG, ERSTELLUNG_DATUM, AENDERUNG_DATUM)
values (@ID_BENUTZER_HDL, '98765', '98765-1008', 'John', 'Salesman', '1008', null, null,
        1, 'Verkäufer', convert(date, '2019-01-01 11:12:13', 120), convert(date, '2019-01-20 12:13:14', 120))
           


declare @ID_BENUTZER_JOB int;

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (NULL, 'Marcus', 'Brown', 'SUPERVISOR', '356a192b7913b04c54574d18c28d46e6395428ab');

set @ID_BENUTZER_JOB = @@IDENTITY;


declare @ID_ROLLE_SYS_ADM int;
select @ID_ROLLE_SYS_ADM = ID_ROLLE from ROLLE where PROGRAM_CODE = 'SYS_ADM';


insert into BENUTZER_ROLLE (ID_BENUTZER, ID_ROLLE)
values (@ID_BENUTZER_JOB, @ID_ROLLE_SYS_ADM);

insert into SSO_BENUTZER (ID_BENUTZER, GUID, USER_NAME, VORNAME, NACHNAME, HAENDLER_NUMMER, EMAIL, TELEFON, 
                          FUNKTION_CODE, FUNKTION_BEZEICHNUNG, ERSTELLUNG_DATUM, AENDERUNG_DATUM)
values (@ID_BENUTZER_JOB, '12345', '12345-9999', 'Marcus', 'Brown', '9999', null, null,
        1, 'System Administrator', convert(date, '2019-01-02 15:16:17', 120), convert(date, '2019-01-21 14:15:16', 120))

commit;

-- select * from BENUTZER
-- select * from SSO_BENUTZER
