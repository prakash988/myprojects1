IF object_id(N'currentSchemaVersion', N'FN') IS NOT NULL
    DROP FUNCTION currentSchemaVersion
GO

CREATE FUNCTION currentSchemaVersion () 
  RETURNS VarChar(15)
  WITH EXECUTE AS CALLER
AS
BEGIN
  RETURN '1.0.1.17';
END;

GO


IF object_id(N'schemaVersionUpgradeDate', N'FN') IS NOT NULL
    DROP FUNCTION schemaVersionUpgradeDate
GO


DECLARE
  @s VARCHAR(255),
  @func VARCHAR(100),
  @locDate VARCHAR(255);
BEGIN
  SET @locDate = CONVERT(nvarchar(255), CURRENT_TIMESTAMP, 20);
  SET @func = 'begin return CONVERT(datetime, ''' + @locDate + ''', 20); end;';  
  SET @s = 'create function schemaVersionUpgradeDate() returns datetime as ' + @func;
  
  EXEC(@s);
END;

GO

