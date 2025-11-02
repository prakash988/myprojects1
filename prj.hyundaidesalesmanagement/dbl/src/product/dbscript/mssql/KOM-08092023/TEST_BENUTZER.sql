begin transaction;

declare @ID_BENUTZER_HDL int;

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (NULL, 'Test', 'Innendienst_Lesen', 'INNENDIENST_LESEN', '356a192b7913b04c54574d18c28d46e6395428ab');

set @ID_BENUTZER_HDL = @@IDENTITY;


declare @ID_ROLLE_HDL int;
select @ID_ROLLE_HDL = ID_ROLLE from ROLLE where PROGRAM_CODE = 'ID-LES';


insert into BENUTZER_ROLLE (ID_BENUTZER, ID_ROLLE)
values (@ID_BENUTZER_HDL, @ID_ROLLE_HDL);

insert into SSO_BENUTZER (ID_BENUTZER, GUID, USER_NAME, VORNAME, NACHNAME, HAENDLER_NUMMER, EMAIL, TELEFON, 
                          FUNKTION_CODE, FUNKTION_BEZEICHNUNG, ERSTELLUNG_DATUM, AENDERUNG_DATUM)
values (@ID_BENUTZER_HDL, '23878', '23878-1001', 'Test', 'Innendienst_Lesen', '1001', null, null,
        1, 'Verkäufer', convert(date, '2023-09-14 11:12:13', 120), convert(date, '2023-09-14 12:13:14', 120))
           
commit;


begin transaction;

declare @ID_BENUTZER_JOB int;

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (NULL, 'Test', 'Distriktleiter', 'DISTRIKTLEITER', '356a192b7913b04c54574d18c28d46e6395428ab');

set @ID_BENUTZER_JOB = @@IDENTITY;


declare @ID_ROLLE_SYS_ADM int;
select @ID_ROLLE_SYS_ADM = ID_ROLLE from ROLLE where PROGRAM_CODE = 'DL';


insert into BENUTZER_ROLLE (ID_BENUTZER, ID_ROLLE)
values (@ID_BENUTZER_JOB, @ID_ROLLE_SYS_ADM);

insert into SSO_BENUTZER (ID_BENUTZER, GUID, USER_NAME, VORNAME, NACHNAME, HAENDLER_NUMMER, EMAIL, TELEFON, 
                          FUNKTION_CODE, FUNKTION_BEZEICHNUNG, ERSTELLUNG_DATUM, AENDERUNG_DATUM)
values (@ID_BENUTZER_JOB, '21678', '21678-1001', 'Test', 'Distriktleiter', '1001', null, null,
        1, 'Distriktleiter', convert(date, '2023-09-14 11:12:13', 120), convert(date, '2023-09-14 12:13:14', 120))


commit;

begin transaction;

declare @ID_BENUTZER_JOB int;

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (NULL, 'Test', 'Innendienst_Prämien', 'INNENDIENST_PRAEMIEN', '356a192b7913b04c54574d18c28d46e6395428ab');

set @ID_BENUTZER_JOB = @@IDENTITY;


declare @ID_ROLLE_SYS_ADM int;
select @ID_ROLLE_SYS_ADM = ID_ROLLE from ROLLE where PROGRAM_CODE = 'ID-PRAMIN';


insert into BENUTZER_ROLLE (ID_BENUTZER, ID_ROLLE)
values (@ID_BENUTZER_JOB, @ID_ROLLE_SYS_ADM);

insert into SSO_BENUTZER (ID_BENUTZER, GUID, USER_NAME, VORNAME, NACHNAME, HAENDLER_NUMMER, EMAIL, TELEFON, 
                          FUNKTION_CODE, FUNKTION_BEZEICHNUNG, ERSTELLUNG_DATUM, AENDERUNG_DATUM)
values (@ID_BENUTZER_JOB, '21680', '21680-1001', 'Test', 'Innendienst_Prämien', '1001', null, null,
        1, 'Innendienst_Prämien', convert(date, '2023-09-14 11:12:13', 120), convert(date, '2023-09-14 12:13:14', 120))


commit;


begin transaction;

declare @ID_BENUTZER_JOB int;

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (NULL, 'Test', 'RGL Regionalleiter', 'REGIONALLEITER', '356a192b7913b04c54574d18c28d46e6395428ab');

set @ID_BENUTZER_JOB = @@IDENTITY;


declare @ID_ROLLE_SYS_ADM int;
select @ID_ROLLE_SYS_ADM = ID_ROLLE from ROLLE where PROGRAM_CODE = 'RGL';


insert into BENUTZER_ROLLE (ID_BENUTZER, ID_ROLLE)
values (@ID_BENUTZER_JOB, @ID_ROLLE_SYS_ADM);

insert into SSO_BENUTZER (ID_BENUTZER, GUID, USER_NAME, VORNAME, NACHNAME, HAENDLER_NUMMER, EMAIL, TELEFON, 
                          FUNKTION_CODE, FUNKTION_BEZEICHNUNG, ERSTELLUNG_DATUM, AENDERUNG_DATUM)
values (@ID_BENUTZER_JOB, '21679', '21679-1001', 'Test', 'RGL Regionalleiter', '1001', null, null,
        1, 'Regionalleiter', convert(date, '2023-09-14 11:12:13', 120), convert(date, '2023-09-14 12:13:14', 120))

commit;
