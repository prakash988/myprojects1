/**
 * Alter data objects
 * (c) 2009 Baader Computer, Roman Kunovsky
 */

/* DPL_PLANNING_SHEET */

ALTER TABLE "DPL_PLANNING_SHEET" ADD (
  "LOCKED_BY_USER_ID" Number(38,0)
)
/
CREATE INDEX "IDX_DPL_PLANNING_SHEET_3" ON "DPL_PLANNING_SHEET" ("LOCKED_BY_USER_ID") 
/
ALTER TABLE "DPL_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_PLANNING_SHEET_3" FOREIGN KEY ("LOCKED_BY_USER_ID") REFERENCES "DSY_USER" ("USER_ID")
/


/* LPL_VALUE_LEVEL */

/* Removing of dependencies */
ALTER TABLE "DPL_PS_VOLUME_VALUE" DROP CONSTRAINT "REL_DPL_PS_VOLUME_VALUE_2";
/
drop index IDX_DPL_PS_VOLUME_VALUE_2;
/

alter table "LPL_PLANNING_LEVEL" rename to "LPL_VALUE_LEVEL";
/
alter table "LPL_VALUE_LEVEL" rename column "PLANNING_LEVEL_ID" to "VALUE_LEVEL_ID";
/
alter table "LPL_VALUE_LEVEL" drop constraint "PK_LPL_PLANNING_LEVEL";
/
alter table "LPL_VALUE_LEVEL" drop constraint "REL_LPL_PLANNING_LEVEL_1";
/
alter table "LPL_VALUE_LEVEL" drop constraint "REL_LPL_PLANNING_LEVEL_2";
/
drop trigger "TI_LPL_PLANNING_LEVEL";
/
drop trigger "TU_LPL_PLANNING_LEVEL";
/
drop index "UIDX_LPL_PLANNING_LEVEL_1";
/
drop index "UIDX_LPL_PLANNING_LEVEL_2";
/
drop index "IDX_LPL_PLANNING_LEVEL_1";
/
drop index "IDX_LPL_PLANNING_LEVEL_2";
/

CREATE UNIQUE INDEX "UIDX_LPL_VALUE_LEVEL_1" ON "LPL_VALUE_LEVEL" ("VALUE_LEVEL_ID")
/
CREATE UNIQUE INDEX "UIDX_LPL_VALUE_LEVEL_2" ON "LPL_VALUE_LEVEL" ("CAR_MODEL_ID","CUSTOMER_CATEGORY_ID")
/
ALTER TABLE "LPL_VALUE_LEVEL" ADD CONSTRAINT "PK_LPL_VALUE_LEVEL" PRIMARY KEY ("VALUE_LEVEL_ID")
   USING INDEX "UIDX_LPL_VALUE_LEVEL_1"
/


/* LPL_VALUE_CONTEXT */

CREATE TABLE "LPL_VALUE_CONTEXT"(
  "VALUE_CONTEXT_ID" Number(38,0) NOT NULL,
  "VALUE_LEVEL_ID" Number(38,0) NOT NULL,
  "VALUE_CONTEXT_TYPE" Char(1 ) NOT NULL
        CONSTRAINT "VALUE_CONTEXT_TYPE_CHECK" CHECK (VALUE_CONTEXT_TYPE in ('P', 'D', 'M')),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_VALUE_CONTEXT_1" ON "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID")
/

CREATE UNIQUE INDEX "UIDX_LPL_VALUE_CONTEXT_2" ON "LPL_VALUE_CONTEXT" ("VALUE_LEVEL_ID","VALUE_CONTEXT_TYPE")
/

ALTER TABLE "LPL_VALUE_CONTEXT" ADD CONSTRAINT "PK_LPL_VALUE_CONTEXT" PRIMARY KEY ("VALUE_CONTEXT_ID")
   USING INDEX "UIDX_LPL_VALUE_CONTEXT_1"
/

INSERT INTO "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID", "VALUE_LEVEL_ID", "VALUE_CONTEXT_TYPE", "CREATE_DATE", "CREATE_USER_ID", "CHANGE_DATE", "CHANGE_USER_ID") 
SELECT VALUE_LEVEL_ID, VALUE_LEVEL_ID, 'P', CREATE_DATE, CREATE_USER_ID, CHANGE_DATE, CHANGE_USER_ID
FROM LPL_VALUE_LEVEL
/


