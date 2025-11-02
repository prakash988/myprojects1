/*
  Alter objects for test and development environment

  (c) 2010 Baader Computer, Roman Kunovsky
*/

delete from TPL_GS_APPLICATION;
commit;

ALTER TABLE "TPL_GS_APPLICATION" add (
  "CAR_MODEL_EQUIPMENT" NVarchar2(30) NOT NULL,
  "DEALER_CONTRACT_TYPE" Integer,
  "IS_INVOICED" Number(1,0) NOT NULL
);
/

CREATE TABLE "TPL_GS_CUSTOMER_CATEGORY_MAP"(
  "GS_CUSTOMER_CATEGORY_CODE" Varchar2(30 ) NOT NULL,
  "BP_CUSTOMER_CATEGORY_CODE" Varchar2(30 ) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

ALTER TABLE "TPL_GS_CUSTOMER_CATEGORY_MAP" ADD CONSTRAINT "PK_TPL_GS_CC_MAP" PRIMARY KEY ("GS_CUSTOMER_CATEGORY_CODE")
/

CREATE TRIGGER "TI_TPL_GS_CC_MAP"
  BEFORE INSERT
  ON "TPL_GS_CUSTOMER_CATEGORY_MAP"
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

CREATE TRIGGER "TU_TPL_GS_CC_MAP"
  BEFORE UPDATE
  ON "TPL_GS_CUSTOMER_CATEGORY_MAP"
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

CREATE OR REPLACE VIEW "V_ESR_GS_CUSTOMER_CATEGORY_MAP" AS
  select
  GS_CUSTOMER_CATEGORY_CODE,
  BP_CUSTOMER_CATEGORY_CODE
from
  TPL_GS_CUSTOMER_CATEGORY_MAP
/

CREATE OR REPLACE VIEW "V_ESR_GS_APPLICATION" AS
  select
  GS_APPLICATION_ID,
  GS_ACTION_DEF_ID,
  APPLICATION_STATE,
  AMOUNT,
  VIN,
  CAR_MODEL_CODE,
  CAR_MODEL_EQUIPMENT,
  IS_SPECIAL_MODEL,
  CUSTOMER_CATEGORY_CODE,
  DEALER_NUMBER,
  DEALER_CONTRACT_TYPE,
  REPORT_MONTH,
  REPORT_YEAR,
  IS_INVOICED
from TPL_GS_APPLICATION
/

