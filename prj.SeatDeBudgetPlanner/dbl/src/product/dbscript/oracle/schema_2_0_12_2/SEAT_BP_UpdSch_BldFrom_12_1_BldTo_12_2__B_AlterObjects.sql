/*
  Alter objects

  (c) 2021 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_DBU_BASELINE_BUDGET_ITEM
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_LBU_BB_CC_CONTEXT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/



ALTER TABLE DBU_BASELINE_BUDGET ADD CC_STRUCTURE_ID Number(38,0);
ALTER TABLE DBU_BASELINE_BUDGET ADD CAR_MODEL_SET_ID Number(38,0);
ALTER TABLE DBU_BASELINE_BUDGET ADD DOCUMENT_ID Number(38,0);

update DBU_BASELINE_BUDGET
set CC_STRUCTURE_ID = (select CC_STRUCTURE_ID from LCU_CC_STRUCTURE where ACTIVE = 1);

commit;

ALTER TABLE DBU_BASELINE_BUDGET MODIFY CC_STRUCTURE_ID Number(38,0) NOT NULL;



CREATE INDEX IDX_DBU_BASELINE_BUDGET_4 ON DBU_BASELINE_BUDGET (CC_STRUCTURE_ID)
/
CREATE INDEX IDX_DBU_BASELINE_BUDGET_5 ON DBU_BASELINE_BUDGET (DOCUMENT_ID)
/
CREATE INDEX IDX_DBU_BASELINE_BUDGET_6 ON DBU_BASELINE_BUDGET (CAR_MODEL_SET_ID)
/




CREATE TABLE DBU_BASELINE_BUDGET_ITEM(
  BASELINE_BUDGET_ITEM_ID Number(38,0) NOT NULL,
  BASELINE_BUDGET_ID Number(38,0) NOT NULL,
  VALUE_LEVEL_ID Number(38,0) NOT NULL,
  UPE Number(20,2),
  BUDGET Number(20,2),
  LEAS Number(8,4),
  FD Number(8,4),
  DL Number(8,4),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DBU_BB_ITEM_1 ON DBU_BASELINE_BUDGET_ITEM (BASELINE_BUDGET_ITEM_ID)
/

CREATE INDEX IDX_DBU_BASELINE_BUDGET_ITEM_1 ON DBU_BASELINE_BUDGET_ITEM (BASELINE_BUDGET_ID)
/

CREATE INDEX IDX_DBU_BASELINE_BUDGET_ITEM_2 ON DBU_BASELINE_BUDGET_ITEM (VALUE_LEVEL_ID)
/

ALTER TABLE DBU_BASELINE_BUDGET_ITEM ADD CONSTRAINT PK_DBU_BASELINE_BUDGET_ITEM PRIMARY KEY (BASELINE_BUDGET_ITEM_ID)
   USING INDEX UIDX_DBU_BB_ITEM_1
/

ALTER TABLE DBU_BASELINE_BUDGET_ITEM ADD CONSTRAINT AK_DBU_BASELINE_BUDGET_ITEM_1 UNIQUE (BASELINE_BUDGET_ID,VALUE_LEVEL_ID)
/

CREATE TRIGGER TI_DBU_BASELINE_BUDGET_ITEM
  BEFORE INSERT
  ON DBU_BASELINE_BUDGET_ITEM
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

CREATE TRIGGER TU_DBU_BASELINE_BUDGET_ITEM
  BEFORE UPDATE
  ON DBU_BASELINE_BUDGET_ITEM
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



CREATE TABLE LBU_BB_CC_CONTEXT(
  BASELINE_BUDGET_CC_CONTEXT_ID Number(38,0) NOT NULL,
  PLANNING_YEAR_ID Number(38,0) NOT NULL,
  CC_STRUCTURE_ID Number(38,0) NOT NULL,
  CUSTOMER_CATEGORY_ID Number(38,0) NOT NULL,
  IS_DEFAULT Number(1,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_LBU_BB_CC_CONTEXT_1 ON LBU_BB_CC_CONTEXT (BASELINE_BUDGET_CC_CONTEXT_ID)
/

CREATE INDEX IDX_LBU_BB_CC_CONTEXT_1 ON LBU_BB_CC_CONTEXT (PLANNING_YEAR_ID)
/

CREATE INDEX IDX_LBU_BB_CC_CONTEXT_2 ON LBU_BB_CC_CONTEXT (CC_STRUCTURE_ID)
/

CREATE INDEX IDX_LBU_BB_CC_CONTEXT_3 ON LBU_BB_CC_CONTEXT (CUSTOMER_CATEGORY_ID)
/

ALTER TABLE LBU_BB_CC_CONTEXT ADD CONSTRAINT PK_LBU_BB_CC_CONTEXT PRIMARY KEY (BASELINE_BUDGET_CC_CONTEXT_ID)
   USING INDEX UIDX_LBU_BB_CC_CONTEXT_1
/

ALTER TABLE LBU_BB_CC_CONTEXT ADD CONSTRAINT AK_LBU_BB_CC_CONTEXT_1 UNIQUE (PLANNING_YEAR_ID,CC_STRUCTURE_ID,CUSTOMER_CATEGORY_ID)
/

ALTER TABLE LBU_BB_CC_CONTEXT ADD CONSTRAINT AK_LBU_BB_CC_CONTEXT_2 UNIQUE (PLANNING_YEAR_ID,CC_STRUCTURE_ID,SORT_ORDER)
/

CREATE TRIGGER TI_LBU_BB_CC_CONTEXT
  BEFORE INSERT
  ON LBU_BB_CC_CONTEXT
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

CREATE TRIGGER TU_LBU_BB_CC_CONTEXT
  BEFORE UPDATE
  ON LBU_BB_CC_CONTEXT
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


ALTER TABLE DBU_BASELINE_BUDGET_ITEM ADD CONSTRAINT REL_DBU_BASELINE_BUDGET_ITEM_1 FOREIGN KEY (BASELINE_BUDGET_ID) REFERENCES DBU_BASELINE_BUDGET (BASELINE_BUDGET_ID)
/
ALTER TABLE DBU_BASELINE_BUDGET_ITEM ADD CONSTRAINT REL_DBU_BASELINE_BUDGET_ITEM_2 FOREIGN KEY (VALUE_LEVEL_ID) REFERENCES LPL_VALUE_LEVEL (VALUE_LEVEL_ID)
/
ALTER TABLE LBU_BB_CC_CONTEXT ADD CONSTRAINT REL_LBU_BB_CC_CONTEXT_1 FOREIGN KEY (PLANNING_YEAR_ID) REFERENCES DPL_PLANNING_YEAR (PLANNING_YEAR_ID)
/
ALTER TABLE LBU_BB_CC_CONTEXT ADD CONSTRAINT REL_LBU_BB_CC_CONTEXT_2 FOREIGN KEY (CC_STRUCTURE_ID) REFERENCES LCU_CC_STRUCTURE (CC_STRUCTURE_ID)
/
ALTER TABLE LBU_BB_CC_CONTEXT ADD CONSTRAINT REL_LBU_BB_CC_CONTEXT_3 FOREIGN KEY (CUSTOMER_CATEGORY_ID) REFERENCES LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID)
/
ALTER TABLE DBU_BASELINE_BUDGET ADD CONSTRAINT REL_DBU_BASELINE_BUDGET_4 FOREIGN KEY (CC_STRUCTURE_ID) REFERENCES LCU_CC_STRUCTURE (CC_STRUCTURE_ID)
/
ALTER TABLE DBU_BASELINE_BUDGET ADD CONSTRAINT REL_DBU_BASELINE_BUDGET_5 FOREIGN KEY (DOCUMENT_ID) REFERENCES DRE_DOCUMENT (DOCUMENT_ID)
/
ALTER TABLE DBU_BASELINE_BUDGET ADD CONSTRAINT REL_DBU_BASELINE_BUDGET_6 FOREIGN KEY (CAR_MODEL_SET_ID) REFERENCES LCA_CAR_MODEL_SET (CAR_MODEL_SET_ID)
/
