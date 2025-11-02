/*
  Alter objects for test and development environment

  (c) 2010 Baader Computer, Roman Kunovsky
*/


CREATE TABLE "TSY_DEALER"(
  "DEALER_ID" Number(38,0) NOT NULL,
  "DEALER_NUMBER" NVarchar2(10) NOT NULL,
  "DEALER_NAME" NVarchar2(100),
  "DEALER_SHORT_NAME" NVarchar2(50) NOT NULL,
  "DEALER_GROUP_ID" Number(38,0),
  "REGION_ID" Number(38,0),
  "REGION_NAME" NVarchar2(30),
  "DISTRICT_ID" Number(38,0),
  "DISTRICT_NAME" NVarchar2(30),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_TSY_DEALER_1" ON "TSY_DEALER" ("DEALER_ID")
/

ALTER TABLE "TSY_DEALER" ADD CONSTRAINT "PK_TSY_DEALER" PRIMARY KEY ("DEALER_ID")
   USING INDEX "UIDX_TSY_DEALER_1"
/

ALTER TABLE "TSY_DEALER" ADD CONSTRAINT "AK_TSY_DEALER_1" UNIQUE ("DEALER_NUMBER")
/

CREATE TRIGGER "TI_TSY_DEALER"
  BEFORE INSERT
  ON "TSY_DEALER"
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

CREATE TRIGGER "TU_TSY_DEALER"
  BEFORE UPDATE
  ON "TSY_DEALER"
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



CREATE TABLE "TSY_DEALER_SALES_TARGET"(
  "DEALER_SALES_TARGET_ID" Char(20 ) NOT NULL,
  "DEALER_ID" Number(38,0) NOT NULL,
  "YEAR" Number(10,0) NOT NULL,
  "ANNUAL_SALES_TARGET" Number(10,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_TSY_DEALER_SALES_TARGET_1" ON "TSY_DEALER_SALES_TARGET" ("DEALER_SALES_TARGET_ID")
/

ALTER TABLE "TSY_DEALER_SALES_TARGET" ADD CONSTRAINT "PK_TSY_DEALER_SALES_TARGET" PRIMARY KEY ("DEALER_SALES_TARGET_ID")
   USING INDEX "UIDX_TSY_DEALER_SALES_TARGET_1"
/

ALTER TABLE "TSY_DEALER_SALES_TARGET" ADD CONSTRAINT "AK_TSY_DEALER_SALES_TARGET_1" UNIQUE ("DEALER_ID","YEAR")
/

CREATE TRIGGER "TI_TSY_DEALER_SALES_TARGET"
  BEFORE INSERT
  ON "TSY_DEALER_SALES_TARGET"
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

CREATE TRIGGER "TU_TSY_DEALER_SALES_TARGET"
  BEFORE UPDATE
  ON "TSY_DEALER_SALES_TARGET"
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



CREATE TABLE "TSY_CAR"(
  "CAR_ID" Number(38,0) NOT NULL,
  "COMMISSION_NUMBER" Varchar2(6 ),
  "COMMISSION_YEAR" Number(4,0),
  "VIN" Varchar2(17 ),
  "CAR_MODEL_CODE" Varchar2(30 ),
  "CAR_MODEL_NAME" NVarchar2(100),
  "CAR_LINE_NAME" NVarchar2(100),
  "CUSTOMER_NAME1" NVarchar2(50),
  "CUSTOMER_NAME2" NVarchar2(50),
  "CUSTOMER_CATEGORY" NVarchar2(50),
  "WHOLESALE_CONTRACT_NUMBER" Varchar2(10 ),
  "CUR_WHOLESALE_CONTRACT_NUMBER" Varchar2(10 ),
  "DEALER_NUMBER" NVarchar2(10),
  "SELLING_DATE" Date,
  "INVOICE_UPE" Number(10,2),
  "CATALOG_UPE" Number(10,2),
  "IS_NEW_CAR" Number(1,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_TSY_CAR_1" ON "TSY_CAR" ("CAR_ID")
/

ALTER TABLE "TSY_CAR" ADD CONSTRAINT "PK_TSY_CAR" PRIMARY KEY ("CAR_ID")
   USING INDEX "UIDX_TSY_CAR_1"
/

CREATE TRIGGER "TI_TSY_CAR"
  BEFORE INSERT
  ON "TSY_CAR"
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

CREATE TRIGGER "TU_TSY_CAR"
  BEFORE UPDATE
  ON "TSY_CAR"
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

CREATE INDEX "IDX_TSY_DEALER_SALES_TARGET_1" ON "TSY_DEALER_SALES_TARGET" ("DEALER_ID") 
/
ALTER TABLE "TSY_DEALER_SALES_TARGET" ADD CONSTRAINT "REL_TSY_DEALER_SALES_TARGET_1" FOREIGN KEY ("DEALER_ID") REFERENCES "TSY_DEALER" ("DEALER_ID")
/


CREATE VIEW "V_ESR_GS_DEALER" AS
  select
  DEALER_ID,   
  DEALER_NUMBER,   
  DEALER_NAME,   
  DEALER_SHORT_NAME,   
  DEALER_GROUP_ID,   
  REGION_ID,   
  REGION_NAME,   
  DISTRICT_ID,   
  DISTRICT_NAME   
from TSY_DEALER
/

CREATE VIEW "V_ESR_GS_DEALER_SALES_TARGET" AS
  select
  DEALER_SALES_TARGET_ID,
  DEALER_ID,
  YEAR,
  ANNUAL_SALES_TARGET
from TSY_DEALER_SALES_TARGET
where YEAR is not null
/

CREATE VIEW "V_ESR_GS_CAR" AS
  select
  CAR_ID,  
  COMMISSION_NUMBER,
  COMMISSION_YEAR,
  VIN,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  CAR_LINE_NAME,
  CUSTOMER_NAME1,
  CUSTOMER_NAME2,
  CUSTOMER_CATEGORY,
  WHOLESALE_CONTRACT_NUMBER,
  DEALER_NUMBER,
  SELLING_DATE,
  INVOICE_UPE,
  CATALOG_UPE,
  IS_NEW_CAR  
from TSY_CAR
/

CREATE VIEW "V_ESR_GS_LAST_CAR_IMPORT" AS
  select
   current_timestamp as LAST_IMPORT_DATE
from dual
/




