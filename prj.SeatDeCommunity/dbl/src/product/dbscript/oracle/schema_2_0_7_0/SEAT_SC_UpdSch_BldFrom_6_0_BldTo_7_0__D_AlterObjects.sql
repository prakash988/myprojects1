/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "DSC_SALES_COMPETITION" modify (
  "SALESMAN_REG_START_DATE" Date NOT NULL,
  "SALESMAN_REG_END_DATE" Date NOT NULL
)
/




