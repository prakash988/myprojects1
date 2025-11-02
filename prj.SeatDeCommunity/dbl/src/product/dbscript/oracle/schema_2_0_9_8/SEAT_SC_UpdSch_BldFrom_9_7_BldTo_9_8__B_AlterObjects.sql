/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DSY_DEALER" add (
  "REGION_CODE" NVarchar2(20),
  "DISTRICT_CODE" NVarchar2(20),
  "IS_A_DEALER" Number(1,0)
)
/

