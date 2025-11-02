
CREATE PROCEDURE up_GET_CURRENT_ID_BENUTZER
@ID_BENUTZER int OUTPUT
as
BEGIN 
  declare @result int
  set @result = NULL

  if (OBJECT_ID('tempdb.dbo.#TT_CURRENT_SESSION') IS NOT NULL)
    begin
      -- There might be only 1 record in the temporary table
      select @result = ID_BENUTZER 
      from #TT_CURRENT_SESSION
    end

  -- temporary table does not exist or does not contain any ID
  if (@result IS NULL)
    begin
      -- Normally it never happens
      raiserror('Unbekannter Benutzer!', 16, -1)
    end

  select @ID_BENUTZER = @result
END

go


/*

-- It is not possible to update temporary table within stored procedure

CREATE PROCEDURE up_SET_CURRENT_ID_BENUTZER_ADMIN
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
