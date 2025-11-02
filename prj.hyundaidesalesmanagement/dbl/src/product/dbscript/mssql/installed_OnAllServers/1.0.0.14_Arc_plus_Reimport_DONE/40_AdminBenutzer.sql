-- select * from BENUTZER

insert into BENUTZER (ID_HAENDLER, VORNAME, NACHNAME, login_name, password)
values (null, 'System', 'Administrator', 'admin', 'E1131D549CD3B54CEE3ACADA1B6A5C3E2A2CE9A9') 


-- drop PROCEDURE up_SET_ADMIN_BENUTZER
/*
CREATE PROCEDURE up_SET_ADMIN_BENUTZER
AS
BEGIN
  declare @ID_BENUTZER int
  select @ID_BENUTZER = ID_BENUTZER from BENUTZER where login_name = 'admin'

  if (object_id('tempdb.dbo.#TT_CURRENT_SESSION') IS NULL) 
    begin
       create table #TT_CURRENT_SESSION (ID_BENUTZER int)
  
       insert into #TT_CURRENT_SESSION (ID_BENUTZER)
       values (@ID_BENUTZER)
    end
  else
    begin
      update #TT_CURRENT_SESSION 
      set ID_BENUTZER = @ID_BENUTZER
    end
END
go
*/