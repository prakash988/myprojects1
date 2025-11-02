/*
  Updates of the baseline budget data for the latest customer category structure

  (c) 2022 Baader Computer, Roman Kunovsky
*/


insert into LBU_BB_CC_CONTEXT (
  BASELINE_BUDGET_CC_CONTEXT_ID,
  PLANNING_YEAR_ID,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  IS_DEFAULT,
  SORT_ORDER
)
values (
  1001,
  22,
  1,
  1,
  0,
  10);
  
insert into LBU_BB_CC_CONTEXT (
  BASELINE_BUDGET_CC_CONTEXT_ID,
  PLANNING_YEAR_ID,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  IS_DEFAULT,
  SORT_ORDER
)
values (
  1002,
  22,
  1,
  25,
  0,
  20);

 
insert into LBU_BB_CC_CONTEXT (
  BASELINE_BUDGET_CC_CONTEXT_ID,
  PLANNING_YEAR_ID,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  IS_DEFAULT,
  SORT_ORDER
)
values (
  1003,
  22,
  1,
  98,
  0,
  30);

commit;


