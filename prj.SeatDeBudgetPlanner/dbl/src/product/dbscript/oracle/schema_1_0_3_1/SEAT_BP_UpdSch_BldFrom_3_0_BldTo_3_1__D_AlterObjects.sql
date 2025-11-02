/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

ALTER TABLE "DPL_SS_PLANNING_SHEET" modify (
  "ROOT_CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL
)
/

ALTER TABLE "LCU_CUSTOMER_CATEGORY" modify (
  "IS_ROOT_SS_CUSTOMER_CATEGORY" Number(1,0) NOT NULL
)
/