-- Check Current schema version before upgrade schema.
-- Created by Roman Kunovsky, Baader Computer, 2013

do $$
declare
  current_database_name Character varying(255);
  current_schema_version Character varying(255);
  expected_schema_version Character varying(255);
  schema_version_after_upgrade Character varying(255);
begin
  expected_schema_version := '1.6.10.19';
  schema_version_after_upgrade := '1.6.10.20';


  SELECT current_database()
  INTO current_database_name;

  select currentSchemaVersion() as X
  into current_schema_version;
  
  if (current_schema_version <> expected_schema_version) then 
    raise exception 'Invalid schema version % for upgrade to %. Expected current version for database ''%'' is %!', current_schema_version, schema_version_after_upgrade, current_database_name, expected_schema_version;
  else
    raise notice 'Upgrade of the database ''%'' from version % to % can be executed', current_database_name, expected_schema_version, schema_version_after_upgrade;
  end if;
end;
$$ LANGUAGE plpgsql;

 

