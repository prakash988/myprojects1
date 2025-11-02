/*
  Alter objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/

/* 

  DPL_SS_ASSISTENT -> DPL_SS_ASSISTANT
  DPL_SS_ASSISTENT.SS_ASSISTENT_ID -> DPL_SS_ASSISTANT.SS_ASSISTANT_ID
  PK_DPL_SS_ASSISTENT -> PK_DPL_SS_ASSISTANT
  UIDX_DPL_SS_ASSISTENT_1 -> UIDX_DPL_SS_ASSISTANT_1
  UIDX_DPL_SS_ASSISTENT_2 -> UIDX_DPL_SS_ASSISTANT_2
  REL_DPL_SS_ASSISTENT_1 -> REL_DPL_SS_ASSISTANT_1
  REL_DPL_SS_ASSISTENT_2 -> REL_DPL_SS_ASSISTANT_2
  trigger
  
  DPL_SS_ASSISTENT_TOTAL_ITEM -> DPL_SS_ASSISTANT_TOTAL_ITEM
  DPL_SS_ASSISTENT_TOTAL_ITEM.SS_ASSISTENT_TOTAL_ITEM_ID -> DPL_SS_ASSISTANT_TOTAL_ITEM.SS_ASSISTANT_TOTAL_ITEM_ID
  DPL_SS_ASSISTENT_TOTAL_ITEM.SS_ASSISTENT_ID -> DPL_SS_ASSISTANT_TOTAL_ITEM.SS_ASSISTANT_ID
  trigger
  
  DPL_SS_ASSISTENT_ACTION -> DPL_SS_ASSISTANT_ACTION
  DPL_SS_ASSISTENT_ACTION.SS_ASSISTENT_ACTION_ID -> DPL_SS_ASSISTANT_ACTION.SS_ASSISTANT_ACTION_ID
  PK_DPL_SS_ASSISTENT_ACTION -> PK_DPL_SS_ASSISTANT_ACTION
  AK_DPL_SS_ASSISTENT_ACTION_1 -> AK_DPL_SS_ASSISTANT_ACTION_1
  AK_DPL_SS_ASSISTENT_ACTION_2 -> AK_DPL_SS_ASSISTANT_ACTION_2
  UIDX_DPL_SS_ASSISTENT_ACTION_1 -> UIDX_DPL_SS_ASSISTANT_ACTION_1
  REL_DPL_SS_ASSISTENT_ACTION_1 -> REL_DPL_SS_ASSISTANT_ACTION_1
  REL_DPL_SS_ASSISTENT_ACTION_2 -> REL_DPL_SS_ASSISTANT_ACTION_2
  trigger

  DPL_SS_ASSISTENT_ACTION_ITEM -> DPL_SS_ASSISTANT_ACTION_ITEM
  DPL_SS_ASSISTENT_ACTION_ITEM.SS_ASSISTENT_ACTION_ITEM_ID -> DPL_SS_ASSISTANT_ACTION_ITEM.SS_ASSISTANT_ACTION_ITEM_ID 
  DPL_SS_ASSISTENT_ACTION_ITEM.SS_ASSISTENT_ACTION_ID -> DPL_SS_ASSISTANT_ACTION_ITEM.SS_ASSISTANT_ACTION_ID 
  
  DPL_SS_AA_ITEM_HISTORY.SS_ASSISTENT_ACTION_ITEM_ID -> DPL_SS_AA_ITEM_HISTORY.SS_ASSISTANT_ACTION_ITEM_ID

*/

/* Renaming in DPL_SS_AA_ITEM_HISTORY */

ALTER TABLE "DPL_SS_AA_ITEM_HISTORY" rename column SS_ASSISTENT_ACTION_ITEM_ID to SS_ASSISTANT_ACTION_ITEM_ID
/


/* Renaming of sequences */

