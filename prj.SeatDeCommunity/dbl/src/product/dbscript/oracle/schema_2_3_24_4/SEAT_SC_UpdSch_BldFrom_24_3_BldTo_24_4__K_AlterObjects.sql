/*
  This script generates new database objects

  (c) 2013 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DSY_SYSTEM_CONFIGURATION" add (
  "LT_SPEED" Number(10,0),
  "LT_REFRESH_PERIOD" Number(10,0)
)
/

update DSY_SYSTEM_CONFIGURATION
set LT_SPEED = 3, LT_REFRESH_PERIOD = 900000;
/


ALTER TABLE "DSY_SYSTEM_CONFIGURATION" modify "LT_SPEED" Number(10,0) NOT NULL;
/

ALTER TABLE "DSY_SYSTEM_CONFIGURATION" modify "LT_REFRESH_PERIOD" Number(10,0) NOT NULL;
/

