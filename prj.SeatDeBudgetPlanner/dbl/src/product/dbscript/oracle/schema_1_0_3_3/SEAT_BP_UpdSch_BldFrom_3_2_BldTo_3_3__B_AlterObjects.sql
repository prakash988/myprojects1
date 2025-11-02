/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

ALTER TABLE "DPL_SS_ASSISTENT_TOTAL_ITEM" add (
  "UPE_COMMENT" NClob
);

ALTER TABLE "DPL_SS_ASSISTENT_TOTAL_ITEM" drop (
  VERIFIED
);

ALTER TABLE "DPL_SS_ASSISTENT_ACTION_ITEM" add (
  "LAST_SS_AA_ITEM_HISTORY_ID" Number(38,0),
  "UPE_COMMENT" NClob,
  "VOLUME_VALUE_RATE" Number(10,2),
  "PLANNED_PRICE_PER_CAR_RATE" Number(10,2),
  "APPLICATION_WARNING" Number(1,0)
)
/


CREATE SEQUENCE "S_DPL_SS_AA_ITEM_HISTORY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE TABLE "DPL_SS_AA_ITEM_HISTORY"(
  "SS_AA_ITEM_HISTORY_ID" Number(38,0) NOT NULL,
  "SS_ASSISTENT_ACTION_ITEM_ID" Number(38,0) NOT NULL,
  "UPE" Number(10,2),
  "UPE_COMMENT" NClob,
  "VOLUME_VALUE" Number(10,0),
  "VOLUME_VALUE_RATE" Number(10,2),
  "PLANNED_VOLUME_VALUE" Number(10,0),
  "PLANNED_PRICE_PER_CAR_RATE" Number(10,2),
  "PLANNED_PRICE_PER_CAR" Number(10,2),
  "PAYED_APPLICATION_COUNT" Number(10,0),
  "PAYED_TOTAL_PRICE" Number(10,2),
  "APPLICATION_COUNT" Number(10,0),
  "INVOICED_APPLICATION_COUNT" Number(10,0),
  "VERIFIED" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_AA_ITEM_HISTORY_1" ON "DPL_SS_AA_ITEM_HISTORY" ("SS_AA_ITEM_HISTORY_ID")
/

ALTER TABLE "DPL_SS_AA_ITEM_HISTORY" ADD CONSTRAINT "PK_DPL_SS_AA_ITEM_HISTORY" PRIMARY KEY ("SS_AA_ITEM_HISTORY_ID")
   USING INDEX "UIDX_DPL_SS_AA_ITEM_HISTORY_1"
/

CREATE TRIGGER "TI_DPL_SS_AA_ITEM_HISTORY"
  BEFORE INSERT
  ON "DPL_SS_AA_ITEM_HISTORY"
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

CREATE TRIGGER "TU_DPL_SS_AA_ITEM_HISTORY"
  BEFORE UPDATE
  ON "DPL_SS_AA_ITEM_HISTORY"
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

CREATE INDEX "IDX_DPL_SS_AA_ITEM_HISTORY_1" ON "DPL_SS_AA_ITEM_HISTORY" ("SS_ASSISTENT_ACTION_ITEM_ID") 
/
ALTER TABLE "DPL_SS_AA_ITEM_HISTORY" ADD CONSTRAINT "REL_DPL_SS_AA_ITEM_HISTORY_1" FOREIGN KEY ("SS_ASSISTENT_ACTION_ITEM_ID") REFERENCES "DPL_SS_ASSISTENT_ACTION_ITEM" ("SS_ASSISTENT_ACTION_ITEM_ID")
/

CREATE INDEX "IDX_DPL_SS_AA_ITEM_3" ON "DPL_SS_ASSISTENT_ACTION_ITEM" ("LAST_SS_AA_ITEM_HISTORY_ID") 
/
ALTER TABLE "DPL_SS_ASSISTENT_ACTION_ITEM" ADD CONSTRAINT "REL_DPL_SS_AA_ITEM_3" FOREIGN KEY ("LAST_SS_AA_ITEM_HISTORY_ID") REFERENCES "DPL_SS_AA_ITEM_HISTORY" ("SS_AA_ITEM_HISTORY_ID")
/




