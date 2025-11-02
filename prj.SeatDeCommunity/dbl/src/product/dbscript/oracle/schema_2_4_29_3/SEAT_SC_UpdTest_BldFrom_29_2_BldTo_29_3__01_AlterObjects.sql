/*
  Alter objects

  (c) 2014 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_TSY_DESY_CAR
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE TSY_DESY_CAR(
  DESY_CAR_ID Number(38,0) NOT NULL,
  COMMISSION_NUMBER Varchar2(6 ),
  COMMISSION_YEAR Number(4,0),
  VIN Varchar2(17 ),
  CAR_MODEL_CODE Varchar2(30 ),
  CAR_MODEL_NAME NVarchar2(100),
  CAR_LINE_NAME NVarchar2(100),
  CAR_MODEL_EQUIPMENT Varchar2(30 ),
  CAR_PR_CODES Varchar2(200 ),
  IS_CAR_DELIVERED_DIRECTLY Number(1,0),
  CUSTOMER_NAME1 NVarchar2(50),
  CUSTOMER_NAME2 NVarchar2(50),
  CUSTOMER_CATEGORY NVarchar2(50),
  WHOLESALE_CONTRACT_NUMBER Varchar2(10 ),
  CUR_WHOLESALE_CONTRACT_NUMBER Varchar2(10 ),
  DEALER_NUMBER NVarchar2(10),
  SELLING_DATE Date,
  SALE_REPORTING_DATE Date,
  FIRST_REGISTRATION_DATE Date,
  INVOICE_UPE Number(10,2),
  CATALOG_UPE Number(10,2),
  IS_USED_CAR Number(1,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_TSY_DESY_CAR_1 ON TSY_DESY_CAR (DESY_CAR_ID)
/

ALTER TABLE TSY_DESY_CAR ADD CONSTRAINT PK_TSY_DESY_CAR PRIMARY KEY (DESY_CAR_ID)
   USING INDEX UIDX_TSY_DESY_CAR_1
/

CREATE TRIGGER TI_TSY_DESY_CAR
  BEFORE INSERT
  ON TSY_DESY_CAR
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

CREATE TRIGGER TU_TSY_DESY_CAR
  BEFORE UPDATE
  ON TSY_DESY_CAR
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

CREATE VIEW V_ESR_GS_DESY_CAR
  (COMMISSION_NUMBER,
  COMMISSION_YEAR,
  VIN,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  CAR_LINE_NAME,
  CAR_MODEL_EQUIPMENT,
  CAR_PR_CODES,
  IS_CAR_DELIVERED_DIRECTLY,
  CUSTOMER_NAME1,
  CUSTOMER_NAME2,
  CUSTOMER_CATEGORY,
  WHOLESALE_CONTRACT_NUMBER,
  DEALER_NUMBER,
  SELLING_DATE,
  SALE_REPORTING_DATE,
  FIRST_REGISTRATION_DATE,
  INVOICE_UPE,
  CATALOG_UPE,
  IS_USED_CAR)
 AS
  select
  COMMISSION_NUMBER,
  COMMISSION_YEAR,
  VIN,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  CAR_LINE_NAME,
  CAR_MODEL_EQUIPMENT,   
  CAR_PR_CODES,
  IS_CAR_DELIVERED_DIRECTLY,
  CUSTOMER_NAME1,
  CUSTOMER_NAME2,
  CUSTOMER_CATEGORY,
  WHOLESALE_CONTRACT_NUMBER,
  DEALER_NUMBER,
  SELLING_DATE,  
  SALE_REPORTING_DATE,
  FIRST_REGISTRATION_DATE,
  INVOICE_UPE,
  CATALOG_UPE,
  IS_USED_CAR  
from TSY_DESY_CAR
/

CREATE OR REPLACE VIEW V_ESR_GS_CAR
  (COMMISSION_NUMBER,
  COMMISSION_YEAR,
  VIN,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  CAR_LINE_NAME,
  CAR_MODEL_EQUIPMENT,
  CAR_PR_CODES,
  IS_CAR_DELIVERED_DIRECTLY,
  CUSTOMER_NAME1,
  CUSTOMER_NAME2,
  CUSTOMER_CATEGORY,
  WHOLESALE_CONTRACT_NUMBER,
  DEALER_NUMBER,
  SELLING_DATE,
  SALE_REPORTING_DATE,
  FIRST_REGISTRATION_DATE,
  INVOICE_UPE,
  CATALOG_UPE,
  IS_USED_CAR)
 AS
  select
  COMMISSION_NUMBER,
  COMMISSION_YEAR,
  VIN,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  CAR_LINE_NAME,
  CAR_MODEL_EQUIPMENT,   
  CAR_PR_CODES,
  IS_CAR_DELIVERED_DIRECTLY,
  CUSTOMER_NAME1,
  CUSTOMER_NAME2,
  CUSTOMER_CATEGORY,
  WHOLESALE_CONTRACT_NUMBER,
  DEALER_NUMBER,
  SELLING_DATE,  
  SALE_REPORTING_DATE,
  FIRST_REGISTRATION_DATE,
  INVOICE_UPE,
  CATALOG_UPE,
  IS_USED_CAR  
from TSY_CAR
/

