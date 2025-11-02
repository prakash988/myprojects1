/*
  Alter objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update LPL_UPE_ITEM ui
set LAST_UPE_ITEM_HISTORY_ID = (select max(uih.UPE_ITEM_HISTORY_ID) from LPL_UPE_ITEM_HISTORY uih where ui.UPE_ITEM_ID = uih.UPE_ITEM_ID);

commit;