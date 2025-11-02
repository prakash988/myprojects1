-- Check Current schema version before upgrade schema.
-- Created by Roman Kunovsky, Baader Computer, 2009

SET SERVEROUTPUT ON size 1000000;

declare
  current_schemaname varchar2(255);
  current_schemaversion varchar2(255);
  expectedschemaversion varchar2(255);
  schemaversionafterupgrade varchar2(255);
begin
  expectedschemaversion := '2.4.34.17';
  schemaversionafterupgrade := '2.4.34.18';



/*

  SELECT schemaname
  INTO current_schemaname
  FROM v$session
  WHERE sid = (SELECT MAX(sid) FROM v$mystat);
*/

  select CurrentSchemaVersion() as X
  into current_schemaversion
  from dual;
  
  if (current_schemaversion <> expectedschemaversion) then 
      dbms_output.put_line('!!!!!!!!!! !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!! !!!!!!!!!!!!!!!!');
      dbms_output.put_line('!!!!!!!!!!  Cannot execute the upgrate of the schema  !!!!!!!!!!!!!!!!');
      dbms_output.put_line('!!!!!!!!!!  Upgrade expect schema version '||expectedschemaversion||', but it is '||current_schemaversion||' !!!!!!!!!!!!!!!!');
      dbms_output.put_line('!!!!!!!!!!  This scripts upgrades the schema from version '||expectedschemaversion||' to '||schemaversionafterupgrade||' !!!!!!!!!!!!!!!!');
      dbms_output.put_line('!!!!!!!!!! !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!! !!!!!!!!!!!!!!!!');
      raise_application_error(-20005, 'Invalid schema version for upgrade!. Current schema version '||current_schemaversion||', but expected '||expectedschemaversion||'.', TRUE);
  else
      dbms_output.put_line('---------------------------------------------------------------------------------------');
      dbms_output.put_line('   Upgrate of the schema from the version '||expectedschemaversion||' to '||schemaversionafterupgrade||' can be executed.');
      dbms_output.put_line('---------------------------------------------------------------------------------------');
  end if;
end;
/

