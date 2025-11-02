/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

DROP SEQUENCE "S_DSY_DEALER_PARTNERSHIP_REL"
/

ALTER TABLE "DSC_SALE_EVALUATION_GROUP" add (
  "SALESMAN_REG_START_DATE" Date,
  "SALESMAN_REG_END_DATE" Date
)
/

ALTER TABLE "DSC_SALES_COMPETITION" add (
  "SALESMAN_REG_START_DATE" Date NULL,
  "SALESMAN_REG_END_DATE" Date NULL
)
/

ALTER TABLE "DSY_DEALER" add (
  "PARENT_DEALER_ID" Number(38,0)
)
/

ALTER TABLE "DSY_USER" add (
  "EMAIL" Varchar2(50 )
)
/



CREATE SEQUENCE "S_DSC_TROPHY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_TROPHY_STEP"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_TROPHY_SE_GROUP"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_TROPHY_SALE_EVALUATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_TROPHY_EVALUATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DSC_TROPHY"(
  "TROPHY_ID" Number(38,0) NOT NULL,
  "TROPHY_TYPE" Char(1 ) NOT NULL
        CHECK (TROPHY_TYPE in ('C', 'M', 'U')),
  "IMAGE_CODE" Varchar2(30 ),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_TROPHY_1" ON "DSC_TROPHY" ("TROPHY_ID")
/

ALTER TABLE "DSC_TROPHY" ADD CONSTRAINT "PK_DSC_TROPHY" PRIMARY KEY ("TROPHY_ID")
   USING INDEX "UIDX_DSC_TROPHY_1"
/

CREATE TRIGGER "TI_DSC_TROPHY"
  BEFORE INSERT
  ON "DSC_TROPHY"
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

CREATE TRIGGER "TU_DSC_TROPHY"
  BEFORE UPDATE
  ON "DSC_TROPHY"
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



CREATE TABLE "DSC_TROPHY_STEP"(
  "TROPHY_STEP_ID" Number(38,0) NOT NULL,
  "TROPHY_ID" Number(38,0) NOT NULL,
  "TROPHY_STEP_NAME" NVarchar2(50) NOT NULL,
  "COUNT" Number(10,0),
  "POINTS" Number(10,0),
  "BONUS" Number(10,2),
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_TROPHY_STEP_1" ON "DSC_TROPHY_STEP" ("TROPHY_STEP_ID")
/

ALTER TABLE "DSC_TROPHY_STEP" ADD CONSTRAINT "PK_DSC_TROPHY_STEP" PRIMARY KEY ("TROPHY_STEP_ID")
   USING INDEX "UIDX_DSC_TROPHY_STEP_1"
/

ALTER TABLE "DSC_TROPHY_STEP" ADD CONSTRAINT "AK_DSC_TROPHY_STEP_1" UNIQUE ("TROPHY_ID","SORT_ORDER")
/

CREATE TRIGGER "TI_DSC_TROPHY_STEP"
  BEFORE INSERT
  ON "DSC_TROPHY_STEP"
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

CREATE TRIGGER "TU_DSC_TROPHY_STEP"
  BEFORE UPDATE
  ON "DSC_TROPHY_STEP"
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



CREATE TABLE "DSC_TROPHY_SE_GROUP"(
  "TROPHY_SE_GROUP_ID" Number(38,0) NOT NULL,
  "TROPHY_ID" Number(38,0) NOT NULL,
  "SALE_EVALUATION_GROUP_ID" Number(38,0) NOT NULL,
  "TROPHY_GROUP_NUMBER" Number(3,0) NOT NULL,
  "VALIDITY_START_DATE" Date NOT NULL,
  "VALIDITY_END_DATE" Date NOT NULL,
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_TROPHY_SE_GROUP_1" ON "DSC_TROPHY_SE_GROUP" ("TROPHY_SE_GROUP_ID")
/

ALTER TABLE "DSC_TROPHY_SE_GROUP" ADD CONSTRAINT "PK_DSC_TROPHY_SE_GROUP" PRIMARY KEY ("TROPHY_SE_GROUP_ID")
   USING INDEX "UIDX_DSC_TROPHY_SE_GROUP_1"
/

ALTER TABLE "DSC_TROPHY_SE_GROUP" ADD CONSTRAINT "AK_DSC_TROPHY_SE_GROUP_1" UNIQUE ("TROPHY_ID","SALE_EVALUATION_GROUP_ID")
/

ALTER TABLE "DSC_TROPHY_SE_GROUP" ADD CONSTRAINT "AK_TROPHY_SE_GROUP_2" UNIQUE ("SALE_EVALUATION_GROUP_ID","TROPHY_GROUP_NUMBER","SORT_ORDER")
/

CREATE TRIGGER "TI_DSC_TROPHY_SE_GROUP"
  BEFORE INSERT
  ON "DSC_TROPHY_SE_GROUP"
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

CREATE TRIGGER "TU_DSC_TROPHY_SE_GROUP"
  BEFORE UPDATE
  ON "DSC_TROPHY_SE_GROUP"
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



CREATE TABLE "DSC_TROPHY_SALE_EVALUATION"(
  "TROPHY_SALE_EVALUATION_ID" Number(38,0) NOT NULL,
  "TROPHY_SE_GROUP_ID" Number(38,0) NOT NULL,
  "SALE_EVALUATION_ID" Number(38,0) NOT NULL,
  "POINTS" Number(10,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_TROPHY_SE_1" ON "DSC_TROPHY_SALE_EVALUATION" ("TROPHY_SALE_EVALUATION_ID")
/

ALTER TABLE "DSC_TROPHY_SALE_EVALUATION" ADD CONSTRAINT "PK_DSC_TROPHY_SE" PRIMARY KEY ("TROPHY_SALE_EVALUATION_ID")
   USING INDEX "UIDX_DSC_TROPHY_SE_1"
/

ALTER TABLE "DSC_TROPHY_SALE_EVALUATION" ADD CONSTRAINT "AK_DSC_TROPHY_SE_1" UNIQUE ("TROPHY_SE_GROUP_ID","SALE_EVALUATION_ID")
/

CREATE TRIGGER "TI_DSC_TROPHY_SALE_EVALUATION"
  BEFORE INSERT
  ON "DSC_TROPHY_SALE_EVALUATION"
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

CREATE TRIGGER "TU_DSC_TROPHY_SALE_EVALUATION"
  BEFORE UPDATE
  ON "DSC_TROPHY_SALE_EVALUATION"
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



CREATE TABLE "DSC_TROPHY_EVALUATION"(
  "TROPHY_EVALUATION_ID" Number(38,0) NOT NULL,
  "TROPHY_STEP_ID" Number(38,0) NOT NULL,
  "TROPHY_SE_GROUP_ID" Number(38,0) NOT NULL,
  "SALESMAN_ID" Number(38,0) NOT NULL,
  "POINTS" Number(10,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_TROPHY_EVALUATION_1" ON "DSC_TROPHY_EVALUATION" ("TROPHY_EVALUATION_ID")
/

ALTER TABLE "DSC_TROPHY_EVALUATION" ADD CONSTRAINT "PK_DSC_TROPHY_EVALUATION" PRIMARY KEY ("TROPHY_EVALUATION_ID")
   USING INDEX "UIDX_DSC_TROPHY_EVALUATION_1"
/

ALTER TABLE "DSC_TROPHY_EVALUATION" ADD CONSTRAINT "AK_DSC_TROPHY_EVALUATION_1" UNIQUE ("TROPHY_STEP_ID","TROPHY_SE_GROUP_ID","SALESMAN_ID")
/

CREATE TRIGGER "TI_DSC_TROPHY_EVALUATION"
  BEFORE INSERT
  ON "DSC_TROPHY_EVALUATION"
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

CREATE TRIGGER "TU_DSC_TROPHY_EVALUATION"
  BEFORE UPDATE
  ON "DSC_TROPHY_EVALUATION"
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



CREATE TABLE "DSC_CAR_TROPHY"(
  "TROPHY_ID" Number(38,0) NOT NULL,
  "VALID_CAR_LINE_CODES" Varchar2(30 ),
  "VALID_CAR_MODEL_CODES" Varchar2(30 ),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_CAR_TROPHY_1" ON "DSC_CAR_TROPHY" ("TROPHY_ID")
/

ALTER TABLE "DSC_CAR_TROPHY" ADD CONSTRAINT "PK_DSC_CAR_TROPHY" PRIMARY KEY ("TROPHY_ID")
   USING INDEX "UIDX_DSC_CAR_TROPHY_1"
/

CREATE TRIGGER "TI_DSC_CAR_TROPHY"
  BEFORE INSERT
  ON "DSC_CAR_TROPHY"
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

CREATE TRIGGER "TU_DSC_CAR_TROPHY"
  BEFORE UPDATE
  ON "DSC_CAR_TROPHY"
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



CREATE TABLE "DSC_MULTIPLIER_TROPHY"(
  "TROPHY_ID" Number(38,0) NOT NULL,
  "VALID_CAR_LINE_CODES" Varchar2(30 ),
  "VALID_CAR_MODEL_CODES" Varchar2(30 ),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_MULTIPLIER_TROPHY_1" ON "DSC_MULTIPLIER_TROPHY" ("TROPHY_ID")
/

ALTER TABLE "DSC_MULTIPLIER_TROPHY" ADD CONSTRAINT "PK_DSC_MULTIPLIER_TROPHY" PRIMARY KEY ("TROPHY_ID")
   USING INDEX "UIDX_DSC_MULTIPLIER_TROPHY_1"
/

CREATE TRIGGER "TI_DSC_MULTIPLIER_TROPHY"
  BEFORE INSERT
  ON "DSC_MULTIPLIER_TROPHY"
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

CREATE TRIGGER "TU_DSC_MULTIPLIER_TROPHY"
  BEFORE UPDATE
  ON "DSC_MULTIPLIER_TROPHY"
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



CREATE TABLE "DSC_CUSTOM_TROPHY"(
  "TROPHY_ID" Number(38,0) NOT NULL,
  "CUSTOM_TROPHY_CODE" Varchar2(30 ) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_CUSTOM_TROPHY_1" ON "DSC_CUSTOM_TROPHY" ("TROPHY_ID")
/

ALTER TABLE "DSC_CUSTOM_TROPHY" ADD CONSTRAINT "PK_DSC_CUSTOM_TROPHY" PRIMARY KEY ("TROPHY_ID")
   USING INDEX "UIDX_DSC_CUSTOM_TROPHY_1"
/

CREATE TRIGGER "TI_DSC_CUSTOM_TROPHY"
  BEFORE INSERT
  ON "DSC_CUSTOM_TROPHY"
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

CREATE TRIGGER "TU_DSC_CUSTOM_TROPHY"
  BEFORE UPDATE
  ON "DSC_CUSTOM_TROPHY"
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

CREATE INDEX "IDX_DSY_DEALER_1" ON "DSY_DEALER" ("PARENT_DEALER_ID") 
/
ALTER TABLE "DSY_DEALER" ADD CONSTRAINT "REL_DSY_DEALER_1" FOREIGN KEY ("PARENT_DEALER_ID") REFERENCES "DSY_DEALER" ("DEALER_ID")
/
CREATE INDEX "IDX_DSC_TROPHY_STEP_1" ON "DSC_TROPHY_STEP" ("TROPHY_ID") 
/
ALTER TABLE "DSC_TROPHY_STEP" ADD CONSTRAINT "REL_DSC_TROPHY_STEP_1" FOREIGN KEY ("TROPHY_ID") REFERENCES "DSC_TROPHY" ("TROPHY_ID")
/
CREATE INDEX "IDX_DSC_TROPHY_SE_GROUP_1" ON "DSC_TROPHY_SE_GROUP" ("TROPHY_ID") 
/
ALTER TABLE "DSC_TROPHY_SE_GROUP" ADD CONSTRAINT "REL_DSC_TROPHY_SE_GROUP_1" FOREIGN KEY ("TROPHY_ID") REFERENCES "DSC_TROPHY" ("TROPHY_ID")
/
CREATE INDEX "IDX_DSC_TROPHY_SE_GROUP_2" ON "DSC_TROPHY_SE_GROUP" ("SALE_EVALUATION_GROUP_ID") 
/
ALTER TABLE "DSC_TROPHY_SE_GROUP" ADD CONSTRAINT "REL_DSC_TROPHY_SE_GROUP_2" FOREIGN KEY ("SALE_EVALUATION_GROUP_ID") REFERENCES "DSC_SALE_EVALUATION_GROUP" ("SALE_EVALUATION_GROUP_ID")
/
CREATE INDEX "IDX_DSC_TROPHY_SE_1" ON "DSC_TROPHY_SALE_EVALUATION" ("TROPHY_SE_GROUP_ID") 
/
ALTER TABLE "DSC_TROPHY_SALE_EVALUATION" ADD CONSTRAINT "REL_DSC_TROPHY_SE_1" FOREIGN KEY ("TROPHY_SE_GROUP_ID") REFERENCES "DSC_TROPHY_SE_GROUP" ("TROPHY_SE_GROUP_ID")
/
CREATE INDEX "IDX_DSC_TROPHY_SE_2" ON "DSC_TROPHY_SALE_EVALUATION" ("SALE_EVALUATION_ID") 
/
ALTER TABLE "DSC_TROPHY_SALE_EVALUATION" ADD CONSTRAINT "REL_DSC_TROPHY_SE_2" FOREIGN KEY ("SALE_EVALUATION_ID") REFERENCES "DSC_SALE_EVALUATION" ("SALE_EVALUATION_ID")
/
CREATE INDEX "IDX_DSC_TROPHY_EVALUATION_1" ON "DSC_TROPHY_EVALUATION" ("TROPHY_STEP_ID") 
/
ALTER TABLE "DSC_TROPHY_EVALUATION" ADD CONSTRAINT "REL_DSC_TROPHY_EVALUATION_1" FOREIGN KEY ("TROPHY_STEP_ID") REFERENCES "DSC_TROPHY_STEP" ("TROPHY_STEP_ID")
/
CREATE INDEX "IDX_DSC_TROPHY_EVALUATION_2" ON "DSC_TROPHY_EVALUATION" ("TROPHY_SE_GROUP_ID") 
/
ALTER TABLE "DSC_TROPHY_EVALUATION" ADD CONSTRAINT "REL_DSC_TROPHY_EVALUATION_2" FOREIGN KEY ("TROPHY_SE_GROUP_ID") REFERENCES "DSC_TROPHY_SE_GROUP" ("TROPHY_SE_GROUP_ID")
/
CREATE INDEX "IDX_DSC_TROPHY_EVALUATION_3" ON "DSC_TROPHY_EVALUATION" ("SALESMAN_ID") 
/
ALTER TABLE "DSC_TROPHY_EVALUATION" ADD CONSTRAINT "REL_DSC_TROPHY_EVALUATION_3" FOREIGN KEY ("SALESMAN_ID") REFERENCES "DSY_SALESMAN" ("SALESMAN_ID")
/
ALTER TABLE "DSC_CAR_TROPHY" ADD CONSTRAINT "REL_DSC_CAR_TROPHY_1" FOREIGN KEY ("TROPHY_ID") REFERENCES "DSC_TROPHY" ("TROPHY_ID")
/
ALTER TABLE "DSC_MULTIPLIER_TROPHY" ADD CONSTRAINT "REL_DSC_MULTIPLIER_TROPHY_1" FOREIGN KEY ("TROPHY_ID") REFERENCES "DSC_TROPHY" ("TROPHY_ID")
/
ALTER TABLE "DSC_CUSTOM_TROPHY" ADD CONSTRAINT "REL_DSC_CUSTOM_TROPHY_1" FOREIGN KEY ("TROPHY_ID") REFERENCES "DSC_TROPHY" ("TROPHY_ID")
/

