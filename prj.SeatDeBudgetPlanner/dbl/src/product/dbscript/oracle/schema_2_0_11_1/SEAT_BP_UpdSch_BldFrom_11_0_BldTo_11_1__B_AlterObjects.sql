/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DPA_PROMOTE_ACTION ADD (
  CREATED_BY Number(38,0) NOT NULL,
  CREATED_AT Date NOT NULL,
  CHANGED_BY Number(38,0) NOT NULL,
  CHANGED_AT Date)
/

CREATE INDEX IDX_DPA_PROMOTE_ACTION_3 ON DPA_PROMOTE_ACTION (CREATED_BY)
/

CREATE INDEX IDX_DPA_PROMOTE_ACTION_4 ON DPA_PROMOTE_ACTION (CHANGED_BY)
/


CREATE SEQUENCE S_DPA_PA_CAR_MODEL
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPA_PA_CUSTOMER_CATEGORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPA_PA_EXTERNAL_ACTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DPA_PA_CAR_MODEL(
  PROMOTE_ACTION_CAR_MODEL_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_ID Number(38,0) NOT NULL,
  CAR_MODEL_ID Number(38,0) NOT NULL,
  INCLUDED Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPA_PA_CAR_MODEL_1 ON DPA_PA_CAR_MODEL (PROMOTE_ACTION_CAR_MODEL_ID)
/

CREATE INDEX IDX_DPA_PA_CAR_MODEL_1 ON DPA_PA_CAR_MODEL (PROMOTE_ACTION_ID)
/

CREATE INDEX IDX_DPA_PA_CAR_MODEL_2 ON DPA_PA_CAR_MODEL (CAR_MODEL_ID)
/

ALTER TABLE DPA_PA_CAR_MODEL ADD CONSTRAINT PK_DPA_PA_CAR_MODEL PRIMARY KEY (PROMOTE_ACTION_CAR_MODEL_ID)
   USING INDEX UIDX_DPA_PA_CAR_MODEL_1
/

ALTER TABLE DPA_PA_CAR_MODEL ADD CONSTRAINT AK_DPA_PA_CAR_MODEL_1 UNIQUE (PROMOTE_ACTION_ID,CAR_MODEL_ID)
/

CREATE TRIGGER TI_DPA_PA_CAR_MODEL
  BEFORE INSERT
  ON DPA_PA_CAR_MODEL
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

CREATE TRIGGER TU_DPA_PA_CAR_MODEL
  BEFORE UPDATE
  ON DPA_PA_CAR_MODEL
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



CREATE TABLE DPA_PA_CUSTOMER_CATEGORY(
  PA_CUSTOMER_CATEGORY_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_ID Number(38,0) NOT NULL,
  CUSTOMER_CATEGORY_ID Number(38,0) NOT NULL,
  INCLUDED Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPA_PA_CC_1 ON DPA_PA_CUSTOMER_CATEGORY (PA_CUSTOMER_CATEGORY_ID)
/

CREATE INDEX IDX_DPA_PA_CUSTOMER_CATEGORY_1 ON DPA_PA_CUSTOMER_CATEGORY (PROMOTE_ACTION_ID)
/

CREATE INDEX IDX_DPA_PA_CUSTOMER_CATEGORY_2 ON DPA_PA_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID)
/

ALTER TABLE DPA_PA_CUSTOMER_CATEGORY ADD CONSTRAINT PK_DPA_PA_CUSTOMER_CATEGORY PRIMARY KEY (PA_CUSTOMER_CATEGORY_ID)
   USING INDEX UIDX_DPA_PA_CC_1
/

ALTER TABLE DPA_PA_CUSTOMER_CATEGORY ADD CONSTRAINT AK_DPA_PA_CUSTOMER_CATEGORY_1 UNIQUE (PROMOTE_ACTION_ID,CUSTOMER_CATEGORY_ID)
/

CREATE TRIGGER TI_DPA_PA_CUSTOMER_CATEGORY
  BEFORE INSERT
  ON DPA_PA_CUSTOMER_CATEGORY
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

CREATE TRIGGER TU_DPA_PA_CUSTOMER_CATEGORY
  BEFORE UPDATE
  ON DPA_PA_CUSTOMER_CATEGORY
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



CREATE TABLE DPA_PA_EXTERNAL_ACTION(
  PA_EXTERNAL_ACTION_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_ID Number(38,0) NOT NULL,
  GS_ACTION_DEF_ID Number(38,0) NOT NULL,
  INCLUDED Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPA_PA_EXTERNAL_ACTION_1 ON DPA_PA_EXTERNAL_ACTION (PA_EXTERNAL_ACTION_ID)
/

CREATE INDEX IDX_DPA_PA_EXTERNAL_ACTION_1 ON DPA_PA_EXTERNAL_ACTION (PROMOTE_ACTION_ID)
/

CREATE INDEX IDX_DPA_PA_EXERNAL_ACTION_2 ON DPA_PA_EXTERNAL_ACTION (GS_ACTION_DEF_ID)
/

ALTER TABLE DPA_PA_EXTERNAL_ACTION ADD CONSTRAINT PK_DPA_PA_EXTERNAL_ACTION PRIMARY KEY (PA_EXTERNAL_ACTION_ID)
   USING INDEX UIDX_DPA_PA_EXTERNAL_ACTION_1
/

ALTER TABLE DPA_PA_EXTERNAL_ACTION ADD CONSTRAINT AK_DPA_PA_EXTERNAL_ACTION_1 UNIQUE (PROMOTE_ACTION_ID,GS_ACTION_DEF_ID)
/

CREATE TRIGGER TI_DPA_PA_EXTERNAL_ACTION
  BEFORE INSERT
  ON DPA_PA_EXTERNAL_ACTION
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

CREATE TRIGGER TU_DPA_PA_EXTERNAL_ACTION
  BEFORE UPDATE
  ON DPA_PA_EXTERNAL_ACTION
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

CREATE FUNCTION resolveDisplayName(aFirstName VarChar2, 
aLastName VarChar2)
RETURN VarChar2
IS 
  locName VarChar2(100);
begin

  if ((aFirstName is null) and (aLastName is null)) then
    return null;
  end if;
  
  locName := trim(aFirstName);
  
  if (locName is not null) then
    locName := locName || ' ';
  end if;
  locName := locName || trim(aLastName);
  locName := trim(locName);
  
  return locName;
end;
/

CREATE VIEW V_PROMOTE_ACTION_FOR_GRID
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
  null as CM_CONDITION,
  0 as IS_CM_CONDITION_INCLUDED,
  null as CC_CONDITION,
  0 as IS_CC_CONDITION_INCLUDED,
  null as EA_CONDITION,
  0 as IS_EA_CONDITION_INCLUDED,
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
     join DSY_USER cru on (cru.USER_ID = pa.CREATED_BY)
     join DSY_USER chu on (chu.USER_ID = pa.CHANGED_BY)
/


ALTER TABLE DSY_USER MODIFY CONSTRAINT PK_DSY_USER
   USING INDEX UIDX_DSY_USER_1
/

ALTER TABLE DSY_USER MODIFY CONSTRAINT AK_DSY_USER_1
   USING INDEX UIDX_DSY_USER_2
/


ALTER TABLE DPA_PROMOTE_ACTION ADD CONSTRAINT REL_DPA_PROMOTE_ACTION_3 FOREIGN KEY (CREATED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DPA_PROMOTE_ACTION ADD CONSTRAINT REL_DPA_PROMOTE_ACTION_4 FOREIGN KEY (CHANGED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DPA_PA_CAR_MODEL ADD CONSTRAINT REL_DPA_PA_CAR_MODEL_1 FOREIGN KEY (PROMOTE_ACTION_ID) REFERENCES DPA_PROMOTE_ACTION (PROMOTE_ACTION_ID)
/
ALTER TABLE DPA_PA_CAR_MODEL ADD CONSTRAINT REL_DPA_PA_CAR_MODEL_2 FOREIGN KEY (CAR_MODEL_ID) REFERENCES LCA_CAR_MODEL (CAR_MODEL_ID)
/
ALTER TABLE DPA_PA_CUSTOMER_CATEGORY ADD CONSTRAINT REL_DPA_PA_CUSTOMER_CATEGORY_1 FOREIGN KEY (PROMOTE_ACTION_ID) REFERENCES DPA_PROMOTE_ACTION (PROMOTE_ACTION_ID)
/
ALTER TABLE DPA_PA_CUSTOMER_CATEGORY ADD CONSTRAINT REL_DPA_PA_CUSTOMER_CATEGORY_2 FOREIGN KEY (CUSTOMER_CATEGORY_ID) REFERENCES LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID)
/
ALTER TABLE DPA_PA_EXTERNAL_ACTION ADD CONSTRAINT REL_DPA_PA_EXTERNAL_ACTION_1 FOREIGN KEY (PROMOTE_ACTION_ID) REFERENCES DPA_PROMOTE_ACTION (PROMOTE_ACTION_ID)
/
ALTER TABLE DPA_PA_EXTERNAL_ACTION ADD CONSTRAINT REL_DPA_PA_EXTERNAL_ACTION_2 FOREIGN KEY (GS_ACTION_DEF_ID) REFERENCES ESR_GS_ACTION_DEF (GS_ACTION_DEF_ID)
/
