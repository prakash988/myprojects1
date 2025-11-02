/*
  Generates the baseline budget context

  (c) 2021 Baader Computer, Roman Kunovsky
*/

insert into LBU_BB_CC_CONTEXT (
  BASELINE_BUDGET_CC_CONTEXT_ID,
  PLANNING_YEAR_ID,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  IS_DEFAULT,
  SORT_ORDER
)
select 
  UPE_CC_CONTEXT_ID,
  case CC_STRUCTURE_ID
    when 11000 then (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2020)
    when 12000 then (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2021)
  end,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  IS_DEFAULT,
  UPE_CC_CONTEXT_ID - CC_STRUCTURE_ID
from LPL_UPE_CC_CONTEXT
where CC_STRUCTURE_ID in (11000, 12000);

commit;





