/*
  Updates of the promote action data for the latest customer category structure

  (c) 2020 Baader Computer, Roman Kunovsky
*/


/* Adopt the previous structure */

insert into LPA_PACC_APPROVAL_USER_ROLE (
  PACC_APPROVAL_USER_ROLE_ID,
  CC_STRUCTURE_ITEM_ID,
  USER_ROLE_DEF_ID,
  PROMOTE_ACTION_PARAMETER_ID
)
select 
  PACC_APPROVAL_USER_ROLE_ID + 1000,
  CC_STRUCTURE_ITEM_ID + 1000,
  USER_ROLE_DEF_ID,
  PROMOTE_ACTION_PARAMETER_ID
from LPA_PACC_APPROVAL_USER_ROLE
where CC_STRUCTURE_ITEM_ID between 11000 and 11999;

commit;


