/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

ALTER TABLE "DPL_SS_AA_ITEM_HISTORY" add (
  "CURRENT_VOLUME_VALUE" Number(10,0)
);
/

ALTER TABLE "DPL_SS_ASSISTENT_ACTION_ITEM" add (
  "CURRENT_VOLUME_VALUE" Number(10,0)
);
/

ALTER TABLE "DPL_PI_VERSION" add (
  "VERSION_COMMENT" NVarchar2(150)
);
/

ALTER TABLE "DPL_PI_INPUT" add (
  "INPUT_COMMENT" NVarchar2(150)
);
/

commit;




