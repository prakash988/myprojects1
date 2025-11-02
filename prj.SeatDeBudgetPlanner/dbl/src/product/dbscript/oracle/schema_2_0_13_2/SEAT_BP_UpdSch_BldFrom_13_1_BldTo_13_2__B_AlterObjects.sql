/*
  Alter objects

  (c) 2021 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DPL_PLANNING_SHEET DROP CONSTRAINT "PlanningSheetVersionConstraint"
/


CREATE SEQUENCE S_DPL_PLANNING_TREE_CONFIG
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_PLANNING_TREE_ITEM
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_PBVP_TOTAL_ITEM
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_PBV_PLANNING_SECTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_PBV_PS_CC
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_PBV_PS_NADIN_ACTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_PBV_PS_CAR
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_PBV_PS_ITEM
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/



ALTER TABLE DPL_PLANNING_SHEET ADD PI_INPUT_ID Number(38,0)
/
ALTER TABLE DPL_PLANNING_SHEET ADD CREATED_BY Number(38,0)
/
ALTER TABLE DPL_PLANNING_SHEET ADD CREATED_AT Date
/
ALTER TABLE DPL_PLANNING_SHEET ADD CHANGED_BY Number(38,0)
/
ALTER TABLE DPL_PLANNING_SHEET ADD CHANGED_AT Date
/


update DPL_PLANNING_SHEET
set CREATED_BY = coalesce(CREATE_USER_ID, CHANGE_USER_ID, 500), 
    CREATED_AT = coalesce(CREATE_DATE, current_date), 
    CHANGED_BY = coalesce(CHANGE_USER_ID, 500), 
    CHANGED_AT = coalesce(CHANGE_DATE, current_date);

commit;

ALTER TABLE DPL_PLANNING_SHEET MODIFY CREATED_BY Number(38,0) NOT NULL
/
ALTER TABLE DPL_PLANNING_SHEET MODIFY CREATED_AT Date NOT NULL
/
ALTER TABLE DPL_PLANNING_SHEET MODIFY CHANGED_BY Number(38,0) NOT NULL
/
ALTER TABLE DPL_PLANNING_SHEET MODIFY CHANGED_AT Date NOT NULL
/


ALTER TABLE DPL_PLANNING_SHEET ADD CONSTRAINT CHECK_DPL_PLANNING_SHEET_1 CHECK ((DELETED = 1 and PI_VERSION_ID is null and PI_INPUT_ID is null) or
(DELETED = 0 and PI_VERSION_ID is not null and PI_INPUT_ID is null) or
(DELETED = 0 and PI_VERSION_ID is null and PI_INPUT_ID is not null))
/

CREATE INDEX IDX_DPL_PLANNING_SHEET_5 ON DPL_PLANNING_SHEET (PI_INPUT_ID)
/

CREATE INDEX IDX_DPL_PLANNING_SHEET_6 ON DPL_PLANNING_SHEET (CREATED_BY)
/

CREATE INDEX IDX_DPL_PLANNING_SHEET_7 ON DPL_PLANNING_SHEET (CHANGED_BY)
/




ALTER TABLE DCA_CAR ADD CUSTOMER_ASSIGNMENT_DATE Date
/
ALTER TABLE DCA_CAR ADD PLANNED_INVOICE_DATE Date
/
ALTER TABLE DCA_CAR ADD FIRST_REGISTRATION_DATE Date
/
ALTER TABLE DCA_CAR ADD LICENSE_PLATE Varchar2(30 CHAR)
/


ALTER TABLE DPL_CORRECTION_PP ADD DESCRIPTION Clob
/

ALTER TABLE DPL_CORRECTION_PP_HISTORY ADD DESCRIPTION Clob
/




CREATE TABLE DPL_PLANNING_TREE_CONFIG(
  PLANNING_TREE_CONFIGURATION_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  CREATED_AT Date NOT NULL,
  CHANGED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_PLANNING_TREE_CONF_1 ON DPL_PLANNING_TREE_CONFIG (PLANNING_TREE_CONFIGURATION_ID)
/

CREATE INDEX IDX_DPL_PLANNING_TREE_CONFIG_1 ON DPL_PLANNING_TREE_CONFIG (USER_ID)
/

ALTER TABLE DPL_PLANNING_TREE_CONFIG ADD CONSTRAINT PK_DPL_PLANNING_TREE_CONFIG PRIMARY KEY (PLANNING_TREE_CONFIGURATION_ID)
   USING INDEX UIDX_DPL_PLANNING_TREE_CONF_1
/

CREATE TRIGGER TI_DPL_PLANNING_TREE_CONFIG
  BEFORE INSERT
  ON DPL_PLANNING_TREE_CONFIG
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

CREATE TRIGGER TU_DPL_PLANNING_TREE_CONFIG
  BEFORE UPDATE
  ON DPL_PLANNING_TREE_CONFIG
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



CREATE TABLE DPL_PLANNING_TREE_ITEM(
  PLANNING_TREE_ITEM_ID Number(38,0) NOT NULL,
  PLANNING_TREE_CONFIGURATION_ID Number(38,0) NOT NULL,
  PLANNING_YEAR_ID Number(38,0),
  PLANNING_INSTRUMENT_ID Number(38,0),
  FORECAST_PI_ID Number(38,0),
  MONTHLY_PI_ID Number(38,0),
  PI_INPUT_ID Number(38,0),
  PI_VERSION_ID Number(38,0),
  IS_EXPANDED Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0),
  CONSTRAINT CHECK_DPL_PLANNING_TREE_ITEM_1 CHECK ((PLANNING_YEAR_ID is not null and PLANNING_INSTRUMENT_ID is null and FORECAST_PI_ID is null and MONTHLY_PI_ID is null and PI_INPUT_ID is null and PI_VERSION_ID is null) or
(PLANNING_YEAR_ID is null and PLANNING_INSTRUMENT_ID is not null and FORECAST_PI_ID is null and MONTHLY_PI_ID is null and PI_INPUT_ID is null and PI_VERSION_ID is null) or
(PLANNING_YEAR_ID is null and PLANNING_INSTRUMENT_ID is null and FORECAST_PI_ID is not null and MONTHLY_PI_ID is null and PI_INPUT_ID is null and PI_VERSION_ID is null) or
(PLANNING_YEAR_ID is null and PLANNING_INSTRUMENT_ID is null and FORECAST_PI_ID is null and MONTHLY_PI_ID is not null and PI_INPUT_ID is null and PI_VERSION_ID is null) or
(PLANNING_YEAR_ID is null and PLANNING_INSTRUMENT_ID is null and FORECAST_PI_ID is null and MONTHLY_PI_ID is null and PI_INPUT_ID is not null and PI_VERSION_ID is null) or
(PLANNING_YEAR_ID is null and PLANNING_INSTRUMENT_ID is null and FORECAST_PI_ID is null and MONTHLY_PI_ID is null and PI_INPUT_ID is null and PI_VERSION_ID is not null))
)
/

CREATE UNIQUE INDEX UIDX_DPL_PLANNING_TREE_ITEM_1 ON DPL_PLANNING_TREE_ITEM (PLANNING_TREE_ITEM_ID)
/

CREATE INDEX IDX_DPL_PLANNING_TREE_ITEM_1 ON DPL_PLANNING_TREE_ITEM (PLANNING_TREE_CONFIGURATION_ID)
/

CREATE INDEX IDX_DPL_PLANNING_TREE_ITEM_2 ON DPL_PLANNING_TREE_ITEM (PLANNING_YEAR_ID)
/

CREATE INDEX IDX_DPL_PLANNING_TREE_ITEM_3 ON DPL_PLANNING_TREE_ITEM (PLANNING_INSTRUMENT_ID)
/

CREATE INDEX IDX_DPL_PLANNING_TREE_ITEM_4 ON DPL_PLANNING_TREE_ITEM (FORECAST_PI_ID)
/

CREATE INDEX IDX_DPL_PLANNING_TREE_ITEM_5 ON DPL_PLANNING_TREE_ITEM (MONTHLY_PI_ID)
/

CREATE INDEX IDX_DPL_PLANNING_TREE_ITEM_6 ON DPL_PLANNING_TREE_ITEM (PI_INPUT_ID)
/

CREATE INDEX IDX_DPL_PLANNING_TREE_ITEM_7 ON DPL_PLANNING_TREE_ITEM (PI_VERSION_ID)
/

ALTER TABLE DPL_PLANNING_TREE_ITEM ADD CONSTRAINT PK_DPL_PLANNING_TREE_ITEM PRIMARY KEY (PLANNING_TREE_ITEM_ID)
   USING INDEX UIDX_DPL_PLANNING_TREE_ITEM_1
/

CREATE TRIGGER TI_DPL_PLANNING_TREE_ITEM
  BEFORE INSERT
  ON DPL_PLANNING_TREE_ITEM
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

CREATE TRIGGER TU_DPL_PLANNING_TREE_ITEM
  BEFORE UPDATE
  ON DPL_PLANNING_TREE_ITEM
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



CREATE TABLE DPL_PBV_PLANNING_SHEET(
  PLANNING_SHEET_ID Number(38,0) NOT NULL,
  STATE Char(1 ) NOT NULL
        CONSTRAINT PBV_PLANNING_SHEET_STATE_CHECK CHECK (STATE in ('G', 'F', 'P', 'R')),
  STATE_CHANGED_BY Number(38,0) NOT NULL,
  STATE_CHANGED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_PBV_PLANNING_SHEET_1 ON DPL_PBV_PLANNING_SHEET (PLANNING_SHEET_ID)
/

CREATE INDEX IDX_DPL_PBV_PLANNING_SHEET_2 ON DPL_PBV_PLANNING_SHEET (STATE_CHANGED_BY)
/

ALTER TABLE DPL_PBV_PLANNING_SHEET ADD CONSTRAINT PK_DPL_PBV_PLANNING_SHEET PRIMARY KEY (PLANNING_SHEET_ID)
   USING INDEX UIDX_DPL_PBV_PLANNING_SHEET_1
/

CREATE TRIGGER TI_DPL_PBV_PLANNING_SHEET
  BEFORE INSERT
  ON DPL_PBV_PLANNING_SHEET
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

CREATE TRIGGER TU_DPL_PBV_PLANNING_SHEET
  BEFORE UPDATE
  ON DPL_PBV_PLANNING_SHEET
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



CREATE TABLE DPL_PBVP_TOTAL_ITEM(
  PBVP_TOTAL_ITEM_ID Number(38,0) NOT NULL,
  PLANNING_SHEET_ID Number(38,0) NOT NULL,
  CAR_MODEL_ID Number(38,0) NOT NULL,
  POTENTIAL_VOLUME_VALUE Integer,
  ACTUAL_VOLUME_PORTION Integer,
  PLANNED_VOLUME_VALUE Integer,
  PLANNED_VOLUME_VALUE_RATE Number(8,4),
  ACTUAL_VOLUME_VALUE Integer,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_PBVP_TOTAL_ITEM_1 ON DPL_PBVP_TOTAL_ITEM (PBVP_TOTAL_ITEM_ID)
/

CREATE INDEX IDX_DPL_PBVP_TOTAL_ITEM_1 ON DPL_PBVP_TOTAL_ITEM (PLANNING_SHEET_ID)
/

CREATE INDEX IDX_DPL_PBVP_TOTAL_ITEM_2 ON DPL_PBVP_TOTAL_ITEM (CAR_MODEL_ID)
/

ALTER TABLE DPL_PBVP_TOTAL_ITEM ADD CONSTRAINT PK_DPL_PBVP_TOTAL_ITEM PRIMARY KEY (PBVP_TOTAL_ITEM_ID)
   USING INDEX UIDX_DPL_PBVP_TOTAL_ITEM_1
/

ALTER TABLE DPL_PBVP_TOTAL_ITEM ADD CONSTRAINT AK_DPL_PBVP_TOTAL_ITEM_1 UNIQUE (PLANNING_SHEET_ID,CAR_MODEL_ID)
/

CREATE TRIGGER TI_DPL_PBVP_TOTAL_ITEM
  BEFORE INSERT
  ON DPL_PBVP_TOTAL_ITEM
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

CREATE TRIGGER TU_DPL_PBVP_TOTAL_ITEM
  BEFORE UPDATE
  ON DPL_PBVP_TOTAL_ITEM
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



CREATE TABLE DPL_PBV_PLANNING_SECTION(
  PBV_PLANNING_SECTION_ID Number(38,0) NOT NULL,
  PLANNING_SHEET_ID Number(38,0) NOT NULL,
  PLANNING_SECTION_NAME Varchar2(100 CHAR) NOT NULL,
  PLANNING_SECTION_TYPE Char(1 ) NOT NULL
        CONSTRAINT PBV_PLAN_SECTION_TYPE_CHECK CHECK (PLANNING_SECTION_TYPE in ('C', 'U', 'D', 'I')

),
  CC_ASSIGNMENT_TYPE Char(1 ) NOT NULL
        CONSTRAINT ASSIGNMENT_TYPE_CHECK CHECK (CC_ASSIGNMENT_TYPE in ('N', 'I', 'E')),
  NADIN_ACTION_ASSIGNMENT_TYPE Char(1 ) NOT NULL
        CONSTRAINT ASSIGNMENT_TYPE_CHECK_2 CHECK (NADIN_ACTION_ASSIGNMENT_TYPE in ('N', 'I', 'E')),
  IMPORTER_ARRIVAL_DATE Date,
  IMPORTER_ARRIVAL_DATE_OPERATOR Varchar2(10 CHAR)
        CONSTRAINT COMPARISON_OPERATOR_CHECK CHECK (IMPORTER_ARRIVAL_DATE_OPERATOR in ('EQ', 'ISNULL', 'BETWEEN', 'CONTAINS', 'STARTSWITH', 'ENDSWITH',
'GT', 'GE', 'LT', 'LE', 'BEFORE', 'AFTER', 'IN')),
  STOCK_ARRIVAL_DATE Date,
  STOCK_ARRIVAL_DATE_OPERATOR Varchar2(10 CHAR)
        CONSTRAINT COMPARISON_OPERATOR_CHECK_2 CHECK (STOCK_ARRIVAL_DATE_OPERATOR in ('EQ', 'ISNULL', 'BETWEEN', 'CONTAINS', 'STARTSWITH', 'ENDSWITH',
'GT', 'GE', 'LT', 'LE', 'BEFORE', 'AFTER', 'IN')),
  CALCULATED_AT Date,
  IS_SELECTED Number(1,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0),
  CONSTRAINT CHECK_DPL_PBV_PS_1 CHECK ((IMPORTER_ARRIVAL_DATE is null and IMPORTER_ARRIVAL_DATE_OPERATOR is null) or
(IMPORTER_ARRIVAL_DATE is not null and IMPORTER_ARRIVAL_DATE_OPERATOR is not null)),
  CONSTRAINT CHECK_DPL_PBV_PS_2 CHECK ((STOCK_ARRIVAL_DATE is null and STOCK_ARRIVAL_DATE_OPERATOR is null) or
(STOCK_ARRIVAL_DATE is not null and STOCK_ARRIVAL_DATE_OPERATOR is not null)),
  CONSTRAINT CHECK_DPL_PBV_PS_3 CHECK ((PLANNING_SECTION_TYPE in ('C', 'D') and IMPORTER_ARRIVAL_DATE is null and STOCK_ARRIVAL_DATE is null) or
(PLANNING_SECTION_TYPE = 'U' and IMPORTER_ARRIVAL_DATE is null and CC_ASSIGNMENT_TYPE = 'N') or 
(PLANNING_SECTION_TYPE = 'I' and STOCK_ARRIVAL_DATE is null and CC_ASSIGNMENT_TYPE = 'N')
)
)
/

CREATE UNIQUE INDEX UIDX_DPL_PBVP_SECTION_1 ON DPL_PBV_PLANNING_SECTION (PBV_PLANNING_SECTION_ID)
/

CREATE INDEX IDX_DPL_PBV_PLANNING_SECTION_1 ON DPL_PBV_PLANNING_SECTION (PLANNING_SHEET_ID)
/

ALTER TABLE DPL_PBV_PLANNING_SECTION ADD CONSTRAINT PK_DPL_PBV_PLANNING_SECTION PRIMARY KEY (PBV_PLANNING_SECTION_ID)
   USING INDEX UIDX_DPL_PBVP_SECTION_1
/

ALTER TABLE DPL_PBV_PLANNING_SECTION ADD CONSTRAINT AK_DPL_PBV_PLANNING_SECTION_1 UNIQUE (PLANNING_SHEET_ID,PLANNING_SECTION_NAME)
/

ALTER TABLE DPL_PBV_PLANNING_SECTION ADD CONSTRAINT AK_DPL_PBV_PLANNING_SECTION_2 UNIQUE (PLANNING_SHEET_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DPL_PBV_PLANNING_SECTION
  BEFORE INSERT
  ON DPL_PBV_PLANNING_SECTION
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

CREATE TRIGGER TU_DPL_PBV_PLANNING_SECTION
  BEFORE UPDATE
  ON DPL_PBV_PLANNING_SECTION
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



CREATE TABLE DPL_PBV_PS_CC(
  PBV_PS_CUSTOMER_CATEGORY_ID Number(38,0) NOT NULL,
  PBV_PLANNING_SECTION_ID Number(38,0) NOT NULL,
  CUSTOMER_CATEGORY_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_PBV_PS_CC_1 ON DPL_PBV_PS_CC (PBV_PS_CUSTOMER_CATEGORY_ID)
/

CREATE INDEX IDX_DPL_PBV_PS_CC_1 ON DPL_PBV_PS_CC (PBV_PLANNING_SECTION_ID)
/

CREATE INDEX IDX_DPL_PBV_PS_CC_2 ON DPL_PBV_PS_CC (CUSTOMER_CATEGORY_ID)
/

ALTER TABLE DPL_PBV_PS_CC ADD CONSTRAINT PK_DPL_PBV_PS_CC PRIMARY KEY (PBV_PS_CUSTOMER_CATEGORY_ID)
   USING INDEX UIDX_DPL_PBV_PS_CC_1
/

ALTER TABLE DPL_PBV_PS_CC ADD CONSTRAINT AK_DPL_PBV_PS_CC_1 UNIQUE (PBV_PLANNING_SECTION_ID,CUSTOMER_CATEGORY_ID)
/

CREATE TRIGGER TI_DPL_PBV_PS_CC
  BEFORE INSERT
  ON DPL_PBV_PS_CC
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

CREATE TRIGGER TU_DPL_PBV_PS_CC
  BEFORE UPDATE
  ON DPL_PBV_PS_CC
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



CREATE TABLE DPL_PBV_PS_NADIN_ACTION(
  PBV_PS_NADIN_ACTION_ID Number(38,0) NOT NULL,
  PBV_PLANNING_SECTION_ID Number(38,0) NOT NULL,
  NADIN_ACTION_CODE Varchar2(100 CHAR) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_PBV_PS_NADIN_ACTION_1 ON DPL_PBV_PS_NADIN_ACTION (PBV_PS_NADIN_ACTION_ID)
/

CREATE INDEX IDX_DPL_PBV_PS_NADIN_ACTION_1 ON DPL_PBV_PS_NADIN_ACTION (PBV_PLANNING_SECTION_ID)
/

ALTER TABLE DPL_PBV_PS_NADIN_ACTION ADD CONSTRAINT PK_DPL_PBV_PS_NADIN_ACTION PRIMARY KEY (PBV_PS_NADIN_ACTION_ID)
   USING INDEX UIDX_DPL_PBV_PS_NADIN_ACTION_1
/

ALTER TABLE DPL_PBV_PS_NADIN_ACTION ADD CONSTRAINT AK_DPL_PBV_PS_NADIN_ACTION_1 UNIQUE (PBV_PLANNING_SECTION_ID,NADIN_ACTION_CODE)
/

CREATE TRIGGER TI_DPL_PBV_PS_NADIN_ACTION
  BEFORE INSERT
  ON DPL_PBV_PS_NADIN_ACTION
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

CREATE TRIGGER TU_DPL_PBV_PS_NADIN_ACTION
  BEFORE UPDATE
  ON DPL_PBV_PS_NADIN_ACTION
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



CREATE TABLE DPL_PBV_PS_CAR(
  PBV_PS_CAR_ID Number(38,0) NOT NULL,
  PBV_PLANNING_SECTION_ID Number(38,0) NOT NULL,
  CAR_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_PBV_PS_CAR_1 ON DPL_PBV_PS_CAR (PBV_PS_CAR_ID)
/

CREATE INDEX IDX_DPL_PBV_PS_CAR_1 ON DPL_PBV_PS_CAR (PBV_PLANNING_SECTION_ID)
/

CREATE INDEX IDX_DPL_PBV_PS_CAR_2 ON DPL_PBV_PS_CAR (CAR_ID)
/

ALTER TABLE DPL_PBV_PS_CAR ADD CONSTRAINT PK_DPL_PBV_PS_CAR PRIMARY KEY (PBV_PS_CAR_ID)
   USING INDEX UIDX_DPL_PBV_PS_CAR_1
/

ALTER TABLE DPL_PBV_PS_CAR ADD CONSTRAINT AK_DPL_PBV_PS_CAR_1 UNIQUE (PBV_PLANNING_SECTION_ID,CAR_ID)
/

CREATE TRIGGER TI_DPL_PBV_PS_CAR
  BEFORE INSERT
  ON DPL_PBV_PS_CAR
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

CREATE TRIGGER TU_DPL_PBV_PS_CAR
  BEFORE UPDATE
  ON DPL_PBV_PS_CAR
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



CREATE TABLE DPL_PBV_PS_ITEM(
  PBV_PLANNING_SECTION_ITEM_ID Number(38,0) NOT NULL,
  PBV_PLANNING_SECTION_ID Number(38,0) NOT NULL,
  CAR_MODEL_ID Number(38,0) NOT NULL,
  POTENTIAL_VOLUME_VALUE Integer,
  ACTUAL_VOLUME_PORTION Integer,
  PLANNED_VOLUME_VALUE Integer,
  PLANNED_VOLUME_VALUE_RATE Number(8,4),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE INDEX IDX_DPL_PBV_PS_ITEM_1 ON DPL_PBV_PS_ITEM (PBV_PLANNING_SECTION_ID)
/

CREATE UNIQUE INDEX UIDX_DPL_PBV_PS_ITEM_1 ON DPL_PBV_PS_ITEM (PBV_PLANNING_SECTION_ITEM_ID)
/

CREATE INDEX IDX_DPL_PBV_PS_ITEM_2 ON DPL_PBV_PS_ITEM (CAR_MODEL_ID)
/

ALTER TABLE DPL_PBV_PS_ITEM ADD CONSTRAINT PK_DPL_PBV_PS_ITEM PRIMARY KEY (PBV_PLANNING_SECTION_ITEM_ID)
   USING INDEX UIDX_DPL_PBV_PS_ITEM_1
/

ALTER TABLE DPL_PBV_PS_ITEM ADD CONSTRAINT AK_DPL_PBV_PS_ITEM_1 UNIQUE (PBV_PLANNING_SECTION_ID,CAR_MODEL_ID)
/

CREATE TRIGGER TI_DPL_PBV_PS_ITEM
  BEFORE INSERT
  ON DPL_PBV_PS_ITEM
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

CREATE TRIGGER TU_DPL_PBV_PS_ITEM
  BEFORE UPDATE
  ON DPL_PBV_PS_ITEM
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


CREATE OR REPLACE VIEW V_CAR_FOR_GRID
  (CAR_ID,  
COMMISSION_NUMBER,
COMMISSION_YEAR, 
VIN,
CAR_BRAND,
CAR_LINE_CODE,
CAR_LINE_NAME,
CAR_LINE_GROUP_NAME,
CAR_MODEL_CODE,
CAR_MODEL_NAME,
SPECIAL_CAR_MODEL_NAME,
CUSTOMER_CATEGORY_CODE,
IS_CUSTOMER_ASSIGNED,
SELLING_DEALER_NUMBER,
DELIVERY_DEALER_NUMBER,
IS_RESERVED_BY_SEAT,  
TRANSSHIP_POINT_NAME,
PRODUCTION_DATE,
PRODUCTION_WEEK,
IS_PRODUCED, 
PLANNED_TP_ARRIVAL_DATE,
CALCULATED_TP_ARRIVAL_DATE,
ACTUAL_TP_ARRIVAL_DATE,
CORR_ACTUAL_TP_ARRIVAL_DATE,
CURRENT_TP_ARRIVAL_DATE,
PLANNED_TP_DEPARTURE_DATE,
CALCULATED_TP_DEPARTURE_DATE,
ACTUAL_TP_DEPARTURE_DATE,
CORR_ACTUAL_TP_DEPARTURE_DATE,
CURRENT_TP_DEPARTURE_DATE,
PLANNED_STOCK_ARRIVAL_DATE,
CALCULATED_STOCK_ARRIVAL_DATE,
ACTUAL_STOCK_ARRIVAL_DATE,
CORR_ACTUAL_STOCK_ARRIVAL_DATE,
CURRENT_STOCK_ARRIVAL_DATE,
PLANNED_CUST_DELIVERY_DATE,
CALCULATED_CUST_DELIVERY_DATE,
EXPECTED_CUST_DELIVERY_DATE,
REPORTED_CUST_DELIVERY_DATE,
ACTUAL_CUST_DELIVERY_DATE,
CURRENT_CUST_DELIVERY_DATE)
 AS
  select 
  c.CAR_ID as CAR_ID,  
  c.COMMISSION_NUMBER as COMMISSION_NUMBER,
  c.COMMISSION_YEAR as COMMISSION_YEAR, 
  c.VIN as VIN,
  c.CAR_BRAND as CAR_BRAND,
  c.CAR_LINE_CODE as CAR_LINE_CODE,
  c.CAR_LINE_NAME as CAR_LINE_NAME,
  c.CAR_LINE_GROUP_NAME as CAR_LINE_GROUP_NAME,
  c.CAR_MODEL_CODE as CAR_MODEL_CODE,
  c.CAR_MODEL_NAME as CAR_MODEL_NAME,
  c.SPECIAL_CAR_MODEL_NAME as SPECIAL_CAR_MODEL_NAME,
  c.CUSTOMER_CATEGORY_CODE as CUSTOMER_CATEGORY_CODE,    
  case when c.CUSTOMER_ASSIGNMENT_DATE is null then 0 else 1 end as IS_CUSTOMER_ASSIGNED,
  sd.DEALER_NUMBER as SELLING_DEALER_NUMBER,
  dd.DEALER_NUMBER as DELIVERY_DEALER_NUMBER,
  c.IS_RESERVED_BY_SEAT as IS_RESERVED_BY_SEAT,  
  tp.TRANSSHIP_POINT_NAME as TRANSSHIP_POINT_NAME,
  c.PRODUCTION_DATE as PRODUCTION_DATE,
  c.PRODUCTION_WEEK as PRODUCTION_WEEK,
  case when c.PRODUCTION_DATE is null then 0 else 1 end as IS_PRODUCED, 
  c.PLANNED_TP_ARRIVAL_DATE as PLANNED_TP_ARRIVAL_DATE,
  c.CALCULATED_TP_ARRIVAL_DATE as CALCULATED_TP_ARRIVAL_DATE,
  c.ACTUAL_TP_ARRIVAL_DATE as ACTUAL_TP_ARRIVAL_DATE,
  c.CORR_ACTUAL_TP_ARRIVAL_DATE as CORR_ACTUAL_TP_ARRIVAL_DATE,
  c.CURRENT_TP_ARRIVAL_DATE as CURRENT_TP_ARRIVAL_DATE,
  c.PLANNED_TP_DEPARTURE_DATE as PLANNED_TP_DEPARTURE_DATE,
  c.CALCULATED_TP_DEPARTURE_DATE as CALCULATED_TP_DEPARTURE_DATE,
  c.ACTUAL_TP_DEPARTURE_DATE as ACTUAL_TP_DEPARTURE_DATE,
  c.CORR_ACTUAL_TP_DEPARTURE_DATE as CORR_ACTUAL_TP_DEPARTURE_DATE,
  c.CURRENT_TP_DEPARTURE_DATE as CURRENT_TP_DEPARTURE_DATE,
  c.PLANNED_STOCK_ARRIVAL_DATE as PLANNED_STOCK_ARRIVAL_DATE,
  c.CALCULATED_STOCK_ARRIVAL_DATE as CALCULATED_STOCK_ARRIVAL_DATE,
  c.ACTUAL_STOCK_ARRIVAL_DATE as ACTUAL_STOCK_ARRIVAL_DATE,
  c.CORR_ACTUAL_STOCK_ARRIVAL_DATE as CORR_ACTUAL_STOCK_ARRIVAL_DATE,
  c.CURRENT_STOCK_ARRIVAL_DATE as CURRENT_STOCK_ARRIVAL_DATE,
  c.PLANNED_CUST_DELIVERY_DATE as PLANNED_CUST_DELIVERY_DATE,
  c.CALCULATED_CUST_DELIVERY_DATE as CALCULATED_CUST_DELIVERY_DATE,
  c.EXPECTED_CUST_DELIVERY_DATE as EXPECTED_CUST_DELIVERY_DATE,
  c.REPORTED_CUST_DELIVERY_DATE as REPORTED_CUST_DELIVERY_DATE,
  c.ACTUAL_CUST_DELIVERY_DATE as ACTUAL_CUST_DELIVERY_DATE,
  c.CURRENT_CUST_DELIVERY_DATE as CURRENT_CUST_DELIVERY_DATE
      
from DCA_CAR c
     left outer join DSY_DEALER sd on (sd.DEALER_ID = c.SELLING_DEALER_ID)  
     left outer join DSY_DEALER dd on (dd.DEALER_ID = c.DELIVERY_DEALER_ID)  
     left outer join LSY_TRANSSHIP_POINT tp on (tp.TRANSSHIP_POINT_ID = c.TRANSSHIP_POINT_ID)
     
    
/


ALTER TABLE DPL_PLANNING_TREE_CONFIG ADD CONSTRAINT REL_DPL_PLANNING_TREE_CONFIG_1 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DPL_PLANNING_TREE_ITEM ADD CONSTRAINT REL_DPL_PLANNING_TREE_ITEM_1 FOREIGN KEY (PLANNING_TREE_CONFIGURATION_ID) REFERENCES DPL_PLANNING_TREE_CONFIG (PLANNING_TREE_CONFIGURATION_ID)
/
ALTER TABLE DPL_PLANNING_TREE_ITEM ADD CONSTRAINT REL_DPL_PLANNING_TREE_ITEM_2 FOREIGN KEY (PLANNING_YEAR_ID) REFERENCES DPL_PLANNING_YEAR (PLANNING_YEAR_ID)
/
ALTER TABLE DPL_PLANNING_TREE_ITEM ADD CONSTRAINT REL_DPL_PLANNING_TREE_ITEM_3 FOREIGN KEY (PLANNING_INSTRUMENT_ID) REFERENCES DPL_PLANNING_INSTRUMENT (PLANNING_INSTRUMENT_ID)
/
ALTER TABLE DPL_PLANNING_TREE_ITEM ADD CONSTRAINT REL_DPL_PLANNING_TREE_ITEM_4 FOREIGN KEY (FORECAST_PI_ID) REFERENCES DPL_FORECAST_PI (FORECAST_PI_ID)
/
ALTER TABLE DPL_PLANNING_TREE_ITEM ADD CONSTRAINT REL_DPL_PLANNING_TREE_ITEM_5 FOREIGN KEY (MONTHLY_PI_ID) REFERENCES DPL_MONTHLY_PI (MONTHLY_PI_ID)
/
ALTER TABLE DPL_PLANNING_TREE_ITEM ADD CONSTRAINT REL_DPL_PLANNING_TREE_ITEM_6 FOREIGN KEY (PI_INPUT_ID) REFERENCES DPL_PI_INPUT (PI_INPUT_ID)
/
ALTER TABLE DPL_PLANNING_TREE_ITEM ADD CONSTRAINT REL_DPL_PLANNING_TREE_ITEM_7 FOREIGN KEY (PI_VERSION_ID) REFERENCES DPL_PI_VERSION (PI_VERSION_ID)
/
ALTER TABLE DPL_PLANNING_SHEET ADD CONSTRAINT REL_DPL_PLANNING_SHEET_5 FOREIGN KEY (PI_INPUT_ID) REFERENCES DPL_PI_INPUT (PI_INPUT_ID)
/
ALTER TABLE DPL_PBV_PLANNING_SHEET ADD CONSTRAINT REL_DPL_PBV_PLANNING_SHEET_1 FOREIGN KEY (PLANNING_SHEET_ID) REFERENCES DPL_PLANNING_SHEET (PLANNING_SHEET_ID)
/
ALTER TABLE DPL_PLANNING_SHEET ADD CONSTRAINT REL_DPL_PLANNING_SHEET_6 FOREIGN KEY (CREATED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DPL_PLANNING_SHEET ADD CONSTRAINT REL_DPL_PLANNING_SHEET_7 FOREIGN KEY (CHANGED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DPL_PBV_PLANNING_SHEET ADD CONSTRAINT REL_DPL_PBV_PLANNING_SHEET_2 FOREIGN KEY (STATE_CHANGED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DPL_PBVP_TOTAL_ITEM ADD CONSTRAINT REL_DPL_PBVP_TOTAL_ITEM_1 FOREIGN KEY (PLANNING_SHEET_ID) REFERENCES DPL_PBV_PLANNING_SHEET (PLANNING_SHEET_ID)
/
ALTER TABLE DPL_PBVP_TOTAL_ITEM ADD CONSTRAINT REL_DPL_PBVP_TOTAL_ITEM_2 FOREIGN KEY (CAR_MODEL_ID) REFERENCES LCA_CAR_MODEL (CAR_MODEL_ID)
/
ALTER TABLE DPL_PBV_PLANNING_SECTION ADD CONSTRAINT REL_DPL_PBV_PLANNING_SECTION_1 FOREIGN KEY (PLANNING_SHEET_ID) REFERENCES DPL_PBV_PLANNING_SHEET (PLANNING_SHEET_ID)
/
ALTER TABLE DPL_PBV_PS_CC ADD CONSTRAINT REL_DPL_PBV_PS_CC_1 FOREIGN KEY (PBV_PLANNING_SECTION_ID) REFERENCES DPL_PBV_PLANNING_SECTION (PBV_PLANNING_SECTION_ID)
/
ALTER TABLE DPL_PBV_PS_CC ADD CONSTRAINT REL_DPL_PBV_PS_CC_2 FOREIGN KEY (CUSTOMER_CATEGORY_ID) REFERENCES LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID)
/
ALTER TABLE DPL_PBV_PS_NADIN_ACTION ADD CONSTRAINT REL_DPL_PBV_PS_NADIN_ACTION_1 FOREIGN KEY (PBV_PLANNING_SECTION_ID) REFERENCES DPL_PBV_PLANNING_SECTION (PBV_PLANNING_SECTION_ID)
/
ALTER TABLE DPL_PBV_PS_CAR ADD CONSTRAINT REL_DPL_PBV_PS_CAR_1 FOREIGN KEY (PBV_PLANNING_SECTION_ID) REFERENCES DPL_PBV_PLANNING_SECTION (PBV_PLANNING_SECTION_ID)
/
ALTER TABLE DPL_PBV_PS_CAR ADD CONSTRAINT REL_DPL_PBV_PS_CAR_2 FOREIGN KEY (CAR_ID) REFERENCES DCA_CAR (CAR_ID)
/
ALTER TABLE DPL_PBV_PS_ITEM ADD CONSTRAINT REL_DPL_PBV_PS_ITEM_1 FOREIGN KEY (PBV_PLANNING_SECTION_ID) REFERENCES DPL_PBV_PLANNING_SECTION (PBV_PLANNING_SECTION_ID)
/
ALTER TABLE DPL_PBV_PS_ITEM ADD CONSTRAINT REL_DPL_PBV_PS_ITEM_2 FOREIGN KEY (CAR_MODEL_ID) REFERENCES LCA_CAR_MODEL (CAR_MODEL_ID)
/
