/*
  Updates Leistungsbonus and Preisausgleiche customer category alis setting

  (c) 2011 Baader Computer, Roman Kunovsky
*/

insert into LCU_CC_ALIAS_ITEM (
  CC_ALIAS_ITEM_ID,
  CUSTOMER_CATEGORY_ALIAS_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  5603,
  56,
  23
);

insert into LCU_CC_ALIAS_ITEM (
  CC_ALIAS_ITEM_ID,
  CUSTOMER_CATEGORY_ALIAS_ID,
  CUSTOMER_CATEGORY_ID
)
values (
  5703,
  57,
  23
);

update LCU_CC_ALIAS_ITEM
set CUSTOMER_CATEGORY_ID = 51
where CC_ALIAS_ITEM_ID in (5602, 5702);

commit;
