/**
 * Update customer categories
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

/* "GA" customer category alias */

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE,
  ACTIVE,
  SORT_ORDER,
  IS_ROOT_SS_CUSTOMER_CATEGORY
)
values (
  54,
  null,
  'Groﬂabnehmer',
  'CCA_GA',
  0,
  51,
  1
);

insert into LCU_CC_ALIAS (
  CUSTOMER_CATEGORY_ID,
  IS_PARENT_CUSTOMER_CATEGORY
)
values (
  54,
  1
);

/* GA - Corporate Sales */

insert into LCU_CC_ALIAS_ITEM (
  CC_ALIAS_ITEM_ID,
  CUSTOMER_CATEGORY_ALIAS_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  5401,
  54,
  51
);





/* "SA" customer category alias */

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE,
  ACTIVE,
  SORT_ORDER,
  IS_ROOT_SS_CUSTOMER_CATEGORY
)
values (
  55,
  null,
  'Sonderabnehmer',
  'CCA_SA',
  0,
  52,
  1
);

insert into LCU_CC_ALIAS (
  CUSTOMER_CATEGORY_ID,
  IS_PARENT_CUSTOMER_CATEGORY
)
values (
  55,
  1
);

/* SA - Sonderabnehmer */

insert into LCU_CC_ALIAS_ITEM (
  CC_ALIAS_ITEM_ID,
  CUSTOMER_CATEGORY_ALIAS_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  5501,
  55,
  11
);

/* SA - Lizenznehmer */

insert into LCU_CC_ALIAS_ITEM (
  CC_ALIAS_ITEM_ID,
  CUSTOMER_CATEGORY_ALIAS_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  5502,
  55,
  23
);




/* "Leistungsbonus" customer category alias */

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE,
  ACTIVE,
  SORT_ORDER,
  IS_ROOT_SS_CUSTOMER_CATEGORY
)
values (
  56,
  null,
  'Leistungsbonus',
  'CCA_LB',
  0,
  510,
  1
);

insert into LCU_CC_ALIAS (
  CUSTOMER_CATEGORY_ID,
  IS_PARENT_CUSTOMER_CATEGORY
)
values (
  56,
  0
);

/* Leistungsbonus - Einzelkunden/VFW */

insert into LCU_CC_ALIAS_ITEM (
  CC_ALIAS_ITEM_ID,
  CUSTOMER_CATEGORY_ALIAS_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  5601,
  56,
  1
);

/* Leistungsbonus - GA/SA */

insert into LCU_CC_ALIAS_ITEM (
  CC_ALIAS_ITEM_ID,
  CUSTOMER_CATEGORY_ALIAS_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  5602,
  56,
  5
);



/* "Preisausgleiche" customer category alias */

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE,
  ACTIVE,
  SORT_ORDER,
  IS_ROOT_SS_CUSTOMER_CATEGORY
)
values (
  57,
  null,
  'Preisausgleiche',
  'CCA_PA',
  0,
  520,
  1
);

insert into LCU_CC_ALIAS (
  CUSTOMER_CATEGORY_ID,
  IS_PARENT_CUSTOMER_CATEGORY
)
values (
  57,
  0
);

/* Preisausgleiche - Einzelkunden/VFW */

insert into LCU_CC_ALIAS_ITEM (
  CC_ALIAS_ITEM_ID,
  CUSTOMER_CATEGORY_ALIAS_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  5701,
  57,
  1
);

/* Preisausgleiche - GA/SA */

insert into LCU_CC_ALIAS_ITEM (
  CC_ALIAS_ITEM_ID,
  CUSTOMER_CATEGORY_ALIAS_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  5702,
  57,
  5
);


update LCU_CUSTOMER_CATEGORY 
set IS_ROOT_SS_CUSTOMER_CATEGORY = 0
where CUSTOMER_CATEGORY_ID = 5;


commit;
