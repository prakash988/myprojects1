/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DSC_TROPHY_EVALUATION" rename column "PRESENT" to "PRESENT_AWARDED"
/

ALTER TABLE "DSC_TROPHY_EVALUATION" MODIFY ("PRESENT_AWARDED" Number(1,0))
/


ALTER TABLE "DSC_TROPHY_STEP" add (
  "PRESENT_CODE" VarChar2(30)
)
/

ALTER TABLE "DSC_TROPHY_STEP" rename column "PRESENT" to "PRESENT_NAME"
/


update DSC_TROPHY_STEP
set PRESENT_CODE = 'TOMTOM'
where TROPHY_STEP_ID = 601;
/

commit;
/

ALTER TABLE "DSC_TROPHY_STEP" ADD CONSTRAINT "PRESENT_CHECK" CHECK (((PRESENT_NAME is null) and (PRESENT_CODE is null)) or 
((PRESENT_NAME is not null) and (PRESENT_CODE is not null)))
/

