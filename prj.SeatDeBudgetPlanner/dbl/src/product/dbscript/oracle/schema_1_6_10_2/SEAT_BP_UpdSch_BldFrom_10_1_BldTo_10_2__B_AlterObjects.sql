/*
  Alter objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE "S_DPL_VPS_DWH_TRANSMISSION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DPL_VPS_DWH_TRANSMISSION"(
  "VPS_DWH_TRANSMISSION_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "IS_TRANSMITTED" Number(1,0) NOT NULL,
  "DWH_TRANSMISSION_DATE" Timestamp(3) NOT NULL,
  "DWH_TRANSMISSION_USER_ID" Number(38,0) NOT NULL,
  "DWH_TRANSMISSION_END_DATE" Timestamp(3),
  "DWH_TRANSMISSION_END_USER_ID" Number(38,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_VPS_DWH_TRANS_1" ON "DPL_VPS_DWH_TRANSMISSION" ("VPS_DWH_TRANSMISSION_ID")
/

ALTER TABLE "DPL_VPS_DWH_TRANSMISSION" ADD CONSTRAINT "PK_DPL_VPS_DWH_TRANSMISSION" PRIMARY KEY ("VPS_DWH_TRANSMISSION_ID")
   USING INDEX "UIDX_DPL_VPS_DWH_TRANS_1"
/

CREATE TRIGGER "TI_DPL_VPS_DWH_TRANSMISSION"
  BEFORE INSERT
  ON "DPL_VPS_DWH_TRANSMISSION"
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

CREATE TRIGGER "TU_DPL_VPS_DWH_TRANSMISSION"
  BEFORE UPDATE
  ON "DPL_VPS_DWH_TRANSMISSION"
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




ALTER TABLE "DPL_VOLUME_PLANNING_SHEET" add (
  "LAST_DWH_TRANSMISSION_ID" Number(38,0)
)
/



CREATE INDEX "IDX_DPL_VPS_DWH_TRANS_1" ON "DPL_VPS_DWH_TRANSMISSION" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_VPS_DWH_TRANSMISSION" ADD CONSTRAINT "REL_DPL_VPS_DWH_TRANS_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_VOLUME_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_VPS_DWH_TRANS_2" ON "DPL_VPS_DWH_TRANSMISSION" ("DWH_TRANSMISSION_USER_ID") 
/
ALTER TABLE "DPL_VPS_DWH_TRANSMISSION" ADD CONSTRAINT "REL_DPL_VPS_DWH_TRANS_2" FOREIGN KEY ("DWH_TRANSMISSION_USER_ID") REFERENCES "DSY_USER" ("USER_ID")
/
CREATE INDEX "IDX_DPL_VPS_DWH_TRANS_3" ON "DPL_VPS_DWH_TRANSMISSION" ("DWH_TRANSMISSION_END_USER_ID") 
/
ALTER TABLE "DPL_VPS_DWH_TRANSMISSION" ADD CONSTRAINT "REL_DPL_VPS_DWH_TRANS_3" FOREIGN KEY ("DWH_TRANSMISSION_END_USER_ID") REFERENCES "DSY_USER" ("USER_ID")
/
CREATE INDEX "IDX_DPL_V_PS_1" ON "DPL_VOLUME_PLANNING_SHEET" ("LAST_DWH_TRANSMISSION_ID") 
/
ALTER TABLE "DPL_VOLUME_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_V_PS_2" FOREIGN KEY ("LAST_DWH_TRANSMISSION_ID") REFERENCES "DPL_VPS_DWH_TRANSMISSION" ("VPS_DWH_TRANSMISSION_ID")
/


