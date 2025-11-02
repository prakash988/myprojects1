create or replace function CurrentSchemaVersion return varchar2 IS
begin
  return '2.4.34.18';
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
