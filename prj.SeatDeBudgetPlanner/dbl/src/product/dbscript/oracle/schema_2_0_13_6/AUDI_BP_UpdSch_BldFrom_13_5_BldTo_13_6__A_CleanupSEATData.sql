/*
  Cleanup SEAT data

  (c) 2022 Baader Computer, Roman Kunovsky
*/


delete from DBU_BASELINE_BUDGET_ITEM;
delete from DBU_BASELINE_BUDGET;

delete from LBU_BB_CC_CONTEXT;

update DPL_VOLUME_PLANNING_SHEET
set last_dwh_transmission_id = null;

delete from DPL_VPS_DWH_TRANSMISSION;
delete from DPL_PS_USER_RELATION;
delete from DPL_PS_CC_CONTEXT;
delete from DPL_PS_VOLUME_VALUE_HISTORY;
delete from DPL_PS_VOLUME_VALUE;
delete from DPL_PS_STATE_HISTORY;
delete from DPL_VOLUME_PLANNING_SHEET;
delete from DPL_PLANNING_SHEET;

delete from DPL_PI_VERSION;
delete from DPL_FORECAST_PI_INPUT;
delete from DPL_PI_INPUT;
delete from DPL_FORECAST_PI;
delete from DPL_PLANNING_INSTRUMENT;

delete from DPL_PLANNING_YEAR where YEAR < 2022;

delete from DRE_DOCUMENT;
delete from DRE_RESOURCE_DATA;

delete from DSY_EXTERNAL_SYSTEM_LOG;

delete from ESR_GS_ACTION_DEF;

delete from LPL_VALUE_CONTEXT;
delete from LPL_VALUE_LEVEL;

delete from LCA_CAR_MODEL_CONTEXT;
delete from LCA_CAR_MODEL;
delete from LCA_CAR_MODEL_SET;

delete from LCU_CC_GROUP_ITEM_CONTEXT;
delete from LCU_CC_GROUP_CONTEXT;

delete from LPL_SPECIAL_CMR_CC_CONTEXT;
delete from LRP_REPORT_CC_CONTEXT;
delete from LPL_UPE_CC_CONTEXT;
delete from LPA_PACC_APPROVAL_USER_ROLE;
delete from LCU_CCS_COMPATIBILITY;
delete from LCU_CC_STRUCTURE_ITEM;
delete from LCU_CC_STRUCTURE;

delete from LCU_CC_ALIAS_ITEM;
delete from LCU_CC_ALIAS;
delete from LCU_CC_CONTEXT;
delete from LCU_CC_GROUP_ITEM;
delete from LCU_CC_GROUP;
delete from LCU_CUSTOMER_CATEGORY;

delete from LCU_CUSTOMER_CLUSTER;

delete from LCU_PROCESSING_TYPE;

delete from LSY_TRANSSHIP_POINT;

commit;