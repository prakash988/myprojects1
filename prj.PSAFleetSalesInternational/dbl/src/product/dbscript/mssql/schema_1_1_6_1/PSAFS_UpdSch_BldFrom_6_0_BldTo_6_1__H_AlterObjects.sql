/*
  Inserts new car models

  (c) 2017 Baader Computer, Simon Kohout

*/


DROP FUNCTION resolveDisplayName
go

CREATE FUNCTION resolveDisplayName (@aFirstName NVarChar(50), @aLastName NVarChar(50))
RETURNS NVarChar (100)
begin
  declare @locName NVarChar(100);

  if (@aFirstName is null) and (@aLastName is null) begin
    return null;
  end;
  
  SET @locName = rtrim(ltrim(@aFirstName));
  
  if (@locName <> '') begin
    SET @locName = @locName + ' ';
  end; 
  if (@aLastName is not null) begin
    SET @locName = coalesce(@locName, '') + rtrim(ltrim(@aLastName));
  end;  
  SET @locName = rtrim(ltrim(@locName));
  
  return @locName;
end;

go