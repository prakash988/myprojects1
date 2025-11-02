/*
  Alter objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DPL_PS_VOLUME_VALUE_HISTORY" DROP CONSTRAINT "REL_DPL_PS_VV_HISTORY_1"
/
CREATE TABLE "DPL_PS_VOLUME_VALUE_HISTO_B0DC"(
  "PS_VOLUME_VALUE_HISTORY_ID" Number(38,0) NOT NULL,
  "PS_VOLUME_VALUE_ID" Number(38,0) NOT NULL,
  "VALUE_ORIGIN_TYPE" Char(1 ) NOT NULL,
  "VALUE_TYPE" Char(1 ) NOT NULL,
  "VALUE" Number(10,0),
  "SERIAL_MODEL_PORTION" Number(10,0),
  "SPECIAL_MODEL_PORTION" Number(10,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/
INSERT INTO "DPL_PS_VOLUME_VALUE_HISTO_B0DC" ("PS_VOLUME_VALUE_HISTORY_ID", "PS_VOLUME_VALUE_ID", "VALUE_ORIGIN_TYPE", "VALUE_TYPE", "VALUE", "CREATE_DATE", "CREATE_USER_ID", "CHANGE_DATE", "CHANGE_USER_ID") SELECT "PS_VOLUME_VALUE_HISTORY_ID", "PS_VOLUME_VALUE_ID", "VALUE_ORIGIN_TYPE", "VALUE_TYPE", "VALUE", "CREATE_DATE", "CREATE_USER_ID", "CHANGE_DATE", "CHANGE_USER_ID" FROM "DPL_PS_VOLUME_VALUE_HISTORY"
/



DROP TABLE "DPL_PS_VOLUME_VALUE_HISTORY"
/
ALTER TABLE "DPL_PS_VOLUME_VALUE_HISTO_B0DC" RENAME TO "DPL_PS_VOLUME_VALUE_HISTORY"
/


ALTER TABLE "DPL_PS_VOLUME_VALUE_HISTORY" ADD CONSTRAINT "PS_VOLUME_VALUE_HISTORY_CHECK" CHECK (((SERIAL_MODEL_PORTION is null) and 
 (SPECIAL_MODEL_PORTION is null)) or
((SERIAL_MODEL_PORTION is not null) and 
 (SPECIAL_MODEL_PORTION is null) and (SERIAL_MODEL_PORTION = VALUE)) or
((SERIAL_MODEL_PORTION is null) and 
 (SPECIAL_MODEL_PORTION is not null) and (SPECIAL_MODEL_PORTION = VALUE)) or
(SERIAL_MODEL_PORTION + SPECIAL_MODEL_PORTION = VALUE)
 )
/

ALTER TABLE "DPL_PS_VOLUME_VALUE_HISTORY" MODIFY ("VALUE_ORIGIN_TYPE" CHECK (VALUE_ORIGIN_TYPE in ('U', 'S', 'A', 'P', 'C')))
/

ALTER TABLE "DPL_PS_VOLUME_VALUE_HISTORY" MODIFY ("VALUE_TYPE" CHECK (VALUE_TYPE in ('I', 'C')))
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_VV_HISTORY_1" ON "DPL_PS_VOLUME_VALUE_HISTORY" ("PS_VOLUME_VALUE_HISTORY_ID")
/

ALTER TABLE "DPL_PS_VOLUME_VALUE_HISTORY" ADD CONSTRAINT "PK_DPL_PS_VV_HISTORY" PRIMARY KEY ("PS_VOLUME_VALUE_HISTORY_ID")
   USING INDEX "UIDX_DPL_PS_VV_HISTORY_1"
/

CREATE TRIGGER "TI_DPL_PS_VOLUME_VALUE_HISTORY"
  BEFORE INSERT
  ON "DPL_PS_VOLUME_VALUE_HISTORY"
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

CREATE TRIGGER "TU_DPL_PS_VOLUME_VALUE_HISTORY"
  BEFORE UPDATE
  ON "DPL_PS_VOLUME_VALUE_HISTORY"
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


CREATE INDEX "IDX_DPL_PS_VV_HISTORY_1" ON "DPL_PS_VOLUME_VALUE_HISTORY" ("PS_VOLUME_VALUE_ID") 
/
ALTER TABLE "DPL_PS_VOLUME_VALUE_HISTORY" ADD CONSTRAINT "REL_DPL_PS_VV_HISTORY_1" FOREIGN KEY ("PS_VOLUME_VALUE_ID") REFERENCES "DPL_PS_VOLUME_VALUE" ("PS_VOLUME_VALUE_ID")
/