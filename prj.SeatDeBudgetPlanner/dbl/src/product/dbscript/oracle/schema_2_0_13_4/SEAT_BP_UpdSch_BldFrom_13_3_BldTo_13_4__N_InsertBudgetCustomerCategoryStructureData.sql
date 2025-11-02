/*
  Updates of the baseline budget data for the latest customer category structure

  (c) 2022 Baader Computer, Roman Kunovsky
*/


/* Adopt the previous structure */


insert into LBU_BB_CC_CONTEXT (
  BASELINE_BUDGET_CC_CONTEXT_ID,
  PLANNING_YEAR_ID,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  IS_DEFAULT,
  SORT_ORDER
)
select 
  BASELINE_BUDGET_CC_CONTEXT_ID + 1000,
  PLANNING_YEAR_ID,
  15000,
  CUSTOMER_CATEGORY_ID,
  IS_DEFAULT,
  SORT_ORDER
from LBU_BB_CC_CONTEXT
where CC_STRUCTURE_ID = 14000;


commit;


