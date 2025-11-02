/*
  Alter objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "LPL_UPE_ITEM_HISTORY" add (
  "VALUE_ORIGIN_TYPE" Char(1) NULL 
)
/

update LPL_UPE_ITEM_HISTORY
set VALUE_ORIGIN_TYPE = 'U';

commit;

ALTER TABLE "LPL_UPE_ITEM_HISTORY" modify (
  "VALUE_ORIGIN_TYPE" Char(1) NOT NULL
        CHECK (VALUE_ORIGIN_TYPE in ('U', 'A'))
)
/




ALTER TABLE "LPL_SCMR_ITEM_HISTORY" add (
  "VALUE_ORIGIN_TYPE" Char(1) NULL
)
/

update LPL_SCMR_ITEM_HISTORY
set VALUE_ORIGIN_TYPE = 'U';

commit;


ALTER TABLE "LPL_SCMR_ITEM_HISTORY" modify (
  "VALUE_ORIGIN_TYPE" Char(1 ) NOT NULL
        CHECK (VALUE_ORIGIN_TYPE in ('U', 'A'))
)
/