--rename S_DPL_SS_ASSISTENT to S_DPL_SS_ASSISTANT;
--/
--rename S_DPL_SS_ASSISTENT_ACTION to S_DPL_SS_ASSISTANT_ACTION;
--/
--rename S_DPL_SS_ASSISTENT_ACTION_ITEM to S_DPL_SS_ASSISTANT_ACTION_ITEM;
--/
--rename S_DPL_SS_ASSISTENT_TOTAL_ITEM to S_DPL_SS_ASSISTANT_TOTAL_ITEM;
--/


/* Creates sequences for the new entities */

CREATE SEQUENCE "S_DPL_PS_SS_ACTION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PS_SS_ACTION_CC_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_SS_ASSISTANT_ACTION_REL"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


/* Alter DPL_SS_ASSISTANT  */

alter table DPL_SS_ASSISTENT rename to DPL_SS_ASSISTANT;
/
alter table DPL_SS_ASSISTANT rename column SS_ASSISTENT_ID to SS_ASSISTANT_ID;
/

ALTER TABLE "DPL_SS_ASSISTANT" add (
  "ASSISTANT_DESCRIPTION" NClob
)
/


/* Alter DPL_SS_ASSISTANT_ACTION  */

alter table DPL_SS_ASSISTENT_ACTION rename to DPL_SS_ASSISTANT_ACTION;
/
alter table DPL_SS_ASSISTANT_ACTION rename column SS_ASSISTENT_ID to SS_ASSISTANT_ID;
/
alter table DPL_SS_ASSISTANT_ACTION rename column SS_ASSISTENT_ACTION_ID to SS_ASSISTANT_ACTION_ID;
/
alter table "DPL_SS_ASSISTANT_ACTION" add (
  "PLANNING_SHEET_ID" Number(38,0) NULL,
  "VALUE_CONTEXT_ID" Number(38,0) NULL,
  "MONTH" Char(2 )
        CHECK (MONTH in ('01', '02', '03', '04', '05', '06', '07', 
'08', '09', '10', '11', '12')),
  "YEAR" Number(4,0)
        CHECK (YEAR >= 1980 and YEAR < 2050))
/


/* Alter DPL_SS_ASSISTANT_ACTION_ITEM */

alter table DPL_SS_ASSISTENT_ACTION_ITEM rename to DPL_SS_ASSISTANT_ACTION_ITEM;
/
alter table DPL_SS_ASSISTANT_ACTION_ITEM rename column SS_ASSISTENT_ACTION_ITEM_ID to SS_ASSISTANT_ACTION_ITEM_ID;
/
alter table DPL_SS_ASSISTANT_ACTION_ITEM rename column SS_ASSISTENT_ACTION_ID to SS_ASSISTANT_ACTION_ID;
/


/* Alter table DPL_SS_ASSISTANT_TOTAL_ITEM */

alter table DPL_SS_ASSISTENT_TOTAL_ITEM rename to DPL_SS_ASSISTANT_TOTAL_ITEM;
/
alter table DPL_SS_ASSISTANT_TOTAL_ITEM rename column SS_ASSISTENT_TOTAL_ITEM_ID to SS_ASSISTANT_TOTAL_ITEM_ID;
/
alter table DPL_SS_ASSISTANT_TOTAL_ITEM rename column SS_ASSISTENT_ID to SS_ASSISTANT_ID;
/

drop trigger TI_DPL_SS_ASSISTENT_TOTAL_ITEM;
/
drop trigger TU_DPL_SS_ASSISTENT_TOTAL_ITEM;
/

CREATE TRIGGER "TI_DPL_SS_ASSISTANT_TOTAL_ITEM"
  BEFORE INSERT
  ON "DPL_SS_ASSISTANT_TOTAL_ITEM"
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

CREATE TRIGGER "TU_DPL_SS_ASSISTANT_TOTAL_ITEM"
  BEFORE UPDATE
  ON "DPL_SS_ASSISTANT_TOTAL_ITEM"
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



/* New entity DPL_PS_SS_ACTION */

