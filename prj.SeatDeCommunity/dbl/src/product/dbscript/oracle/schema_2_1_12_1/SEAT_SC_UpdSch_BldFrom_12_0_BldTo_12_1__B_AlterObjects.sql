/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "DSY_USER_LOGIN_HISTORY" modify (
  "USER_ROLES" NVarchar2(100)
)
/

ALTER TABLE "DSC_SALE_REGISTRATION" add (
  "UPDATE_ENABLED" Number(1,0) NULL
)
/

update DSC_SALE_REGISTRATION
set UPDATE_ENABLED = 1;

commit;

ALTER TABLE "DSC_SALE_REGISTRATION" modify (
  "UPDATE_ENABLED" Number(1,0) NOT NULL
)
/
