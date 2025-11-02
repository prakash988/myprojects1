/*
  Alter objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DPL_PLANNING_SHEET" add (
  "DELETED" Number(1,0) NULL,
  "DELETE_COMMENT" NVarchar2(150)
)
/

update DPL_PLANNING_SHEET
set DELETED = 0;
/


ALTER TABLE "DPL_PLANNING_SHEET" modify (
  "DELETED" Number(1,0) NOT NULL
)
/


ALTER TABLE "DPL_PLANNING_SHEET" ADD CONSTRAINT "PlanningSheetVersionConstraint" CHECK ((DELETED = 1 and PI_VERSION_ID is null) or
(DELETED = 0 and PI_VERSION_ID is not null))
/

