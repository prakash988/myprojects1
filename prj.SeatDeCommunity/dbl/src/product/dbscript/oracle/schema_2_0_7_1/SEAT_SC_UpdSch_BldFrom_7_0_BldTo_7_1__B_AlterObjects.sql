/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DSC_MULTIPLIER_TROPHY" add (
  "MULTIPLIER" Number(4,2) NOT NULL,
  "VALID_EQUIPMENT_LINE_NAMES" Varchar2(30 )
)
/

ALTER TABLE "DSC_CAR_TROPHY" add (
  "VALID_EQUIPMENT_LINE_NAMES" Varchar2(30 )
)
/

ALTER TABLE "DSC_SALES_COMPETITION" add (
  "SORT_ORDER" Number(20,0) NULL
)
/

update DSC_SALES_COMPETITION
set SORT_ORDER = SALES_COMPETITION_ID;

commit;

ALTER TABLE "DSC_SALES_COMPETITION" modify (
  "SORT_ORDER" Number(20,0) NOT NULL
)
/
