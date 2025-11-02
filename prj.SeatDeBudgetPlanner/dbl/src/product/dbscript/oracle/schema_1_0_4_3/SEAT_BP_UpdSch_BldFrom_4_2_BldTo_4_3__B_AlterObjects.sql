/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

ALTER TABLE "DPL_SS_PLANNING_SHEET" DROP CONSTRAINT "REL_DPL_SS_PS_2"
/

DROP INDEX "IDX_DPL_SS_PS_2";
/

ALTER TABLE "DPL_SS_PLANNING_SHEET" add (
  "CC_GROUP_ID" Number(38,0) NULL
);
/

ALTER TABLE "LCU_CUSTOMER_CATEGORY" drop column "IS_ROOT_SS_CUSTOMER_CATEGORY";
/



CREATE TABLE "LCU_CC_GROUP"(
  "CC_GROUP_ID" Number(38,0) NOT NULL,
  "CC_GROUP_NAME" NVarchar2(50) NOT NULL,
  "EXTERNAL_GROUP_CODE_LIST" NVarchar2(50) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LCU_CC_GROUP_1" ON "LCU_CC_GROUP" ("CC_GROUP_ID")
/

ALTER TABLE "LCU_CC_GROUP" ADD CONSTRAINT "PK_LCU_CC_GROUP" PRIMARY KEY ("CC_GROUP_ID")
   USING INDEX "UIDX_LCU_CC_GROUP_1"
/

CREATE TRIGGER "TI_LCU_CC_GROUP"
  BEFORE INSERT
  ON "LCU_CC_GROUP"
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

CREATE TRIGGER "TU_LCU_CC_GROUP"
  BEFORE UPDATE
  ON "LCU_CC_GROUP"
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



CREATE TABLE "LCU_CC_GROUP_ITEM"(
  "CC_GROUP_ITEM_ID" Number(38,0) NOT NULL,
  "CC_GROUP_ID" Number(38,0) NOT NULL,
  "CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LCU_CC_GROUP_ITEM_1" ON "LCU_CC_GROUP_ITEM" ("CC_GROUP_ITEM_ID")
/

ALTER TABLE "LCU_CC_GROUP_ITEM" ADD CONSTRAINT "PK_LCU_CC_GROUP_ITEM" PRIMARY KEY ("CC_GROUP_ITEM_ID")
   USING INDEX "UIDX_LCU_CC_GROUP_ITEM_1"
/

ALTER TABLE "LCU_CC_GROUP_ITEM" ADD CONSTRAINT "AK_LCU_CC_GROUP_ITEM_1" UNIQUE ("CC_GROUP_ID","CUSTOMER_CATEGORY_ID")
/

CREATE TRIGGER "TI_LCU_CC_GROUP_ITEM"
  BEFORE INSERT
  ON "LCU_CC_GROUP_ITEM"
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

CREATE TRIGGER "TU_LCU_CC_GROUP_ITEM"
  BEFORE UPDATE
  ON "LCU_CC_GROUP_ITEM"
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

CREATE INDEX "IDX_LCU_CC_GROUP_ITEM_1" ON "LCU_CC_GROUP_ITEM" ("CC_GROUP_ID") 
/
ALTER TABLE "LCU_CC_GROUP_ITEM" ADD CONSTRAINT "REL_LCU_CC_GROUP_ITEM_1" FOREIGN KEY ("CC_GROUP_ID") REFERENCES "LCU_CC_GROUP" ("CC_GROUP_ID")
/
CREATE INDEX "IDX_LCU_CC_GROUP_ITEM_2" ON "LCU_CC_GROUP_ITEM" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LCU_CC_GROUP_ITEM" ADD CONSTRAINT "REL_LCU_CC_GROUP_ITEM_2" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/
CREATE INDEX "IDX_DPL_SS_PS_2" ON "DPL_SS_PLANNING_SHEET" ("CC_GROUP_ID") 
/
ALTER TABLE "DPL_SS_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_SS_PS_2" FOREIGN KEY ("CC_GROUP_ID") REFERENCES "LCU_CC_GROUP" ("CC_GROUP_ID")
/

commit;




