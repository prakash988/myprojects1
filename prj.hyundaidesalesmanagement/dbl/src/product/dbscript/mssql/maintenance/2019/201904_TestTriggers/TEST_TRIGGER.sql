CREATE TABLE "ARC_BENUTZER"(
  "ID_CHANGE_NR" int IDENTITY(1,1) NOT NULL,
  "ID_BENUTZER" Int,
  "ID_HAENDLER" Int,
  "VORNAME" Nvarchar(100),
  "NACHNAME" Nvarchar(100),
  "login_name" Nvarchar(50),
  "password" Nvarchar(50),
  "CREATE_DATE" Datetime2(3),
  "CREATE_USER" Int,
  "CHANGE_DATE" Datetime2(3),
  "CHANGE_USER" Int,
  "ROW_VERSION" varbinary(8) NULL,
  "ARC_CREATE_DATE" Datetime2(3),
  "ARC_CREATE_USER" int,
  "WHY_IN_ARC" CHAR(1),
  "ARC_ROW_VERSION" Rowversion NULL
)

ALTER TRIGGER tgai_BENUTZER ON BENUTZER AFTER INSERT AS
BEGIN
  declare @ID_BENUTZER int
  EXECUTE up_GET_CURRENT_ID_BENUTZER @ID_BENUTZER = @ID_BENUTZER OUTPUT;

  update BENUTZER
  set CREATE_DATE = getdate(), 
      CREATE_USER = @ID_BENUTZER, 
      CHANGE_DATE = getdate(), 
      CHANGE_USER = @ID_BENUTZER 
  from BENUTZER e join inserted i on (e.ID_BENUTZER= i.ID_BENUTZER); 
END
go



-- RESENI: Bud TRIGGER_NESTLEVEL() or some condition preventing TU within TI or instead of trigger (field names -> not robust)
-- !!!!!!!! nakombinovat s SELECT object_id FROM sys.triggers WHERE name = 'abc' ) !!!!!!!!+

ALTER TRIGGER tgau_BENUTZER ON BENUTZER AFTER UPDATE AS
BEGIN
  IF ( (SELECT TRIGGER_NESTLEVEL( OBJECT_ID('tgai_BENUTZER') , 'AFTER' , 'DML' ) ) > 0 ) return;

  declare @ID_BENUTZER int
  EXECUTE up_GET_CURRENT_ID_BENUTZER @ID_BENUTZER = @ID_BENUTZER OUTPUT;

  update BENUTZER
  set CHANGE_DATE = getdate(), 
      CHANGE_USER = @ID_BENUTZER 
  from BENUTZER e join inserted i on (e.ID_BENUTZER= i.ID_BENUTZER); 

  insert into ARC_BENUTZER (ID_BENUTZER, ID_HAENDLER, VORNAME, NACHNAME, login_name, password, CREATE_DATE, CREATE_USER, CHANGE_DATE, CHANGE_USER, ROW_VERSION, ARC_CREATE_DATE, ARC_CREATE_USER, WHY_IN_ARC) 
  select d.ID_BENUTZER, d.ID_HAENDLER, d.VORNAME, d.NACHNAME, d.login_name, d.password, d.CREATE_DATE, d.CREATE_USER, d.CHANGE_DATE, d.CHANGE_USER, d.ROW_VERSION, getdate(), @ID_BENUTZER, 'U' 
  from deleted d inner join inserted i on (i.ID_BENUTZER= d.ID_BENUTZER); 
END
go



ALTER TRIGGER tgad_BENUTZER ON BENUTZER AFTER DELETE AS
BEGIN
  declare @ID_BENUTZER int
  EXECUTE up_GET_CURRENT_ID_BENUTZER @ID_BENUTZER = @ID_BENUTZER OUTPUT;

  insert into ARC_BENUTZER (ID_BENUTZER, ID_HAENDLER, VORNAME, NACHNAME, login_name, password, CREATE_DATE, CREATE_USER, CHANGE_DATE, CHANGE_USER, ROW_VERSION, ARC_CREATE_DATE, ARC_CREATE_USER, WHY_IN_ARC) 
  select d.ID_BENUTZER, d.ID_HAENDLER, d.VORNAME, d.NACHNAME, d.login_name, d.password, d.CREATE_DATE, d.CREATE_USER, d.CHANGE_DATE, d.CHANGE_USER, d.ROW_VERSION, getdate(), @ID_BENUTZER, 'D' from deleted d 
END
go

create table #TT_CURRENT_SESSION (ID_BENUTZER int)
insert into #TT_CURRENT_SESSION (ID_BENUTZER)
select ID_BENUTZER from BENUTZER where login_name = 'admin'

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik2', 'Testik2', 'testik2', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 

select * from BENUTZER
select * from ARC_BENUTZER

update BENUTZER set password = null where login_name = 'Testik2'

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik3', 'Testik3', 'testik3', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 


insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik5', 'Testik5', 'testik5', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik6', 'Testik6', 'testik6', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik7', 'Testik7', 'testik7', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik8', 'Testik8', 'testik8', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik9', 'Testik9', 'testik9', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik10', 'Testik10', 'testik10', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik11', 'Testik11', 'testik11', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik12', 'Testik12', 'testik12', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'Testik13', 'Testik13', 'testik13', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 


update BENUTZER set VORNAME = VORNAME + 'a'  where VORNAME = 'Testik13' 
update BENUTZER set VORNAME = VORNAME + 'b'  where VORNAME = 'Testik13a' 
delete from BENUTZER where VORNAME = 'Testik13ab' 

