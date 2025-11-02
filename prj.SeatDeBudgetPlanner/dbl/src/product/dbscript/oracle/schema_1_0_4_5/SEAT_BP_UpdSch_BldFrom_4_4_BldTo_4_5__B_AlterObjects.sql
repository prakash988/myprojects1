/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

CREATE SEQUENCE "S_DPL_PS_USER_RELATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DPL_PS_USER_RELATION"(
  "PS_USER_RELATION_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "USER_ID" Number(38,0) NOT NULL,
  "IS_FAVOURITE" Number(1,0) NOT NULL,
  "IS_LAST_VISITED" Number(1,0) NOT NULL,
  "LAST_VISIT_DATE" Timestamp(3),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_USER_REL_1" ON "DPL_PS_USER_RELATION" ("PS_USER_RELATION_ID")
/

ALTER TABLE "DPL_PS_USER_RELATION" ADD CONSTRAINT "PK_DPL_PS_USER_REL" PRIMARY KEY ("PS_USER_RELATION_ID")
   USING INDEX "UIDX_DPL_PS_USER_REL_1"
/

ALTER TABLE "DPL_PS_USER_RELATION" ADD CONSTRAINT "AK_DPL_PS_USER_REL_1" UNIQUE ("PLANNING_SHEET_ID","USER_ID")
/

CREATE TRIGGER "TI_DPL_PS_USER_RELATION"
  BEFORE INSERT
  ON "DPL_PS_USER_RELATION"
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

CREATE TRIGGER "TU_DPL_PS_USER_RELATION"
  BEFORE UPDATE
  ON "DPL_PS_USER_RELATION"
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

CREATE INDEX "IDX_DPL_PS_USER_REL_1" ON "DPL_PS_USER_RELATION" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PS_USER_RELATION" ADD CONSTRAINT "REL_DPL_PS_USER_REL_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_PS_USER_REL_2" ON "DPL_PS_USER_RELATION" ("USER_ID") 
/
ALTER TABLE "DPL_PS_USER_RELATION" ADD CONSTRAINT "REL_DPL_PS_USER_REL_2" FOREIGN KEY ("USER_ID") REFERENCES "DSY_USER" ("USER_ID")
/



