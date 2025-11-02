/*
  Alter objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "LCU_CC_STRUCTURE_ITEM" add (
  "CUSTOMER_CATEGORY_NAME" NVarchar2(50),
  "CUSTOMER_CATEGORY_CODE" Varchar2(30 )
)
/

ALTER TABLE "LCU_CC_STRUCTURE" add (
  "CC_STRUCTURE_NAME" NVarchar2(50) NULL,
  "CC_STRUCTURE_CODE" Varchar2(30 ) NULL
)
/


CREATE SEQUENCE "S_LCU_CC_GROUP_ITEM_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LCU_CC_GROUP_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "LCU_CC_GROUP_ITEM_CONTEXT"(
  "CC_GROUP_ITEM_CONTEXT_ID" Number(38,0) NOT NULL,
  "CC_GROUP_ITEM_ID" Number(38,0) NOT NULL,
  "CC_STRUCTURE_ID" Number(38,0) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LCU_CC_GI_CONTEXT_1" ON "LCU_CC_GROUP_ITEM_CONTEXT" ("CC_GROUP_ITEM_CONTEXT_ID")
/

ALTER TABLE "LCU_CC_GROUP_ITEM_CONTEXT" ADD CONSTRAINT "PK_CC_GROUP_ITEM_CONTEXT" PRIMARY KEY ("CC_GROUP_ITEM_CONTEXT_ID")
   USING INDEX "UIDX_LCU_CC_GI_CONTEXT_1"
/

ALTER TABLE "LCU_CC_GROUP_ITEM_CONTEXT" ADD CONSTRAINT "AK_CC_GROUP_ITEM_CONTEXT_1" UNIQUE ("CC_GROUP_ITEM_ID","CC_STRUCTURE_ID")
/

CREATE TRIGGER "TI_LCU_CC_GROUP_ITEM_CONTEXT"
  BEFORE INSERT
  ON "LCU_CC_GROUP_ITEM_CONTEXT"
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

CREATE TRIGGER "TU_LCU_CC_GROUP_ITEM_CONTEXT"
  BEFORE UPDATE
  ON "LCU_CC_GROUP_ITEM_CONTEXT"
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



CREATE TABLE "LCU_CC_GROUP_CONTEXT"(
  "CC_GROUP_CONTEXT_ID" Number(38,0) NOT NULL,
  "CC_GROUP_ID" Number(38,0) NOT NULL,
  "CC_STRUCTURE_ID" Number(38,0) NOT NULL,
  "ACTIVE" Number(1,0),
  "SORT_ORDER" Number(20,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LCU_CC_GROUP_CONTEXT_1" ON "LCU_CC_GROUP_CONTEXT" ("CC_GROUP_CONTEXT_ID")
/

ALTER TABLE "LCU_CC_GROUP_CONTEXT" ADD CONSTRAINT "PK_LCU_CC_GROUP_CONTEXT" PRIMARY KEY ("CC_GROUP_CONTEXT_ID")
   USING INDEX "UIDX_LCU_CC_GROUP_CONTEXT_1"
/

CREATE TRIGGER "TI_LCU_CC_GROUP_CONTEXT"
  BEFORE INSERT
  ON "LCU_CC_GROUP_CONTEXT"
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

CREATE TRIGGER "TU_LCU_CC_GROUP_CONTEXT"
  BEFORE UPDATE
  ON "LCU_CC_GROUP_CONTEXT"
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

CREATE INDEX "IDX_LCU_CC_GI_CONTEXT_1" ON "LCU_CC_GROUP_ITEM_CONTEXT" ("CC_GROUP_ITEM_ID") 
/
ALTER TABLE "LCU_CC_GROUP_ITEM_CONTEXT" ADD CONSTRAINT "REL_LCU_CC_GI_CONTEXT_1" FOREIGN KEY ("CC_GROUP_ITEM_ID") REFERENCES "LCU_CC_GROUP_ITEM" ("CC_GROUP_ITEM_ID")
/
CREATE INDEX "IDX_LCU_CC_GI_CONTEXT_2" ON "LCU_CC_GROUP_ITEM_CONTEXT" ("CC_STRUCTURE_ID") 
/
ALTER TABLE "LCU_CC_GROUP_ITEM_CONTEXT" ADD CONSTRAINT "REL_LCU_CC_GI_CONTEXT_2" FOREIGN KEY ("CC_STRUCTURE_ID") REFERENCES "LCU_CC_STRUCTURE" ("CC_STRUCTURE_ID")
/
CREATE INDEX "IDX_LCU_CC_GROUP_CONTEXT_1" ON "LCU_CC_GROUP_CONTEXT" ("CC_GROUP_ID") 
/
ALTER TABLE "LCU_CC_GROUP_CONTEXT" ADD CONSTRAINT "REL_LCU_CC_GROUP_CONTEXT_1" FOREIGN KEY ("CC_GROUP_ID") REFERENCES "LCU_CC_GROUP" ("CC_GROUP_ID")
/
CREATE INDEX "IDX_LCU_CC_GROUP_CONTEXT_2" ON "LCU_CC_GROUP_CONTEXT" ("CC_STRUCTURE_ID") 
/
ALTER TABLE "LCU_CC_GROUP_CONTEXT" ADD CONSTRAINT "REL_LCU_CC_GROUP_CONTEXT_2" FOREIGN KEY ("CC_STRUCTURE_ID") REFERENCES "LCU_CC_STRUCTURE" ("CC_STRUCTURE_ID")
/

