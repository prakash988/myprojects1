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
  cc.BASELINE_BUDGET_CC_CONTEXT_ID + 100,
  (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2023),
  15000,
  cc.CUSTOMER_CATEGORY_ID,
  cc.IS_DEFAULT,
  cc.SORT_ORDER
from LBU_BB_CC_CONTEXT cc
where cc.CC_STRUCTURE_ID = 15000 and cc.PLANNING_YEAR_ID in (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2022) and
  not exists (select 1 from LBU_BB_CC_CONTEXT cc2 where cc2.BASELINE_BUDGET_CC_CONTEXT_ID = cc.BASELINE_BUDGET_CC_CONTEXT_ID + 100) and
  exists (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2023);

commit;


