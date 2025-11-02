/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DSC_TROPHY_EVALUATION" add (
  "BONUS" Number(10,2),
  "PRESENT" NVarchar2(50)
)
/

ALTER TABLE "DSC_TROPHY_STEP" add (
  "BONUS_TYPE" Char(1)
)
/

update DSC_TROPHY_STEP
set BONUS_TYPE = 'S'
where BONUS is not null;

commit;

ALTER TABLE "DSC_TROPHY_STEP" ADD CONSTRAINT "BONUS_CHECK" CHECK (((BONUS is null) and (BONUS_TYPE is null)) or 
((BONUS is not null) and (BONUS_TYPE is not null)))
/
ALTER TABLE "DSC_TROPHY_STEP" MODIFY ("BONUS_TYPE" CHECK (BONUS_TYPE in ('C', 'S')))
/

