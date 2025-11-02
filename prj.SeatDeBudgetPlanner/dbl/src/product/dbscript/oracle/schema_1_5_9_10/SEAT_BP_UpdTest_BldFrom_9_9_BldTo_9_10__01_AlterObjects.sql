/*
  Alter objects for test and development environment

  (c) 2012 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE "S_TPL_GS_ATTACHMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_TPL_GS_AD_ATTACHMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE TABLE "TPL_GS_ATTACHMENT"(
  "GS_ATTACHMENT_ID" Number(38,0) NOT NULL,
  "ATTACHMENT_NAME" NVarchar2(100),
  "ATTACHMENT_FILENAME" NVarchar2(512),
  "ATTACHMENT_COMMENT" NClob,
  "ATTACHMENT_DATA" Blob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_TPL_GS_ATTACHMENT_1" ON "TPL_GS_ATTACHMENT" ("GS_ATTACHMENT_ID")
/

ALTER TABLE "TPL_GS_ATTACHMENT" ADD CONSTRAINT "PK_TPL_GS_ATTACHMENT" PRIMARY KEY ("GS_ATTACHMENT_ID")
   USING INDEX "UIDX_TPL_GS_ATTACHMENT_1"
/

CREATE TRIGGER "TI_TPL_GS_ATTACHMENT"
  BEFORE INSERT
  ON "TPL_GS_ATTACHMENT"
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

CREATE TRIGGER "TU_TPL_GS_ATTACHMENT"
  BEFORE UPDATE
  ON "TPL_GS_ATTACHMENT"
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



CREATE TABLE "TPL_GS_AD_ATTACHMENT"(
  "GS_AD_ATTACHMENT_ID" Number(38,0) NOT NULL,
  "GS_ACTION_DEF_ID" Number(38,0) NOT NULL,
  "GS_ATTACHMENT_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_TPL_GS_AD_ATTACHMENT_1" ON "TPL_GS_AD_ATTACHMENT" ("GS_AD_ATTACHMENT_ID")
/

ALTER TABLE "TPL_GS_AD_ATTACHMENT" ADD CONSTRAINT "PK_TPL_GS_AD_ATTACHMENT" PRIMARY KEY ("GS_AD_ATTACHMENT_ID")
   USING INDEX "UIDX_TPL_GS_AD_ATTACHMENT_1"
/

CREATE TRIGGER "TI_TPL_GS_AD_ATTACHMENT"
  BEFORE INSERT
  ON "TPL_GS_AD_ATTACHMENT"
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

CREATE TRIGGER "TU_TPL_GS_AD_ATTACHMENT"
  BEFORE UPDATE
  ON "TPL_GS_AD_ATTACHMENT"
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

CREATE INDEX "IDX_TPL_GS_AD_ATTACHMENT_1" ON "TPL_GS_AD_ATTACHMENT" ("GS_ACTION_DEF_ID") 
/
ALTER TABLE "TPL_GS_AD_ATTACHMENT" ADD CONSTRAINT "REL_TPL_GS_AD_ATTACHMENT_1" FOREIGN KEY ("GS_ACTION_DEF_ID") REFERENCES "TPL_GS_ACTION_DEF" ("GS_ACTION_DEF_ID")
/
CREATE INDEX "IDX_TPL_GS_AD_ATTACHMENT_2" ON "TPL_GS_AD_ATTACHMENT" ("GS_ATTACHMENT_ID") 
/
ALTER TABLE "TPL_GS_AD_ATTACHMENT" ADD CONSTRAINT "REL_TPL_GS_AD_ATTACHMENT_2" FOREIGN KEY ("GS_ATTACHMENT_ID") REFERENCES "TPL_GS_ATTACHMENT" ("GS_ATTACHMENT_ID")
/


CREATE or replace VIEW "V_ESR_GS_ATTACHMENT"
  (GS_ATTACHMENT_ID,   
ATTACHMENT_NAME,
ATTACHMENT_FILENAME,
ATTACHMENT_COMMENT,
ATTACHMENT_DATA)
 AS
  select
  GS_ATTACHMENT_ID,   
  ATTACHMENT_NAME,
  ATTACHMENT_FILENAME,
  ATTACHMENT_COMMENT,
  ATTACHMENT_DATA
from TPL_GS_ATTACHMENT
/

CREATE or replace VIEW "V_ESR_GS_AD_ATTACHMENT"
  (GS_AD_ATTACHMENT_ID,   
GS_ACTION_DEF_ID,   
GS_ATTACHMENT_ID)
 AS
  select
  GS_AD_ATTACHMENT_ID,   
  GS_ACTION_DEF_ID,   
  GS_ATTACHMENT_ID   
from TPL_GS_AD_ATTACHMENT
/

