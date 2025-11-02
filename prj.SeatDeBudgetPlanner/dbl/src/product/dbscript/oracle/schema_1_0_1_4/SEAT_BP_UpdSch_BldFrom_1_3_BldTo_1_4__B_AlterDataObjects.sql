/**
 * Alter data objects
 * (c) 2009 Baader Computer, Roman Kunovsky
 */

/* New sequences */

CREATE SEQUENCE "S_DPL_PLANNING_SHEET_RELATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PS_CM_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PS_CC_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/



/* DPL_PLANNING_SHEET_RELATION */

CREATE TABLE "DPL_PLANNING_SHEET_RELATION"(
  "PLANNING_SHEET_RELATION_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "COMPARED_PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "IS_DEFAULT" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PLANNING_SHEET_REL_1" ON "DPL_PLANNING_SHEET_RELATION" ("PLANNING_SHEET_RELATION_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_PLANNING_SHEET_REL_2" ON "DPL_PLANNING_SHEET_RELATION" ("PLANNING_SHEET_ID","COMPARED_PLANNING_SHEET_ID")
/

ALTER TABLE "DPL_PLANNING_SHEET_RELATION" ADD CONSTRAINT "PK_DPL_PLANNING_SHEET_REL" PRIMARY KEY ("PLANNING_SHEET_RELATION_ID")
   USING INDEX "UIDX_DPL_PLANNING_SHEET_REL_1"
/

ALTER TABLE "DPL_PLANNING_SHEET_RELATION" ADD CONSTRAINT "AK_DPL_PLANNING_SHEET_REL_1" UNIQUE ("PLANNING_SHEET_ID","COMPARED_PLANNING_SHEET_ID")
   USING INDEX "UIDX_DPL_PLANNING_SHEET_REL_2"
/

CREATE TRIGGER "TI_DPL_PLANNING_SHEET_RELATION"
  BEFORE INSERT
  ON "DPL_PLANNING_SHEET_RELATION"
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

CREATE TRIGGER "TU_DPL_PLANNING_SHEET_RELATION"
  BEFORE UPDATE
  ON "DPL_PLANNING_SHEET_RELATION"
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


/* LCU_CC_CONTEXT */

CREATE TABLE "LCU_CC_CONTEXT"(
  "CC_CONTEXT_ID" Number(38,0) NOT NULL,
  "CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL,
  "YEAR" Number(4,0),
  "PLANNING_INSTRUMENT_TYPE" Varchar2(10 )
      CONSTRAINT LCU_CC_CONTEXT_CHECK_1 CHECK (PLANNING_INSTRUMENT_TYPE in ('VPR', 'TRIPR', 'VB',
'TRIB', 'FS', 'VFC', 'TRIFC')),
  "DATA_SOURCE_TYPE" Char(2 )
        CONSTRAINT LCU_CC_CONTEXT_CHECK_2 CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS')),
  "ACTIVE" Number(1,0),
  "SORT_ORDER" Number(20,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LCU_CC_CONTEXT_1" ON "LCU_CC_CONTEXT" ("CC_CONTEXT_ID")
/

ALTER TABLE "LCU_CC_CONTEXT" ADD CONSTRAINT "PK_LCU_CC_CONTEXT" PRIMARY KEY ("CC_CONTEXT_ID")
   USING INDEX "UIDX_LCU_CC_CONTEXT_1"
/

CREATE TRIGGER "TI_LCU_CC_CONTEXT"
  BEFORE INSERT
  ON "LCU_CC_CONTEXT"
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

CREATE TRIGGER "TU_LCU_CC_CONTEXT"
  BEFORE UPDATE
  ON "LCU_CC_CONTEXT"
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


/* LCA_CAR_MODEL_CONTEXT */

CREATE TABLE "LCA_CAR_MODEL_CONTEXT"(
  "CAR_MODEL_CONTEXT_ID" Number(38,0) NOT NULL,
  "CAR_MODEL_ID" Number(38,0) NOT NULL,
  "YEAR" Number(4,0),
  "PLANNING_INSTRUMENT_TYPE" Varchar2(10 )
        CONSTRAINT LCA_CAR_MODEL_CONTEXT_CHECK_1 CHECK (PLANNING_INSTRUMENT_TYPE in ('VPR', 'TRIPR', 'VB',
'TRIB', 'FS', 'VFC', 'TRIFC')),
  "DATA_SOURCE_TYPE" Char(2 )
        CONSTRAINT LCA_CAR_MODEL_CONTEXT_CHECK_2 CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS')),
  "ACTIVE" Number(1,0),
  "SORT_ORDER" Number(20,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LCA_CAR_MODEL_CONTEXT_1" ON "LCA_CAR_MODEL_CONTEXT" ("CAR_MODEL_CONTEXT_ID")
/

ALTER TABLE "LCA_CAR_MODEL_CONTEXT" ADD CONSTRAINT "PK_LCA_CAR_MODEL_CONTEXT" PRIMARY KEY ("CAR_MODEL_CONTEXT_ID")
   USING INDEX "UIDX_LCA_CAR_MODEL_CONTEXT_1"
/

CREATE TRIGGER "TI_LCA_CAR_MODEL_CONTEXT"
  BEFORE INSERT
  ON "LCA_CAR_MODEL_CONTEXT"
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

CREATE TRIGGER "TU_LCA_CAR_MODEL_CONTEXT"
  BEFORE UPDATE
  ON "LCA_CAR_MODEL_CONTEXT"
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


/* DPL_PS_CC_CONTEXT */

CREATE TABLE "DPL_PS_CC_CONTEXT"(
  "PS_CC_CONTEXT_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_CC_CONTEXT_1" ON "DPL_PS_CC_CONTEXT" ("PS_CC_CONTEXT_ID")
/

ALTER TABLE "DPL_PS_CC_CONTEXT" ADD CONSTRAINT "PK_DPL_PS_CC_CONTEXT" PRIMARY KEY ("PS_CC_CONTEXT_ID")
   USING INDEX "UIDX_DPL_PS_CC_CONTEXT_1"
/

CREATE TRIGGER "TI_DPL_PS_CC_CONTEXT"
  BEFORE INSERT
  ON "DPL_PS_CC_CONTEXT"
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

CREATE TRIGGER "TU_DPL_PS_CC_CONTEXT"
  BEFORE UPDATE
  ON "DPL_PS_CC_CONTEXT"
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


/* DPL_PS_CM_CONTEXT */

CREATE TABLE "DPL_PS_CM_CONTEXT"(
  "PS_CM_CONTEXT_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "CAR_MODEL_ID" Number(38,0) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_CM_CONTEXT_1" ON "DPL_PS_CM_CONTEXT" ("PS_CM_CONTEXT_ID")
/

ALTER TABLE "DPL_PS_CM_CONTEXT" ADD CONSTRAINT "PK_DPL_PS_CM_CONTEXT" PRIMARY KEY ("PS_CM_CONTEXT_ID")
   USING INDEX "UIDX_DPL_PS_CM_CONTEXT_1"
/

CREATE TRIGGER "TI_DPL_PS_CM_CONTEXT"
  BEFORE INSERT
  ON "DPL_PS_CM_CONTEXT"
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

CREATE TRIGGER "TU_DPL_PS_CM_CONTEXT"
  BEFORE UPDATE
  ON "DPL_PS_CM_CONTEXT"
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

CREATE INDEX "IDX_DPL_PLANNING_SHEET_REL_1" ON "DPL_PLANNING_SHEET_RELATION" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PLANNING_SHEET_RELATION" ADD CONSTRAINT "REL_DPL_PLANNING_SHEET_REL_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_PLANNING_SHEET_REL_2" ON "DPL_PLANNING_SHEET_RELATION" ("COMPARED_PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PLANNING_SHEET_RELATION" ADD CONSTRAINT "REL_DPL_PLANNING_SHEET_REL_2" FOREIGN KEY ("COMPARED_PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_LCU_CC_CONTEXT_1" ON "LCU_CC_CONTEXT" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LCU_CC_CONTEXT" ADD CONSTRAINT "REL_LCU_CC_CONTEXT_1" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/
CREATE INDEX "IDX_LCA_CAR_MODEL_CONTEXT_1" ON "LCA_CAR_MODEL_CONTEXT" ("CAR_MODEL_ID") 
/
ALTER TABLE "LCA_CAR_MODEL_CONTEXT" ADD CONSTRAINT "REL_LCA_CAR_MODEL_CONTEXT_1" FOREIGN KEY ("CAR_MODEL_ID") REFERENCES "LCA_CAR_MODEL" ("CAR_MODEL_ID")
/
CREATE INDEX "IDX_DPL_PS_CC_CONTEXT_1" ON "DPL_PS_CC_CONTEXT" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "DPL_PS_CC_CONTEXT" ADD CONSTRAINT "REL_DPL_PS_CC_CONTEXT_1" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/
CREATE INDEX "IDX_DPL_PS_CC_CONTEXT_2" ON "DPL_PS_CC_CONTEXT" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PS_CC_CONTEXT" ADD CONSTRAINT "REL_DPL_PS_CC_CONTEXT_2" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_PS_CM_CONTEXT_1" ON "DPL_PS_CM_CONTEXT" ("CAR_MODEL_ID") 
/
ALTER TABLE "DPL_PS_CM_CONTEXT" ADD CONSTRAINT "REL_DPL_PS_CM_CONTEXT_1" FOREIGN KEY ("CAR_MODEL_ID") REFERENCES "LCA_CAR_MODEL" ("CAR_MODEL_ID")
/
CREATE INDEX "IDX_DPL_PS_CM_CONTEXT_2" ON "DPL_PS_CM_CONTEXT" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PS_CM_CONTEXT" ADD CONSTRAINT "REL_DPL_PS_CM_CONTEXT_2" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/








