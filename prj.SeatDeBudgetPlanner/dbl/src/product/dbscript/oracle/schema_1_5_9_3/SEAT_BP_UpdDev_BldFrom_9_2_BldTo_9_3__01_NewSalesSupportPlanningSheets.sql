/*
  Creates new sales support planning sheets

  (c) 2011 Baader Computer, Roman Kunovsky
*/

/* Creation of the sales support planning sheet for Leistungs bonus */

insert into DPL_PLANNING_SHEET (
  PLANNING_SHEET_ID,
  PI_VERSION_ID,
  STATE,
  CC_STRUCTURE_ID,
  DATA_SOURCE_TYPE
)
values (
  3302,
  33001,
  'D',
  3000,
  'AK'
);

insert into DPL_SS_PLANNING_SHEET (
  PLANNING_SHEET_ID,
  CC_GROUP_ID
)
values (
  3302,
  1004
);


/* Update of old planning sheet 3301 */

insert into DPL_PS_CC_CONTEXT (
  PS_CC_CONTEXT_ID,
  PLANNING_SHEET_ID,
  CUSTOMER_CATEGORY_ID,
  ACTIVE,
  PLANNING_CUSTOMER_CATEGORY
)
values (
  132,
  3301,
  50,
  1,
  1
);

commit;