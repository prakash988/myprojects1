/*
  Alter objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/

declare
  locLastId int;

begin
  select S_DPL_SS_ASSISTENT.nextval into locLastId from dual;
  execute immediate 'CREATE SEQUENCE S_DPL_SS_ASSISTANT INCREMENT BY 1 START WITH ' || locLastId || ' NOMAXVALUE NOMINVALUE CACHE 20';
  execute immediate 'drop sequence S_DPL_SS_ASSISTENT';

  select S_DPL_SS_ASSISTENT_ACTION.nextval into locLastId from dual;
  execute immediate 'CREATE SEQUENCE S_DPL_SS_ASSISTANT_ACTION INCREMENT BY 1 START WITH ' || locLastId || ' NOMAXVALUE NOMINVALUE CACHE 20';
  execute immediate 'drop sequence S_DPL_SS_ASSISTENT_ACTION';

  select S_DPL_SS_ASSISTENT_ACTION_ITEM.nextval into locLastId from dual;
  execute immediate 'CREATE SEQUENCE S_DPL_SS_ASSISTANT_ACTION_ITEM INCREMENT BY 1 START WITH ' || locLastId || ' NOMAXVALUE NOMINVALUE CACHE 20';
  execute immediate 'drop sequence S_DPL_SS_ASSISTENT_ACTION_ITEM';
  
  select S_DPL_SS_ASSISTENT_TOTAL_ITEM.nextval into locLastId from dual;
  execute immediate 'CREATE SEQUENCE S_DPL_SS_ASSISTANT_TOTAL_ITEM INCREMENT BY 1 START WITH ' || locLastId || ' NOMAXVALUE NOMINVALUE CACHE 20';
  execute immediate 'drop sequence S_DPL_SS_ASSISTENT_TOTAL_ITEM';

end;