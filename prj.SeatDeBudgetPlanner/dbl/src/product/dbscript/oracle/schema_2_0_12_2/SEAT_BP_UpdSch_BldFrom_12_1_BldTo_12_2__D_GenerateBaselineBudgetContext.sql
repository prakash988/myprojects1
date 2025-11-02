/*
  Generates the baseline budget context

  (c) 2021 Baader Computer, Vojtech Foret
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
    (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2021),
    CC_STRUCTURE_ID,
    CUSTOMER_CATEGORY_ID,
    IS_DEFAULT,
    UPE_CC_CONTEXT_ID - CC_STRUCTURE_ID
from LPL_UPE_CC_CONTEXT
where CC_STRUCTURE_ID = 13000;

commit;