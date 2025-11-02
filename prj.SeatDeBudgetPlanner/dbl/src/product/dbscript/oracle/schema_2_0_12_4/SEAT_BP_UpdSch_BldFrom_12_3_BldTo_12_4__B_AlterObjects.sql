/*
  Alter objects

  (c) 2021 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_DBU_BA_PROMOTE_ACTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSY_TRANSACTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPA_PA_SELECTION_TRN
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


ALTER TABLE DBU_BUDGET_ANALYSIS ADD (
  COMPARISON_TYPE Char(1 ) NOT NULL
        CONSTRAINT BA_COMPARISON_TYPE_CHECK CHECK (COMPARISON_TYPE in ('P', 'F', 'A', 'L')),
  BASELINE_BUDGET_ID Number(38,0) NOT NULL,
  VOLUME_BASIS_VERSION_ID Number(38,0) NOT NULL,
  DATA_SOURCE_TYPE Char(2 ) NOT NULL
        CONSTRAINT DATA_SOURCE_TYPE_CHECK_9 CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA', 'PR')),
  CAR_MODEL_ID Number(38,0),
  CUSTOMER_CATEGORY_ID Number(38,0),
  PA_VERSION_SELECTION_TYPE Char(1 ) NOT NULL
        CONSTRAINT BA_PAV_SELECTION_TYPE_CHECK CHECK (PA_VERSION_SELECTION_TYPE in ('P', 'L', 'M'))
)
/

CREATE INDEX IDX_DBU_BUDGET_ANALYSIS_4 ON DBU_BUDGET_ANALYSIS (BASELINE_BUDGET_ID)
/

CREATE INDEX IDX_DBU_BUDGET_ANALYSIS_5 ON DBU_BUDGET_ANALYSIS (VOLUME_BASIS_VERSION_ID)
/

CREATE INDEX IDX_DBU_BUDGET_ANALYSIS_6 ON DBU_BUDGET_ANALYSIS (CAR_MODEL_ID)
/

CREATE INDEX IDX_DBU_BUDGET_ANALYSIS_7 ON DBU_BUDGET_ANALYSIS (CUSTOMER_CATEGORY_ID)
/


CREATE TABLE DBU_BA_PROMOTE_ACTION(
  BA_PROMOTE_ACTION_ID Number(38,0) NOT NULL,
  BUDGET_ANALYSIS_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_ID Number(38,0) NOT NULL,
  PREFERRED_VERSION_NUMBER Integer,
  IS_SELECTED Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DBU_BA_PROMOTE_ACTION_1 ON DBU_BA_PROMOTE_ACTION (BA_PROMOTE_ACTION_ID)
/

CREATE INDEX IDX_DBU_BA_PROMOTE_ACTION_1 ON DBU_BA_PROMOTE_ACTION (BUDGET_ANALYSIS_ID)
/

CREATE INDEX IDX_DBU_BA_PROMOTE_ACTION_2 ON DBU_BA_PROMOTE_ACTION (PROMOTE_ACTION_ID)
/

ALTER TABLE DBU_BA_PROMOTE_ACTION ADD CONSTRAINT PK_DBU_BA_PROMOTE_ACTION PRIMARY KEY (BA_PROMOTE_ACTION_ID)
   USING INDEX UIDX_DBU_BA_PROMOTE_ACTION_1
/

ALTER TABLE DBU_BA_PROMOTE_ACTION ADD CONSTRAINT AK_DBU_BA_PROMOTE_ACTION_1 UNIQUE (BUDGET_ANALYSIS_ID,PROMOTE_ACTION_ID)
/

CREATE TRIGGER TI_DBU_BA_PROMOTE_ACTION
  BEFORE INSERT
  ON DBU_BA_PROMOTE_ACTION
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

CREATE TRIGGER TU_DBU_BA_PROMOTE_ACTION
  BEFORE UPDATE
  ON DBU_BA_PROMOTE_ACTION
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



CREATE TABLE DSY_TRANSACTION(
  TRANSACTION_ID Number(38,0) NOT NULL,
  USER_SESSION_ID Number(38,0) NOT NULL,
  TRANSACTION_CODE Varchar2(100 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_TRANSACTION_1 ON DSY_TRANSACTION (TRANSACTION_ID)
/

CREATE INDEX IDX_DSY_TRANSACTION_1 ON DSY_TRANSACTION (USER_SESSION_ID)
/

ALTER TABLE DSY_TRANSACTION ADD CONSTRAINT PK_DSY_TRANSACTION PRIMARY KEY (TRANSACTION_ID)
   USING INDEX UIDX_DSY_TRANSACTION_1
/

ALTER TABLE DSY_TRANSACTION ADD CONSTRAINT AK_DSY_TRANSACTION_1 UNIQUE (USER_SESSION_ID,TRANSACTION_CODE)
/

CREATE TRIGGER TI_DSY_TRANSACTION
  BEFORE INSERT
  ON DSY_TRANSACTION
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

CREATE TRIGGER TU_DSY_TRANSACTION
  BEFORE UPDATE
  ON DSY_TRANSACTION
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



CREATE TABLE DPA_PA_SELECTION_TRN(
  PA_SELECTION_TRN_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_ID Number(38,0) NOT NULL,
  TRANSACTION_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPA_PA_SELECTION_TRN_1 ON DPA_PA_SELECTION_TRN (PA_SELECTION_TRN_ID)
/

CREATE INDEX IDX_DPA_PA_SELECTION_TRN_1 ON DPA_PA_SELECTION_TRN (PROMOTE_ACTION_ID)
/

CREATE INDEX IDX_DPA_PA_SELECTION_TRN_2 ON DPA_PA_SELECTION_TRN (TRANSACTION_ID)
/

ALTER TABLE DPA_PA_SELECTION_TRN ADD CONSTRAINT PK_DPA_PA_SELECTION_TRN PRIMARY KEY (PA_SELECTION_TRN_ID)
   USING INDEX UIDX_DPA_PA_SELECTION_TRN_1
/

ALTER TABLE DPA_PA_SELECTION_TRN ADD CONSTRAINT AK_DPA_PA_SELECTION_TRN_1 UNIQUE (PROMOTE_ACTION_ID,TRANSACTION_ID)
/

CREATE TRIGGER TI_DPA_PA_SELECTION_TRN
  BEFORE INSERT
  ON DPA_PA_SELECTION_TRN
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

CREATE TRIGGER TU_DPA_PA_SELECTION_TRN
  BEFORE UPDATE
  ON DPA_PA_SELECTION_TRN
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

ALTER TABLE DBU_BUDGET_ANALYSIS ADD CONSTRAINT REL_DBU_BUDGET_ANALYSIS_4 FOREIGN KEY (BASELINE_BUDGET_ID) REFERENCES DBU_BASELINE_BUDGET (BASELINE_BUDGET_ID)
/
ALTER TABLE DBU_BUDGET_ANALYSIS ADD CONSTRAINT REL_DBU_BUDGET_ANALYSIS_5 FOREIGN KEY (VOLUME_BASIS_VERSION_ID) REFERENCES DPL_PI_VERSION (PI_VERSION_ID)
/
ALTER TABLE DBU_BUDGET_ANALYSIS ADD CONSTRAINT REL_DBU_BUDGET_ANALYSIS_6 FOREIGN KEY (CAR_MODEL_ID) REFERENCES LCA_CAR_MODEL (CAR_MODEL_ID)
/
ALTER TABLE DBU_BUDGET_ANALYSIS ADD CONSTRAINT REL_DBU_BUDGET_ANALYSIS_7 FOREIGN KEY (CUSTOMER_CATEGORY_ID) REFERENCES LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID)
/
ALTER TABLE DBU_BA_PROMOTE_ACTION ADD CONSTRAINT REL_DBU_BA_PROMOTE_ACTION_1 FOREIGN KEY (BUDGET_ANALYSIS_ID) REFERENCES DBU_BUDGET_ANALYSIS (BUDGET_ANALYSIS_ID)
/
ALTER TABLE DBU_BA_PROMOTE_ACTION ADD CONSTRAINT REL_DBU_BA_PROMOTE_ACTION_2 FOREIGN KEY (PROMOTE_ACTION_ID) REFERENCES DPA_PROMOTE_ACTION (PROMOTE_ACTION_ID)
/
ALTER TABLE DSY_TRANSACTION ADD CONSTRAINT REL_DSY_TRANSACTION_1 FOREIGN KEY (USER_SESSION_ID) REFERENCES DSY_USER_SESSION (USER_SESSION_ID)
/
ALTER TABLE DPA_PA_SELECTION_TRN ADD CONSTRAINT REL_DPA_PA_SELECTION_TRN_1 FOREIGN KEY (PROMOTE_ACTION_ID) REFERENCES DPA_PROMOTE_ACTION (PROMOTE_ACTION_ID)
/
ALTER TABLE DPA_PA_SELECTION_TRN ADD CONSTRAINT REL_DPA_PA_SELECTION_TRN_2 FOREIGN KEY (TRANSACTION_ID) REFERENCES DSY_TRANSACTION (TRANSACTION_ID)
/
