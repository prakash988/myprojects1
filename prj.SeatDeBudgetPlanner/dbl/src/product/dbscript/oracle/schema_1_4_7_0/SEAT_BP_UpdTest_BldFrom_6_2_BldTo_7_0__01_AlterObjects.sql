/*
  Alter objects for test and development environment

  (c) 2011 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE "S_TPL_DWH_ORDER_STATUS"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE TABLE "TPL_DWH_ORDER_STATUS"(
  "DWH_ORDER_STATUS_ID" Number(38,0) NOT NULL,
  "MONTH" Number(2,0),
  "YEAR" Number(4,0),
  "CAR_MODEL_CODE" Varchar2(30 ),
  "CAR_MODEL_NAME" NVarchar2(50),
  "CUSTOMER_CATEGORY_CODE" Varchar2(30 ),
  "ORDER_STATUS" Number(10,0),
  "SCHEDULED_WEEK_YEAR" Number(10,0),
  "SERIAL_MODEL_PORTION" Number(10,0),
  "SPECIAL_MODEL_PORTION" Number(10,0),
  "VALUE" Number(10,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

ALTER TABLE "TPL_DWH_ORDER_STATUS" ADD CONSTRAINT "PK_TPL_DWH_ORDER_STATUS" PRIMARY KEY ("DWH_ORDER_STATUS_ID")
/

CREATE TRIGGER "TI_TPL_DWH_ORDER_STATUS"
  BEFORE INSERT
  ON "TPL_DWH_ORDER_STATUS"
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

CREATE TRIGGER "TU_TPL_DWH_ORDER_STATUS"
  BEFORE UPDATE
  ON "TPL_DWH_ORDER_STATUS"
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

CREATE VIEW "V_ESR_DWH_ORDER_STATUS"
  (MONTH,
  YEAR,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  CUSTOMER_CATEGORY_CODE,
  ORDER_STATUS,
  SCHEDULED_WEEK_YEAR,
  SERIAL_MODEL_PORTION,
  SPECIAL_MODEL_PORTION,
  VALUE)
 AS
  select
  MONTH,
  YEAR,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  CUSTOMER_CATEGORY_CODE,
  ORDER_STATUS,
  SCHEDULED_WEEK_YEAR,
  SERIAL_MODEL_PORTION,
  SPECIAL_MODEL_PORTION,
  VALUE
from TPL_DWH_ORDER_STATUS
/
