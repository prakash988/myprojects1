/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE "S_DSY_USER"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSY_DEALER"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_SALE_REGISTRATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_LOTTERY_WINNER"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_SALESMAN_GROUP_DEF"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSY_DEALER_PARTNERSHIP"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_SALES_COMPETITION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSY_USER_LOGIN_HISTORY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_SALESMAN_AGREEMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LSC_AGREEMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DSY_USER"(
  "USER_ID" Number(38,0) NOT NULL,
  "PORTAL_USER_ID" Number(38,0) NOT NULL,
  "LOGIN_NAME" NVarchar2(50) NOT NULL,
  "FIRST_NAME" NVarchar2(50),
  "LAST_NAME" NVarchar2(50),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_USER_1" ON "DSY_USER" ("USER_ID")
/

CREATE UNIQUE INDEX "UIDX_DSY_USER_2" ON "DSY_USER" ("PORTAL_USER_ID")
/

ALTER TABLE "DSY_USER" ADD CONSTRAINT "PK_DSY_USER" PRIMARY KEY ("USER_ID")
   USING INDEX "UIDX_DSY_USER_1"
/

ALTER TABLE "DSY_USER" ADD CONSTRAINT "AK_DSY_USER_1" UNIQUE ("PORTAL_USER_ID")
   USING INDEX "UIDX_DSY_USER_2"
/

CREATE TRIGGER "TI_DSY_USER"
  BEFORE INSERT
  ON "DSY_USER"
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

CREATE TRIGGER "TU_DSY_USER"
  BEFORE UPDATE
  ON "DSY_USER"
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