CREATE TABLE "DPL_PS_SS_ACTION"(
  "PS_SS_ACTION_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "GS_ACTION_DEF_ID" Number(38,0),
  "ACTION_NAME" NVarchar2(100),
  "ACTION_START_DATE" Date,
  "ACTION_END_DATE" Date,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_SS_ACTION_1" ON "DPL_PS_SS_ACTION" ("PS_SS_ACTION_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_SS_ACTION_2" ON "DPL_PS_SS_ACTION" ("PLANNING_SHEET_ID","GS_ACTION_DEF_ID","ACTION_NAME","ACTION_START_DATE","ACTION_END_DATE")
/

ALTER TABLE "DPL_PS_SS_ACTION" ADD CONSTRAINT "PK_DPL_PS_SS_ACTION" PRIMARY KEY ("PS_SS_ACTION_ID")
   USING INDEX "UIDX_DPL_PS_SS_ACTION_1"
/

CREATE TRIGGER "TI_DPL_PS_SS_ACTION"
  BEFORE INSERT
  ON "DPL_PS_SS_ACTION"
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

CREATE TRIGGER "TU_DPL_PS_SS_ACTION"
  BEFORE UPDATE
  ON "DPL_PS_SS_ACTION"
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



/* New entity DPL_PS_SS_ACTION_CC_CONTEXT */

CREATE TABLE "DPL_PS_SS_ACTION_CC_CONTEXT"(
  "PS_SS_ACTION_CC_CONTEXT_ID" Number(38,0) NOT NULL,
  "PS_SS_ACTION_ID" Number(38,0) NOT NULL,
  "CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_SS_A_CC_CONTEXT_1" ON "DPL_PS_SS_ACTION_CC_CONTEXT" ("PS_SS_ACTION_CC_CONTEXT_ID")
/

ALTER TABLE "DPL_PS_SS_ACTION_CC_CONTEXT" ADD CONSTRAINT "PK_DPL_PS_SS_A_CC_CONTEXT" PRIMARY KEY ("PS_SS_ACTION_CC_CONTEXT_ID")
   USING INDEX "UIDX_DPL_PS_SS_A_CC_CONTEXT_1"
/

ALTER TABLE "DPL_PS_SS_ACTION_CC_CONTEXT" ADD CONSTRAINT "AK_DPL_PS_SS_A_CC_CONTEXT_1" UNIQUE ("PS_SS_ACTION_ID","CUSTOMER_CATEGORY_ID")
/

CREATE TRIGGER "TI_DPL_PS_SS_ACTION_CC_CONTEXT"
  BEFORE INSERT
  ON "DPL_PS_SS_ACTION_CC_CONTEXT"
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

CREATE TRIGGER "TU_DPL_PS_SS_ACTION_CC_CONTEXT"
  BEFORE UPDATE
  ON "DPL_PS_SS_ACTION_CC_CONTEXT"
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


/* New entity DPL_SS_VC_ASSISTANT */

CREATE TABLE "DPL_SS_VC_ASSISTANT"(
  "SS_ASSISTANT_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "VALUE_CONTEXT_ID" Number(38,0) NOT NULL,
  "MONTH" Char(2 )
        CHECK (MONTH in ('01', '02', '03', '04', '05', '06', '07', 
'08', '09', '10', '11', '12')),
  "YEAR" Number(4,0)
        CHECK (YEAR >= 1980 and YEAR < 2050),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0),
  CONSTRAINT "MONTH_YEAR_CHECK" CHECK ((MONTH is not null and YEAR is null) or 
(MONTH is null and YEAR is not null))
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_VC_ASSISTANT_1" ON "DPL_SS_VC_ASSISTANT" ("SS_ASSISTANT_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_VC_ASSISTANT_2" ON "DPL_SS_VC_ASSISTANT" ("PLANNING_SHEET_ID","VALUE_CONTEXT_ID","MONTH","YEAR")
/

ALTER TABLE "DPL_SS_VC_ASSISTANT" ADD CONSTRAINT "PK_DPL_SS_VC_ASSISTANT" PRIMARY KEY ("SS_ASSISTANT_ID")
   USING INDEX "UIDX_DPL_SS_VC_ASSISTANT_1"
/

CREATE TRIGGER "TI_DPL_SS_VC_ASSISTANT"
  BEFORE INSERT
  ON "DPL_SS_VC_ASSISTANT"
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

CREATE TRIGGER "TU_DPL_SS_VC_ASSISTANT"
  BEFORE UPDATE
  ON "DPL_SS_VC_ASSISTANT"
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


/* New entity DPL_SS_ACTION_ASSISTANT */

CREATE TABLE "DPL_SS_ACTION_ASSISTANT"(
  "SS_ASSISTANT_ID" Number(38,0) NOT NULL,
  "PS_SS_ACTION_ID" Number(38,0) NOT NULL,
  "DATA_SOURCE_TYPE" Char(2 )
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA', 'PR')),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_ACTION_ASSISTANT_1" ON "DPL_SS_ACTION_ASSISTANT" ("SS_ASSISTANT_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_ACTION_ASSISTANT_2" ON "DPL_SS_ACTION_ASSISTANT" ("PS_SS_ACTION_ID")
/

ALTER TABLE "DPL_SS_ACTION_ASSISTANT" ADD CONSTRAINT "PK_DPL_SS_ACTION_ASSISTANT" PRIMARY KEY ("SS_ASSISTANT_ID")
   USING INDEX "UIDX_DPL_SS_ACTION_ASSISTANT_1"
/

CREATE TRIGGER "TI_DPL_SS_ACTION_ASSISTANT"
  BEFORE INSERT
  ON "DPL_SS_ACTION_ASSISTANT"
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

CREATE TRIGGER "TU_DPL_SS_ACTION_ASSISTANT"
  BEFORE UPDATE
  ON "DPL_SS_ACTION_ASSISTANT"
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


/* New entity DPL_SS_ASSISTANT_ACTION_REL */

CREATE TABLE "DPL_SS_ASSISTANT_ACTION_REL"(
  "SS_ASSISTANT_ACTION_REL_ID" Number(38,0) NOT NULL,
  "SS_ASSISTANT_ID" Number(38,0) NOT NULL,
  "SS_ASSISTANT_ACTION_ID" Number(38,0) NOT NULL,
  "ACTION_NAME" NVarchar2(100) NOT NULL,
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_AA_REL_1" ON "DPL_SS_ASSISTANT_ACTION_REL" ("SS_ASSISTANT_ACTION_REL_ID")
/

ALTER TABLE "DPL_SS_ASSISTANT_ACTION_REL" ADD CONSTRAINT "PK_DPL_SS_AA_REL" PRIMARY KEY ("SS_ASSISTANT_ACTION_REL_ID")
   USING INDEX "UIDX_DPL_SS_AA_REL_1"
/

ALTER TABLE "DPL_SS_ASSISTANT_ACTION_REL" ADD CONSTRAINT "AK_DPL_SS_AA_REL_1" UNIQUE ("SS_ASSISTANT_ID","SS_ASSISTANT_ACTION_ID")
/

ALTER TABLE "DPL_SS_ASSISTANT_ACTION_REL" ADD CONSTRAINT "AK_DPL_SS_AA_REL_2" UNIQUE ("SS_ASSISTANT_ID","ACTION_NAME")
/

ALTER TABLE "DPL_SS_ASSISTANT_ACTION_REL" ADD CONSTRAINT "AK_DPL_SS_AA_REL_3" UNIQUE ("SS_ASSISTANT_ID","SORT_ORDER")
/

CREATE TRIGGER "TI_DPL_SS_ASSISTANT_ACTION_REL"
  BEFORE INSERT
  ON "DPL_SS_ASSISTANT_ACTION_REL"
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

CREATE TRIGGER "TU_DPL_SS_ASSISTANT_ACTION_REL"
  BEFORE UPDATE
  ON "DPL_SS_ASSISTANT_ACTION_REL"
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



CREATE INDEX "IDX_DPL_PS_SS_ACTION_1" ON "DPL_PS_SS_ACTION" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PS_SS_ACTION" ADD CONSTRAINT "REL_DPL_PS_SS_ACTION_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_SS_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_PS_SS_ACTION_2" ON "DPL_PS_SS_ACTION" ("GS_ACTION_DEF_ID") 
/
ALTER TABLE "DPL_PS_SS_ACTION" ADD CONSTRAINT "REL_DPL_PS_SS_ACTION_2" FOREIGN KEY ("GS_ACTION_DEF_ID") REFERENCES "ESR_GS_ACTION_DEF" ("GS_ACTION_DEF_ID")
/

CREATE INDEX "IDX_DPL_PS_SS_A_CC_CONTEXT_1" ON "DPL_PS_SS_ACTION_CC_CONTEXT" ("PS_SS_ACTION_ID") 
/
ALTER TABLE "DPL_PS_SS_ACTION_CC_CONTEXT" ADD CONSTRAINT "REL_DPL_PS_SS_A_CC_CONTEXT_1" FOREIGN KEY ("PS_SS_ACTION_ID") REFERENCES "DPL_PS_SS_ACTION" ("PS_SS_ACTION_ID")
/
CREATE INDEX "IDX_DPL_PS_SS_A_CC_CONTEXT_2" ON "DPL_PS_SS_ACTION_CC_CONTEXT" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "DPL_PS_SS_ACTION_CC_CONTEXT" ADD CONSTRAINT "REL_DPL_PS_SS_A_CC_CONTEXT_2" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/

ALTER TABLE "DPL_SS_VC_ASSISTANT" ADD CONSTRAINT "REL_DPL_SS_VC_ASSISTANT_1" FOREIGN KEY ("SS_ASSISTANT_ID") REFERENCES "DPL_SS_ASSISTANT" ("SS_ASSISTANT_ID")
/
ALTER TABLE "DPL_SS_ACTION_ASSISTANT" ADD CONSTRAINT "REL_DPL_SS_ACTION_ASSISTANT_1" FOREIGN KEY ("SS_ASSISTANT_ID") REFERENCES "DPL_SS_ASSISTANT" ("SS_ASSISTANT_ID")
/
CREATE INDEX "IDX_DPL_SS_VC_ASSISTANT_2" ON "DPL_SS_VC_ASSISTANT" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_SS_VC_ASSISTANT" ADD CONSTRAINT "REL_DPL_SS_VC_ASSISTANT_2" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_SS_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_SS_VC_ASSISTANT_3" ON "DPL_SS_VC_ASSISTANT" ("VALUE_CONTEXT_ID") 
/
ALTER TABLE "DPL_SS_VC_ASSISTANT" ADD CONSTRAINT "REL_DPL_SS_VC_ASSISTANT_3" FOREIGN KEY ("VALUE_CONTEXT_ID") REFERENCES "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID")
/

ALTER TABLE "DPL_SS_ACTION_ASSISTANT" ADD CONSTRAINT "REL_DPL_SS_ACTION_ASSISTANT_2" FOREIGN KEY ("PS_SS_ACTION_ID") REFERENCES "DPL_PS_SS_ACTION" ("PS_SS_ACTION_ID")
/

CREATE INDEX "IDX_DPL_SS_AA_REL_1" ON "DPL_SS_ASSISTANT_ACTION_REL" ("SS_ASSISTANT_ID") 
/
ALTER TABLE "DPL_SS_ASSISTANT_ACTION_REL" ADD CONSTRAINT "REL_DPL_SS_AA_REL_1" FOREIGN KEY ("SS_ASSISTANT_ID") REFERENCES "DPL_SS_ASSISTANT" ("SS_ASSISTANT_ID")
/
CREATE INDEX "IDX_DPL_SS_AA_REL_2" ON "DPL_SS_ASSISTANT_ACTION_REL" ("SS_ASSISTANT_ACTION_ID") 
/
ALTER TABLE "DPL_SS_ASSISTANT_ACTION_REL" ADD CONSTRAINT "REL_DPL_SS_AA_REL_2" FOREIGN KEY ("SS_ASSISTANT_ACTION_ID") REFERENCES "DPL_SS_ASSISTANT_ACTION" ("SS_ASSISTANT_ACTION_ID")
/


