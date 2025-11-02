/*
  This script generates new database objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE "S_DSC_COMPETITION_SHORTCUT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DSC_COMPETITION_SHORTCUT"(
  "COMPETITION_SHORTCUT_ID" Number(38,0) NOT NULL,
  "COMPETITION_ID" Number(38,0) NOT NULL,
  "COMPETITION_VIEW_TYPE" Char(1 ) NOT NULL
        CHECK (COMPETITION_VIEW_TYPE in ('I', 'R', 'S', 'T', 'M')),
  "COMPETITION_SHORTCUT_NAME" NVarchar2(50) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_CS_1" ON "DSC_COMPETITION_SHORTCUT" ("COMPETITION_SHORTCUT_ID")
/

ALTER TABLE "DSC_COMPETITION_SHORTCUT" ADD CONSTRAINT "PK_DSC_COMPETITION_SHORTCUT" PRIMARY KEY ("COMPETITION_SHORTCUT_ID")
   USING INDEX "UIDX_DSC_CS_1"
/

ALTER TABLE "DSC_COMPETITION_SHORTCUT" ADD CONSTRAINT "AK_DSC_COMPETITION_SHORTCUT_1" UNIQUE ("COMPETITION_ID","COMPETITION_VIEW_TYPE")
/

CREATE TRIGGER "TI_DSC_COMPETITION_SHORTCUT"
  BEFORE INSERT
  ON "DSC_COMPETITION_SHORTCUT"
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

CREATE TRIGGER "TU_DSC_COMPETITION_SHORTCUT"
  BEFORE UPDATE
  ON "DSC_COMPETITION_SHORTCUT"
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

CREATE INDEX "IDX_DSC_COMPETITION_SHORTCUT_1" ON "DSC_COMPETITION_SHORTCUT" ("COMPETITION_ID") 
/
ALTER TABLE "DSC_COMPETITION_SHORTCUT" ADD CONSTRAINT "REL_DSC_COMPETITION_SHORTCUT_1" FOREIGN KEY ("COMPETITION_ID") REFERENCES "DSC_COMPETITION" ("COMPETITION_ID")
/