/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "DSY_USER_LOGIN_HISTORY" modify (
  "DEALER_NUMBER" NVarchar2(10) NOT NULL
)


