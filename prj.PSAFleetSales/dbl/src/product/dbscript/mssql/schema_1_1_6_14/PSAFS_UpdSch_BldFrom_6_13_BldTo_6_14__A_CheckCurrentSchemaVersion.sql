-- Check Current schema version before upgrade schema.
-- Created by Roman Kunovsky, Baader Computer, 2013

DECLARE
  @current_database_name VarChar(255),
  @current_schema_version VarChar(255),
  @expected_schema_version VarChar(255),
  @schema_version_after_upgrade VarChar(255);
BEGIN
  SET @expected_schema_version = '1.1.6.13';
  SET @schema_version_after_upgrade = '1.1.6.14';


  SELECT @current_database_name = db_name();

  SELECT @current_schema_version = dbo.currentSchemaVersion();
  
  IF (@current_schema_version <> @expected_schema_version) 
    RAISERROR (N'Invalid schema version %s for upgrade to %s. Expected current version for database ''%s'' is %s!', -- Message text.
               10, -- Severity,
               1, -- State,
               @current_schema_version, @schema_version_after_upgrade, @current_database_name, @expected_schema_version);
  ELSE
    PRINT (N'Upgrade of the database ''' + @current_database_name + ''' from version ' + @expected_schema_version + ' to ' + @schema_version_after_upgrade + ' can be executed');
END;

GO




 

