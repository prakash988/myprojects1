create or replace function CurrentSchemaVersion return varchar2 IS
begin
  return '1.6.10.14';
end;
/

declare
  s varchar2(255);
  locDate varchar2(255);
begin
  locDate := to_char(current_timestamp, 'YYYY-MM-DD HH24:MI:SS');
  s := 'create or replace function SchemaVersionUpgradeDate return timestamp IS begin return to_timestamp('''||locDate||''', ''YYYY-MM-DD HH24:MI:SS''); end;';
  execute immediate s;
end;
/
