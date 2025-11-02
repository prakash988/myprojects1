/*
  Alter objects

  (c) 2023 Baader Computer, Roman Kunovsky
*/


CREATE VIEW V_CAR_MODEL_SET_FOR_GRID
  (CAR_MODEL_SET_ID,
YEAR,
PLANNING_INSTRUMENT_TYPE,
DATA_SOURCE_TYPE,
ACTIVE,
IS_USED,
CREATED_BY_USER_NAME,
CREATED_AT,
CHANGED_BY_USER_NAME,
CHANGED_AT)  

 AS
  select 
  cms.CAR_MODEL_SET_ID as CAR_MODEL_SET_ID,
  cms.YEAR as YEAR,
  cms.PLANNING_INSTRUMENT_TYPE as PLANNING_INSTRUMENT_TYPE,
  cms.DATA_SOURCE_TYPE as DATA_SOURCE_TYPE,
  cms.ACTIVE as ACTIVE,
  case when exists (select 1 from DBU_BASELINE_BUDGET bb where bb.CAR_MODEL_SET_ID = cms.CAR_MODEL_SET_ID) or
            exists (select 1 from DPL_PBV_PLANNING_SHEET ps where ps.CAR_MODEL_SET_ID = cms.CAR_MODEL_SET_ID) then 1 else 0 end as IS_USED,
  resolveDisplayName(cru.FIRST_NAME, cru.LAST_NAME) as CREATED_BY_USER_NAME,
  cms.CREATE_DATE as CREATED_AT,
  resolveDisplayName(chu.FIRST_NAME, chu.LAST_NAME) as CHANGED_BY_USER_NAME,
  cms.CHANGE_DATE as CHANGED_AT  

from LCA_CAR_MODEL_SET cms
     left outer join DSY_USER cru on (cru.USER_ID = cms.CREATE_USER_ID)
     left outer join DSY_USER chu on (chu.USER_ID = cms.CHANGE_USER_ID)
/