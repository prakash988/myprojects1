CREATE OR REPLACE TRIGGER "TI_DSY_USER"
  BEFORE INSERT
  ON "DSY_USER"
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

CREATE OR REPLACE TRIGGER "TU_DSY_USER"
  BEFORE UPDATE
  ON "DSY_USER"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/

CREATE SEQUENCE "S_DPL_PLANNING_YEAR"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PLANNING_INSTRUMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_FORECAST_PI"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PI_INPUT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_FORECAST_PI_INPUT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PI_VERSION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PLANNING_SHEET"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PS_VOLUME_VALUE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "LCA_CAR_MODEL"(
  "CAR_MODEL_ID" Number(38,0) NOT NULL,
  "CAR_MODEL_NAME" NVarchar2(50) NOT NULL,
  "CAR_MODEL_CODE" Varchar2(30 ) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LCA_CAR_MODEL_1" ON "LCA_CAR_MODEL" ("CAR_MODEL_ID")
/

ALTER TABLE "LCA_CAR_MODEL" ADD CONSTRAINT "PK_LCA_CAR_MODEL" PRIMARY KEY ("CAR_MODEL_ID")
   USING INDEX "UIDX_LCA_CAR_MODEL_1"
/

ALTER TABLE "LCA_CAR_MODEL" ADD CONSTRAINT "AK_LCA_CAR_MODEL_1" UNIQUE ("CAR_MODEL_CODE")
/

CREATE OR REPLACE TRIGGER "TI_LCA_CAR_MODEL"
  BEFORE INSERT
  ON "LCA_CAR_MODEL"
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

CREATE OR REPLACE TRIGGER "TU_LCA_CAR_MODEL"
  BEFORE UPDATE
  ON "LCA_CAR_MODEL"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "LCU_CUSTOMER_CATEGORY"(
  "CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL,
  "PARENT_CUSTOMER_CATEGORY_ID" Number(38,0),
  "CUSTOMER_CATEGORY_NAME" NVarchar2(50) NOT NULL,
  "CUSTOMER_CATEGORY_CODE" Varchar2(30 ) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LCU_CUSTOMER_CATEGORY_1" ON "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/

ALTER TABLE "LCU_CUSTOMER_CATEGORY" ADD CONSTRAINT "PK_LCU_CUSTOMER_CATEGORY" PRIMARY KEY ("CUSTOMER_CATEGORY_ID")
   USING INDEX "UIDX_LCU_CUSTOMER_CATEGORY_1"
/

ALTER TABLE "LCU_CUSTOMER_CATEGORY" ADD CONSTRAINT "AK_LCU_CUSTOMER_CATEGORY_1" UNIQUE ("CUSTOMER_CATEGORY_CODE")
/

CREATE OR REPLACE TRIGGER "TI_LCU_CUSTOMER_CATEGORY"
  BEFORE INSERT
  ON "LCU_CUSTOMER_CATEGORY"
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

CREATE OR REPLACE TRIGGER "TU_LCU_CUSTOMER_CATEGORY"
  BEFORE UPDATE
  ON "LCU_CUSTOMER_CATEGORY"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "LPL_PLANNING_LEVEL"(
  "PLANNING_LEVEL_ID" Number(38,0) NOT NULL,
  "CAR_MODEL_ID" Number(38,0),
  "CUSTOMER_CATEGORY_ID" Number(38,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_PLANNING_LEVEL_1" ON "LPL_PLANNING_LEVEL" ("PLANNING_LEVEL_ID")
/

CREATE UNIQUE INDEX "UIDX_LPL_PLANNING_LEVEL_2" ON "LPL_PLANNING_LEVEL" ("CAR_MODEL_ID","CUSTOMER_CATEGORY_ID")
/

ALTER TABLE "LPL_PLANNING_LEVEL" ADD CONSTRAINT "PK_LPL_PLANNING_LEVEL" PRIMARY KEY ("PLANNING_LEVEL_ID")
   USING INDEX "UIDX_LPL_PLANNING_LEVEL_1"
/

CREATE OR REPLACE TRIGGER "TI_LPL_PLANNING_LEVEL"
  BEFORE INSERT
  ON "LPL_PLANNING_LEVEL"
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

CREATE OR REPLACE TRIGGER "TU_LPL_PLANNING_LEVEL"
  BEFORE UPDATE
  ON "LPL_PLANNING_LEVEL"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "DPL_PLANNING_YEAR"(
  "PLANNING_YEAR_ID" Number(38,0) NOT NULL,
  "YEAR" Number(4,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PLANNING_YEAR_1" ON "DPL_PLANNING_YEAR" ("PLANNING_YEAR_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_PLANNING_YEAR_2" ON "DPL_PLANNING_YEAR" ("YEAR")
/

ALTER TABLE "DPL_PLANNING_YEAR" ADD CONSTRAINT "PK_DPL_PLANNING_YEAR" PRIMARY KEY ("PLANNING_YEAR_ID")
   USING INDEX "UIDX_DPL_PLANNING_YEAR_1"
/

ALTER TABLE "DPL_PLANNING_YEAR" ADD CONSTRAINT "AK_DPL_PLANNING_YEAR_1" UNIQUE ("YEAR")
   USING INDEX "UIDX_DPL_PLANNING_YEAR_2"
/

CREATE OR REPLACE TRIGGER "TI_DPL_PLANNING_YEAR"
  BEFORE INSERT
  ON "DPL_PLANNING_YEAR"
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

CREATE OR REPLACE TRIGGER "TU_DPL_PLANNING_YEAR"
  BEFORE UPDATE
  ON "DPL_PLANNING_YEAR"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "DPL_PLANNING_INSTRUMENT"(
  "PLANNING_INSTRUMENT_ID" Number(38,0) NOT NULL,
  "PLANNING_YEAR_ID" Number(38,0) NOT NULL,
  "PLANNING_INSTRUMENT_TYPE" Varchar2(10 ) NOT NULL
        CHECK (PLANNING_INSTRUMENT_TYPE in ('VPR', 'TRIPR', 'VB',
'TRIB', 'FS', 'VFC', 'TRIFC')),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PLANNING_INSTRUMENT_1" ON "DPL_PLANNING_INSTRUMENT" ("PLANNING_INSTRUMENT_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_PLANNING_INSTRUMENT_2" ON "DPL_PLANNING_INSTRUMENT" ("PLANNING_YEAR_ID","PLANNING_INSTRUMENT_TYPE")
/

ALTER TABLE "DPL_PLANNING_INSTRUMENT" ADD CONSTRAINT "PK_DPL_PLANNING_INSTRUMENT" PRIMARY KEY ("PLANNING_INSTRUMENT_ID")
   USING INDEX "UIDX_DPL_PLANNING_INSTRUMENT_1"
/

ALTER TABLE "DPL_PLANNING_INSTRUMENT" ADD CONSTRAINT "AK_DPL_PLANNING_INSTRUMENT_1" UNIQUE ("PLANNING_YEAR_ID","PLANNING_INSTRUMENT_TYPE")
   USING INDEX "UIDX_DPL_PLANNING_INSTRUMENT_2"
/

CREATE OR REPLACE TRIGGER "TI_DPL_PLANNING_INSTRUMENT"
  BEFORE INSERT
  ON "DPL_PLANNING_INSTRUMENT"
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

CREATE OR REPLACE TRIGGER "TU_DPL_PLANNING_INSTRUMENT"
  BEFORE UPDATE
  ON "DPL_PLANNING_INSTRUMENT"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "DPL_FORECAST_PI"(
  "FORECAST_PI_ID" Number(38,0) NOT NULL,
  "PLANNING_INSTRUMENT_ID" Number(38,0) NOT NULL,
  "FORECAST_PERIOD_TYPE" Varchar2(4 ) NOT NULL
        CHECK (FORECAST_PERIOD_TYPE in ('FC0', 'FC1', 'FC2', 'FC3', 
'FC4', 'FC5', 'FC6', 'FC7', 'FC8', 'FC9', 'FC10', 'FC11', 'FC12')),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_FORECAST_PI_1" ON "DPL_FORECAST_PI" ("FORECAST_PI_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_FORECAST_PI_2" ON "DPL_FORECAST_PI" ("PLANNING_INSTRUMENT_ID","FORECAST_PERIOD_TYPE")
/

ALTER TABLE "DPL_FORECAST_PI" ADD CONSTRAINT "PK_DPL_FORECAST_PI" PRIMARY KEY ("FORECAST_PI_ID")
   USING INDEX "UIDX_DPL_FORECAST_PI_1"
/

ALTER TABLE "DPL_FORECAST_PI" ADD CONSTRAINT "AK_DPL_FORECAST_PI_1" UNIQUE ("PLANNING_INSTRUMENT_ID","FORECAST_PERIOD_TYPE")
   USING INDEX "UIDX_DPL_FORECAST_PI_2"
/

CREATE OR REPLACE TRIGGER "TI_DPL_FORECAST_PI"
  BEFORE INSERT
  ON "DPL_FORECAST_PI"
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

CREATE OR REPLACE TRIGGER "TU_DPL_FORECAST_PI"
  BEFORE UPDATE
  ON "DPL_FORECAST_PI"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "DPL_PI_INPUT"(
  "PI_INPUT_ID" Number(38,0) NOT NULL,
  "PLANNING_INSTRUMENT_ID" Number(38,0) NOT NULL,
  "INPUT_NAME" NVarchar2(50) NOT NULL,
  "IS_FINAL" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PI_INPUT_1" ON "DPL_PI_INPUT" ("PI_INPUT_ID")
/

ALTER TABLE "DPL_PI_INPUT" ADD CONSTRAINT "PK_DPL_PI_INPUT" PRIMARY KEY ("PI_INPUT_ID")
   USING INDEX "UIDX_DPL_PI_INPUT_1"
/

CREATE OR REPLACE TRIGGER "TI_DPL_PI_INPUT"
  BEFORE INSERT
  ON "DPL_PI_INPUT"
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

CREATE OR REPLACE TRIGGER "TU_DPL_PI_INPUT"
  BEFORE UPDATE
  ON "DPL_PI_INPUT"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "DPL_FORECAST_PI_INPUT"(
  "PI_INPUT_ID" Number(38,0) NOT NULL,
  "FORECAST_PI_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_FORECAST_PI_INPUT_1" ON "DPL_FORECAST_PI_INPUT" ("PI_INPUT_ID")
/

ALTER TABLE "DPL_FORECAST_PI_INPUT" ADD CONSTRAINT "PK_FORECAST_PI_INPUT" PRIMARY KEY ("PI_INPUT_ID")
   USING INDEX "UIDX_DPL_FORECAST_PI_INPUT_1"
/

CREATE OR REPLACE TRIGGER "TI_DPL_FORECAST_PI_INPUT"
  BEFORE INSERT
  ON "DPL_FORECAST_PI_INPUT"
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

CREATE OR REPLACE TRIGGER "TU_DPL_FORECAST_PI_INPUT"
  BEFORE UPDATE
  ON "DPL_FORECAST_PI_INPUT"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "DPL_PI_VERSION"(
  "PI_VERSION_ID" Number(38,0) NOT NULL,
  "PI_INPUT_ID" Number(38,0) NOT NULL,
  "VERSION_NAME" NVarchar2(50) NOT NULL,
  "IS_FINAL" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PI_VERSION_1" ON "DPL_PI_VERSION" ("PI_VERSION_ID")
/

ALTER TABLE "DPL_PI_VERSION" ADD CONSTRAINT "PK_DPL_PI_VERSION" PRIMARY KEY ("PI_VERSION_ID")
   USING INDEX "UIDX_DPL_PI_VERSION_1"
/

CREATE OR REPLACE TRIGGER "TI_DPL_PI_VERSION"
  BEFORE INSERT
  ON "DPL_PI_VERSION"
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

CREATE OR REPLACE TRIGGER "TU_DPL_PI_VERSION"
  BEFORE UPDATE
  ON "DPL_PI_VERSION"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "DPL_PLANNING_SHEET"(
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "PI_VERSION_ID" Number(38,0) NOT NULL,
  "STATE" Char(1 ) NOT NULL
        CHECK (STATE in ('D', 'I', 'P')),
  "DATA_SOURCE_TYPE" Char(2 ) NOT NULL
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS')),
  "COMPARABLE_PLANNING_SHEET_ID" Number(38,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PLANNING_SHEET_1" ON "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/

ALTER TABLE "DPL_PLANNING_SHEET" ADD CONSTRAINT "PK_DPL_PLANNING_SHEET" PRIMARY KEY ("PLANNING_SHEET_ID")
   USING INDEX "UIDX_DPL_PLANNING_SHEET_1"
/

ALTER TABLE "DPL_PLANNING_SHEET" ADD CONSTRAINT "AK_DPL_PLANNING_SHEET" UNIQUE ("PI_VERSION_ID","DATA_SOURCE_TYPE")
/

CREATE OR REPLACE TRIGGER "TI_DPL_PLANNING_SHEET"
  BEFORE INSERT
  ON "DPL_PLANNING_SHEET"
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

CREATE OR REPLACE TRIGGER "TU_DPL_PLANNING_SHEET"
  BEFORE UPDATE
  ON "DPL_PLANNING_SHEET"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "DPL_PS_VOLUME_VALUE"(
  "PS_VOLUME_VALUE_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "PLANNING_LEVEL_ID" Number(38,0) NOT NULL,
  "MONTH" Char(2 ) NOT NULL
        CHECK (MONTH in ('01', '02', '03', '04', '05', '06', '07', 
'08', '09', '10', '11', '12')),
  "VALUE" Number(10,0) NOT NULL
        CONSTRAINT "CHC_DPL_PS_VOLUME_VALUE_1" CHECK (VALUE >= 0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_VOLUME_VALUE_1" ON "DPL_PS_VOLUME_VALUE" ("PS_VOLUME_VALUE_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_VOLUME_VALUE_2" ON "DPL_PS_VOLUME_VALUE" ("PLANNING_SHEET_ID","PLANNING_LEVEL_ID","MONTH")
/

ALTER TABLE "DPL_PS_VOLUME_VALUE" ADD CONSTRAINT "PK_DPL_PS_VOLUME_VALUE" PRIMARY KEY ("PS_VOLUME_VALUE_ID")
   USING INDEX "UIDX_DPL_PS_VOLUME_VALUE_1"
/

ALTER TABLE "DPL_PS_VOLUME_VALUE" ADD CONSTRAINT "AK_DPL_PS_VOLUME_VALUE_1" UNIQUE ("PLANNING_SHEET_ID","PLANNING_LEVEL_ID","MONTH")
   USING INDEX "UIDX_DPL_PS_VOLUME_VALUE_2"
/

CREATE OR REPLACE TRIGGER "TI_DPL_PS_VOLUME_VALUE"
  BEFORE INSERT
  ON "DPL_PS_VOLUME_VALUE"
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

CREATE OR REPLACE TRIGGER "TU_DPL_PS_VOLUME_VALUE"
  BEFORE UPDATE
  ON "DPL_PS_VOLUME_VALUE"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "LPL_SEASONAL_CURVE"(
  "SEASONAL_CURVE_ID" Number(38,0) NOT NULL,
  "SEASONAL_CURVE_NAME" NVarchar2(50) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_SEASONAL_CURVE_1" ON "LPL_SEASONAL_CURVE" ("SEASONAL_CURVE_ID")
/

ALTER TABLE "LPL_SEASONAL_CURVE" ADD CONSTRAINT "PK_LPL_SEASONAL_CURVE" PRIMARY KEY ("SEASONAL_CURVE_ID")
   USING INDEX "UIDX_LPL_SEASONAL_CURVE_1"
/

CREATE OR REPLACE TRIGGER "TI_LPL_SEASONAL_CURVE"
  BEFORE INSERT
  ON "LPL_SEASONAL_CURVE"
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

CREATE OR REPLACE TRIGGER "TU_LPL_SEASONAL_CURVE"
  BEFORE UPDATE
  ON "LPL_SEASONAL_CURVE"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/



CREATE TABLE "LPL_SEASONAL_CURVE_ITEM"(
  "SEASONAL_CURVE_ITEM_ID" Number(38,0) NOT NULL,
  "SEASONAL_CURVE_ID" Number(38,0) NOT NULL,
  "MONTH" Char(2 ) NOT NULL
        CHECK (MONTH in ('01', '02', '03', '04', '05', '06', '07', 
'08', '09', '10', '11', '12')),
  "VALUE" Number(12,10) NOT NULL
        CONSTRAINT "CHC_LPL_SEASONAL_CURVE_ITEM_1" CHECK (VALUE >= 0 and VALUE < 100),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_SEASONAL_CURVE_ITEM_1" ON "LPL_SEASONAL_CURVE_ITEM" ("SEASONAL_CURVE_ITEM_ID")
/

ALTER TABLE "LPL_SEASONAL_CURVE_ITEM" ADD CONSTRAINT "PK_LPL_SEASONAL_CURVE_ITEM" PRIMARY KEY ("SEASONAL_CURVE_ITEM_ID")
   USING INDEX "UIDX_LPL_SEASONAL_CURVE_ITEM_1"
/

CREATE OR REPLACE TRIGGER "TI_LPL_SEASONAL_CURVE_ITEM"
  BEFORE INSERT
  ON "LPL_SEASONAL_CURVE_ITEM"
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

CREATE OR REPLACE TRIGGER "TU_LPL_SEASONAL_CURVE_ITEM"
  BEFORE UPDATE
  ON "LPL_SEASONAL_CURVE_ITEM"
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
      select 1  
      into locCount  
      from dual  
      where exists (select * from DSY_USER where USER_ID = :old.CREATE_USER_ID);  
  
      if (locCount > 0) then  
        raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
      end if;  
  
    else  
      raise_application_error(-20005, 'Unable change value of field CREATE_USER_ID from '||:old.CREATE_USER_ID||' to '||:new.CREATE_USER_ID||'!', TRUE);  
    end if;  
  end if;  
  
end;
/


CREATE INDEX "IDX_LPL_PLANNING_LEVEL_1" ON "LPL_PLANNING_LEVEL" ("CAR_MODEL_ID") 
/
ALTER TABLE "LPL_PLANNING_LEVEL" ADD CONSTRAINT "REL_LPL_PLANNING_LEVEL_1" FOREIGN KEY ("CAR_MODEL_ID") REFERENCES "LCA_CAR_MODEL" ("CAR_MODEL_ID")
/

CREATE INDEX "IDX_LPL_PLANNING_LEVEL_2" ON "LPL_PLANNING_LEVEL" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LPL_PLANNING_LEVEL" ADD CONSTRAINT "REL_LPL_PLANNING_LEVEL_2" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/

CREATE INDEX "IDX_DPL_PLANNING_INSTRUMENT_1" ON "DPL_PLANNING_INSTRUMENT" ("PLANNING_YEAR_ID") 
/
ALTER TABLE "DPL_PLANNING_INSTRUMENT" ADD CONSTRAINT "REL_DPL_PLANNING_INSTRUMENT_1" FOREIGN KEY ("PLANNING_YEAR_ID") REFERENCES "DPL_PLANNING_YEAR" ("PLANNING_YEAR_ID")
/

CREATE INDEX "IDX_DPL_FORECAST_PI_1" ON "DPL_FORECAST_PI" ("PLANNING_INSTRUMENT_ID") 
/
ALTER TABLE "DPL_FORECAST_PI" ADD CONSTRAINT "REL_DPL_FORECAST_PI_1" FOREIGN KEY ("PLANNING_INSTRUMENT_ID") REFERENCES "DPL_PLANNING_INSTRUMENT" ("PLANNING_INSTRUMENT_ID")
/

CREATE INDEX "IDX_DPL_PI_INPUT_1" ON "DPL_PI_INPUT" ("PLANNING_INSTRUMENT_ID") 
/
ALTER TABLE "DPL_PI_INPUT" ADD CONSTRAINT "REL_DPL_PI_INPUT_1" FOREIGN KEY ("PLANNING_INSTRUMENT_ID") REFERENCES "DPL_PLANNING_INSTRUMENT" ("PLANNING_INSTRUMENT_ID")
/

ALTER TABLE "DPL_FORECAST_PI_INPUT" ADD CONSTRAINT "REL_DPL_FORECAST_PI_INPUT" FOREIGN KEY ("PI_INPUT_ID") REFERENCES "DPL_PI_INPUT" ("PI_INPUT_ID")
/

CREATE INDEX "IDX_DPL_FORECAST_PI_INPUT_1" ON "DPL_FORECAST_PI_INPUT" ("FORECAST_PI_ID") 
/
ALTER TABLE "DPL_FORECAST_PI_INPUT" ADD CONSTRAINT "REL_DPL_FORECAST_PI_INPUT_1" FOREIGN KEY ("FORECAST_PI_ID") REFERENCES "DPL_FORECAST_PI" ("FORECAST_PI_ID")
/

CREATE INDEX "IDX_DPL_PI_VERSION_1" ON "DPL_PI_VERSION" ("PI_INPUT_ID") 
/
ALTER TABLE "DPL_PI_VERSION" ADD CONSTRAINT "REL_DPL_PI_VERSION_1" FOREIGN KEY ("PI_INPUT_ID") REFERENCES "DPL_PI_INPUT" ("PI_INPUT_ID")
/

CREATE INDEX "IDX_DPL_PLANNING_SHEET_1" ON "DPL_PLANNING_SHEET" ("PI_VERSION_ID") 
/
ALTER TABLE "DPL_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_PLANNING_SHEET_1" FOREIGN KEY ("PI_VERSION_ID") REFERENCES "DPL_PI_VERSION" ("PI_VERSION_ID")
/

CREATE INDEX "IDX_DPL_PS_VOLUME_VALUE_1" ON "DPL_PS_VOLUME_VALUE" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PS_VOLUME_VALUE" ADD CONSTRAINT "REL_DPL_PS_VOLUME_VALUE_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/

CREATE INDEX "IDX_DPL_PS_VOLUME_VALUE_2" ON "DPL_PS_VOLUME_VALUE" ("PLANNING_LEVEL_ID") 
/
ALTER TABLE "DPL_PS_VOLUME_VALUE" ADD CONSTRAINT "REL_DPL_PS_VOLUME_VALUE_2" FOREIGN KEY ("PLANNING_LEVEL_ID") REFERENCES "LPL_PLANNING_LEVEL" ("PLANNING_LEVEL_ID")
/

CREATE INDEX "IDX_DPL_PLANNING_SHEET_2" ON "DPL_PLANNING_SHEET" ("COMPARABLE_PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_PLANNING_SHEET_2" FOREIGN KEY ("COMPARABLE_PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/

CREATE INDEX "IDX_LPL_SEASONAL_CURVE_ITEM_1" ON "LPL_SEASONAL_CURVE_ITEM" ("SEASONAL_CURVE_ID") 
/
ALTER TABLE "LPL_SEASONAL_CURVE_ITEM" ADD CONSTRAINT "REL_LPL_SEASONAL_CURVE_ITEM_1" FOREIGN KEY ("SEASONAL_CURVE_ID") REFERENCES "LPL_SEASONAL_CURVE" ("SEASONAL_CURVE_ID")
/

CREATE INDEX "IDX_LCU_CUSTOMER_CATEGORY_1" ON "LCU_CUSTOMER_CATEGORY" ("PARENT_CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LCU_CUSTOMER_CATEGORY" ADD CONSTRAINT "REL_LCU_CUSTOMER_CATEGORY_1" FOREIGN KEY ("PARENT_CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/


ALTER SEQUENCE "S_DSY_USER"
 INCREMENT BY 1
/


ALTER TABLE "DSY_USER" MODIFY ("CREATE_DATE" Timestamp(3))
/

ALTER TABLE "DSY_USER" MODIFY ("CHANGE_DATE" Timestamp(3))
/