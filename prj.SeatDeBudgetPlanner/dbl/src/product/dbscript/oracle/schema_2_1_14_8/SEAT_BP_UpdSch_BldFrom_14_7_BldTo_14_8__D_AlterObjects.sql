/*
  Alter objects

  (c) 2023 Baader Computer, Roman Kunovsky
*/

CREATE VIEW V_CAR_MODEL_FOR_GRID
  (CAR_MODEL_ID,
CAR_MODEL_CODE,
CAR_MODEL_NAME,
CAR_BRAND,
ACTIVE,
IS_USED,
CREATED_BY_USER_NAME,
CREATED_AT,
CHANGED_BY_USER_NAME,
CHANGED_AT)
 AS
  
select 
  cm.CAR_MODEL_ID as CAR_MODEL_ID,
  cm.CAR_MODEL_CODE as CAR_MODEL_CODE,
  cm.CAR_MODEL_NAME as CAR_MODEL_NAME,
  cm.CAR_BRAND as CAR_BRAND,
  cm.ACTIVE as ACTIVE,
  case when exists (select 1 from LCA_CAR_MODEL_CONTEXT cmc where cmc.CAR_MODEL_ID = cm.CAR_MODEL_ID) then 1 else 0 end as IS_USED,
  resolveDisplayName(cru.FIRST_NAME, cru.LAST_NAME) as CREATED_BY_USER_NAME,
  cm.CREATE_DATE as CREATED_AT,
  resolveDisplayName(chu.FIRST_NAME, chu.LAST_NAME) as CHANGED_BY_USER_NAME,
  cm.CHANGE_DATE as CHANGED_AT
  
from LCA_CAR_MODEL cm
     left outer join DSY_USER cru on (cru.USER_ID = cm.CREATE_USER_ID)
     left outer join DSY_USER chu on (chu.USER_ID = cm.CHANGE_USER_ID)
/