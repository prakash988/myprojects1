/*
  Insert of the budget analysis test data

  (c) 2021 Baader Computer, Simon Kohout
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
    (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2019),
    CC_STRUCTURE_ID,
    CUSTOMER_CATEGORY_ID,
    IS_DEFAULT,
    UPE_CC_CONTEXT_ID - CC_STRUCTURE_ID
from LPL_UPE_CC_CONTEXT
where CC_STRUCTURE_ID = 10000;


insert into DBU_BASELINE_BUDGET(baseline_budget_id,planning_year_id,car_brand,baseline_budget_name,description,version_number,created_by,created_at,changed_by,changed_at,cc_structure_id,car_model_set_id,document_id)
values(191,19,'S','Final','Final budget 2019 (SEAT)',1,1,to_date('2019-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),1,to_date('2019-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),10000,18,null);

insert into DBU_BUDGET_ANALYSIS(
    BUDGET_ANALYSIS_ID,
    PLANNING_YEAR_ID,
    CAR_BRAND,
    BUDGET_ANALYSIS_NAME,
    VALID_SINCE,
    VALID_UNTIL,
    VISIBILITY_TYPE,
    CREATED_BY,
    CREATED_AT,
    CHANGED_BY,
    CHANGED_AT,
    COMPARISON_TYPE,
    BASELINE_BUDGET_ID,
    VOLUME_BASIS_VERSION_ID,
    DATA_SOURCE_TYPE,
    CAR_MODEL_ID,
    CUSTOMER_CATEGORY_ID,
    PA_VERSION_SELECTION_TYPE) 
    values(
    191,
    19,
    'S',
    'Public analasis 1',
    to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    to_date('2020-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    'S',
    1,
    to_date('2021-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    1,
    to_date('2021-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    'P',
    191,
    193011,
    'AK',
    null,
    null,
    'L');
    
insert into DBU_BA_PROMOTE_ACTION(BA_PROMOTE_ACTION_ID,BUDGET_ANALYSIS_ID,PROMOTE_ACTION_ID,IS_SELECTED,PREFERRED_PA_VERSION_ID)
values (191001,191,7,1,null);


insert into DBU_BUDGET_ANALYSIS(
    BUDGET_ANALYSIS_ID,
    PLANNING_YEAR_ID,
    CAR_BRAND,
    BUDGET_ANALYSIS_NAME,
    VALID_SINCE,
    VALID_UNTIL,
    VISIBILITY_TYPE,
    CREATED_BY,
    CREATED_AT,
    CHANGED_BY,
    CHANGED_AT,
    COMPARISON_TYPE,
    BASELINE_BUDGET_ID,
    VOLUME_BASIS_VERSION_ID,
    DATA_SOURCE_TYPE,
    CAR_MODEL_ID,
    CUSTOMER_CATEGORY_ID,
    PA_VERSION_SELECTION_TYPE) 
    values(
    192,
    19,
    'S',
    'Private analasis 1',
    to_date('2020-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    to_date('2020-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    'S',
    1,
    to_date('2021-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    1,
    to_date('2021-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
    'P',
    191,
    193011,
    'AK',
    null,
    null,
    'L');
    
insert into DBU_BA_PROMOTE_ACTION(BA_PROMOTE_ACTION_ID,BUDGET_ANALYSIS_ID,PROMOTE_ACTION_ID,IS_SELECTED,PREFERRED_PA_VERSION_ID)
values (192001,192,7,1,null);

    
commit;