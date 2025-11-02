create or replace function currentSchemaVersion() returns text as $$
begin
  return '1.6.10.11';
end;
$$ LANGUAGE plpgsql;


do $$
  declare
    s Character varying(255);
    func Character varying(100);
    locDate Character varying(255);
  begin
    locDate := to_char(current_timestamp, 'YYYY-MM-DD HH24:MI:SS');

    func := 'begin return to_timestamp(''' || locDate || ''', ''YYYY-MM-DD HH24:MI:SS''); end;';
    
    s := 'create or replace function schemaVersionUpgradeDate() returns timestamp as ' 
     || quote_literal(func)
     || ' LANGUAGE plpgsql;' ;

    execute s;
  end;
$$ LANGUAGE plpgsql
