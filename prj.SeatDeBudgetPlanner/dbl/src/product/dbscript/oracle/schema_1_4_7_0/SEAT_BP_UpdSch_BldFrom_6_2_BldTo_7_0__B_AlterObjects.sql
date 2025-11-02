/*
  Alter objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DPL_PLANNING_SHEET" add (
  "BASIS_PLANNING_SHEET_ID" Number(38,0)
)
/

CREATE SEQUENCE "S_DPL_VOLUME_ASSISTANT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_VA_ORDER_STATUS"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_VA_FORERUN_ORDER"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_VA_FORERUN_ORDER_ITEM"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_VA_OS_RELEVANCE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DPL_VOLUME_ASSISTANT"(
  "VOLUME_ASSISTANT_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_VOLUME_ASSISTANT_1" ON "DPL_VOLUME_ASSISTANT" ("VOLUME_ASSISTANT_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_VOLUME_ASSISTANT_2" ON "DPL_VOLUME_ASSISTANT" ("PLANNING_SHEET_ID")
/

ALTER TABLE "DPL_VOLUME_ASSISTANT" ADD CONSTRAINT "PK_DPL_VOLUME_ASSISTANT" PRIMARY KEY ("VOLUME_ASSISTANT_ID")
   USING INDEX "UIDX_DPL_VOLUME_ASSISTANT_1"
/

ALTER TABLE "DPL_VOLUME_ASSISTANT" ADD CONSTRAINT "AK_DPL_VOLUME_ASSISTANT_1" UNIQUE ("PLANNING_SHEET_ID")
   USING INDEX "UIDX_DPL_VOLUME_ASSISTANT_2"
/

CREATE TRIGGER "TI_DPL_VOLUME_ASSISTANT"
  BEFORE INSERT
  ON "DPL_VOLUME_ASSISTANT"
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

CREATE TRIGGER "TU_DPL_VOLUME_ASSISTANT"
  BEFORE UPDATE
  ON "DPL_VOLUME_ASSISTANT"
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



CREATE TABLE "DPL_VA_ORDER_STATUS"(
  "VA_ORDER_STATUS_ID" Number(38,0) NOT NULL,
  "VOLUME_ASSISTANT_ID" Number(38,0) NOT NULL,
  "VALUE_CONTEXT_ID" Number(38,0) NOT NULL,
  "ORDER_STATUS" Char(2 ) NOT NULL
        CHECK (ORDER_STATUS in (
  'OD' /* Ordered */,
  'SH' /* Scheduled */,
  'IP' /* In production */,
  'IT' /* In tranfer */,
  'PR' /* Produced */,
  'IM' /* Imported transport */,
  'DR',
  'DT',
  'AD'
)),
  "SCHEDULED_YEAR" Number(4,0)
        CHECK (SCHEDULED_YEAR >= 1980 and SCHEDULED_YEAR < 2050),
  "SCHEDULED_WEEK" Number(2,0)
        CHECK (SCHEDULED_WEEK >= 1 and SCHEDULED_WEEK <= 53),
  "VALUE" Number(10,0),
  "SERIAL_MODEL_PORTION" Number(10,0),
  "SPECIAL_MODEL_PORTION" Number(10,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_VA_ORDER_STATUS_1" ON "DPL_VA_ORDER_STATUS" ("VA_ORDER_STATUS_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_VA_ORDER_STATUS_2" ON "DPL_VA_ORDER_STATUS" ("VOLUME_ASSISTANT_ID","VALUE_CONTEXT_ID","ORDER_STATUS","SCHEDULED_YEAR","SCHEDULED_WEEK")
/

ALTER TABLE "DPL_VA_ORDER_STATUS" ADD CONSTRAINT "PK_DPL_VA_ORDER_STATUS" PRIMARY KEY ("VA_ORDER_STATUS_ID")
   USING INDEX "UIDX_DPL_VA_ORDER_STATUS_1"
/

CREATE TRIGGER "TI_DPL_VA_ORDER_STATUS"
  BEFORE INSERT
  ON "DPL_VA_ORDER_STATUS"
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

CREATE TRIGGER "TU_DPL_VA_ORDER_STATUS"
  BEFORE UPDATE
  ON "DPL_VA_ORDER_STATUS"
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



CREATE TABLE "DPL_VA_FORERUN_ORDER"(
  "VA_FORERUN_ORDER_ID" Number(38,0) NOT NULL,
  "VOLUME_ASSISTANT_ID" Number(38,0) NOT NULL,
  "MONTH_INDEX" Number(2,0) NOT NULL
        CHECK (MONTH_INDEX >= 1 and MONTH_INDEX <= 12),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_VA_FORERUN_ORDER_1" ON "DPL_VA_FORERUN_ORDER" ("VA_FORERUN_ORDER_ID")
/

ALTER TABLE "DPL_VA_FORERUN_ORDER" ADD CONSTRAINT "PK_DPL_VA_FORERUN_ORDER" PRIMARY KEY ("VA_FORERUN_ORDER_ID")
   USING INDEX "UIDX_DPL_VA_FORERUN_ORDER_1"
/

CREATE TRIGGER "TI_DPL_VA_FORERUN_ORDER"
  BEFORE INSERT
  ON "DPL_VA_FORERUN_ORDER"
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

CREATE TRIGGER "TU_DPL_VA_FORERUN_ORDER"
  BEFORE UPDATE
  ON "DPL_VA_FORERUN_ORDER"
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



CREATE TABLE "DPL_VA_FORERUN_ORDER_ITEM"(
  "VA_FORERUN_ORDER_ITEM_ID" Number(38,0) NOT NULL,
  "VA_FORERUN_ORDER_ID" Number(38,0) NOT NULL,
  "VALUE_CONTEXT_ID" Number(38,0) NOT NULL,
  "ORDER_STATUS_VALUE" Number(10,0),
  "ORDER_STATUS_VALUE_RATE" Number(10,2),
  "UNSOLD_IMPORT_STOCK_VALUE" Number(10,0),
  "UNSOLD_IMPORT_STOCK_VALUE_RATE" Number(10,2),
  "UIS_VALUE" Number(10,0),
  "UIS_SERIAL_MODEL_PORTION" Number(10,0),
  "UIS_SPECIAL_MODEL_PORTION" Number(10,0),
  "UNSOLD_DEALER_STOCK_VALUE" Number(10,0),
  "UNSOLD_DEALER_STOCK_VALUE_RATE" Number(10,2),
  "UDS_VALUE" Number(10,0),
  "UDS_SERIAL_MODEL_PORTION" Number(10,0),
  "UDS_SPECIAL_MODEL_PORTION" Number(10,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_VA_FO_ITEM_1" ON "DPL_VA_FORERUN_ORDER_ITEM" ("VA_FORERUN_ORDER_ITEM_ID")
/

ALTER TABLE "DPL_VA_FORERUN_ORDER_ITEM" ADD CONSTRAINT "PK_DPL_VA_FO_ITEM" PRIMARY KEY ("VA_FORERUN_ORDER_ITEM_ID")
   USING INDEX "UIDX_DPL_VA_FO_ITEM_1"
/

ALTER TABLE "DPL_VA_FORERUN_ORDER_ITEM" ADD CONSTRAINT "AK_DPL_VA_FO_ITEM_1" UNIQUE ("VA_FORERUN_ORDER_ID","VALUE_CONTEXT_ID")
/

CREATE TRIGGER "TI_DPL_VA_FORERUN_ORDER_ITEM"
  BEFORE INSERT
  ON "DPL_VA_FORERUN_ORDER_ITEM"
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

CREATE TRIGGER "TU_DPL_VA_FORERUN_ORDER_ITEM"
  BEFORE UPDATE
  ON "DPL_VA_FORERUN_ORDER_ITEM"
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



CREATE TABLE "DPL_VA_ORDER_STATUS_RELEVANCE"(
  "VA_ORDER_STATUS_RELEVANCE_ID" Number(38,0) NOT NULL,
  "VOLUME_ASSISTANT_ID" Number(38,0) NOT NULL,
  "ORDER_STATUS" Char(2 ) NOT NULL
        CHECK (ORDER_STATUS in (
  'OD' /* Ordered */,
  'SH' /* Scheduled */,
  'IP' /* In production */,
  'IT' /* In tranfer */,
  'PR' /* Produced */,
  'IM' /* Imported transport */,
  'DR',
  'DT',
  'AD'
)),
  "SCHEDULED_YEAR" Number(4,0)
        CHECK (SCHEDULED_YEAR >= 1980 and SCHEDULED_YEAR < 2050),
  "SCHEDULED_WEEK" Number(2,0)
        CHECK (SCHEDULED_WEEK >= 1 and SCHEDULED_WEEK <= 53),
  "MONTH_INDEX" Number(2,0) NOT NULL
        CHECK (MONTH_INDEX >= 1 and MONTH_INDEX <= 12),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_VA_OS_RELEVANCE_1" ON "DPL_VA_ORDER_STATUS_RELEVANCE" ("VA_ORDER_STATUS_RELEVANCE_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_VA_OS_RELEVANCE_2" ON "DPL_VA_ORDER_STATUS_RELEVANCE" ("VOLUME_ASSISTANT_ID","ORDER_STATUS","SCHEDULED_YEAR","SCHEDULED_WEEK")
/

ALTER TABLE "DPL_VA_ORDER_STATUS_RELEVANCE" ADD CONSTRAINT "PK_DPL_VA_OS_RELEVANCE" PRIMARY KEY ("VA_ORDER_STATUS_RELEVANCE_ID")
   USING INDEX "UIDX_DPL_VA_OS_RELEVANCE_1"
/

CREATE TRIGGER "TI_DPL_VA_OS_RELEVANCE"
  BEFORE INSERT
  ON "DPL_VA_ORDER_STATUS_RELEVANCE"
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

CREATE TRIGGER "TU_DPL_VA_OS_RELEVANCE"
  BEFORE UPDATE
  ON "DPL_VA_ORDER_STATUS_RELEVANCE"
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



ALTER TABLE "DPL_VOLUME_ASSISTANT" ADD CONSTRAINT "REL_DPL_VOLUME_ASSISTANT_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_VOLUME_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_VA_ORDER_STATUS_1" ON "DPL_VA_ORDER_STATUS" ("VOLUME_ASSISTANT_ID") 
/
ALTER TABLE "DPL_VA_ORDER_STATUS" ADD CONSTRAINT "REL_DPL_VA_ORDER_STATUS_1" FOREIGN KEY ("VOLUME_ASSISTANT_ID") REFERENCES "DPL_VOLUME_ASSISTANT" ("VOLUME_ASSISTANT_ID")
/
CREATE INDEX "IDX_DPL_VA_ORDER_STATUS_2" ON "DPL_VA_ORDER_STATUS" ("VALUE_CONTEXT_ID") 
/
ALTER TABLE "DPL_VA_ORDER_STATUS" ADD CONSTRAINT "REL_DPL_VA_ORDER_STATUS_2" FOREIGN KEY ("VALUE_CONTEXT_ID") REFERENCES "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID")
/
CREATE INDEX "IDX_DPL_VA_FORERUN_ORDER_1" ON "DPL_VA_FORERUN_ORDER" ("VOLUME_ASSISTANT_ID") 
/
ALTER TABLE "DPL_VA_FORERUN_ORDER" ADD CONSTRAINT "REL_DPL_VA_FORERUN_ORDER_1" FOREIGN KEY ("VOLUME_ASSISTANT_ID") REFERENCES "DPL_VOLUME_ASSISTANT" ("VOLUME_ASSISTANT_ID")
/
CREATE INDEX "IDX_DPL_VA_FO_ITEM_1" ON "DPL_VA_FORERUN_ORDER_ITEM" ("VA_FORERUN_ORDER_ID") 
/
ALTER TABLE "DPL_VA_FORERUN_ORDER_ITEM" ADD CONSTRAINT "REL_DPL_VA_FO_ITEM_1" FOREIGN KEY ("VA_FORERUN_ORDER_ID") REFERENCES "DPL_VA_FORERUN_ORDER" ("VA_FORERUN_ORDER_ID")
/
CREATE INDEX "IDX_DPL_VA_FO_ITEM_2" ON "DPL_VA_FORERUN_ORDER_ITEM" ("VALUE_CONTEXT_ID") 
/
ALTER TABLE "DPL_VA_FORERUN_ORDER_ITEM" ADD CONSTRAINT "REL_DPL_VA_FO_ITEM_2" FOREIGN KEY ("VALUE_CONTEXT_ID") REFERENCES "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID")
/
CREATE INDEX "IDX_DPL_VA_OS_RELEVANCE_1" ON "DPL_VA_ORDER_STATUS_RELEVANCE" ("VOLUME_ASSISTANT_ID") 
/
ALTER TABLE "DPL_VA_ORDER_STATUS_RELEVANCE" ADD CONSTRAINT "REL_DPL_VA_OS_RELEVANCE_1" FOREIGN KEY ("VOLUME_ASSISTANT_ID") REFERENCES "DPL_VOLUME_ASSISTANT" ("VOLUME_ASSISTANT_ID")
/
CREATE INDEX "IDX_DPL_PLANNING_SHEET_4" ON "DPL_PLANNING_SHEET" ("BASIS_PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_PLANNING_SHEET_4" FOREIGN KEY ("BASIS_PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/

