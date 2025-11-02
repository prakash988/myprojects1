/**
 * Regeneration of PLANNED_DATA and TOTAL_YEAR_PLANNED_DATA value contexts
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

/* PLANNED_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'P'
from LPL_VALUE_LEVEL vl
     left outer join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
where (vl.CAR_MODEL_ID is not null) and 
      (not (exists (select 1 from LCU_CC_GROUP_ITEM ccgi where ccgi.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID) and exists (select 1 from LCU_CC_ALIAS cca where vl.CUSTOMER_CATEGORY_ID = cca.CUSTOMER_CATEGORY_ID ))) and
      (not exists (select 1 from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and (vc.VALUE_CONTEXT_TYPE = 'P')));

/* DEFAULT_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select 10000+vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'D'
from LPL_VALUE_LEVEL vl
where (vl.CAR_MODEL_ID is not null) and (vl.CUSTOMER_CATEGORY_ID is null) and (not exists (select 1 from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and (vc.VALUE_CONTEXT_TYPE = 'D')));

/* TOTAL_YEAR_PLANNED_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select 30000+vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'Y'
from LPL_VALUE_LEVEL vl
     left outer join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
where (vl.CAR_MODEL_ID is not null) and 
      (not (exists (select 1 from LCU_CC_GROUP_ITEM ccgi where ccgi.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID) and exists (select 1 from LCU_CC_ALIAS cca where vl.CUSTOMER_CATEGORY_ID = cca.CUSTOMER_CATEGORY_ID ))) and
      (not exists (select 1 from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and (vc.VALUE_CONTEXT_TYPE = 'Y')));

/* TOTAL_YEAR_DEFAULT_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select 15000+vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'Z'
from LPL_VALUE_LEVEL vl
where (vl.CAR_MODEL_ID is not null) and (vl.CUSTOMER_CATEGORY_ID is null) and (not exists (select 1 from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and (vc.VALUE_CONTEXT_TYPE = 'Z')));


/* SALES_SUPPORT_SEAT_PLANNED_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select 40000+vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'S'
from LPL_VALUE_LEVEL vl
where (vl.CUSTOMER_CATEGORY_ID is not null) and (not exists (select 1 from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and (vc.VALUE_CONTEXT_TYPE = 'S')));


/* SALES_SUPPORT_SEAT_BANK%PLANNED_DATA */

insert into LPL_VALUE_CONTEXT (VALUE_CONTEXT_ID, VALUE_LEVEL_ID, VALUE_CONTEXT_TYPE)
select 50000+vl.VALUE_LEVEL_ID, vl.VALUE_LEVEL_ID, 'B'
from LPL_VALUE_LEVEL vl
where (vl.CUSTOMER_CATEGORY_ID is not null) and (not exists (select 1 from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and (vc.VALUE_CONTEXT_TYPE = 'B')));


commit;
