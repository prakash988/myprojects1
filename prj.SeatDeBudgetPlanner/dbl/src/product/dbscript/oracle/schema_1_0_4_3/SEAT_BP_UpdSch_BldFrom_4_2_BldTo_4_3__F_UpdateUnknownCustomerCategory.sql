/**
 * Update UNKNOWN customer category
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

update LCU_CUSTOMER_CATEGORY
set SORT_ORDER = 900
where CUSTOMER_CATEGORY_ID = 50;

commit;
