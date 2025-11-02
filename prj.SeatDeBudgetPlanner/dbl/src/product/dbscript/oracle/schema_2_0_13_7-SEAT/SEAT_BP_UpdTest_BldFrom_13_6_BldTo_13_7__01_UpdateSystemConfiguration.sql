/*
  Updates the system configuration

  (c) 2022 Baader Computer, Roman Kunovsky
*/

update DSY_SYS_CONFIGURATION 
set IS_FORECAST_V_PLAN_SUPPORTED = 1, IS_POTENTIAL_V_PLAN_SUPPORTED = 1;

update LCU_CC_STRUCTURE_ITEM
set IS_DEFAULT_PLANNING_CC = 1
where cc_structure_id = 15000 and customer_category_id in (65, 115, 58, 51, 100, 34);

commit;