/* DPL_PS_VOLUME_VALUE */

alter table DPL_PS_VOLUME_VALUE rename column PLANNING_LEVEL_ID to VALUE_CONTEXT_ID;
/
alter table DPL_PS_VOLUME_VALUE modify "MONTH" null;
/
alter table DPL_PS_VOLUME_VALUE add ("YEAR" Number(4,0) null constraint "YEAR_CHECK" CHECK ("YEAR" >= 1980 and "YEAR" < 2050));
/

ALTER TABLE "DPL_PS_VOLUME_VALUE" DROP CONSTRAINT "AK_DPL_PS_VOLUME_VALUE_1";
/
drop index UIDX_DPL_PS_VOLUME_VALUE_2;
/
CREATE UNIQUE INDEX "UIDX_DPL_PS_VOLUME_VALUE_2" ON "DPL_PS_VOLUME_VALUE" ("PLANNING_SHEET_ID","VALUE_CONTEXT_ID","MONTH","YEAR")
/




ALTER TABLE "TPL_AK_VOLUME_FIGURE" ADD
(
   "CREATE_DATE" Timestamp(3),
   "CREATE_USER_ID" Number(38,0),
   "CHANGE_DATE" Timestamp(3),
   "CHANGE_USER_ID" Number(38,0)
)
/
CREATE TRIGGER "TI_TPL_AK_VOLUME_FIGURE"
  BEFORE INSERT
  ON "TPL_AK_VOLUME_FIGURE"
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

CREATE TRIGGER "TU_TPL_AK_VOLUME_FIGURE"
  BEFORE UPDATE
  ON "TPL_AK_VOLUME_FIGURE"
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

ALTER TABLE "TPL_AE_VOLUME_FIGURE" ADD
(
   "CREATE_DATE" Timestamp(3),
   "CREATE_USER_ID" Number(38,0),
   "CHANGE_DATE" Timestamp(3),
   "CHANGE_USER_ID" Number(38,0)
)
/
CREATE TRIGGER "TI_TPL_AE_VOLUME_FIGURE"
  BEFORE INSERT
  ON "TPL_AE_VOLUME_FIGURE"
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

CREATE TRIGGER "TU_TPL_AE_VOLUME_FIGURE"
  BEFORE UPDATE
  ON "TPL_AE_VOLUME_FIGURE"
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

ALTER TABLE "TPL_WS_VOLUME_FIGURE_A" ADD
(
   "CREATE_DATE" Timestamp(3),
   "CREATE_USER_ID" Number(38,0),
   "CHANGE_DATE" Timestamp(3),
   "CHANGE_USER_ID" Number(38,0)
)
/
CREATE TRIGGER "TI_TPL_WS_VOLUME_FIGURE_A"
  BEFORE INSERT
  ON "TPL_WS_VOLUME_FIGURE_A"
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

CREATE TRIGGER "TU_TPL_WS_VOLUME_FIGURE_A"
  BEFORE UPDATE
  ON "TPL_WS_VOLUME_FIGURE_A"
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

ALTER TABLE "TPL_WS_VOLUME_FIGURE_B" ADD
(
   "CREATE_DATE" Timestamp(3),
   "CREATE_USER_ID" Number(38,0),
   "CHANGE_DATE" Timestamp(3),
   "CHANGE_USER_ID" Number(38,0)
)
/
CREATE TRIGGER "TI_TPL_WS_VOLUME_FIGURE_B"
  BEFORE INSERT
  ON "TPL_WS_VOLUME_FIGURE_B"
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

CREATE TRIGGER "TU_TPL_WS_VOLUME_FIGURE_B"
  BEFORE UPDATE
  ON "TPL_WS_VOLUME_FIGURE_B"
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

CREATE SEQUENCE "S_DPL_PS_VOLUME_VALUE_HISTORY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/



CREATE TRIGGER "TI_LPL_VALUE_LEVEL"
  BEFORE INSERT
  ON "LPL_VALUE_LEVEL"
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

CREATE TRIGGER "TU_LPL_VALUE_LEVEL"
  BEFORE UPDATE
  ON "LPL_VALUE_LEVEL"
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




