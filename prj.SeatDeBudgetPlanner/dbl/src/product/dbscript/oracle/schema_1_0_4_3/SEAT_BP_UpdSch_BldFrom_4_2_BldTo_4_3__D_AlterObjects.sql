/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */


ALTER TABLE "DPL_SS_PLANNING_SHEET" drop column "ROOT_CUSTOMER_CATEGORY_ID";
/
ALTER TABLE "DPL_SS_PLANNING_SHEET" modify ("CC_GROUP_ID" Number(38,0) NOT NULL);
/

commit;