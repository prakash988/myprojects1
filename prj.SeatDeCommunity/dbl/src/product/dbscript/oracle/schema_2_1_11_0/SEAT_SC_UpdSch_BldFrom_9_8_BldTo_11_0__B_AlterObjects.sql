/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/



ALTER TABLE "DSC_SALE_EVALUATION" add (
  "CANCELED" Number(1,0) NULL,
  "CANCEL_DESCRIPTION" NClob
)
/

ALTER TABLE "DSC_SALE_EVALUATION_GROUP" drop column "SALE_REGISTRATION_START_DATE";
/
ALTER TABLE "DSC_SALE_EVALUATION_GROUP" drop column "SALE_REGISTRATION_END_DATE";
/
ALTER TABLE "DSC_SALE_EVALUATION_GROUP" drop column "SELLING_START_DATE";
/
ALTER TABLE "DSC_SALE_EVALUATION_GROUP" drop column "SELLING_END_DATE";
/

ALTER TABLE "DSY_SALESMAN" add (
  "SALESMAN_STATUS" Char(1)
)
/

ALTER TABLE "DSC_SALE_REGISTRATION" add (
  "CANCEL_DESCRIPTION" NClob
)
/

ALTER TABLE "DSY_DEALER" add (
  "DISCTRICT_ID" Number(38,0)
)
/
ALTER TABLE "DSY_DEALER" drop column "REGION_CODE";
/
ALTER TABLE "DSY_DEALER" drop column "REGION_NAME";
/
ALTER TABLE "DSY_DEALER" drop column "DISTRICT_CODE";
/
ALTER TABLE "DSY_DEALER" drop column "DISTRICT_NAME";
/


