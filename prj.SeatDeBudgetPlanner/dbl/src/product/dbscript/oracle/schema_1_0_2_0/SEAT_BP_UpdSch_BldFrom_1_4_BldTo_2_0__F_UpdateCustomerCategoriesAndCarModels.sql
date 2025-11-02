/**
 * Update of customer categories and car models
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

/* Deaktivation of Cordoba for the year 2010 */

delete from LCA_CAR_MODEL_CONTEXT
where CAR_MODEL_CONTEXT_ID = 401;

insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  ACTIVE
)
values (
  401,
  4,
  2010,
  0
);

update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_NAME = 'Lamborhini'
where CUSTOMER_CATEGORY_CODE = 'CC4900';

update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_NAME = 'Vanguard, Alamo, National'
where CUSTOMER_CATEGORY_CODE = '413490';

update LCU_CUSTOMER_CATEGORY
set ACTIVE = 0
where CUSTOMER_CATEGORY_CODE = 'SA6000';


commit;