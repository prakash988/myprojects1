/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

/* alter DPL_PS_VOLUME_VALUE */
alter table DPL_PS_VOLUME_VALUE drop constraint REL_DPL_PS_VOLUME_VALUE_1;
/

 /* alter DPL_PLANNING_SHEET */
alter table DPL_PLANNING_SHEET  drop constraint AK_DPL_PLANNING_SHEET;


/* alter DPL_PI_INPUT */

ALTER TABLE "DPL_PI_INPUT" add (
  "VOLUME_BASIS_VERSION_ID" Number(38,0)
);

CREATE INDEX "IDX_DPL_PI_INPUT_2" ON "DPL_PI_INPUT" ("VOLUME_BASIS_VERSION_ID") 
/
ALTER TABLE "DPL_PI_INPUT" ADD CONSTRAINT "REL_DPL_PI_INPUT_2" FOREIGN KEY ("VOLUME_BASIS_VERSION_ID") REFERENCES "DPL_PI_VERSION" ("PI_VERSION_ID")
/



/* New sequences */

CREATE SEQUENCE "S_DPL_SS_ASSISTENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_SS_ASSISTENT_ACTION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_SS_ASSISTENT_TOTAL_ITEM"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_SS_ASSISTENT_ACTION_ITEM"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_ESR_GS_ACTION_DEF"
 INCREMENT BY 1
 START WITH 10000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/



/* new DPL_VOLUME_PLANNING_SHEET */

