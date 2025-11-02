/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

/* DSC_LOTTERY_WINNER */

DROP SEQUENCE "S_DSC_LOTTERY_WINNER"
/

ALTER TABLE "DSC_LOTTERY_WINNER" DROP CONSTRAINT "REL_DSC_LOTTERY_WINNER_1"
/

DROP TRIGGER "TU_DSC_LOTTERY_WINNER"
/

DROP TRIGGER "TI_DSC_LOTTERY_WINNER"
/

ALTER TABLE "DSC_LOTTERY_WINNER" DROP CONSTRAINT "PK_DSC_LOTTERY_WINNER"
/

DROP TABLE "DSC_LOTTERY_WINNER"
/





ALTER TABLE "DSY_USER_LOGIN_HISTORY" add (
  "DEALER_NUMBER" NVarchar2(10) NULL
)
/

ALTER TABLE "DSC_SALES_COMPETITION" rename column CAR_REGISTRATION_START_DATE to SALE_REGISTRATION_START_DATE;
ALTER TABLE "DSC_SALES_COMPETITION" rename column CAR_REGISTRATION_END_DATE to SALE_REGISTRATION_END_DATE;



ALTER TABLE "DSY_DEALER_PARTNERSHIP_REL" DROP CONSTRAINT "PK_DSY_DEALER_PARTNERSHIP_REL"
/

ALTER TABLE "DSY_DEALER_PARTNERSHIP_REL" add (
  "DEALER_PARTNERSHIP_REL_ID" Number(38,0) NOT NULL
)
/
CREATE UNIQUE INDEX "UIDX_DSY_DEALER_PARTNER_REL_1" ON "DSY_DEALER_PARTNERSHIP_REL" ("DEALER_PARTNERSHIP_REL_ID")
/

ALTER TABLE "DSY_DEALER_PARTNERSHIP_REL" ADD CONSTRAINT "PK_DSY_DEALER_PARTNER_REL" PRIMARY KEY ("DEALER_PARTNERSHIP_REL_ID")
   USING INDEX "UIDX_DSY_DEALER_PARTNER_REL_1"
/

ALTER TABLE "DSY_DEALER_PARTNERSHIP_REL" ADD CONSTRAINT "AK_DSY_DEALER_PARTNER_REL_1" UNIQUE ("DEALER_PARTNERSHIP_ID","DEALER_ID")
/


ALTER TABLE "DSC_SALESMAN_GROUP_DEF" DROP CONSTRAINT "REL_DSC_SALESMAN_GROUP_DEF_1"
/
DROP INDEX "IDX_DSC_SALESMAN_GROUP_DEF_1"
/
ALTER TABLE "DSC_SALESMAN_GROUP_DEF" rename column SALES_COMPETITION_ID to SALE_EVALUATION_GROUP_ID;
/
ALTER TABLE "DSC_SALESMAN_GROUP_DEF" modify ("SALESMAN_TYPE" Char(1 ) NULL)
/



CREATE SEQUENCE "S_DSY_DEALER_PARTNERSHIP_REL"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_SALE_EVALUATION_GROUP"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_SALE_EVALUATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_SALESMAN_GROUP"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LSY_SYSTEM_MESSAGE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSY_USER_SYSTEM_MESSAGE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/



