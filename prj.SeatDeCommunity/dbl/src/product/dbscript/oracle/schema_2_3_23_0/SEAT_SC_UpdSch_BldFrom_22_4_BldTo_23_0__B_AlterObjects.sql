/*
  This script generates new database objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE "S_DSC_LOTTERY_SE_GROUP"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_LOTTERY_SALE_EVALUATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_EXTRA_LT_DEF"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_EXTRA_LT_EVALUATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_LOTTERY_EVALUATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_LOTTERY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_LOTTERY_PRIZE_CATEGORY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_LOTTERY_PRIZE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_LOTTERY_DRAW"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/



CREATE TABLE "DSC_LOTTERY"(
  "LOTTERY_ID" Number(38,0) NOT NULL,
  "LOTTERY_NAME" NVarchar2(50) NOT NULL,
  "LOTTERY_CODE" Varchar2(30 ) NOT NULL,
  "LOTTERY_TYPE" Char(1 ) NOT NULL
        CHECK (LOTTERY_TYPE in ('S')),
  "NO_PRIZE_COUNT" Number(10,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_LOTTERY_1" ON "DSC_LOTTERY" ("LOTTERY_ID")
/

ALTER TABLE "DSC_LOTTERY" ADD CONSTRAINT "PK_DSC_LOTTERY" PRIMARY KEY ("LOTTERY_ID")
   USING INDEX "UIDX_DSC_LOTTERY_1"
/

ALTER TABLE "DSC_LOTTERY" ADD CONSTRAINT "AK_DSC_LOTTERY_1" UNIQUE ("LOTTERY_CODE")
/

CREATE TRIGGER "TI_DSC_LOTTERY"
  BEFORE INSERT
  ON "DSC_LOTTERY"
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

CREATE TRIGGER "TU_DSC_LOTTERY"
  BEFORE UPDATE
  ON "DSC_LOTTERY"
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



CREATE TABLE "DSC_LOTTERY_SE_GROUP"(
  "LOTTERY_SE_GROUP_ID" Number(38,0) NOT NULL,
  "LOTTERY_ID" Number(38,0) NOT NULL,
  "SALE_EVALUATION_GROUP_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_LOTTERY_SE_GROUP_1" ON "DSC_LOTTERY_SE_GROUP" ("LOTTERY_SE_GROUP_ID")
/

ALTER TABLE "DSC_LOTTERY_SE_GROUP" ADD CONSTRAINT "PK_DSC_LOTTERY_SE_GROUP" PRIMARY KEY ("LOTTERY_SE_GROUP_ID")
   USING INDEX "UIDX_DSC_LOTTERY_SE_GROUP_1"
/

ALTER TABLE "DSC_LOTTERY_SE_GROUP" ADD CONSTRAINT "AK_DSC_LOTTERY_SE_GROUP_1" UNIQUE ("LOTTERY_ID","SALE_EVALUATION_GROUP_ID")
/

CREATE TRIGGER "TI_DSC_LOTTERY_SE_GROUP"
  BEFORE INSERT
  ON "DSC_LOTTERY_SE_GROUP"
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

CREATE TRIGGER "TU_DSC_LOTTERY_SE_GROUP"
  BEFORE UPDATE
  ON "DSC_LOTTERY_SE_GROUP"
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



CREATE TABLE "DSC_LOTTERY_SALE_EVALUATION"(
  "LOTTERY_SALE_EVALUATION_ID" Number(38,0) NOT NULL,
  "LOTTERY_SE_GROUP_ID" Number(38,0) NOT NULL,
  "SALE_EVALUATION_ID" Number(38,0) NOT NULL,
  "LOTTERY_TICKETS" Number(4,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_LOTTERY_SE_1" ON "DSC_LOTTERY_SALE_EVALUATION" ("LOTTERY_SALE_EVALUATION_ID")
/

ALTER TABLE "DSC_LOTTERY_SALE_EVALUATION" ADD CONSTRAINT "PK_DSC_LOTTERY_SE" PRIMARY KEY ("LOTTERY_SALE_EVALUATION_ID")
   USING INDEX "UIDX_DSC_LOTTERY_SE_1"
/

ALTER TABLE "DSC_LOTTERY_SALE_EVALUATION" ADD CONSTRAINT "AK_DSC_LOTTERY_SE_1" UNIQUE ("LOTTERY_SE_GROUP_ID","SALE_EVALUATION_ID")
/

CREATE TRIGGER "TI_DSC_LOTTERY_SALE_EVALUATION"
  BEFORE INSERT
  ON "DSC_LOTTERY_SALE_EVALUATION"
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

CREATE TRIGGER "TU_DSC_LOTTERY_SALE_EVALUATION"
  BEFORE UPDATE
  ON "DSC_LOTTERY_SALE_EVALUATION"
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



CREATE TABLE "DSC_EXTRA_LT_DEF"(
  "EXTRA_LT_DEF_ID" Number(38,0) NOT NULL,
  "LOTTERY_SE_GROUP_ID" Number(38,0) NOT NULL,
  "EXTRA_LOTTERY_TICKET_TYPE" Char(1 ) NOT NULL
        CHECK (EXTRA_LOTTERY_TICKET_TYPE in ('R', 'C')),
  "LOTTERY_TICKETS" Number(4,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_EXTRA_LT_DEF_1" ON "DSC_EXTRA_LT_DEF" ("EXTRA_LT_DEF_ID")
/

ALTER TABLE "DSC_EXTRA_LT_DEF" ADD CONSTRAINT "PK_DSC_EXTRA_LT_DEF" PRIMARY KEY ("EXTRA_LT_DEF_ID")
   USING INDEX "UIDX_DSC_EXTRA_LT_DEF_1"
/

CREATE TRIGGER "TI_DSC_EXTRA_LT_DEF"
  BEFORE INSERT
  ON "DSC_EXTRA_LT_DEF"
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

CREATE TRIGGER "TU_DSC_EXTRA_LT_DEF"
  BEFORE UPDATE
  ON "DSC_EXTRA_LT_DEF"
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



CREATE TABLE "DSC_EXTRA_LT_EVALUATION"(
  "EXTRA_LT_EVALUATION_ID" Number(38,0) NOT NULL,
  "EXTRA_LT_DEF_ID" Number(38,0) NOT NULL,
  "SALESMAN_ID" Number(38,0) NOT NULL,
  "LOTTERY_TICKETS" Number(4,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_EXTRA_LT_EVALUATION_1" ON "DSC_EXTRA_LT_EVALUATION" ("EXTRA_LT_EVALUATION_ID")
/

ALTER TABLE "DSC_EXTRA_LT_EVALUATION" ADD CONSTRAINT "PK_DSC_EXTRA_LT_EVALUATION" PRIMARY KEY ("EXTRA_LT_EVALUATION_ID")
   USING INDEX "UIDX_DSC_EXTRA_LT_EVALUATION_1"
/

CREATE TRIGGER "TI_DSC_EXTRA_LT_EVALUATION"
  BEFORE INSERT
  ON "DSC_EXTRA_LT_EVALUATION"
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

CREATE TRIGGER "TU_DSC_EXTRA_LT_EVALUATION"
  BEFORE UPDATE
  ON "DSC_EXTRA_LT_EVALUATION"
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



CREATE TABLE "DSC_EXTRA_RANKING_LT_DEF"(
  "EXTRA_LT_DEF_ID" Number(38,0) NOT NULL,
  "TOP_SALESMEN_COUNT" Number(2,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_EXTRA_R_LT_DEF_1" ON "DSC_EXTRA_RANKING_LT_DEF" ("EXTRA_LT_DEF_ID")
/

ALTER TABLE "DSC_EXTRA_RANKING_LT_DEF" ADD CONSTRAINT "PK_DSC_EXTRA_RANKING_LT_DEF" PRIMARY KEY ("EXTRA_LT_DEF_ID")
   USING INDEX "UIDX_DSC_EXTRA_R_LT_DEF_1"
/

CREATE TRIGGER "TI_DSC_EXTRA_RANKING_LT_DEF"
  BEFORE INSERT
  ON "DSC_EXTRA_RANKING_LT_DEF"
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

CREATE TRIGGER "TU_DSC_EXTRA_RANKING_LT_DEF"
  BEFORE UPDATE
  ON "DSC_EXTRA_RANKING_LT_DEF"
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



CREATE TABLE "DSC_EXTRA_CUSTOM_LT_DEF"(
  "EXTRA_LT_DEF_ID" Number(38,0) NOT NULL,
  "CUSTOM_EXTRA_LT_CODE" Varchar2(30 ) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_EXTRA_CUSTOM_LT_DEF_1" ON "DSC_EXTRA_CUSTOM_LT_DEF" ("EXTRA_LT_DEF_ID")
/

ALTER TABLE "DSC_EXTRA_CUSTOM_LT_DEF" ADD CONSTRAINT "PK_DSC_EXTRA_CUSTOM_LT_DEF" PRIMARY KEY ("EXTRA_LT_DEF_ID")
   USING INDEX "UIDX_DSC_EXTRA_CUSTOM_LT_DEF_1"
/

ALTER TABLE "DSC_EXTRA_CUSTOM_LT_DEF" ADD CONSTRAINT "AK_DSC_EXTRA_CUSTOM_LT_DEF_1" UNIQUE ("CUSTOM_EXTRA_LT_CODE")
/

CREATE TRIGGER "TI_DSC_EXTRA_CUSTOM_LT_DEF"
  BEFORE INSERT
  ON "DSC_EXTRA_CUSTOM_LT_DEF"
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

CREATE TRIGGER "TU_DSC_EXTRA_CUSTOM_LT_DEF"
  BEFORE UPDATE
  ON "DSC_EXTRA_CUSTOM_LT_DEF"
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



CREATE TABLE "DSC_LOTTERY_EVALUATION"(
  "LOTTERY_EVALUATION_ID" Number(38,0) NOT NULL,
  "LOTTERY_SE_GROUP_ID" Number(38,0) NOT NULL,
  "SALESMAN_ID" Number(38,0) NOT NULL,
  "LOTTERY_TICKETS" Number(4,0),
  "EXTRA_LOTTERY_TICKETS" Number(4,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_LOTTERY_EVALUATION_1" ON "DSC_LOTTERY_EVALUATION" ("LOTTERY_EVALUATION_ID")
/

ALTER TABLE "DSC_LOTTERY_EVALUATION" ADD CONSTRAINT "PK_DSC_LOTTERY_EVALUATION" PRIMARY KEY ("LOTTERY_EVALUATION_ID")
   USING INDEX "UIDX_DSC_LOTTERY_EVALUATION_1"
/

ALTER TABLE "DSC_LOTTERY_EVALUATION" ADD CONSTRAINT "AK_DSC_LOTTERY_EVALUATION_1" UNIQUE ("LOTTERY_SE_GROUP_ID","SALESMAN_ID")
/

CREATE TRIGGER "TI_DSC_LOTTERY_EVALUATION"
  BEFORE INSERT
  ON "DSC_LOTTERY_EVALUATION"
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

CREATE TRIGGER "TU_DSC_LOTTERY_EVALUATION"
  BEFORE UPDATE
  ON "DSC_LOTTERY_EVALUATION"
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



CREATE TABLE "DSC_LOTTERY_PRIZE_CATEGORY"(
  "LOTTERY_PRIZE_CATEGORY_ID" Number(38,0) NOT NULL,
  "LOTTERY_ID" Number(38,0) NOT NULL,
  "PRIZE_CATEGORY_NAME" NVarchar2(50) NOT NULL,
  "PRIZE_CATEGORY_CODE" Varchar2(30 ) NOT NULL,
  "PRIZE_TOTAL_COUNT" Number(10,0) NOT NULL,
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_LP_CATEGORY_1" ON "DSC_LOTTERY_PRIZE_CATEGORY" ("LOTTERY_PRIZE_CATEGORY_ID")
/

ALTER TABLE "DSC_LOTTERY_PRIZE_CATEGORY" ADD CONSTRAINT "PK_DSC_LOTTERY_PRIZE_CATEGORY" PRIMARY KEY ("LOTTERY_PRIZE_CATEGORY_ID")
   USING INDEX "UIDX_DSC_LP_CATEGORY_1"
/

ALTER TABLE "DSC_LOTTERY_PRIZE_CATEGORY" ADD CONSTRAINT "AK_DSC_LP_CATEGORY_1" UNIQUE ("LOTTERY_ID","PRIZE_CATEGORY_CODE")
/

ALTER TABLE "DSC_LOTTERY_PRIZE_CATEGORY" ADD CONSTRAINT "AK_DSC_LP_CATEGORY_2" UNIQUE ("LOTTERY_ID","SORT_ORDER")
/

CREATE TRIGGER "TI_DSC_LOTTERY_PRIZE_CATEGORY"
  BEFORE INSERT
  ON "DSC_LOTTERY_PRIZE_CATEGORY"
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

CREATE TRIGGER "TU_DSC_LOTTERY_PRIZE_CATEGORY"
  BEFORE UPDATE
  ON "DSC_LOTTERY_PRIZE_CATEGORY"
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



CREATE TABLE "DSC_LOTTERY_PRIZE"(
  "LOTTERY_PRIZE_ID" Number(38,0) NOT NULL,
  "LOTTERY_PRIZE_CATEGORY_ID" Number(38,0) NOT NULL,
  "PRIZE_NAME" NVarchar2(50) NOT NULL,
  "PRIZE_CODE" Varchar2(30 ) NOT NULL,
  "PRIZE_COUNT" Number(10,0),
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_LOTTERY_PRIZE_1" ON "DSC_LOTTERY_PRIZE" ("LOTTERY_PRIZE_ID")
/

ALTER TABLE "DSC_LOTTERY_PRIZE" ADD CONSTRAINT "PK_DSC_LOTTERY_PRIZE" PRIMARY KEY ("LOTTERY_PRIZE_ID")
   USING INDEX "UIDX_DSC_LOTTERY_PRIZE_1"
/

ALTER TABLE "DSC_LOTTERY_PRIZE" ADD CONSTRAINT "AK_DSC_LOTTERY_PRIZE_1" UNIQUE ("LOTTERY_PRIZE_CATEGORY_ID","PRIZE_CODE")
/

ALTER TABLE "DSC_LOTTERY_PRIZE" ADD CONSTRAINT "AK_DSC_LOTTERY_PRIZE_2" UNIQUE ("LOTTERY_PRIZE_CATEGORY_ID","SORT_ORDER")
/

CREATE TRIGGER "TI_DSC_LOTTERY_PRIZE"
  BEFORE INSERT
  ON "DSC_LOTTERY_PRIZE"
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

CREATE TRIGGER "TU_DSC_LOTTERY_PRIZE"
  BEFORE UPDATE
  ON "DSC_LOTTERY_PRIZE"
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



CREATE TABLE "DSC_LOTTERY_DRAW"(
  "LOTTERY_DRAW_ID" Number(38,0) NOT NULL,
  "LOTTERY_ID" Number(38,0) NOT NULL,
  "LOTTERY_PRIZE_CATEGORY_ID" Number(38,0),
  "LOTTERY_PRIZE_ID" Number(38,0),
  "NO_PRIZE" Number(1,0) NOT NULL,
  "IS_DRAWN" Number(1,0) NOT NULL,
  "DRAW_DATE" Date,
  "SALESMAN_ID" Number(38,0),
  "USED_LOTTERY_TICKETS" Number(4,0),
  "EXTRA_LOTTERY_TICKETS" Number(1,0),
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0),
  CONSTRAINT "CHECK_DSC_LOTTERY_DRAW_1" CHECK ((NO_PRIZE = 1 and LOTTERY_PRIZE_CATEGORY_ID is null and LOTTERY_PRIZE_ID is null) or
(NO_PRIZE = 0 and (LOTTERY_PRIZE_CATEGORY_ID is not null or LOTTERY_PRIZE_ID is not null)) ),
  CONSTRAINT "CHECK_DSC_LOTTERY_DRAW_2" CHECK ((IS_DRAWN = 0 and DRAW_DATE is null and SALESMAN_ID is null and
 USED_LOTTERY_TICKETS is null and EXTRA_LOTTERY_TICKETS is null) 
or
(IS_DRAWN = 1 and DRAW_DATE is not null and SALESMAN_ID is not null and
 USED_LOTTERY_TICKETS is not null and EXTRA_LOTTERY_TICKETS is not null)  )
)
/

CREATE UNIQUE INDEX "UIDX_DSC_LOTTERY_DRAW_1" ON "DSC_LOTTERY_DRAW" ("LOTTERY_DRAW_ID")
/

ALTER TABLE "DSC_LOTTERY_DRAW" ADD CONSTRAINT "PK_DSC_LOTTERY_DRAW" PRIMARY KEY ("LOTTERY_DRAW_ID")
   USING INDEX "UIDX_DSC_LOTTERY_DRAW_1"
/

ALTER TABLE "DSC_LOTTERY_DRAW" ADD CONSTRAINT "AK_DSC_LOTTERY_DRAW_1" UNIQUE ("LOTTERY_ID","SORT_ORDER")
/

CREATE TRIGGER "TI_DSC_LOTTERY_DRAW"
  BEFORE INSERT
  ON "DSC_LOTTERY_DRAW"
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

CREATE TRIGGER "TU_DSC_LOTTERY_DRAW"
  BEFORE UPDATE
  ON "DSC_LOTTERY_DRAW"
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

CREATE INDEX "IDX_DSC_LOTTERY_SE_GROUP_1" ON "DSC_LOTTERY_SE_GROUP" ("LOTTERY_ID") 
/
ALTER TABLE "DSC_LOTTERY_SE_GROUP" ADD CONSTRAINT "REL_DSC_LOTTERY_SE_GROUP_1" FOREIGN KEY ("LOTTERY_ID") REFERENCES "DSC_LOTTERY" ("LOTTERY_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_SE_GROUP_2" ON "DSC_LOTTERY_SE_GROUP" ("SALE_EVALUATION_GROUP_ID") 
/
ALTER TABLE "DSC_LOTTERY_SE_GROUP" ADD CONSTRAINT "REL_DSC_LOTTERY_SE_GROUP_2" FOREIGN KEY ("SALE_EVALUATION_GROUP_ID") REFERENCES "DSC_SALE_EVALUATION_GROUP" ("SALE_EVALUATION_GROUP_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_SE_1" ON "DSC_LOTTERY_SALE_EVALUATION" ("LOTTERY_SE_GROUP_ID") 
/
ALTER TABLE "DSC_LOTTERY_SALE_EVALUATION" ADD CONSTRAINT "REL_DSC_LOTTERY_SE_1" FOREIGN KEY ("LOTTERY_SE_GROUP_ID") REFERENCES "DSC_LOTTERY_SE_GROUP" ("LOTTERY_SE_GROUP_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_SE_2" ON "DSC_LOTTERY_SALE_EVALUATION" ("SALE_EVALUATION_ID") 
/
ALTER TABLE "DSC_LOTTERY_SALE_EVALUATION" ADD CONSTRAINT "REL_DSC_LOTTERY_SE_2" FOREIGN KEY ("SALE_EVALUATION_ID") REFERENCES "DSC_SALE_EVALUATION" ("SALE_EVALUATION_ID")
/
CREATE INDEX "IDX_DSC_EXTRA_LT_DEF_1" ON "DSC_EXTRA_LT_DEF" ("LOTTERY_SE_GROUP_ID") 
/
ALTER TABLE "DSC_EXTRA_LT_DEF" ADD CONSTRAINT "REL_DSC_EXTRA_LT_DEF_1" FOREIGN KEY ("LOTTERY_SE_GROUP_ID") REFERENCES "DSC_LOTTERY_SE_GROUP" ("LOTTERY_SE_GROUP_ID")
/
CREATE INDEX "IDX_DSC_EXTRA_LT_EVALUATION_1" ON "DSC_EXTRA_LT_EVALUATION" ("EXTRA_LT_DEF_ID") 
/
ALTER TABLE "DSC_EXTRA_LT_EVALUATION" ADD CONSTRAINT "REL_DSC_EXTRA_LT_EVALUATION_1" FOREIGN KEY ("EXTRA_LT_DEF_ID") REFERENCES "DSC_EXTRA_LT_DEF" ("EXTRA_LT_DEF_ID")
/
CREATE INDEX "IDX_DSC_EXTRA_LT_EVALUATION_2" ON "DSC_EXTRA_LT_EVALUATION" ("SALESMAN_ID") 
/
ALTER TABLE "DSC_EXTRA_LT_EVALUATION" ADD CONSTRAINT "REL_DSC_EXTRA_LT_EVALUATION_2" FOREIGN KEY ("SALESMAN_ID") REFERENCES "DSY_SALESMAN" ("SALESMAN_ID")
/
ALTER TABLE "DSC_EXTRA_RANKING_LT_DEF" ADD CONSTRAINT "REL_DSC_EXTRA_RANKING_LT_DEF_1" FOREIGN KEY ("EXTRA_LT_DEF_ID") REFERENCES "DSC_EXTRA_LT_DEF" ("EXTRA_LT_DEF_ID")
/
ALTER TABLE "DSC_EXTRA_CUSTOM_LT_DEF" ADD CONSTRAINT "REL_DSC_EXTRA_CUSTOM_LT_DEF_1" FOREIGN KEY ("EXTRA_LT_DEF_ID") REFERENCES "DSC_EXTRA_LT_DEF" ("EXTRA_LT_DEF_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_EVALUATION_1" ON "DSC_LOTTERY_EVALUATION" ("LOTTERY_SE_GROUP_ID") 
/
ALTER TABLE "DSC_LOTTERY_EVALUATION" ADD CONSTRAINT "REL_DSC_LOTTERY_EVALUATION_1" FOREIGN KEY ("LOTTERY_SE_GROUP_ID") REFERENCES "DSC_LOTTERY_SE_GROUP" ("LOTTERY_SE_GROUP_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_EVALUATION_2" ON "DSC_LOTTERY_EVALUATION" ("SALESMAN_ID") 
/
ALTER TABLE "DSC_LOTTERY_EVALUATION" ADD CONSTRAINT "REL_DSC_LOTTERY_EVALUATION_2" FOREIGN KEY ("SALESMAN_ID") REFERENCES "DSY_SALESMAN" ("SALESMAN_ID")
/
CREATE INDEX "IDX_DSC_LP_CATEGORY_1" ON "DSC_LOTTERY_PRIZE_CATEGORY" ("LOTTERY_ID") 
/
ALTER TABLE "DSC_LOTTERY_PRIZE_CATEGORY" ADD CONSTRAINT "REL_DSC_LP_CATEGORY_1" FOREIGN KEY ("LOTTERY_ID") REFERENCES "DSC_LOTTERY" ("LOTTERY_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_PRIZE_1" ON "DSC_LOTTERY_PRIZE" ("LOTTERY_PRIZE_CATEGORY_ID") 
/
ALTER TABLE "DSC_LOTTERY_PRIZE" ADD CONSTRAINT "REL_DSC_LOTTERY_PRIZE_1" FOREIGN KEY ("LOTTERY_PRIZE_CATEGORY_ID") REFERENCES "DSC_LOTTERY_PRIZE_CATEGORY" ("LOTTERY_PRIZE_CATEGORY_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_DRAW_1" ON "DSC_LOTTERY_DRAW" ("LOTTERY_ID") 
/
ALTER TABLE "DSC_LOTTERY_DRAW" ADD CONSTRAINT "REL_DSC_LOTTERY_DRAW_1" FOREIGN KEY ("LOTTERY_ID") REFERENCES "DSC_LOTTERY" ("LOTTERY_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_DRAW_2" ON "DSC_LOTTERY_DRAW" ("LOTTERY_PRIZE_CATEGORY_ID") 
/
ALTER TABLE "DSC_LOTTERY_DRAW" ADD CONSTRAINT "REL_DSC_LOTTERY_DRAW_2" FOREIGN KEY ("LOTTERY_PRIZE_CATEGORY_ID") REFERENCES "DSC_LOTTERY_PRIZE_CATEGORY" ("LOTTERY_PRIZE_CATEGORY_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_DRAW_3" ON "DSC_LOTTERY_DRAW" ("LOTTERY_PRIZE_ID") 
/
ALTER TABLE "DSC_LOTTERY_DRAW" ADD CONSTRAINT "REL_DSC_LOTTERY_DRAW_3" FOREIGN KEY ("LOTTERY_PRIZE_ID") REFERENCES "DSC_LOTTERY_PRIZE" ("LOTTERY_PRIZE_ID")
/
CREATE INDEX "IDX_DSC_LOTTERY_DRAW_4" ON "DSC_LOTTERY_DRAW" ("SALESMAN_ID") 
/
ALTER TABLE "DSC_LOTTERY_DRAW" ADD CONSTRAINT "REL_DSC_LOTTERY_DRAW_4" FOREIGN KEY ("SALESMAN_ID") REFERENCES "DSY_SALESMAN" ("SALESMAN_ID")
/

ALTER TABLE "DSC_SALE_EVALUATION" MODIFY ("LOTTERY_TICKETS" Number(4,0))
/

ALTER TABLE "DSC_TROPHY_SALE_EVALUATION" MODIFY ("LOTTERY_TICKETS" Number(4,0))
/

ALTER TABLE "DSC_TROPHY_EVALUATION" MODIFY ("LOTTERY_TICKETS" Number(4,0))
/