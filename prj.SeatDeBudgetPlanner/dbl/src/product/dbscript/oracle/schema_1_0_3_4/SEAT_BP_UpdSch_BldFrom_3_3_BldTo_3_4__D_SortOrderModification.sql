/**
 * Library modification
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

update LCU_CUSTOMER_CATEGORY
set SORT_ORDER = SORT_ORDER / 100;

update LCA_CAR_MODEL
set SORT_ORDER = SORT_ORDER / 100;

commit;