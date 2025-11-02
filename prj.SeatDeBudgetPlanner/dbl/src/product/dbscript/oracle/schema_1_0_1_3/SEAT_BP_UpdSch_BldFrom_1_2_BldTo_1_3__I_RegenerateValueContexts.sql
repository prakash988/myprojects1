/**
 * Regeneration of PLANNED_DATA and TOTAL_YEAR_PLANNED_DATA value contexts
 * (c) 2009 Baader Computer, Roman Kunovsky
 */

/* PLANNED_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'P'
from LPL_VALUE_LEVEL vl
where (vl.CAR_MODEL_ID is not null) and (not exists (select 1 from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and (vc.VALUE_CONTEXT_TYPE = 'P')));

/* DEFAULT_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select 10000+vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'D'
from LPL_VALUE_LEVEL vl
where (vl.CAR_MODEL_ID is not null) and (vl.CUSTOMER_CATEGORY_ID is null) and (not exists (select 1 from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and (vc.VALUE_CONTEXT_TYPE = 'D')));

/* TOTAL_YEAR_PLANNED_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select 30000+vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'Y'
from LPL_VALUE_LEVEL vl
where (vl.CAR_MODEL_ID is not null) and (not exists (select 1 from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and (vc.VALUE_CONTEXT_TYPE = 'Y')));

/* TOTAL_YEAR_DEFAULT_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select 15000+vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'Z'
from LPL_VALUE_LEVEL vl
where (vl.CAR_MODEL_ID is not null) and (vl.CUSTOMER_CATEGORY_ID is null) and (not exists (select 1 from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and (vc.VALUE_CONTEXT_TYPE = 'Z')));

commit;
