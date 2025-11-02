/*
  Alter objects for test and development environment

  (c) 2011 Baader Computer, Roman Kunovsky
*/

CREATE TABLE "TPL_DWH_CAR"(
  "DWH_CAR_ID" Number(38,0) NOT NULL,
  "COMMISSION_NUMBER" Varchar2(6 ),
  "COMMISSION_YEAR" Number(4,0)
        CHECK (COMMISSION_YEAR >= 1980 and COMMISSION_YEAR < 2050),
  "VIN" Char(17 ),
  "CAR_MODEL_CODE" Varchar2(30 ),
  "CAR_MODEL_EQUIPMENT" NVarchar2(30),
  "IS_SPECIAL_CAR_MODEL" Number(1,0),
  "SPECIAL_CAR_MODEL_NAME" NVarchar2(255),
  "CUSTOMER_CATEGORY_CODE" Varchar2(30 ),
  "DEALER_NUMBER" Varchar2(5 ),
  "AK_DATE" Date,
  "AE_DATE" Date,
  "INVOICE_DATE" Date,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

-- Add keys for table TPL_DWH_CAR

ALTER TABLE "TPL_DWH_CAR" ADD CONSTRAINT "PK_TPL_DWH_CAR" PRIMARY KEY ("DWH_CAR_ID")
/

-- Create triggers for table TPL_DWH_CAR

CREATE TRIGGER "TI_TPL_DWH_CAR"
  BEFORE INSERT
  ON "TPL_DWH_CAR"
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

CREATE TRIGGER "TU_TPL_DWH_CAR"
  BEFORE UPDATE
  ON "TPL_DWH_CAR"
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


-- Table TPL_DWH_INVOICE

CREATE TABLE "TPL_DWH_INVOICE"(
  "DWH_INVOICE_ID" Number(38,0) NOT NULL,
  "INVOICE_NUMBER" Varchar2(30 ),
  "INVOICE_DATE" Date,
  "UPE" Number(10,2),
  "VIN" Char(17 ),
  "DEALER_NUMBER" Varchar2(5 ),
  "IS_CANCELED" Number(1,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

-- Add keys for table TPL_DWH_INVOICE

ALTER TABLE "TPL_DWH_INVOICE" ADD CONSTRAINT "PK_TPL_DWH_INVOICE" PRIMARY KEY ("DWH_INVOICE_ID")
/

-- Create triggers for table TPL_DWH_INVOICE

CREATE TRIGGER "TI_TPL_DWH_INVOICE"
  BEFORE INSERT
  ON "TPL_DWH_INVOICE"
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

CREATE TRIGGER "TU_TPL_DWH_INVOICE"
  BEFORE UPDATE
  ON "TPL_DWH_INVOICE"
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

CREATE VIEW "V_ESR_DWH_CAR"
  (COMMISSION_NUMBER,
  COMMISSION_YEAR,
  VIN,
  CAR_MODEL_CODE,
  CAR_MODEL_EQUIPMENT,
  IS_SPECIAL_CAR_MODEL,
  SPECIAL_CAR_MODEL_NAME,
  CUSTOMER_CATEGORY_CODE,
  DEALER_NUMBER,
  AK_DATE,
  AE_DATE,
  INVOICE_DATE)
 AS
  select
  COMMISSION_NUMBER,
  COMMISSION_YEAR,
  VIN,
  CAR_MODEL_CODE,
  CAR_MODEL_EQUIPMENT,
  IS_SPECIAL_CAR_MODEL,
  SPECIAL_CAR_MODEL_NAME,
  CUSTOMER_CATEGORY_CODE,
  DEALER_NUMBER,
  AK_DATE,
  AE_DATE,
  INVOICE_DATE
from TPL_DWH_CAR
/

CREATE VIEW "V_ESR_DWH_INVOICE"
  (INVOICE_NUMBER,
  INVOICE_DATE,
  UPE,
  VIN,
  DEALER_NUMBER,
  IS_CANCELED)
 AS
  select
  INVOICE_NUMBER,
  INVOICE_DATE,
  UPE,
  VIN,
  DEALER_NUMBER,
  IS_CANCELED
from TPL_DWH_INVOICE
/