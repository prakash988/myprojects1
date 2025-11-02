/*
  This script generates new database objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DSC_LOTTERY_PRIZE" add (
  "PRIZE_DESCRIPTION" NClob
)
/

ALTER TABLE "DSC_LOTTERY_PRIZE_CATEGORY" add (
  "PRIZE_WINNER_TITLE" NVarchar2(100)
)
/