CREATE TRIGGER "TI_LPL_VALUE_CONTEXT"
  BEFORE INSERT
  ON "LPL_VALUE_CONTEXT"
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

CREATE TRIGGER "TU_LPL_VALUE_CONTEXT"
  BEFORE UPDATE
  ON "LPL_VALUE_CONTEXT"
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



CREATE TABLE "DPL_PS_VOLUME_VALUE_HISTORY"(
  "PS_VOLUME_VALUE_HISTORY_ID" Number(38,0) NOT NULL,
  "PS_VOLUME_VALUE_ID" Number(38,0) NOT NULL,
  "VALUE" Number(10,0) NOT NULL,
  "VALUE_ORIGIN_TYPE" Char(1 ) NOT NULL
        CONSTRAINT "VALUE_ORIGIN_TYPE_CHECK" CHECK (VALUE_ORIGIN_TYPE in ('U', 'S')),
  "VALUE_TYPE" Char(1 ) NOT NULL
        CONSTRAINT "VALUE_TYPE_CHECK" CHECK (VALUE_TYPE in ('I', 'C')),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_VV_HISTORY_1" ON "DPL_PS_VOLUME_VALUE_HISTORY" ("PS_VOLUME_VALUE_HISTORY_ID")
/

ALTER TABLE "DPL_PS_VOLUME_VALUE_HISTORY" ADD CONSTRAINT "PK_DPL_PS_VV_HISTORY" PRIMARY KEY ("PS_VOLUME_VALUE_HISTORY_ID")
   USING INDEX "UIDX_DPL_PS_VV_HISTORY_1"
/

CREATE TRIGGER "TI_DPL_PS_VOLUME_VALUE_HISTORY"
  BEFORE INSERT
  ON "DPL_PS_VOLUME_VALUE_HISTORY"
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

CREATE TRIGGER "TU_DPL_PS_VOLUME_VALUE_HISTORY"
  BEFORE UPDATE
  ON "DPL_PS_VOLUME_VALUE_HISTORY"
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

CREATE INDEX "IDX_LPL_VALUE_LEVEL_1" ON "LPL_VALUE_LEVEL" ("CAR_MODEL_ID") 
/
ALTER TABLE "LPL_VALUE_LEVEL" ADD CONSTRAINT "REL_LPL_VALUE_LEVEL_1" FOREIGN KEY ("CAR_MODEL_ID") REFERENCES "LCA_CAR_MODEL" ("CAR_MODEL_ID")
/
CREATE INDEX "IDX_LPL_VALUE_LEVEL_2" ON "LPL_VALUE_LEVEL" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LPL_VALUE_LEVEL" ADD CONSTRAINT "REL_LPL_VALUE_LEVEL_2" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/

CREATE INDEX "IDX_LPL_VOLUME_CONTEXT_1" ON "LPL_VALUE_CONTEXT" ("VALUE_LEVEL_ID") 
/
ALTER TABLE "LPL_VALUE_CONTEXT" ADD CONSTRAINT "REL_LPL_VALUE_CONTEXT_1" FOREIGN KEY ("VALUE_LEVEL_ID") REFERENCES "LPL_VALUE_LEVEL" ("VALUE_LEVEL_ID")
/

CREATE INDEX "IDX_DPL_PS_VOLUME_VALUE_2" ON "DPL_PS_VOLUME_VALUE" ("VALUE_CONTEXT_ID") 
/
ALTER TABLE "DPL_PS_VOLUME_VALUE" ADD CONSTRAINT "REL_DPL_PS_VOLUME_VALUE_2" FOREIGN KEY ("VALUE_CONTEXT_ID") REFERENCES "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID")
/

CREATE INDEX "IDX_DPL_PS_VV_HISTORY_1" ON "DPL_PS_VOLUME_VALUE_HISTORY" ("PS_VOLUME_VALUE_ID") 
/
ALTER TABLE "DPL_PS_VOLUME_VALUE_HISTORY" ADD CONSTRAINT "REL_DPL_PS_VV_HISTORY_1" FOREIGN KEY ("PS_VOLUME_VALUE_ID") REFERENCES "DPL_PS_VOLUME_VALUE" ("PS_VOLUME_VALUE_ID")
/

commit;

