/*
  Alter objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "LPL_UPE_CC_CONTEXT" add (
  "IS_DEFAULT" Number(1,0) NULL
)
/

ALTER TABLE "LPL_SPECIAL_CMR_CC_CONTEXT" add (
  "IS_DEFAULT" Number(1,0) NULL
)
/


update LPL_UPE_CC_CONTEXT
set IS_DEFAULT = 0;

update LPL_SPECIAL_CMR_CC_CONTEXT
set IS_DEFAULT = 0;

commit;


ALTER TABLE "LPL_UPE_CC_CONTEXT" modify (
  "IS_DEFAULT" Number(1,0) NOT NULL
)
/

ALTER TABLE "LPL_SPECIAL_CMR_CC_CONTEXT" modify (
  "IS_DEFAULT" Number(1,0) NOT NULL
)
/
