/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_DPA_PROMOTE_ACTION_DOCUMENT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DPA_PROMOTE_ACTION_DOCUMENT(
  PROMOTE_ACTION_DOCUMENT_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_ID Number(38,0) NOT NULL,
  DOCUMENT_ID Number(38,0),
  DESCRIPTION Varchar2(2000 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPA_PA_DOCUMENT_1 ON DPA_PROMOTE_ACTION_DOCUMENT (PROMOTE_ACTION_DOCUMENT_ID)
/

CREATE INDEX IDX_DPA_PA_DOCUMENT_1 ON DPA_PROMOTE_ACTION_DOCUMENT (PROMOTE_ACTION_ID)
/

CREATE INDEX IDX_DPA_PA_DOCUMENT_2 ON DPA_PROMOTE_ACTION_DOCUMENT (DOCUMENT_ID)
/

ALTER TABLE DPA_PROMOTE_ACTION_DOCUMENT ADD CONSTRAINT PK_DPA_PA_DOCUMENT PRIMARY KEY (PROMOTE_ACTION_DOCUMENT_ID)
   USING INDEX UIDX_DPA_PA_DOCUMENT_1
/

CREATE TRIGGER TI_DPA_PROMOTE_ACTION_DOCUMENT
  BEFORE INSERT
  ON DPA_PROMOTE_ACTION_DOCUMENT
 FOR EACH ROW
  declare 
  locMs int; 
  loc_current_timestamp TIMESTAMP(3); 
begin 
  loc_current_timestamp := current_timestamp; 
  if ( (:new.CREATE_DATE is null) or (:new.CREATE_DATE > loc_current_timestamp) ) then 
    :new.CREATE_DATE := loc_current_timestamp; 
  end if; 
 
  locMs := mod(extract(second from :new.CREATE_DATE) * 1000, 1000); 
  if (locMs = 0) then 
    :new.CREATE_DATE := :new.CREATE_DATE + numtodsinterval(0.001, 'SECOND'); 
  end if; 
 
  :new.CHANGE_DATE := :new.CREATE_DATE; 
  :new.CHANGE_USER_ID := :new.CREATE_USER_ID; 
  
end;
/

CREATE TRIGGER TU_DPA_PROMOTE_ACTION_DOCUMENT
  BEFORE UPDATE
  ON DPA_PROMOTE_ACTION_DOCUMENT
 FOR EACH ROW
  declare  
  locMs int;  
  loc_current_timestamp TIMESTAMP(3);  
  locCount int;  
  locNewVarchar VARCHAR2(255);  
  locOldVarchar VARCHAR2(255);  
begin 
  loc_current_timestamp := current_timestamp;  
  :new.CHANGE_DATE := loc_current_timestamp;  
  
  locMs := mod(extract(second from :new.CHANGE_DATE) * 1000, 1000);  
  if (locMs = 0) then  
    :new.CHANGE_DATE := :new.CHANGE_DATE + numtodsinterval(0.001, 'SECOND');  
  end if;  
  
  :new.CREATE_DATE := :old.CREATE_DATE;  
  
  if ( (  
        ( (:old.CREATE_USER_ID is not null) and (:new.CREATE_USER_ID = :old.CREATE_USER_ID) )  
        or ( (:old.CREATE_USER_ID is null) and (:new.CREATE_USER_ID is null) )  
      ) ) then  
    :new.CREATE_USER_ID := :old.CREATE_USER_ID;  
  else  
    if ((:old.CREATE_USER_ID is not null) and ((:new.CREATE_USER_ID is null) or (:new.CREATE_USER_ID <> :old.CREATE_USER_ID))) then  
      begin 
        select 1  
        into locCount  
        from dual  
        where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
      exception 
        when NO_DATA_FOUND then locCount := 0; 
      end; 
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/


CREATE OR REPLACE VIEW V_PROMOTE_ACTION_FOR_GRID
  (PROMOTE_ACTION_ID,
PROMOTE_ACTION_CODE,
PROMOTE_ACTION_NAME,
VALID_SINCE,
VALID_UNTIL,
PROMOTE_ACTION_TYPE,
DATA_SOURCE_TYPE,
CM_CONDITION,
IS_CM_CONDITION_INCLUDED,
CC_CONDITION,
IS_CC_CONDITION_INCLUDED,
EA_CONDITION,
IS_EA_CONDITION_INCLUDED,
APPROVAL_STATE,
PLANNED_AMOUNT,
ACTUAL_AMOUNT,
PLANNED_BUDGET,
ACTUAL_BUDGET,
APPROVED_BY_USER_ROLES,
APPROVAL_PENDING_BY_USER_ROLES,
CREATED_BY_USER_NAME,
CREATED_AT,
CHANGED_BY_USER_NAME,
CHANGED_AT)
 AS
  select 
  pa.PROMOTE_ACTION_ID as PROMOTE_ACTION_ID,
  pa.PROMOTE_ACTION_CODE as PROMOTE_ACTION_CODE,
  pa.PROMOTE_ACTION_NAME as PROMOTE_ACTION_NAME,
  pa.VALID_SINCE as VALID_SINCE,
  pa.VALID_UNTIL as VALID_UNTIL,
  pa.PROMOTE_ACTION_TYPE as PROMOTE_ACTION_TYPE,
  pa.DATA_SOURCE_TYPE as DATA_SOURCE_TYPE,
  (select listagg(cm.CAR_MODEL_CODE, ', ') within group (order by cm.CAR_MODEL_CODE) from DPA_PA_CAR_MODEL pacm join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = pacm.CAR_MODEL_ID) where pacm.PROMOTE_ACTION_ID = pa.PROMOTE_ACTION_ID) as CM_CONDITION,
  case when (select count(*) from DPA_PA_CAR_MODEL pacm where pacm.PROMOTE_ACTION_ID = pa.PROMOTE_ACTION_ID and pacm.INCLUDED = 1) > 0 then 1 else 0 end as IS_CM_CONDITION_INCLUDED,
  (select listagg(ccs.CUSTOMER_CATEGORY_CODE, ', ') within group (order by ccs.SORT_ORDER) from DPA_PA_CUSTOMER_CATEGORY pacc join V_CUSTOMER_CATEGORY_STRUCTURE ccs on (ccs.CUSTOMER_CATEGORY_ID = pacc.CUSTOMER_CATEGORY_ID) where pacc.PROMOTE_ACTION_ID = pa.PROMOTE_ACTION_ID and ccs.CC_STRUCTURE_ID = ps.CC_STRUCTURE_ID) as CC_CONDITION,
  case when (select count(*) from DPA_PA_CUSTOMER_CATEGORY pacc where pacc.PROMOTE_ACTION_ID = pa.PROMOTE_ACTION_ID and pacc.INCLUDED = 1) > 0 then 1 else 0 end as IS_CC_CONDITION_INCLUDED,
  (select listagg(gsad.ACTION_NAME, ', ') within group (order by gsad.ACTION_NAME) from DPA_PA_EXTERNAL_ACTION paea join ESR_GS_ACTION_DEF gsad on (gsad.GS_ACTION_DEF_ID = paea.GS_ACTION_DEF_ID) where paea.PROMOTE_ACTION_ID = pa.PROMOTE_ACTION_ID) as EA_CONDITION,
  case when (select count(*) from DPA_PA_EXTERNAL_ACTION paea where paea.PROMOTE_ACTION_ID = pa.PROMOTE_ACTION_ID and paea.INCLUDED = 1) > 0 then 1 else 0 end as IS_EA_CONDITION_INCLUDED,
  null as APPROVAL_STATE,
  null as PLANNED_AMOUNT,
  null as ACTUAL_AMOUNT,
  null as PLANNED_BUDGET,
  null as ACTUAL_BUDGET,
  null as APPROVED_BY_USER_ROLES,
  null as APPROVAL_PENDING_BY_USER_ROLES,
  resolveDisplayName(cru.FIRST_NAME, cru.LAST_NAME) as CREATED_BY_USER_NAME,
  pa.CREATED_AT as CREATED_AT,
  resolveDisplayName(chu.FIRST_NAME, chu.LAST_NAME) as CHANGED_BY_USER_NAME,
  pa.CHANGED_AT as CHANGED_AT

from DPA_PROMOTE_ACTION pa
     join DPL_PLANNING_SHEET ps on (ps.PI_VERSION_ID = pa.VOLUME_BASIS_VERSION_ID and ps.DATA_SOURCE_TYPE = 'AK')
     join DSY_USER cru on (cru.USER_ID = pa.CREATED_BY)
     join DSY_USER chu on (chu.USER_ID = pa.CHANGED_BY)
/


ALTER TABLE DPA_PROMOTE_ACTION_DOCUMENT ADD CONSTRAINT REL_DPA_PA_DOCUMENT_1 FOREIGN KEY (PROMOTE_ACTION_ID) REFERENCES DPA_PROMOTE_ACTION (PROMOTE_ACTION_ID)
/
ALTER TABLE DPA_PROMOTE_ACTION_DOCUMENT ADD CONSTRAINT REL_DPA_PA_DOCUMENT_2 FOREIGN KEY (DOCUMENT_ID) REFERENCES DRE_DOCUMENT (DOCUMENT_ID)
/