CREATE TABLE "DSY_DEALER"(
  "DEALER_ID" Number(38,0) NOT NULL,
  "DEALER_NUMBER" NVarchar2(10) NOT NULL,
  "DEALER_NAME" NVarchar2(100),
  "DEALER_SHORT_NAME" NVarchar2(50),
  "EXTERNAL_DEALER_ID" Number(38,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_DEALER_1" ON "DSY_DEALER" ("DEALER_ID")
/

CREATE UNIQUE INDEX "UIDX_DSY_DEALER_2" ON "DSY_DEALER" ("DEALER_NUMBER")
/

ALTER TABLE "DSY_DEALER" ADD CONSTRAINT "PK_DSY_DEALER" PRIMARY KEY ("DEALER_ID")
   USING INDEX "UIDX_DSY_DEALER_1"
/

ALTER TABLE "DSY_DEALER" ADD CONSTRAINT "AK_DSY_DEALER_1" UNIQUE ("DEALER_NUMBER")
   USING INDEX "UIDX_DSY_DEALER_2"
/

CREATE TRIGGER "TI_DSY_DEALER"
  BEFORE INSERT
  ON "DSY_DEALER"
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

CREATE TRIGGER "TU_DSY_DEALER"
  BEFORE UPDATE
  ON "DSY_DEALER"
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



CREATE TABLE "DSC_SALE_REGISTRATION"(
  "SALE_REGISTRATION_ID" Number(38,0) NOT NULL,
  "SALESMAN_ID" Number(38,0) NOT NULL,
  "COMMISSION_NUMBER" Varchar2(6 ) NOT NULL,
  "COMMISSION_YEAR" Number(4,0) NOT NULL,
  "REGISTRATION_DATE" Date NOT NULL,
  "CANCELED" Number(1,0) NOT NULL,
  "CUSTOMER_NAME1" NVarchar2(50),
  "CUSTOMER_NAME2" NVarchar2(50),
  "CUSTOMER_CATEGORY" NVarchar2(50),
  "VIN" Varchar2(17 ),
  "SALE_DEALER_ID" Number(38,0),
  "CAR_MODEL_CODE" Varchar2(30 ),
  "CAR_MODEL_NAME" NVarchar2(100),
  "CAR_LINE_NAME" NVarchar2(100),
  "SELLING_DATE" Date,
  "INVOICE_UPE" Number(10,2),
  "CATALOG_UPE" Number(10,2),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_SALE_REGISTRATION_1" ON "DSC_SALE_REGISTRATION" ("SALE_REGISTRATION_ID")
/

CREATE UNIQUE INDEX "UIDX_DSC_SALE_REGISTRATION_2" ON "DSC_SALE_REGISTRATION" ("COMMISSION_NUMBER","COMMISSION_YEAR")
/

ALTER TABLE "DSC_SALE_REGISTRATION" ADD CONSTRAINT "PK_DSC_SALE_REGISTRATION" PRIMARY KEY ("SALE_REGISTRATION_ID")
   USING INDEX "UIDX_DSC_SALE_REGISTRATION_1"
/

ALTER TABLE "DSC_SALE_REGISTRATION" ADD CONSTRAINT "AK_DSC_SALE_REGISTRATION_1" UNIQUE ("COMMISSION_NUMBER","COMMISSION_YEAR")
   USING INDEX "UIDX_DSC_SALE_REGISTRATION_2"
/

CREATE TRIGGER "TI_DSC_SALE_REGISTRATION"
  BEFORE INSERT
  ON "DSC_SALE_REGISTRATION"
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

CREATE TRIGGER "TU_DSC_SALE_REGISTRATION"
  BEFORE UPDATE
  ON "DSC_SALE_REGISTRATION"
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



CREATE TABLE "DSC_SALESMAN_GROUP_DEF"(
  "SALESMAN_GROUP_DEF_ID" Number(38,0) NOT NULL,
  "SALES_COMPETITION_ID" Number(38,0) NOT NULL,
  "SALESMAN_GROUP_NAME" NVarchar2(100) NOT NULL,
  "SALESMAN_TYPE" Char(1 ) NOT NULL
        CHECK (SALESMAN_TYPE in ('R', 'W')),
  "MIN_SALES_TARGET" Number(10,0),
  "MAX_SALES_TARGET" Number(10,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_SALESMAN_GROUP_DEF_1" ON "DSC_SALESMAN_GROUP_DEF" ("SALESMAN_GROUP_DEF_ID")
/

ALTER TABLE "DSC_SALESMAN_GROUP_DEF" ADD CONSTRAINT "PK_DSC_SALESMAN_GROUP_DEF" PRIMARY KEY ("SALESMAN_GROUP_DEF_ID")
   USING INDEX "UIDX_DSC_SALESMAN_GROUP_DEF_1"
/

ALTER TABLE "DSC_SALESMAN_GROUP_DEF" ADD CONSTRAINT "AK_DSC_SALES_GROUP_DEF_1" UNIQUE ("SALES_COMPETITION_ID","SALESMAN_GROUP_NAME")
/

CREATE TRIGGER "TI_DSC_SALESMAN_GROUP_DEF"
  BEFORE INSERT
  ON "DSC_SALESMAN_GROUP_DEF"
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

CREATE TRIGGER "TU_DSC_SALESMAN_GROUP_DEF"
  BEFORE UPDATE
  ON "DSC_SALESMAN_GROUP_DEF"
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



CREATE TABLE "DSY_DEALER_PARTNERSHIP"(
  "DEALER_PARTNERSHIP_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_DEALER_PARTNERSHIP_1" ON "DSY_DEALER_PARTNERSHIP" ("DEALER_PARTNERSHIP_ID")
/

ALTER TABLE "DSY_DEALER_PARTNERSHIP" ADD CONSTRAINT "PK_DSY_DEALER_PARTNERSHIP" PRIMARY KEY ("DEALER_PARTNERSHIP_ID")
   USING INDEX "UIDX_DSY_DEALER_PARTNERSHIP_1"
/

CREATE TRIGGER "TI_DSY_DEALER_PARTNERSHIP"
  BEFORE INSERT
  ON "DSY_DEALER_PARTNERSHIP"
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

CREATE TRIGGER "TU_DSY_DEALER_PARTNERSHIP"
  BEFORE UPDATE
  ON "DSY_DEALER_PARTNERSHIP"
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



CREATE TABLE "DSY_DEALER_PARTNERSHIP_REL"(
  "DEALER_PARTNERSHIP_ID" Number(38,0) NOT NULL,
  "DEALER_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

ALTER TABLE "DSY_DEALER_PARTNERSHIP_REL" ADD CONSTRAINT "PK_DSY_DEALER_PARTNERSHIP_REL" PRIMARY KEY ("DEALER_PARTNERSHIP_ID","DEALER_ID")
/

CREATE TRIGGER "TI_DSY_DEALER_PARTNERSHIP_REL"
  BEFORE INSERT
  ON "DSY_DEALER_PARTNERSHIP_REL"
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

CREATE TRIGGER "TU_DSY_DEALER_PARTNERSHIP_REL"
  BEFORE UPDATE
  ON "DSY_DEALER_PARTNERSHIP_REL"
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



CREATE TABLE "DSC_SALES_COMPETITION"(
  "SALES_COMPETITION_ID" Number(38,0) NOT NULL,
  "COMPETITION_NAME" NVarchar2(100) NOT NULL,
  "COMPETITION_CODE" Varchar2(30 ) NOT NULL,
  "COMPETITION_COMMENT" NClob,
  "COMPETITION_TYPE" Char(1 ) NOT NULL
        CHECK (COMPETITION_TYPE in ('C', 'S')),
  "DISPLAY_START_DATE" Date NOT NULL,
  "DISPLAY_END_DATE" Date NOT NULL,
  "USER_REGISTRATION_START_DATE" Date NOT NULL,
  "USER_REGISTRATION_END_DATE" Date NOT NULL,
  "CAR_REGISTRATION_START_DATE" Date NOT NULL,
  "CAR_REGISTRATION_END_DATE" Date NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_SALES_COMPETITION_1" ON "DSC_SALES_COMPETITION" ("SALES_COMPETITION_ID")
/

ALTER TABLE "DSC_SALES_COMPETITION" ADD CONSTRAINT "PK_DSC_SALES_COMPETITION" PRIMARY KEY ("SALES_COMPETITION_ID")
   USING INDEX "UIDX_DSC_SALES_COMPETITION_1"
/

ALTER TABLE "DSC_SALES_COMPETITION" ADD CONSTRAINT "AK_DSC_SALES_COMPETITION_1" UNIQUE ("COMPETITION_NAME")
/

ALTER TABLE "DSC_SALES_COMPETITION" ADD CONSTRAINT "AK_DSC_SALES_COMPETITION_2" UNIQUE ("COMPETITION_CODE")
/

CREATE TRIGGER "TI_DSC_SALES_COMPETITION"
  BEFORE INSERT
  ON "DSC_SALES_COMPETITION"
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

CREATE TRIGGER "TU_DSC_SALES_COMPETITION"
  BEFORE UPDATE
  ON "DSC_SALES_COMPETITION"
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



CREATE TABLE "DSY_SALESMAN"(
  "SALESMAN_ID" Number(38,0) NOT NULL,
  "DEALER_ID" Number(38,0) NOT NULL,
  "SALESMAN_TYPE" Char(1 )
        CHECK (SALESMAN_TYPE in ('R', 'W')),
  "SEAT_NUMBER" NVarchar2(30),
  "SEAT_BANK_NUMBER" NVarchar2(30),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_SALESMAN_1" ON "DSY_SALESMAN" ("SALESMAN_ID")
/

ALTER TABLE "DSY_SALESMAN" ADD CONSTRAINT "PK_DSY_SALESMAN" PRIMARY KEY ("SALESMAN_ID")
   USING INDEX "UIDX_DSY_SALESMAN_1"
/

ALTER TABLE "DSY_SALESMAN" ADD CONSTRAINT "AK_DSY_SALESMAN_1" UNIQUE ("SEAT_NUMBER")
/

CREATE TRIGGER "TI_DSY_SALESMAN"
  BEFORE INSERT
  ON "DSY_SALESMAN"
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

CREATE TRIGGER "TU_DSY_SALESMAN"
  BEFORE UPDATE
  ON "DSY_SALESMAN"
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



CREATE TABLE "DSY_USER_LOGIN_HISTORY"(
  "USER_LOGIN_HISTORY_ID" Number(38,0) NOT NULL,
  "USER_ID" Number(38,0) NOT NULL,
  "LOGIN_DATE" Date NOT NULL,
  "USER_ROLES" Varchar2(30 ) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_USER_LOGIN_HISTORY_1" ON "DSY_USER_LOGIN_HISTORY" ("USER_LOGIN_HISTORY_ID")
/

ALTER TABLE "DSY_USER_LOGIN_HISTORY" ADD CONSTRAINT "PK_DSY_USER_LOGIN_HISTORY" PRIMARY KEY ("USER_LOGIN_HISTORY_ID")
   USING INDEX "UIDX_DSY_USER_LOGIN_HISTORY_1"
/

CREATE TRIGGER "TI_DSY_USER_LOGIN_HISTORY"
  BEFORE INSERT
  ON "DSY_USER_LOGIN_HISTORY"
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

CREATE TRIGGER "TU_DSY_USER_LOGIN_HISTORY"
  BEFORE UPDATE
  ON "DSY_USER_LOGIN_HISTORY"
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



CREATE TABLE "DSC_SALESMAN_AGREEMENT"(
  "SALESMAN_AGREEMENT_ID" Number(38,0) NOT NULL,
  "SALESMAN_ID" Number(38,0) NOT NULL,
  "AGREEMENT_ID" Number(38,0) NOT NULL,
  "AGREEMENT_DATE" Date NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_SALESMAN_AGREEMENT_1" ON "DSC_SALESMAN_AGREEMENT" ("SALESMAN_AGREEMENT_ID")
/

ALTER TABLE "DSC_SALESMAN_AGREEMENT" ADD CONSTRAINT "PK_DSC_SALESMAN_AGREEMENT" PRIMARY KEY ("SALESMAN_AGREEMENT_ID")
   USING INDEX "UIDX_DSC_SALESMAN_AGREEMENT_1"
/

ALTER TABLE "DSC_SALESMAN_AGREEMENT" ADD CONSTRAINT "AK_DSC_SALESMAN_AGREEMENT_1" UNIQUE ("AGREEMENT_ID", "SALESMAN_ID")
/

CREATE TRIGGER "TI_DSC_SALESMAN_AGREEMENT"
  BEFORE INSERT
  ON "DSC_SALESMAN_AGREEMENT"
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

CREATE TRIGGER "TU_DSC_SALESMAN_AGREEMENT"
  BEFORE UPDATE
  ON "DSC_SALESMAN_AGREEMENT"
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



CREATE TABLE "LSC_AGREEMENT"(
  "AGREEMENT_ID" Number(38,0) NOT NULL,
  "VALID_FROM_DATE" Date,
  "VALID_TO_DATE" Date,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LSC_AGREEMENT_1" ON "LSC_AGREEMENT" ("AGREEMENT_ID")
/

ALTER TABLE "LSC_AGREEMENT" ADD CONSTRAINT "PK_LSC_AGREEMENT" PRIMARY KEY ("AGREEMENT_ID")
   USING INDEX "UIDX_LSC_AGREEMENT_1"
/

CREATE TRIGGER "TI_LSC_AGREEMENT"
  BEFORE INSERT
  ON "LSC_AGREEMENT"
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

CREATE TRIGGER "TU_LSC_AGREEMENT"
  BEFORE UPDATE
  ON "LSC_AGREEMENT"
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


CREATE TABLE "DSC_LOTTERY_WINNER"(
  "LOTTERY_WINNER_ID" Number(38,0) NOT NULL,
  "SALES_COMPETITION_ID" Number(38,0) NOT NULL,
  "FIRST_NAME" NVarchar2(50) NOT NULL,
  "LAST_NAME" NVarchar2(50) NOT NULL,
  "DEALER_NUMBER" NVarchar2(10) NOT NULL,
  "DEALER_NAME" NVarchar2(100) NOT NULL,
  "DRAWING_DATE" Date,
  "PRIZE" NVarchar2(100) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

ALTER TABLE "DSC_LOTTERY_WINNER" ADD CONSTRAINT "PK_DSC_LOTTERY_WINNER" PRIMARY KEY ("LOTTERY_WINNER_ID")
/

CREATE TRIGGER "TI_DSC_LOTTERY_WINNER"
  BEFORE INSERT
  ON "DSC_LOTTERY_WINNER"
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

CREATE TRIGGER "TU_DSC_LOTTERY_WINNER"
  BEFORE UPDATE
  ON "DSC_LOTTERY_WINNER"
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


CREATE INDEX "IDX_DSY_DEALER_PARTNER_REL_2" ON "DSY_DEALER_PARTNERSHIP_REL" ("DEALER_PARTNERSHIP_ID") 
/
ALTER TABLE "DSY_DEALER_PARTNERSHIP_REL" ADD CONSTRAINT "REL_DSY_DEALER_PARTNER_REL_2" FOREIGN KEY ("DEALER_PARTNERSHIP_ID") REFERENCES "DSY_DEALER_PARTNERSHIP" ("DEALER_PARTNERSHIP_ID")
/
CREATE INDEX "IDX_DSY_DEALER_PARTNER_REL_1" ON "DSY_DEALER_PARTNERSHIP_REL" ("DEALER_ID") 
/
ALTER TABLE "DSY_DEALER_PARTNERSHIP_REL" ADD CONSTRAINT "REL_DSY_DEALER_PARTNER_REL_1" FOREIGN KEY ("DEALER_ID") REFERENCES "DSY_DEALER" ("DEALER_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_WINNER_1" ON "DSC_LOTTERY_WINNER" ("SALES_COMPETITION_ID") 
/
ALTER TABLE "DSC_LOTTERY_WINNER" ADD CONSTRAINT "REL_DSC_LOTTERY_WINNER_1" FOREIGN KEY ("SALES_COMPETITION_ID") REFERENCES "DSC_SALES_COMPETITION" ("SALES_COMPETITION_ID")
/
ALTER TABLE "DSY_SALESMAN" ADD CONSTRAINT "REL_DSY_SALESMAN_2" FOREIGN KEY ("SALESMAN_ID") REFERENCES "DSY_USER" ("USER_ID")
/
CREATE INDEX "IDX_DSY_SALESMAN_1" ON "DSY_SALESMAN" ("DEALER_ID") 
/
ALTER TABLE "DSY_SALESMAN" ADD CONSTRAINT "REL_DSY_SALESMAN_1" FOREIGN KEY ("DEALER_ID") REFERENCES "DSY_DEALER" ("DEALER_ID")
/
CREATE INDEX "IDX_DSC_SALE_REGISTRATION_1" ON "DSC_SALE_REGISTRATION" ("SALESMAN_ID") 
/
ALTER TABLE "DSC_SALE_REGISTRATION" ADD CONSTRAINT "REL_DSC_SALE_REGISTRATION_1" FOREIGN KEY ("SALESMAN_ID") REFERENCES "DSY_SALESMAN" ("SALESMAN_ID")
/
CREATE INDEX "IDX_DSC_SALE_REGISTRATION_2" ON "DSC_SALE_REGISTRATION" ("SALE_DEALER_ID") 
/
ALTER TABLE "DSC_SALE_REGISTRATION" ADD CONSTRAINT "REL_DSC_SALE_REGISTRATION_2" FOREIGN KEY ("SALE_DEALER_ID") REFERENCES "DSY_DEALER" ("DEALER_ID")
/
CREATE INDEX "IDX_DSC_SALESMAN_GROUP_DEF_1" ON "DSC_SALESMAN_GROUP_DEF" ("SALES_COMPETITION_ID") 
/
ALTER TABLE "DSC_SALESMAN_GROUP_DEF" ADD CONSTRAINT "REL_DSC_SALESMAN_GROUP_DEF_1" FOREIGN KEY ("SALES_COMPETITION_ID") REFERENCES "DSC_SALES_COMPETITION" ("SALES_COMPETITION_ID")
/
CREATE INDEX "IDX_DSY_USER_LOGIN_HISTORY_1" ON "DSY_USER_LOGIN_HISTORY" ("USER_ID") 
/
ALTER TABLE "DSY_USER_LOGIN_HISTORY" ADD CONSTRAINT "REL_DSY_USER_LOGIN_HISTORY_1" FOREIGN KEY ("USER_ID") REFERENCES "DSY_USER" ("USER_ID")
/
CREATE INDEX "IDX_DSC_SALESMAN_AGREEMENT_1" ON "DSC_SALESMAN_AGREEMENT" ("SALESMAN_ID") 
/
ALTER TABLE "DSC_SALESMAN_AGREEMENT" ADD CONSTRAINT "REL_DSC_SALESMAN_AGREEMENT_1" FOREIGN KEY ("SALESMAN_ID") REFERENCES "DSY_SALESMAN" ("SALESMAN_ID")
/
CREATE INDEX "IDX_DSC_SALESMAN_AGREEMENT_2" ON "DSC_SALESMAN_AGREEMENT" ("AGREEMENT_ID") 
/
ALTER TABLE "DSC_SALESMAN_AGREEMENT" ADD CONSTRAINT "REL_DSC_SALESMAN_AGREEMENT_2" FOREIGN KEY ("AGREEMENT_ID") REFERENCES "LSC_AGREEMENT" ("AGREEMENT_ID")
/