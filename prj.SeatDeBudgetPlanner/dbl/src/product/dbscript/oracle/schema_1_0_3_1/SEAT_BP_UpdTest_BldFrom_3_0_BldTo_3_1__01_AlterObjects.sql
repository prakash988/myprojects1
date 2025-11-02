/*
  Alter objects for test and development environment

  (c) 2010 Baader Computer, Roman Kunovsky
*/

CREATE TABLE "TPL_GS_ACTION_DEF"(
  "GS_ACTION_DEF_ID" Number(38,0) NOT NULL,
  "GS_KIND" NVarchar2(20) NOT NULL,
  "ACTION_NAME" NVarchar2(50) NOT NULL,
  "ACTION_STATE" Char(1 ) NOT NULL,
  "CAR_MODEL_CODE_LIST" Varchar2(2000 ),
  "CUSTOMER_CATEGORY_LIST" Varchar2(2000 ),
  "ACTION_START_DATE" Date,
  "ACTION_END_DATE" Date,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_TPL_GS_ACTION_DEF" ON "TPL_GS_ACTION_DEF" ("GS_ACTION_DEF_ID")
/

ALTER TABLE "TPL_GS_ACTION_DEF" ADD CONSTRAINT "PK_TPL_GS_ACTION_DEF" PRIMARY KEY ("GS_ACTION_DEF_ID")
   USING INDEX "UIDX_TPL_GS_ACTION_DEF"
/

CREATE TRIGGER "TI_TPL_GS_ACTION_DEF"
  BEFORE INSERT
  ON "TPL_GS_ACTION_DEF"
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

CREATE TRIGGER "TU_TPL_GS_ACTION_DEF"
  BEFORE UPDATE
  ON "TPL_GS_ACTION_DEF"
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



CREATE TABLE "TPL_GS_APPLICATION"(
  "GS_APPLICATION_ID" Number(38,0) NOT NULL,
  "GS_ACTION_DEF_ID" Number(38,0) NOT NULL,
  "APPLICATION_STATE" Char(1 ) NOT NULL,
  "AMOUNT" Number(10,2) NOT NULL,
  "VIN" Char(17 ),
  "CAR_MODEL_CODE" Varchar2(30 ) NOT NULL,
  "CUSTOMER_CATEGORY_CODE" Varchar2(30 ),
  "DEALER_NUMBER" Varchar2(5 ) NOT NULL,
  "IS_SPECIAL_MODEL" Number(1,0) NOT NULL,
  "REPORT_MONTH" Number(2,0) NOT NULL,
  "REPORT_YEAR" Number(4,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_TPL_GS_APPLICATION" ON "TPL_GS_APPLICATION" ("GS_APPLICATION_ID")
/

ALTER TABLE "TPL_GS_APPLICATION" ADD CONSTRAINT "PK_TPL_GS_APPLICATION" PRIMARY KEY ("GS_APPLICATION_ID")
   USING INDEX "UIDX_TPL_GS_APPLICATION"
/

CREATE TRIGGER "TI_TPL_GS_APPLICATION"
  BEFORE INSERT
  ON "TPL_GS_APPLICATION"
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

CREATE TRIGGER "TU_TPL_GS_APPLICATION"
  BEFORE UPDATE
  ON "TPL_GS_APPLICATION"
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

CREATE VIEW "V_ESR_GS_ACTION_DEF" AS
  select
  GS_ACTION_DEF_ID,   
  GS_KIND,
  ACTION_NAME,
  ACTION_STATE,
  CAR_MODEL_CODE_LIST,
  CUSTOMER_CATEGORY_LIST,
  ACTION_START_DATE,
  ACTION_END_DATE
from TPL_GS_ACTION_DEF
/
CREATE VIEW "V_ESR_GS_APPLICATION" AS
  select
  GS_APPLICATION_ID,
  GS_ACTION_DEF_ID,
  APPLICATION_STATE,
  AMOUNT,
  VIN,
  CAR_MODEL_CODE,
  CUSTOMER_CATEGORY_CODE,
  DEALER_NUMBER,
  IS_SPECIAL_MODEL,
  REPORT_MONTH,
  REPORT_YEAR
from TPL_GS_APPLICATION
/

CREATE INDEX "IDX_TPL_GS_ACTION_DEF_1" ON "TPL_GS_APPLICATION" ("GS_ACTION_DEF_ID") 
/
ALTER TABLE "TPL_GS_APPLICATION" ADD CONSTRAINT "REL_TPL_GS_ACTION_DEF_1" FOREIGN KEY ("GS_ACTION_DEF_ID") REFERENCES "TPL_GS_ACTION_DEF" ("GS_ACTION_DEF_ID")
/