CREATE SEQUENCE "S_DSY_REGION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSY_DISTRICT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_SALESMAN_PARTICIPATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_SALE_EVALUATION_PERIOD"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DSY_REGION"(
  "REGION_ID" Number(38,0) NOT NULL,
  "REGION_CODE" NVarchar2(20) NOT NULL,
  "REGION_NAME" NVarchar2(30) NOT NULL,
  "EXTERNAL_REGION_ID" Number(38,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_REGION_1" ON "DSY_REGION" ("REGION_ID")
/

CREATE UNIQUE INDEX "UIDX_DSY_REGION_2" ON "DSY_REGION" ("REGION_CODE")
/

CREATE UNIQUE INDEX "UIDX_DSY_REGION_3" ON "DSY_REGION" ("EXTERNAL_REGION_ID")
/

ALTER TABLE "DSY_REGION" ADD CONSTRAINT "PK_DSY_REGION" PRIMARY KEY ("REGION_ID")
   USING INDEX "UIDX_DSY_REGION_1"
/

ALTER TABLE "DSY_REGION" ADD CONSTRAINT "AK_DSY_REGION_1" UNIQUE ("REGION_CODE")
   USING INDEX "UIDX_DSY_REGION_2"
/

CREATE TRIGGER "TI_DSY_REGION"
  BEFORE INSERT
  ON "DSY_REGION"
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

CREATE TRIGGER "TU_DSY_REGION"
  BEFORE UPDATE
  ON "DSY_REGION"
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



CREATE TABLE "DSY_DISTRICT"(
  "DISCTRICT_ID" Number(38,0) NOT NULL,
  "REGION_ID" Number(38,0) NOT NULL,
  "DISTRICT_CODE" NVarchar2(20) NOT NULL,
  "DISTRICT_NAME" NVarchar2(30) NOT NULL,
  "EXTERNAL_DISTRICT_ID" Number(38,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_DISTRICT_1" ON "DSY_DISTRICT" ("DISCTRICT_ID")
/

CREATE UNIQUE INDEX "UIDX_DSY_DISTRICT_2" ON "DSY_DISTRICT" ("DISTRICT_CODE")
/

CREATE UNIQUE INDEX "UIDX_DSY_DISTRICT_3" ON "DSY_DISTRICT" ("EXTERNAL_DISTRICT_ID")
/

ALTER TABLE "DSY_DISTRICT" ADD CONSTRAINT "PK_DSY_DISTRICT" PRIMARY KEY ("DISCTRICT_ID")
   USING INDEX "UIDX_DSY_DISTRICT_1"
/

ALTER TABLE "DSY_DISTRICT" ADD CONSTRAINT "AK_DSY_DISTRICT_1" UNIQUE ("DISTRICT_CODE")
   USING INDEX "UIDX_DSY_DISTRICT_2"
/

CREATE TRIGGER "TI_DSY_DISTRICT"
  BEFORE INSERT
  ON "DSY_DISTRICT"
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

CREATE TRIGGER "TU_DSY_DISTRICT"
  BEFORE UPDATE
  ON "DSY_DISTRICT"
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



CREATE TABLE "DSC_SALESMAN_PARTICIPATION"(
  "SALESMAN_PARTICIPATION_ID" Number(38,0) NOT NULL,
  "COMPETITION_ID" Number(38,0) NOT NULL,
  "SALESMAN_ID" Number(38,0) NOT NULL,
  "CANCELED" Number(1,0) NOT NULL,
  "CANCEL_DESCRIPTION" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_SALESMAN_PARTICIP_1" ON "DSC_SALESMAN_PARTICIPATION" ("SALESMAN_PARTICIPATION_ID")
/

ALTER TABLE "DSC_SALESMAN_PARTICIPATION" ADD CONSTRAINT "PK_DSC_SALESMAN_PARTICIP" PRIMARY KEY ("SALESMAN_PARTICIPATION_ID")
   USING INDEX "UIDX_DSC_SALESMAN_PARTICIP_1"
/

ALTER TABLE "DSC_SALESMAN_PARTICIPATION" ADD CONSTRAINT "AK_DSC_SALESMAN_PARTICIP_1" UNIQUE ("COMPETITION_ID","SALESMAN_ID")
/

CREATE TRIGGER "TI_DSC_SALESMAN_PARTICIPATION"
  BEFORE INSERT
  ON "DSC_SALESMAN_PARTICIPATION"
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

CREATE TRIGGER "TU_DSC_SALESMAN_PARTICIPATION"
  BEFORE UPDATE
  ON "DSC_SALESMAN_PARTICIPATION"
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



CREATE TABLE "DSC_SALE_EVALUATION_PERIOD"(
  "SALE_EVALUATION_PERIOD_ID" Number(38,0) NOT NULL,
  "SALE_EVALUATION_GROUP_ID" Number(38,0) NOT NULL,
  "SALE_REGISTRATION_START_DATE" Date,
  "SALE_REGISTRATION_END_DATE" Date,
  "SELLING_START_DATE" Date,
  "SELLING_END_DATE" Date,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_SE_PERIOD_1" ON "DSC_SALE_EVALUATION_PERIOD" ("SALE_EVALUATION_PERIOD_ID")
/

ALTER TABLE "DSC_SALE_EVALUATION_PERIOD" ADD CONSTRAINT "PK_DSC_SE_PERIOD" PRIMARY KEY ("SALE_EVALUATION_PERIOD_ID")
   USING INDEX "UIDX_DSC_SE_PERIOD_1"
/

CREATE TRIGGER "TI_DSC_SALE_EVALUATION_PERIOD"
  BEFORE INSERT
  ON "DSC_SALE_EVALUATION_PERIOD"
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

CREATE TRIGGER "TU_DSC_SALE_EVALUATION_PERIOD"
  BEFORE UPDATE
  ON "DSC_SALE_EVALUATION_PERIOD"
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

CREATE INDEX "IDX_DSY_DISTRICT_1" ON "DSY_DISTRICT" ("REGION_ID") 
/
ALTER TABLE "DSY_DISTRICT" ADD CONSTRAINT "REL_DSY_DISTRICT_1" FOREIGN KEY ("REGION_ID") REFERENCES "DSY_REGION" ("REGION_ID")
/
CREATE INDEX "IDX_DSY_DEALER_2" ON "DSY_DEALER" ("DISCTRICT_ID") 
/
ALTER TABLE "DSY_DEALER" ADD CONSTRAINT "REL_DSY_DEALER_2" FOREIGN KEY ("DISCTRICT_ID") REFERENCES "DSY_DISTRICT" ("DISCTRICT_ID")
/
CREATE INDEX "IDX_DSC_SALESMAN_PARTICIP_1" ON "DSC_SALESMAN_PARTICIPATION" ("COMPETITION_ID") 
/
ALTER TABLE "DSC_SALESMAN_PARTICIPATION" ADD CONSTRAINT "REL_DSC_SALESMAN_PARTICIP_1" FOREIGN KEY ("COMPETITION_ID") REFERENCES "DSC_SALES_COMPETITION" ("COMPETITION_ID")
/
CREATE INDEX "IDX_DSC_SALESMAN_PARTICIP_2" ON "DSC_SALESMAN_PARTICIPATION" ("SALESMAN_ID") 
/
ALTER TABLE "DSC_SALESMAN_PARTICIPATION" ADD CONSTRAINT "REL_DSC_SALESMAN_PARTICIP_2" FOREIGN KEY ("SALESMAN_ID") REFERENCES "DSY_SALESMAN" ("SALESMAN_ID")
/
CREATE INDEX "IDX_DSC_SE_PERIOD_1" ON "DSC_SALE_EVALUATION_PERIOD" ("SALE_EVALUATION_GROUP_ID") 
/
ALTER TABLE "DSC_SALE_EVALUATION_PERIOD" ADD CONSTRAINT "REL_DSC_SE_PERIOD_1" FOREIGN KEY ("SALE_EVALUATION_GROUP_ID") REFERENCES "DSC_SALE_EVALUATION_GROUP" ("SALE_EVALUATION_GROUP_ID")
/


ALTER TABLE "DSY_DEALER" rename column DISCTRICT_ID to DISTRICT_ID;
/
ALTER TABLE "DSY_DISTRICT" rename column DISCTRICT_ID to DISTRICT_ID;
/



