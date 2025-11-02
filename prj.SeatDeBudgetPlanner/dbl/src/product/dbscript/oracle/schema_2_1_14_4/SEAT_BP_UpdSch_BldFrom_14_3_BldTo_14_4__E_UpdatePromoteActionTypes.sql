/*
  Updates the promote action types

  (c) 2022 Baader Computer, Roman Kunovsky
*/

update LPA_PROMOTE_ACTION_TYPE
set IS_TOC_TEXT_BLOCK_SUPPORTED = case when PROMOTE_ACTION_TYPE_GROUP_ID in (4, 5) then 0 else 1 end;

commit;




