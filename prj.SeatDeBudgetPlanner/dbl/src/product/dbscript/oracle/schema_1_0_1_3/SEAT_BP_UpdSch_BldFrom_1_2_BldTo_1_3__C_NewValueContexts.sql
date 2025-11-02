/**
 * Definition of DEFAULT_DATA and TOTAL_MARKET_DATA value contexts
 * (c) 2009 Baader Computer, Roman Kunovsky
 */

/* DEFAULT_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select 10000+vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'D'
from LPL_VALUE_LEVEL vl
where vl.CUSTOMER_CATEGORY_ID is null and vl.CAR_MODEL_ID is not null;


/* TOTAL_MARKET_DATA */

insert into LPL_VALUE_LEVEL (VALUE_LEVEL_ID, CAR_MODEL_ID, CUSTOMER_CATEGORY_ID)
values (9999, null, null);

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select 20000+vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'M'
from LPL_VALUE_LEVEL vl
where vl.CUSTOMER_CATEGORY_ID is null and vl.CAR_MODEL_ID is null;

commit;
