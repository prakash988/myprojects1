/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

ALTER TABLE "DPL_PLANNING_SHEET" add (
  "DESCRIPTION" NVarchar2(200))
/

/* New sequences */

CREATE SEQUENCE "S_DRE_RESOURCE_DATA"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DRE_ATTACHMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DRE_ATTACHMENT_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PS_COMMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PS_STATE_HISTORY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


/* New entities */

CREATE TABLE "DRE_RESOURCE_DATA"(
  "RESOURCE_DATA_ID" Number(38,0) NOT NULL,
  "BIN_RESOURCE_DATA" Blob,
  "TEXT_RESOURCE_DATA" NClob,
  "RESOURCE_DATA_FORMAT_TYPE" Varchar2(10 ) NOT NULL
        CHECK (RESOURCE_DATA_FORMAT_TYPE in ('A_BIN', 'A_ZIP')),
  "DATA_SIZE" Number(38,0) NOT NULL,
  "STORED_DATA_SIZE" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DRE_RESOURCE_DATA_1" ON "DRE_RESOURCE_DATA" ("RESOURCE_DATA_ID")
/

ALTER TABLE "DRE_RESOURCE_DATA" ADD CONSTRAINT "PK_DRE_RESOURCE_DATA" PRIMARY KEY ("RESOURCE_DATA_ID")
   USING INDEX "UIDX_DRE_RESOURCE_DATA_1"
/

CREATE TRIGGER "TI_DRE_RESOURCE_DATA"
  BEFORE INSERT
  ON "DRE_RESOURCE_DATA"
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

CREATE TRIGGER "TU_DRE_RESOURCE_DATA"
  BEFORE UPDATE
  ON "DRE_RESOURCE_DATA"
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



CREATE TABLE "DRE_ATTACHMENT_CONTEXT"(
  "ATTACHMENT_CONTEXT_ID" Number(38,0) NOT NULL,
  "PS_COMMENT_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DRE_ATTACHMENT_CONTEXT_1" ON "DRE_ATTACHMENT_CONTEXT" ("ATTACHMENT_CONTEXT_ID")
/

CREATE INDEX "IDX_DRE_ATTACHMENT_CONTEXT_1" ON "DRE_ATTACHMENT_CONTEXT" ("PS_COMMENT_ID")
/

ALTER TABLE "DRE_ATTACHMENT_CONTEXT" ADD CONSTRAINT "PK_DRE_ATTACHMENT_CONTEXT" PRIMARY KEY ("ATTACHMENT_CONTEXT_ID")
   USING INDEX "UIDX_DRE_ATTACHMENT_CONTEXT_1"
/

CREATE TRIGGER "TI_DRE_ATTACHMENT_CONTEXT"
  BEFORE INSERT
  ON "DRE_ATTACHMENT_CONTEXT"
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

CREATE TRIGGER "TU_DRE_ATTACHMENT_CONTEXT"
  BEFORE UPDATE
  ON "DRE_ATTACHMENT_CONTEXT"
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



CREATE TABLE "DRE_ATTACHMENT"(
  "ATTACHMENT_ID" Number(38,0) NOT NULL,
  "ATTACHMENT_CONTEXT_ID" Number(38,0) NOT NULL,
  "ATTACHMENT_NAME" NVarchar2(100) NOT NULL,
  "ATTACHMENT_FILENAME" NVarchar2(512),
  "ATTACHMENT_COMMENT" NClob,
  "RESOURCE_DATA_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DRE_ATTACHMENT_1" ON "DRE_ATTACHMENT" ("ATTACHMENT_ID")
/

CREATE INDEX "IDX_DRE_ATTACHMENT_1" ON "DRE_ATTACHMENT" ("ATTACHMENT_CONTEXT_ID")
/

CREATE INDEX "IDX_DRE_ATTACHMENT_2" ON "DRE_ATTACHMENT" ("RESOURCE_DATA_ID")
/

ALTER TABLE "DRE_ATTACHMENT" ADD CONSTRAINT "PK_DRE_ATTACHMENT" PRIMARY KEY ("ATTACHMENT_ID")
   USING INDEX "UIDX_DRE_ATTACHMENT_1"
/

CREATE TRIGGER "TI_DRE_ATTACHMENT"
  BEFORE INSERT
  ON "DRE_ATTACHMENT"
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

CREATE TRIGGER "TU_DRE_ATTACHMENT"
  BEFORE UPDATE
  ON "DRE_ATTACHMENT"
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



CREATE TABLE "DPL_PS_COMMENT"(
  "PS_COMMENT_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_COMMENT" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_COMMENT_1" ON "DPL_PS_COMMENT" ("PS_COMMENT_ID")
/

CREATE INDEX "IDX_DPL_PS_COMMENT_1" ON "DPL_PS_COMMENT" ("PLANNING_SHEET_ID")
/

ALTER TABLE "DPL_PS_COMMENT" ADD CONSTRAINT "PK_DPL_PS_COMMENT" PRIMARY KEY ("PS_COMMENT_ID")
   USING INDEX "UIDX_DPL_PS_COMMENT_1"
/

CREATE TRIGGER "TI_DPL_PS_COMMENT"
  BEFORE INSERT
  ON "DPL_PS_COMMENT"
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

CREATE TRIGGER "TU_DPL_PS_COMMENT"
  BEFORE UPDATE
  ON "DPL_PS_COMMENT"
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



CREATE TABLE "DPL_PS_STATE_HISTORY"(
  "PS_STATE_HISTORY_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "STATE" Char(1 ) NOT NULL
        CHECK (STATE in ('D', 'I', 'P')),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_STATE_HISTORY_1" ON "DPL_PS_STATE_HISTORY" ("PS_STATE_HISTORY_ID")
/

CREATE INDEX "IDX_DPL_STATE_HISTORY_1" ON "DPL_PS_STATE_HISTORY" ("PLANNING_SHEET_ID")
/

ALTER TABLE "DPL_PS_STATE_HISTORY" ADD CONSTRAINT "PK_DPL_STATE_HISTORY" PRIMARY KEY ("PS_STATE_HISTORY_ID")
   USING INDEX "UIDX_DPL_STATE_HISTORY_1"
/

CREATE TRIGGER "TI_DPL_PS_STATE_HISTORY"
  BEFORE INSERT
  ON "DPL_PS_STATE_HISTORY"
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

CREATE TRIGGER "TU_DPL_PS_STATE_HISTORY"
  BEFORE UPDATE
  ON "DPL_PS_STATE_HISTORY"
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

ALTER TABLE "DRE_ATTACHMENT" ADD CONSTRAINT "REL_DRE_ATTACHMENT_1" FOREIGN KEY ("ATTACHMENT_CONTEXT_ID") REFERENCES "DRE_ATTACHMENT_CONTEXT" ("ATTACHMENT_CONTEXT_ID")
/
ALTER TABLE "DRE_ATTACHMENT" ADD CONSTRAINT "REL_DRE_ATTACHMENT_2" FOREIGN KEY ("RESOURCE_DATA_ID") REFERENCES "DRE_RESOURCE_DATA" ("RESOURCE_DATA_ID")
/
ALTER TABLE "DPL_PS_COMMENT" ADD CONSTRAINT "REL_DPL_PS_COMMENT_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
ALTER TABLE "DPL_PS_STATE_HISTORY" ADD CONSTRAINT "REL_DPL_PS_STATE_HISTORY_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
ALTER TABLE "DRE_ATTACHMENT_CONTEXT" ADD CONSTRAINT "REL_DRE_ATTACHMENT_CONTEXT_1" FOREIGN KEY ("PS_COMMENT_ID") REFERENCES "DPL_PS_COMMENT" ("PS_COMMENT_ID")
/
