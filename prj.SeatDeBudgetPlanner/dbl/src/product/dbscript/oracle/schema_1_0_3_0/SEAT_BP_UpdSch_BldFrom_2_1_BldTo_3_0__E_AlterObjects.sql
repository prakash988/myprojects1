/*
  Alter objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

alter table "LPL_VALUE_CONTEXT" drop constraint "VALUE_CONTEXT_TYPE_CHECK";
/
alter table "LPL_VALUE_CONTEXT" add constraint "VALUE_CONTEXT_TYPE_CHECK" CHECK (VALUE_CONTEXT_TYPE in ('P', 'D', 'M', 'Y', 'Z', 'S', 'B'));
/
