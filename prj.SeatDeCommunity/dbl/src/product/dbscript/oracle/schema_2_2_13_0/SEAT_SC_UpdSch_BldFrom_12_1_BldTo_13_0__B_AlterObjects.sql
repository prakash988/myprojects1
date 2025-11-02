/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DSY_USER" add (
  "COMMUNITY_PORTAL_USER_IDENT" NVarchar2(100)
)
/

CREATE SEQUENCE "S_DSY_COMMUNITY_LOGIN_HISTORY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_DEALER_EVALUATION_GROUP"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_DEALER_EVALUATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_DEALER_EVALUATION_PERIOD"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_ESC_DEALER_CSS_TOTAL"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_ESC_DEALER_CSS_TEST_DRIVE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_ESC_DEALER_CSI_TOTAL"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_ESC_DEALER_CSI_ACCOUNT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_ESC_DEALER_SEAT_BANK_FD"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_ESC_DEALER_ACCESSORIES"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_DEALER_REFERENCE_VALUE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DSY_COMMUNITY_LOGIN_HISTORY"(
  "COMMUNITY_LOGIN_HISTORY_ID" Number(38,0) NOT NULL,
  "USER_ID" Number(38,0) NOT NULL,
  "LOGIN_DATE" Date,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_COMMUNITY_LH_1" ON "DSY_COMMUNITY_LOGIN_HISTORY" ("COMMUNITY_LOGIN_HISTORY_ID")
/

ALTER TABLE "DSY_COMMUNITY_LOGIN_HISTORY" ADD CONSTRAINT "PK_DSY_COMMUNITY_LOGIN_HISTORY" PRIMARY KEY ("COMMUNITY_LOGIN_HISTORY_ID")
   USING INDEX "UIDX_DSY_COMMUNITY_LH_1"
/

CREATE TRIGGER "TI_DSY_COMMUNITY_LOGIN_HISTORY"
  BEFORE INSERT
  ON "DSY_COMMUNITY_LOGIN_HISTORY"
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

CREATE TRIGGER "TU_DSY_COMMUNITY_LOGIN_HISTORY"
  BEFORE UPDATE
  ON "DSY_COMMUNITY_LOGIN_HISTORY"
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



CREATE TABLE "DSC_DEALER_EVALUATION_GROUP"(
  "DEALER_EVALUATION_GROUP_ID" Number(38,0) NOT NULL,
  "COMPETITION_ID" Number(38,0) NOT NULL,
  "GROUP_NAME" NVarchar2(100) NOT NULL,
  "GROUP_CODE" Varchar2(30 ) NOT NULL,
  "GROUP_DESCRIPTION" NClob,
  "NORMALIZED_REFERENCE_VALUE" Number(10,2),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_DE_GROUP_1" ON "DSC_DEALER_EVALUATION_GROUP" ("DEALER_EVALUATION_GROUP_ID")
/

ALTER TABLE "DSC_DEALER_EVALUATION_GROUP" ADD CONSTRAINT "PK_DSC_DE_GROUP" PRIMARY KEY ("DEALER_EVALUATION_GROUP_ID")
   USING INDEX "UIDX_DSC_DE_GROUP_1"
/

ALTER TABLE "DSC_DEALER_EVALUATION_GROUP" ADD CONSTRAINT "AK_DSC_DE_GROUP_1" UNIQUE ("COMPETITION_ID","GROUP_NAME")
/

ALTER TABLE "DSC_DEALER_EVALUATION_GROUP" ADD CONSTRAINT "AK_DSC_DE_GROUP_2" UNIQUE ("COMPETITION_ID","GROUP_CODE")
/

CREATE TRIGGER "TI_DSC_DEALER_EVALUATION_GROUP"
  BEFORE INSERT
  ON "DSC_DEALER_EVALUATION_GROUP"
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

CREATE TRIGGER "TU_DSC_DEALER_EVALUATION_GROUP"
  BEFORE UPDATE
  ON "DSC_DEALER_EVALUATION_GROUP"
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



CREATE TABLE "DSC_DEALER_EVALUATION"(
  "DEALER_EVALUATION_ID" Number(38,0) NOT NULL,
  "DEALER_EVALUATION_GROUP_ID" Number(38,0) NOT NULL,
  "DEALER_EVALUATION_PERIOD_ID" Number(38,0) NOT NULL,
  "DEALER_ID" Number(38,0) NOT NULL,
  "REFERENCE_VALUE" Number(10,2) NOT NULL,
  "POINTS" Number(10,4) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_DEALER_EVALUATION_1" ON "DSC_DEALER_EVALUATION" ("DEALER_EVALUATION_ID")
/

ALTER TABLE "DSC_DEALER_EVALUATION" ADD CONSTRAINT "PK_DSC_DEALER_EVALUATION" PRIMARY KEY ("DEALER_EVALUATION_ID")
   USING INDEX "UIDX_DSC_DEALER_EVALUATION_1"
/

ALTER TABLE "DSC_DEALER_EVALUATION" ADD CONSTRAINT "AK_DSC_DEALER_EVALUATION_1" UNIQUE ("DEALER_EVALUATION_GROUP_ID","DEALER_EVALUATION_PERIOD_ID","DEALER_ID")
/

CREATE TRIGGER "TI_DSC_DEALER_EVALUATION"
  BEFORE INSERT
  ON "DSC_DEALER_EVALUATION"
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

CREATE TRIGGER "TU_DSC_DEALER_EVALUATION"
  BEFORE UPDATE
  ON "DSC_DEALER_EVALUATION"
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



CREATE TABLE "DSC_DEALER_EVALUATION_PERIOD"(
  "DEALER_EVALUATION_PERIOD_ID" Number(38,0) NOT NULL,
  "COMPETITION_ID" Number(38,0) NOT NULL,
  "PERIOD_NAME" NVarchar2(100) NOT NULL,
  "PERIOD_SHORT_NAME" NVarchar2(50) NOT NULL,
  "PERIOD_START_DATE" Date NOT NULL,
  "PERIOD_END_DATE" Date NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_DE_PERIOD_1" ON "DSC_DEALER_EVALUATION_PERIOD" ("DEALER_EVALUATION_PERIOD_ID")
/

ALTER TABLE "DSC_DEALER_EVALUATION_PERIOD" ADD CONSTRAINT "PK_DSC_DE_PERIOD" PRIMARY KEY ("DEALER_EVALUATION_PERIOD_ID")
   USING INDEX "UIDX_DSC_DE_PERIOD_1"
/

ALTER TABLE "DSC_DEALER_EVALUATION_PERIOD" ADD CONSTRAINT "AK_DSC_DE_PERIOD_1" UNIQUE ("COMPETITION_ID","PERIOD_NAME")
/

ALTER TABLE "DSC_DEALER_EVALUATION_PERIOD" ADD CONSTRAINT "AK_DSC_DE_PERIOD_2" UNIQUE ("COMPETITION_ID","PERIOD_SHORT_NAME")
/

CREATE TRIGGER "TI_DSC_DE_PERIOD"
  BEFORE INSERT
  ON "DSC_DEALER_EVALUATION_PERIOD"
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

CREATE TRIGGER "TU_DSC_DE_PERIOD"
  BEFORE UPDATE
  ON "DSC_DEALER_EVALUATION_PERIOD"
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



CREATE TABLE "ESC_DEALER_CSS_TOTAL"(
  "DEALER_CSS_TOTAL_ID" Number(38,0) NOT NULL,
  "DEALER_NUMBER" NVarchar2(10) NOT NULL,
  "REFERENCE_DATE" Date NOT NULL,
  "RESPONDENT_COUNT" Number(10,0) NOT NULL,
  "REFERENCE_VALUE" Number(10,2) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_ESC_DEALER_CSS_TOTAL_1" ON "ESC_DEALER_CSS_TOTAL" ("DEALER_CSS_TOTAL_ID")
/

CREATE INDEX "IDX_ESC_DEALER_CSS_TOTAL_1" ON "ESC_DEALER_CSS_TOTAL" ("DEALER_NUMBER")
/

ALTER TABLE "ESC_DEALER_CSS_TOTAL" ADD CONSTRAINT "PK_ESC_DEALER_CSS_TOTAL" PRIMARY KEY ("DEALER_CSS_TOTAL_ID")
   USING INDEX "UIDX_ESC_DEALER_CSS_TOTAL_1"
/

ALTER TABLE "ESC_DEALER_CSS_TOTAL" ADD CONSTRAINT "AK_ESC_DEALER_CSS_TOTAL_1" UNIQUE ("DEALER_NUMBER","REFERENCE_DATE")
/

CREATE TRIGGER "TI_ESC_DEALER_CSS_TOTAL"
  BEFORE INSERT
  ON "ESC_DEALER_CSS_TOTAL"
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

CREATE TRIGGER "TU_ESC_DEALER_CSS_TOTAL"
  BEFORE UPDATE
  ON "ESC_DEALER_CSS_TOTAL"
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



CREATE TABLE "ESC_DEALER_CSS_TEST_DRIVE"(
  "DEALER_CSS_TEST_DRIVE_ID" Number(38,0) NOT NULL,
  "DEALER_NUMBER" NVarchar2(10) NOT NULL,
  "REFERENCE_DATE" Date NOT NULL,
  "RESPONDENT_COUNT" Number(10,0) NOT NULL,
  "REFERENCE_VALUE" Number(10,2) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_ESC_DEALER_CSS_TD_1" ON "ESC_DEALER_CSS_TEST_DRIVE" ("DEALER_CSS_TEST_DRIVE_ID")
/

CREATE INDEX "IDX_ESC_DEALER_CSS_TD_1" ON "ESC_DEALER_CSS_TEST_DRIVE" ("DEALER_NUMBER")
/

ALTER TABLE "ESC_DEALER_CSS_TEST_DRIVE" ADD CONSTRAINT "PK_ESC_DEALER_CSS_TD" PRIMARY KEY ("DEALER_CSS_TEST_DRIVE_ID")
   USING INDEX "UIDX_ESC_DEALER_CSS_TD_1"
/

ALTER TABLE "ESC_DEALER_CSS_TEST_DRIVE" ADD CONSTRAINT "AK_ESC_DEALER_CSS_TD_1" UNIQUE ("DEALER_NUMBER","REFERENCE_DATE")
/

CREATE TRIGGER "TI_ESC_DEALER_CSS_TEST_DRIVE"
  BEFORE INSERT
  ON "ESC_DEALER_CSS_TEST_DRIVE"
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

CREATE TRIGGER "TU_ESC_DEALER_CSS_TEST_DRIVE"
  BEFORE UPDATE
  ON "ESC_DEALER_CSS_TEST_DRIVE"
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



CREATE TABLE "ESC_DEALER_CSI_TOTAL"(
  "DEALER_CSI_TOTAL_ID" Number(38,0) NOT NULL,
  "DEALER_NUMBER" NVarchar2(10) NOT NULL,
  "REFERENCE_DATE" Date NOT NULL,
  "RESPONDENT_COUNT" Number(10,0) NOT NULL,
  "REFERENCE_VALUE" Number(10,2) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_ESC_DEALER_CSI_TOTAL_1" ON "ESC_DEALER_CSI_TOTAL" ("DEALER_CSI_TOTAL_ID")
/

CREATE INDEX "IDX_ESC_DEALER_CSI_TOTAL_1" ON "ESC_DEALER_CSI_TOTAL" ("DEALER_NUMBER")
/

ALTER TABLE "ESC_DEALER_CSI_TOTAL" ADD CONSTRAINT "PK_ESC_DEALER_CSI_TOTAL" PRIMARY KEY ("DEALER_CSI_TOTAL_ID")
   USING INDEX "UIDX_ESC_DEALER_CSI_TOTAL_1"
/

ALTER TABLE "ESC_DEALER_CSI_TOTAL" ADD CONSTRAINT "AK_ESC_DEALER_CSI_TOTAL_1" UNIQUE ("DEALER_NUMBER","REFERENCE_DATE")
/

CREATE TRIGGER "TI_ESC_DEALER_CSI_TOTAL"
  BEFORE INSERT
  ON "ESC_DEALER_CSI_TOTAL"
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

CREATE TRIGGER "TU_ESC_DEALER_CSI_TOTAL"
  BEFORE UPDATE
  ON "ESC_DEALER_CSI_TOTAL"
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



CREATE TABLE "ESC_DEALER_CSI_ACCOUNT"(
  "DEALER_CSI_ACCOUNT_ID" Number(38,0) NOT NULL,
  "DEALER_NUMBER" NVarchar2(10) NOT NULL,
  "REFERENCE_DATE" Date NOT NULL,
  "RESPONDENT_COUNT" Number(10,0) NOT NULL,
  "REFERENCE_VALUE" Number(10,2) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_ESC_DEALER_CSI_ACCOUNT_1" ON "ESC_DEALER_CSI_ACCOUNT" ("DEALER_CSI_ACCOUNT_ID")
/

CREATE INDEX "IDX_ESC_DEALER_CSI_ACCOUNT_1" ON "ESC_DEALER_CSI_ACCOUNT" ("DEALER_NUMBER")
/

ALTER TABLE "ESC_DEALER_CSI_ACCOUNT" ADD CONSTRAINT "PK_ESC_DEALER_CSI_ACCOUNT" PRIMARY KEY ("DEALER_CSI_ACCOUNT_ID")
   USING INDEX "UIDX_ESC_DEALER_CSI_ACCOUNT_1"
/

ALTER TABLE "ESC_DEALER_CSI_ACCOUNT" ADD CONSTRAINT "AK_ESC_DEALER_CSI_ACCOUNT_1" UNIQUE ("DEALER_NUMBER","REFERENCE_DATE")
/

CREATE TRIGGER "TI_ESC_DEALER_CSI_ACCOUNT"
  BEFORE INSERT
  ON "ESC_DEALER_CSI_ACCOUNT"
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

CREATE TRIGGER "TU_ESC_DEALER_CSI_ACCOUNT"
  BEFORE UPDATE
  ON "ESC_DEALER_CSI_ACCOUNT"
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



CREATE TABLE "ESC_DEALER_SEAT_BANK_FD"(
  "DEALER_SEAT_BANK_FD_ID" Number(38,0) NOT NULL,
  "DEALER_NUMBER" NVarchar2(10) NOT NULL,
  "REFERENCE_DATE" Date NOT NULL,
  "REFERENCE_VALUE" Number(10,2) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_ESC_DEALER_SEAT_BANK_FD_1" ON "ESC_DEALER_SEAT_BANK_FD" ("DEALER_SEAT_BANK_FD_ID")
/

CREATE INDEX "IDX_ESC_DEALER_SEAT_BANK_FD_1" ON "ESC_DEALER_SEAT_BANK_FD" ("DEALER_NUMBER")
/

ALTER TABLE "ESC_DEALER_SEAT_BANK_FD" ADD CONSTRAINT "PK_ESC_DEALER_SEAT_BANK_FD" PRIMARY KEY ("DEALER_SEAT_BANK_FD_ID")
   USING INDEX "UIDX_ESC_DEALER_SEAT_BANK_FD_1"
/

ALTER TABLE "ESC_DEALER_SEAT_BANK_FD" ADD CONSTRAINT "AK_ESC_DEALER_SEAT_BANK_FD_1" UNIQUE ("DEALER_NUMBER","REFERENCE_DATE")
/

CREATE TRIGGER "TI_ESC_DEALER_SEAT_BANK_FD"
  BEFORE INSERT
  ON "ESC_DEALER_SEAT_BANK_FD"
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

CREATE TRIGGER "TU_ESC_DEALER_SEAT_BANK_FD"
  BEFORE UPDATE
  ON "ESC_DEALER_SEAT_BANK_FD"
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



CREATE TABLE "ESC_DEALER_ACCESSORIES"(
  "DEALER_ACCESSORIES_ID" Number(38,0) NOT NULL,
  "DEALER_NUMBER" NVarchar2(10) NOT NULL,
  "REFERENCE_DATE" Date NOT NULL,
  "REFERENCE_VALUE" Number(10,2) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_ESC_DEALER_ACCESSORIES_1" ON "ESC_DEALER_ACCESSORIES" ("DEALER_ACCESSORIES_ID")
/

CREATE INDEX "IDX_ESC_DEALER_ACCESSORIES_1" ON "ESC_DEALER_ACCESSORIES" ("DEALER_NUMBER")
/

ALTER TABLE "ESC_DEALER_ACCESSORIES" ADD CONSTRAINT "PK_ESC_DEALER_ACCESSORIES" PRIMARY KEY ("DEALER_ACCESSORIES_ID")
   USING INDEX "UIDX_ESC_DEALER_ACCESSORIES_1"
/

ALTER TABLE "ESC_DEALER_ACCESSORIES" ADD CONSTRAINT "AK_ESC_DEALER_ACCESSORIES_1" UNIQUE ("DEALER_NUMBER","REFERENCE_DATE")
/

CREATE TRIGGER "TI_ESC_DEALER_ACCESSORIES"
  BEFORE INSERT
  ON "ESC_DEALER_ACCESSORIES"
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

CREATE TRIGGER "TU_ESC_DEALER_ACCESSORIES"
  BEFORE UPDATE
  ON "ESC_DEALER_ACCESSORIES"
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



CREATE TABLE "DSC_DEALER_REFERENCE_VALUE"(
  "DEALER_REFERENCE_VALUE_ID" Number(38,0) NOT NULL,
  "DEALER_EVALUATION_GROUP_ID" Number(38,0) NOT NULL,
  "DEALER_ID" Number(38,0) NOT NULL,
  "NORMALIZED_REFERENCE_VALUE" Number(10,2) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_DEALER_RV_1" ON "DSC_DEALER_REFERENCE_VALUE" ("DEALER_REFERENCE_VALUE_ID")
/

ALTER TABLE "DSC_DEALER_REFERENCE_VALUE" ADD CONSTRAINT "PK_DSC_DEALER_RV" PRIMARY KEY ("DEALER_REFERENCE_VALUE_ID")
   USING INDEX "UIDX_DSC_DEALER_RV_1"
/

ALTER TABLE "DSC_DEALER_REFERENCE_VALUE" ADD CONSTRAINT "AK_DSC_DEALER_RV_1" UNIQUE ("DEALER_EVALUATION_GROUP_ID","DEALER_ID")
/

CREATE TRIGGER "TI_DSC_DEALER_REFERENCE_VALUE"
  BEFORE INSERT
  ON "DSC_DEALER_REFERENCE_VALUE"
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

CREATE TRIGGER "TU_DSC_DEALER_REFERENCE_VALUE"
  BEFORE UPDATE
  ON "DSC_DEALER_REFERENCE_VALUE"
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

CREATE INDEX "IDX_DSY_COMMUNITY_LH_1" ON "DSY_COMMUNITY_LOGIN_HISTORY" ("USER_ID") 
/
ALTER TABLE "DSY_COMMUNITY_LOGIN_HISTORY" ADD CONSTRAINT "REL_DSY_COMMUNITY_LH_1" FOREIGN KEY ("USER_ID") REFERENCES "DSY_USER" ("USER_ID")
/
CREATE INDEX "IDX_DSC_DE_GROUP_1" ON "DSC_DEALER_EVALUATION_GROUP" ("COMPETITION_ID") 
/
ALTER TABLE "DSC_DEALER_EVALUATION_GROUP" ADD CONSTRAINT "REL_DSC_DE_GROUP_1" FOREIGN KEY ("COMPETITION_ID") REFERENCES "DSC_DEALER_COMPETITION" ("COMPETITION_ID")
/
CREATE INDEX "IDX_DSC_DEALER_EVALUATION_1" ON "DSC_DEALER_EVALUATION" ("DEALER_EVALUATION_GROUP_ID") 
/
ALTER TABLE "DSC_DEALER_EVALUATION" ADD CONSTRAINT "REL_DSC_DEALER_EVALUATION_1" FOREIGN KEY ("DEALER_EVALUATION_GROUP_ID") REFERENCES "DSC_DEALER_EVALUATION_GROUP" ("DEALER_EVALUATION_GROUP_ID")
/
CREATE INDEX "IDX_DSC_DEALER_EVALUATION_2" ON "DSC_DEALER_EVALUATION" ("DEALER_ID") 
/
ALTER TABLE "DSC_DEALER_EVALUATION" ADD CONSTRAINT "REL_DSC_DEALER_EVALUATION_2" FOREIGN KEY ("DEALER_ID") REFERENCES "DSY_DEALER" ("DEALER_ID")
/
CREATE INDEX "IDX_DSC_DE_PERIOD_1" ON "DSC_DEALER_EVALUATION_PERIOD" ("COMPETITION_ID") 
/
ALTER TABLE "DSC_DEALER_EVALUATION_PERIOD" ADD CONSTRAINT "REL_DSC_DE_PERIOD_1" FOREIGN KEY ("COMPETITION_ID") REFERENCES "DSC_DEALER_COMPETITION" ("COMPETITION_ID")
/
CREATE INDEX "IDX_DSC_DEALER_EVALUATION_3" ON "DSC_DEALER_EVALUATION" ("DEALER_EVALUATION_PERIOD_ID") 
/
ALTER TABLE "DSC_DEALER_EVALUATION" ADD CONSTRAINT "REL_DSC_DEALER_EVALUATION_3" FOREIGN KEY ("DEALER_EVALUATION_PERIOD_ID") REFERENCES "DSC_DEALER_EVALUATION_PERIOD" ("DEALER_EVALUATION_PERIOD_ID")
/
CREATE INDEX "IDX_DSC_DEALER_RV_1" ON "DSC_DEALER_REFERENCE_VALUE" ("DEALER_EVALUATION_GROUP_ID") 
/
ALTER TABLE "DSC_DEALER_REFERENCE_VALUE" ADD CONSTRAINT "REL_DSC_DEALER_RV_1" FOREIGN KEY ("DEALER_EVALUATION_GROUP_ID") REFERENCES "DSC_DEALER_EVALUATION_GROUP" ("DEALER_EVALUATION_GROUP_ID")
/
CREATE INDEX "IDX_DSC_DEALER_RV_2" ON "DSC_DEALER_REFERENCE_VALUE" ("DEALER_ID") 
/
ALTER TABLE "DSC_DEALER_REFERENCE_VALUE" ADD CONSTRAINT "REL_DSC_DEALER_RV_2" FOREIGN KEY ("DEALER_ID") REFERENCES "DSY_DEALER" ("DEALER_ID")
/