CREATE TABLE "DSC_SALE_EVALUATION_GROUP"(
  "SALE_EVALUATION_GROUP_ID" Number(38,0) NOT NULL,
  "SALES_COMPETITION_ID" Number(38,0) NOT NULL,
  "SALE_EVALUATION_CODE" Varchar2(30 ) NOT NULL,
  "SALE_EVALUATION_TYPE" Char(1 ) NOT NULL
        CHECK (SALE_EVALUATION_TYPE in ('R', 'W', 'U')),
  "SALE_REGISTRATION_START_DATE" Date,
  "SALE_REGISTRATION_END_DATE" Date,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_SE_GROUP_1" ON "DSC_SALE_EVALUATION_GROUP" ("SALE_EVALUATION_GROUP_ID")
/

ALTER TABLE "DSC_SALE_EVALUATION_GROUP" ADD CONSTRAINT "PK_DSC_SALE_EVALUATION_GROUP" PRIMARY KEY ("SALE_EVALUATION_GROUP_ID")
   USING INDEX "UIDX_DSC_SE_GROUP_1"
/

ALTER TABLE "DSC_SALE_EVALUATION_GROUP" ADD CONSTRAINT "AK_DSC_SALE_EVALUATION_GROUP_1" UNIQUE ("SALE_EVALUATION_CODE")
/

ALTER TABLE "DSC_SALE_EVALUATION_GROUP" ADD CONSTRAINT "AK_DSC_SALE_EVALUATION_GROUP_2" UNIQUE ("SALES_COMPETITION_ID","SALE_EVALUATION_TYPE")
/

CREATE TRIGGER "TI_DSC_SALE_EVALUATION_GROUP"
  BEFORE INSERT
  ON "DSC_SALE_EVALUATION_GROUP"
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

CREATE TRIGGER "TU_DSC_SALE_EVALUATION_GROUP"
  BEFORE UPDATE
  ON "DSC_SALE_EVALUATION_GROUP"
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



CREATE TABLE "DSC_SALE_EVALUATION"(
  "SALE_EVALUATION_ID" Number(38,0) NOT NULL,
  "SALE_EVALUATION_GROUP_ID" Number(38,0) NOT NULL,
  "SALE_REGISTRATION_ID" Number(38,0) NOT NULL,
  "POINTS" Number(10,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_SALE_EVALUATION_1" ON "DSC_SALE_EVALUATION" ("SALE_EVALUATION_ID")
/

ALTER TABLE "DSC_SALE_EVALUATION" ADD CONSTRAINT "PK_DSC_SALE_EVALUATION" PRIMARY KEY ("SALE_EVALUATION_ID")
   USING INDEX "UIDX_DSC_SALE_EVALUATION_1"
/

ALTER TABLE "DSC_SALE_EVALUATION" ADD CONSTRAINT "AK_DSC_SALE_EVALUATION_1" UNIQUE ("SALE_EVALUATION_GROUP_ID","SALE_REGISTRATION_ID")
/

CREATE TRIGGER "TI_DSC_SALE_EVALUATION"
  BEFORE INSERT
  ON "DSC_SALE_EVALUATION"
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

CREATE TRIGGER "TU_DSC_SALE_EVALUATION"
  BEFORE UPDATE
  ON "DSC_SALE_EVALUATION"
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



CREATE TABLE "DSC_SALESMAN_GROUP"(
  "SALESMAN_GROUP_ID" Number(38,0) NOT NULL,
  "SALESMAN_GROUP_DEF_ID" Number(38,0) NOT NULL,
  "SALESMAN_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_SALESMAN_GROUP_1" ON "DSC_SALESMAN_GROUP" ("SALESMAN_GROUP_ID")
/

ALTER TABLE "DSC_SALESMAN_GROUP" ADD CONSTRAINT "PK_DSC_SALESMAN_GROUP" PRIMARY KEY ("SALESMAN_GROUP_ID")
   USING INDEX "UIDX_DSC_SALESMAN_GROUP_1"
/

ALTER TABLE "DSC_SALESMAN_GROUP" ADD CONSTRAINT "AK_DSC_SALESMAN_GROUP_1" UNIQUE ("SALESMAN_ID","SALESMAN_GROUP_DEF_ID")
/

CREATE TRIGGER "TI_DSC_SALESMAN_GROUP"
  BEFORE INSERT
  ON "DSC_SALESMAN_GROUP"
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

CREATE TRIGGER "TU_DSC_SALESMAN_GROUP"
  BEFORE UPDATE
  ON "DSC_SALESMAN_GROUP"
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



CREATE TABLE "LSY_SYSTEM_MESSAGE"(
  "SYSTEM_MESSAGE_ID" Number(38,0) NOT NULL,
  "SYSTEM_MESSAGE_CODE" Varchar2(30 ) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LSY_SYSTEM_MESSAGE_1" ON "LSY_SYSTEM_MESSAGE" ("SYSTEM_MESSAGE_ID")
/

ALTER TABLE "LSY_SYSTEM_MESSAGE" ADD CONSTRAINT "PK_LSY_SYSTEM_MESSAGE" PRIMARY KEY ("SYSTEM_MESSAGE_ID")
   USING INDEX "UIDX_LSY_SYSTEM_MESSAGE_1"
/

ALTER TABLE "LSY_SYSTEM_MESSAGE" ADD CONSTRAINT "AK_LSY_SYSTEM_MESSAGE_1" UNIQUE ("SYSTEM_MESSAGE_CODE")
/

CREATE TRIGGER "TI_LSY_SYSTEM_MESSAGE"
  BEFORE INSERT
  ON "LSY_SYSTEM_MESSAGE"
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

CREATE TRIGGER "TU_LSY_SYSTEM_MESSAGE"
  BEFORE UPDATE
  ON "LSY_SYSTEM_MESSAGE"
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



CREATE TABLE "DSY_USER_SYSTEM_MESSAGE"(
  "USER_SYSTEM_MESSAGE_ID" Number(38,0) NOT NULL,
  "USER_ID" Number(38,0) NOT NULL,
  "SYSTEM_MESSAGE_ID" Number(38,0) NOT NULL,
  "CONFIRM_DATE" Date NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_USER_SYSTEM_MESSAGE_1" ON "DSY_USER_SYSTEM_MESSAGE" ("USER_SYSTEM_MESSAGE_ID")
/

ALTER TABLE "DSY_USER_SYSTEM_MESSAGE" ADD CONSTRAINT "PK_DSY_USER_SYSTEM_MESSAGE" PRIMARY KEY ("USER_SYSTEM_MESSAGE_ID")
   USING INDEX "UIDX_DSY_USER_SYSTEM_MESSAGE_1"
/

ALTER TABLE "DSY_USER_SYSTEM_MESSAGE" ADD CONSTRAINT "AK_DSY_USER_SYSTEM_MESSAGE_1" UNIQUE ("USER_ID","SYSTEM_MESSAGE_ID")
/

CREATE TRIGGER "TI_DSY_USER_SYSTEM_MESSAGE"
  BEFORE INSERT
  ON "DSY_USER_SYSTEM_MESSAGE"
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

CREATE TRIGGER "TU_DSY_USER_SYSTEM_MESSAGE"
  BEFORE UPDATE
  ON "DSY_USER_SYSTEM_MESSAGE"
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


CREATE INDEX "IDX_DSC_SE_GROUP_1" ON "DSC_SALE_EVALUATION_GROUP" ("SALES_COMPETITION_ID") 
/
ALTER TABLE "DSC_SALE_EVALUATION_GROUP" ADD CONSTRAINT "REL_DSC_SE_GROUP_1" FOREIGN KEY ("SALES_COMPETITION_ID") REFERENCES "DSC_SALES_COMPETITION" ("SALES_COMPETITION_ID")
/
CREATE INDEX "IDX_DSC_SALESMAN_GROUP_DEF_1" ON "DSC_SALESMAN_GROUP_DEF" ("SALE_EVALUATION_GROUP_ID") 
/
ALTER TABLE "DSC_SALESMAN_GROUP_DEF" ADD CONSTRAINT "REL_DSC_SALESMAN_GROUP_DEF_1" FOREIGN KEY ("SALE_EVALUATION_GROUP_ID") REFERENCES "DSC_SALE_EVALUATION_GROUP" ("SALE_EVALUATION_GROUP_ID")
/
CREATE INDEX "IDX_DSC_SALE_EVALUATION_1" ON "DSC_SALE_EVALUATION" ("SALE_EVALUATION_GROUP_ID") 
/
ALTER TABLE "DSC_SALE_EVALUATION" ADD CONSTRAINT "REL_DSC_SALE_EVALUATION_1" FOREIGN KEY ("SALE_EVALUATION_GROUP_ID") REFERENCES "DSC_SALE_EVALUATION_GROUP" ("SALE_EVALUATION_GROUP_ID")
/
CREATE INDEX "IDX_DSC_SALESMAN_GROUP_1" ON "DSC_SALESMAN_GROUP" ("SALESMAN_GROUP_DEF_ID") 
/
ALTER TABLE "DSC_SALESMAN_GROUP" ADD CONSTRAINT "REL_DSC_SALESMAN_GROUP_1" FOREIGN KEY ("SALESMAN_GROUP_DEF_ID") REFERENCES "DSC_SALESMAN_GROUP_DEF" ("SALESMAN_GROUP_DEF_ID")
/
CREATE INDEX "IDX_DSC_SALESMAN_GROUP_2" ON "DSC_SALESMAN_GROUP" ("SALESMAN_ID") 
/
ALTER TABLE "DSC_SALESMAN_GROUP" ADD CONSTRAINT "REL_DSC_SALESMAN_GROUP_2" FOREIGN KEY ("SALESMAN_ID") REFERENCES "DSY_SALESMAN" ("SALESMAN_ID")
/
CREATE INDEX "IDX_DSY_USER_SYSTEM_MESSAGE_1" ON "DSY_USER_SYSTEM_MESSAGE" ("USER_ID") 
/
ALTER TABLE "DSY_USER_SYSTEM_MESSAGE" ADD CONSTRAINT "REL_DSY_USER_SYSTEM_MESSAGE_1" FOREIGN KEY ("USER_ID") REFERENCES "DSY_USER" ("USER_ID")
/
CREATE INDEX "IDX_DSY_USER_SYSTEM_MESSAGE_2" ON "DSY_USER_SYSTEM_MESSAGE" ("SYSTEM_MESSAGE_ID") 
/
ALTER TABLE "DSY_USER_SYSTEM_MESSAGE" ADD CONSTRAINT "REL_DSY_USER_SYSTEM_MESSAGE_2" FOREIGN KEY ("SYSTEM_MESSAGE_ID") REFERENCES "LSY_SYSTEM_MESSAGE" ("SYSTEM_MESSAGE_ID")
/
CREATE INDEX "IDX_DSC_SALE_EVALUATION_2" ON "DSC_SALE_EVALUATION" ("SALE_REGISTRATION_ID") 
/
ALTER TABLE "DSC_SALE_EVALUATION" ADD CONSTRAINT "REL_DSC_SALE_EVALUATION_2" FOREIGN KEY ("SALE_REGISTRATION_ID") REFERENCES "DSC_SALE_REGISTRATION" ("SALE_REGISTRATION_ID")
/





