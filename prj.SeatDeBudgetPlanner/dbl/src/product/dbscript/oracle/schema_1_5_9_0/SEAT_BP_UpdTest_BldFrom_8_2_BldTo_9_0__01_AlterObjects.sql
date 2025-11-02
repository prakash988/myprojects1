/*
  Alter objects for test and development environment

  (c) 2011 Baader Computer, Roman Kunovsky
*/


CREATE TABLE "TPL_GS_INVOICE_REPORT"(
  "GS_APPLICATION_ID" Number(38,0) NOT NULL,
  "GS_CAR_ID" Number(38,0) NOT NULL,
  "GS_INVOICE_ID" Number(38,0),
  "CAR_MODEL_NAME" NVarchar2(50) NOT NULL,
  "CAR_MODEL_CODE" Varchar2(30 ) NOT NULL,
  "CUSTOMER_CATEGORY_CODE" Varchar2(30 ),
  "EXPORT_DATE" Date,
  "INVOICE_DATE" Date,
  "IS_CANCELED" Number(1,0),
  "REPORT_GROUP" Varchar2(5 ),
  "REPORT_YEAR" Number(4,0) NOT NULL
        CHECK (REPORT_YEAR >= 1980 and REPORT_YEAR < 2050),
  "AMOUNT" Number(20,2) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_TPL_GS_INVOICE_REPORT_1" ON "TPL_GS_INVOICE_REPORT" ("GS_APPLICATION_ID");
/

ALTER TABLE "TPL_GS_INVOICE_REPORT" ADD CONSTRAINT "PK_TPL_GS_INVOICE_REPORT" PRIMARY KEY ("GS_APPLICATION_ID")
   USING INDEX "UIDX_TPL_GS_INVOICE_REPORT_1"
/

CREATE TRIGGER "TI_TPL_GS_INVOICE_REPORT"
  BEFORE INSERT
  ON "TPL_GS_INVOICE_REPORT"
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

CREATE TRIGGER "TU_TPL_GS_INVOICE_REPORT"
  BEFORE UPDATE
  ON "TPL_GS_INVOICE_REPORT"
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

CREATE VIEW "V_ESR_GS_INVOICE_REPORT"
  (GS_APPLICATION_ID,
  GS_CAR_ID,
  GS_INVOICE_ID,
  CAR_MODEL_NAME,
  CAR_MODEL_CODE,
  CUSTOMER_CATEGORY_CODE,
  EXPORT_DATE,    
  INVOICE_DATE,
  IS_CANCELED,
  REPORT_GROUP,
  REPORT_YEAR,
  AMOUNT)
 AS
  select
  GS_APPLICATION_ID,
  GS_CAR_ID,
  GS_INVOICE_ID,
  CAR_MODEL_NAME,
  CAR_MODEL_CODE,
  CUSTOMER_CATEGORY_CODE,
  EXPORT_DATE,    
  INVOICE_DATE,
  IS_CANCELED,
  REPORT_GROUP,
  REPORT_YEAR,
  AMOUNT  
from TPL_GS_INVOICE_REPORT
/
