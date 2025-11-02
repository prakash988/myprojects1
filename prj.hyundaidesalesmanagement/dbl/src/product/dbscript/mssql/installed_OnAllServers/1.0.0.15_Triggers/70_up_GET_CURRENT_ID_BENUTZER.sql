-- Normally ID_BENUTZER must always exist in the temporary table.
-- Because it does not work now, the stored procedure does not throw exception if the user is unknown, but returns null.
-- It has to be changed later.
--
-- !!!!!!!!!!!!!!!!!!! READ THE COMMENT !!!!!!!!!!!!!!!!!!



ALTER PROCEDURE [dbo].[up_GET_CURRENT_ID_BENUTZER]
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
/*
  -- temporary table does not exist or does not contain any ID
  if (@result IS NULL)
    begin
      -- Normally it never happens
      raiserror('Unbekannter Benutzer!', 16, -1)
    end
*/
  select @ID_BENUTZER = @result
END
