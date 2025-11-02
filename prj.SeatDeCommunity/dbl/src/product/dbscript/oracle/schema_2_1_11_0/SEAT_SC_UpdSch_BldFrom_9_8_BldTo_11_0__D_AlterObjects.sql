/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/



ALTER TABLE "DSC_SALE_EVALUATION" modify (
  "CANCELED" Number(1,0) NOT NULL
)
/

ALTER TABLE "DSY_SALESMAN" MODIFY ("SALESMAN_STATUS" CHECK (SALESMAN_STATUS in ('N', 'S', 'G', 'P')))
/
