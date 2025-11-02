/**
 * Alter data objects
 * (c) 2009 Baader Computer, Roman Kunovsky
 */

/* LPL_VALUE_CONTEXT */

alter table "LPL_VALUE_CONTEXT" drop constraint "VALUE_CONTEXT_TYPE_CHECK";
/
alter table "LPL_VALUE_CONTEXT" add constraint "VALUE_CONTEXT_TYPE_CHECK" CHECK (VALUE_CONTEXT_TYPE in ('P', 'D', 'M', 'Y', 'Z'));
/

commit;