CREATE TABLE "DPL_VOLUME_PLANNING_SHEET"(
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_V_PS_1" ON "DPL_VOLUME_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/

ALTER TABLE "DPL_VOLUME_PLANNING_SHEET" ADD CONSTRAINT "PK_DPL_V_PS" PRIMARY KEY ("PLANNING_SHEET_ID")
   USING INDEX "UIDX_DPL_V_PS_1"
/

CREATE TRIGGER "TI_DPL_VOLUME_PLANNING_SHEET"
  BEFORE INSERT
  ON "DPL_VOLUME_PLANNING_SHEET"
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

CREATE TRIGGER "TU_DPL_VOLUME_PLANNING_SHEET"
  BEFORE UPDATE
  ON "DPL_VOLUME_PLANNING_SHEET"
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


/* new DPL_SS_PLANNING_SHEET */

CREATE TABLE "DPL_SS_PLANNING_SHEET"(
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_PS_1" ON "DPL_SS_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/

ALTER TABLE "DPL_SS_PLANNING_SHEET" ADD CONSTRAINT "PK_DPL_SS_PS" PRIMARY KEY ("PLANNING_SHEET_ID")
   USING INDEX "UIDX_DPL_SS_PS_1"
/

CREATE TRIGGER "TI_DPL_SS_PLANNING_SHEET"
  BEFORE INSERT
  ON "DPL_SS_PLANNING_SHEET"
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

CREATE TRIGGER "TU_DPL_SS_PLANNING_SHEET"
  BEFORE UPDATE
  ON "DPL_SS_PLANNING_SHEET"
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


/* new DPL_SS_ASSISTENT */

CREATE TABLE "DPL_SS_ASSISTENT"(
  "SS_ASSISTENT_ID" Number(38,0) NOT NULL,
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
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_ASSISTENT_1" ON "DPL_SS_ASSISTENT" ("SS_ASSISTENT_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_ASSISTENT_2" ON "DPL_SS_ASSISTENT" ("PLANNING_SHEET_ID","VALUE_CONTEXT_ID","MONTH","YEAR")
/

ALTER TABLE "DPL_SS_ASSISTENT" ADD CONSTRAINT "PK_DPL_SS_ASSISTENT" PRIMARY KEY ("SS_ASSISTENT_ID")
   USING INDEX "UIDX_DPL_SS_ASSISTENT_1"
/

CREATE TRIGGER "TI_DPL_SS_ASSISTENT"
  BEFORE INSERT
  ON "DPL_SS_ASSISTENT"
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

CREATE TRIGGER "TU_DPL_SS_ASSISTENT"
  BEFORE UPDATE
  ON "DPL_SS_ASSISTENT"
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


/* new DPL_SS_ASSISTENT_ACTION */

CREATE TABLE "DPL_SS_ASSISTENT_ACTION"(
  "SS_ASSISTENT_ACTION_ID" Number(38,0) NOT NULL,
  "SS_ASSISTENT_ID" Number(38,0) NOT NULL,
  "GS_ACTION_DEF_ID" Number(38,0),
  "ACTION_NAME" NVarchar2(100) NOT NULL,
  "ACTION_DESCRIPTION" NClob,
  "DATA_SOURCE_TYPE" Char(2 )
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS')),
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_ASSISTENT_ACTION_1" ON "DPL_SS_ASSISTENT_ACTION" ("SS_ASSISTENT_ACTION_ID")
/

ALTER TABLE "DPL_SS_ASSISTENT_ACTION" ADD CONSTRAINT "PK_DPL_SS_ASSISTENT_ACTION" PRIMARY KEY ("SS_ASSISTENT_ACTION_ID")
   USING INDEX "UIDX_DPL_SS_ASSISTENT_ACTION_1"
/

ALTER TABLE "DPL_SS_ASSISTENT_ACTION" ADD CONSTRAINT "AK_DPL_SS_ASSISTENT_ACTION_1" UNIQUE ("SS_ASSISTENT_ID","ACTION_NAME")
/

ALTER TABLE "DPL_SS_ASSISTENT_ACTION" ADD CONSTRAINT "AK_DPL_SS_ASSISTENT_ACTION_2" UNIQUE ("SS_ASSISTENT_ID","SORT_ORDER")
/

CREATE TRIGGER "TI_DPL_SS_ASSISTENT_ACTION"
  BEFORE INSERT
  ON "DPL_SS_ASSISTENT_ACTION"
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

CREATE TRIGGER "TU_DPL_SS_ASSISTENT_ACTION"
  BEFORE UPDATE
  ON "DPL_SS_ASSISTENT_ACTION"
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


/* new ESR_GS_ACTION_DEF */

CREATE TABLE "ESR_GS_ACTION_DEF"(
  "GS_ACTION_DEF_ID" Number(38,0) NOT NULL,
  "ACTION_NAME" NVarchar2(100) NOT NULL,
  "EXTERNAL_GS_ACTION_DEF_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_ESR_GS_ACTION_DEF_1" ON "ESR_GS_ACTION_DEF" ("GS_ACTION_DEF_ID")
/

CREATE UNIQUE INDEX "UIDX_ESR_GS_ACTION_DEF_2" ON "ESR_GS_ACTION_DEF" ("EXTERNAL_GS_ACTION_DEF_ID")
/

ALTER TABLE "ESR_GS_ACTION_DEF" ADD CONSTRAINT "PK_ESR_GS_ACTION_DEF" PRIMARY KEY ("GS_ACTION_DEF_ID")
   USING INDEX "UIDX_ESR_GS_ACTION_DEF_1"
/

ALTER TABLE "ESR_GS_ACTION_DEF" ADD CONSTRAINT "AK_ESR_GS_ACTION_DEF_1" UNIQUE ("EXTERNAL_GS_ACTION_DEF_ID")
   USING INDEX "UIDX_ESR_GS_ACTION_DEF_2"
/

CREATE TRIGGER "TI_ESR_GS_ACTION_DEF"
  BEFORE INSERT
  ON "ESR_GS_ACTION_DEF"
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

CREATE TRIGGER "TU_ESR_GS_ACTION_DEF"
  BEFORE UPDATE
  ON "ESR_GS_ACTION_DEF"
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


/* new DPL_SS_ASSISTENT_ACTION_ITEM */

CREATE TABLE "DPL_SS_ASSISTENT_ACTION_ITEM"(
  "SS_ASSISTENT_ACTION_ITEM_ID" Number(38,0) NOT NULL,
  "SS_ASSISTENT_ACTION_ID" Number(38,0) NOT NULL,
  "CAR_MODEL_ID" Number(38,0) NOT NULL,
  "UPE" Number(10,2),
  "VOLUME_VALUE" Number(10,0),
  "PLANNED_VOLUME_VALUE" Number(10,0),
  "PLANNED_PRICE_PER_CAR" Number(10,2),
  "PAYED_APPLICATION_COUNT" Number(10,0),
  "PAYED_TOTAL_PRICE" Number(10,2),
  "APPLICATION_COUNT" Number(10,0),
  "INVOICED_APPLICATION_COUNT" Number(10,0),
  "VERIFIED" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_AA_ITEM_1" ON "DPL_SS_ASSISTENT_ACTION_ITEM" ("SS_ASSISTENT_ACTION_ITEM_ID")
/

ALTER TABLE "DPL_SS_ASSISTENT_ACTION_ITEM" ADD CONSTRAINT "PK_DPL_SS_AA_ITEM" PRIMARY KEY ("SS_ASSISTENT_ACTION_ITEM_ID")
   USING INDEX "UIDX_DPL_SS_AA_ITEM_1"
/

ALTER TABLE "DPL_SS_ASSISTENT_ACTION_ITEM" ADD CONSTRAINT "AK_DPL_SS_AA_ITEM_1" UNIQUE ("SS_ASSISTENT_ACTION_ID","CAR_MODEL_ID")
/

CREATE TRIGGER "TI_DPL_SS_AA_ITEM"
  BEFORE INSERT
  ON "DPL_SS_ASSISTENT_ACTION_ITEM"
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

CREATE TRIGGER "TU_DPL_SS_AA_ITEM"
  BEFORE UPDATE
  ON "DPL_SS_ASSISTENT_ACTION_ITEM"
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


/* new DPL_SS_ASSISTENT_TOTAL_ITEM */

CREATE TABLE "DPL_SS_ASSISTENT_TOTAL_ITEM"(
  "SS_ASSISTENT_TOTAL_ITEM_ID" Number(38,0) NOT NULL,
  "SS_ASSISTENT_ID" Number(38,0) NOT NULL,
  "CAR_MODEL_ID" Number(38,0) NOT NULL,
  "UPE" Number(10,2),
  "PLANNED_TOTAL_PRICE" Number(10,2),
  "PAYED_TOTAL_PRICE" Number(10,2),
  "VERIFIED" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_AT_ITEM_1" ON "DPL_SS_ASSISTENT_TOTAL_ITEM" ("SS_ASSISTENT_TOTAL_ITEM_ID")
/

ALTER TABLE "DPL_SS_ASSISTENT_TOTAL_ITEM" ADD CONSTRAINT "PK_DPL_SS_AT_ITEM" PRIMARY KEY ("SS_ASSISTENT_TOTAL_ITEM_ID")
   USING INDEX "UIDX_DPL_SS_AT_ITEM_1"
/

ALTER TABLE "DPL_SS_ASSISTENT_TOTAL_ITEM" ADD CONSTRAINT "AK_DPL_SS_AT_ITEM_1" UNIQUE ("SS_ASSISTENT_ID","CAR_MODEL_ID")
/

CREATE TRIGGER "TI_DPL_SS_ASSISTENT_TOTAL_ITEM"
  BEFORE INSERT
  ON "DPL_SS_ASSISTENT_TOTAL_ITEM"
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

CREATE TRIGGER "TU_DPL_SS_ASSISTENT_TOTAL_ITEM"
  BEFORE UPDATE
  ON "DPL_SS_ASSISTENT_TOTAL_ITEM"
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

ALTER TABLE "DPL_VOLUME_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_V_PS_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
ALTER TABLE "DPL_SS_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_SS_PS_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_SS_ASSISTENT_1" ON "DPL_SS_ASSISTENT" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_SS_ASSISTENT" ADD CONSTRAINT "REL_DPL_SS_ASSISTENT_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_SS_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_SS_ASSISTENT_2" ON "DPL_SS_ASSISTENT" ("VALUE_CONTEXT_ID") 
/
ALTER TABLE "DPL_SS_ASSISTENT" ADD CONSTRAINT "REL_DPL_SS_ASSISTENT_2" FOREIGN KEY ("VALUE_CONTEXT_ID") REFERENCES "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID")
/
CREATE INDEX "IDX_DPL_SS_ASSISTENT_ACTION_1" ON "DPL_SS_ASSISTENT_ACTION" ("SS_ASSISTENT_ID") 
/
ALTER TABLE "DPL_SS_ASSISTENT_ACTION" ADD CONSTRAINT "REL_DPL_SS_ASSISTENT_ACTION_1" FOREIGN KEY ("SS_ASSISTENT_ID") REFERENCES "DPL_SS_ASSISTENT" ("SS_ASSISTENT_ID")
/
CREATE INDEX "IDX_DPL_SS_ASSISTENT_ACTION_2" ON "DPL_SS_ASSISTENT_ACTION" ("GS_ACTION_DEF_ID") 
/
ALTER TABLE "DPL_SS_ASSISTENT_ACTION" ADD CONSTRAINT "REL_DPL_SS_ASSISTENT_ACTION_2" FOREIGN KEY ("GS_ACTION_DEF_ID") REFERENCES "ESR_GS_ACTION_DEF" ("GS_ACTION_DEF_ID")
/
CREATE INDEX "IDX_DPL_SS_AA_ITEM_1" ON "DPL_SS_ASSISTENT_ACTION_ITEM" ("SS_ASSISTENT_ACTION_ID") 
/
ALTER TABLE "DPL_SS_ASSISTENT_ACTION_ITEM" ADD CONSTRAINT "REL_DPL_SS_AA_ITEM_1" FOREIGN KEY ("SS_ASSISTENT_ACTION_ID") REFERENCES "DPL_SS_ASSISTENT_ACTION" ("SS_ASSISTENT_ACTION_ID")
/
CREATE INDEX "IDX_DPL_SS_AA_ITEM_2" ON "DPL_SS_ASSISTENT_ACTION_ITEM" ("CAR_MODEL_ID") 
/
ALTER TABLE "DPL_SS_ASSISTENT_ACTION_ITEM" ADD CONSTRAINT "REL_DPL_SS_AA_ITEM_2" FOREIGN KEY ("CAR_MODEL_ID") REFERENCES "LCA_CAR_MODEL" ("CAR_MODEL_ID")
/
CREATE INDEX "IDX_DPL_SS_AT_ITEM_1" ON "DPL_SS_ASSISTENT_TOTAL_ITEM" ("SS_ASSISTENT_ID") 
/
ALTER TABLE "DPL_SS_ASSISTENT_TOTAL_ITEM" ADD CONSTRAINT "REL_DPL_SS_AT_ITEM_1" FOREIGN KEY ("SS_ASSISTENT_ID") REFERENCES "DPL_SS_ASSISTENT" ("SS_ASSISTENT_ID")
/
CREATE INDEX "IDX_DPL_SS_AT_ITEM_2" ON "DPL_SS_ASSISTENT_TOTAL_ITEM" ("CAR_MODEL_ID") 
/
ALTER TABLE "DPL_SS_ASSISTENT_TOTAL_ITEM" ADD CONSTRAINT "REL_DPL_SS_AT_ITEM_2" FOREIGN KEY ("CAR_MODEL_ID") REFERENCES "LCA_CAR_MODEL" ("CAR_MODEL_ID")
/


