/**
 * Insert customer category groups
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

insert into LCU_CC_GROUP (
  CC_GROUP_ID,
  CC_GROUP_NAME,
  EXTERNAL_GROUP_CODE_LIST,
  ACTIVE,
  SORT_ORDER
)
values (
  1001,
  'Einzelkunden/VFW',
  'VKH',
  1,
  10
);

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10011,
  1001,
  1
);

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10012,
  1001,
  50
);



insert into LCU_CC_GROUP (
  CC_GROUP_ID,
  CC_GROUP_NAME,
  EXTERNAL_GROUP_CODE_LIST,
  ACTIVE,
  SORT_ORDER
)
values (
  1002,
  'Groﬂabnehmer',
  'GA',
  1,
  20
);

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10021,
  1002,
  54
);

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10022,
  1002,
  50
);



insert into LCU_CC_GROUP (
  CC_GROUP_ID,
  CC_GROUP_NAME,
  EXTERNAL_GROUP_CODE_LIST,
  ACTIVE,
  SORT_ORDER
)
values (
  1003,
  'Sonderabnehmer',
  'SA',
  1,
  30
);

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10031,
  1003,
  55
);

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10032,
  1003,
  50
);




insert into LCU_CC_GROUP (
  CC_GROUP_ID,
  CC_GROUP_NAME,
  EXTERNAL_GROUP_CODE_LIST,
  ACTIVE,
  SORT_ORDER
)
values (
  1004,
  'Leistungsbonus',
  'LB',
  1,
  40
);

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10041,
  1004,
  56
);

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10042,
  1004,
  50
);




insert into LCU_CC_GROUP (
  CC_GROUP_ID,
  CC_GROUP_NAME,
  EXTERNAL_GROUP_CODE_LIST,
  ACTIVE,
  SORT_ORDER
)
values (
  1005,
  'Preisausgleiche',
  'DIV;PA',
  1,
  50
);

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10051,
  1005,
  57
);

insert into LCU_CC_GROUP_ITEM (
  CC_GROUP_ITEM_ID,
  CC_GROUP_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  10052,
  1005,
  50
);


update DPL_SS_PLANNING_SHEET
set CC_GROUP_ID = (select ccg.CC_GROUP_ID from LCU_CC_GROUP ccg where exists (select 1 from LCU_CC_GROUP_ITEM ccgi where ccgi.CUSTOMER_CATEGORY_ID = ROOT_CUSTOMER_CATEGORY_ID and ccgi.CC_GROUP_ID = ccg.CC_GROUP_ID));


commit;
