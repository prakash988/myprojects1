/**
 * Update HDL_TZ customer category
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_NAME = 'Testwagen'
where CUSTOMER_CATEGORY_CODE = 'HDL TZ';

commit;
