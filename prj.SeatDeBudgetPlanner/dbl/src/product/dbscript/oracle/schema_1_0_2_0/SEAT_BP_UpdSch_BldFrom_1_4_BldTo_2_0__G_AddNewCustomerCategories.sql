/**
 * Update of customer categories and car models
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

/* Aktivation of HDL TZ */

update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_CODE = 'HDL TZ'
where CUSTOMER_CATEGORY_CODE = 'CC1100';

insert into LCU_CUSTOMER_CATEGORY (
  CUSTOMER_CATEGORY_ID,
  PARENT_CUSTOMER_CATEGORY_ID,
  CUSTOMER_CATEGORY_NAME,
  CUSTOMER_CATEGORY_CODE,
  ACTIVE,
  SORT_ORDER
)
values (
  53,
  1,
  'Servicepartner',
  'SERVICEP',
  1,
  2500
);

commit;