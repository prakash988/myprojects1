/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "DSC_SALES_COMPETITION" modify (
  "SELLING_START_DATE" Date NOT NULL,
  "SELLING_END_DATE" Date NOT NULL,
  "SALE_EVALUATION_ACTIVE" Number(1,0) NOT NULL
)
/



