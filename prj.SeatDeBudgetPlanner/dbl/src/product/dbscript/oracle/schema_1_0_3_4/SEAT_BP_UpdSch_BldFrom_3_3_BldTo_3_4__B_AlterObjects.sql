/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

drop index AK_DPL_PLANNING_SHEET;


alter table DPL_SS_ASSISTENT_ACTION_ITEM add
  (ACTIVE Number(1,0) NULL);
  
update DPL_SS_ASSISTENT_ACTION_ITEM
set ACTIVE = 1;
commit;

alter table DPL_SS_ASSISTENT_ACTION_ITEM modify
  (ACTIVE Number(1,0) NOT NULL);
