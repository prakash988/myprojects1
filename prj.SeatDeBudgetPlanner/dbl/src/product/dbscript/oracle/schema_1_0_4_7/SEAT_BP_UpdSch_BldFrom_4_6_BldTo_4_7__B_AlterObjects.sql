/*
  Alter objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

/* Sequences */

CREATE SEQUENCE "S_LCA_CAR_MODEL"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LCU_CUSTOMER_CATEGORY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_VALUE_LEVEL"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_SEASONAL_CURVE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_SEASONAL_CURVE_ITEM"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_VALUE_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LCU_CC_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LCA_CAR_MODEL_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LCU_CC_ALIAS_ITEM"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LCU_CC_GROUP"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LCU_CC_GROUP_ITEM"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LCU_CC_STRUCTURE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LCU_CC_STRUCTURE_ITEM"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

DROP SEQUENCE "S_DPL_FORECAST_PI_INPUT"
/



ALTER TABLE "DPL_PLANNING_SHEET" add (
  "CC_STRUCTURE_ID" Number(38,0) NULL
)
/



CREATE TABLE "LCU_CC_STRUCTURE"(
  "CC_STRUCTURE_ID" Number(38,0) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LCU_CC_STRUCTURE_1" ON "LCU_CC_STRUCTURE" ("CC_STRUCTURE_ID")
/

ALTER TABLE "LCU_CC_STRUCTURE" ADD CONSTRAINT "PK_LCU_CC_STRUCTURE" PRIMARY KEY ("CC_STRUCTURE_ID")
   USING INDEX "UIDX_LCU_CC_STRUCTURE_1"
/

CREATE TRIGGER "TI_LCU_CC_STRUCTURE"
  BEFORE INSERT
  ON "LCU_CC_STRUCTURE"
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

CREATE TRIGGER "TU_LCU_CC_STRUCTURE"
  BEFORE UPDATE
  ON "LCU_CC_STRUCTURE"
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



CREATE TABLE "LCU_CC_STRUCTURE_ITEM"(
  "CC_STRUCTURE_ITEM_ID" Number(38,0) NOT NULL,
  "CC_STRUCTURE_ID" Number(38,0) NOT NULL,
  "CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL,
  "PARENT_CUSTOMER_CATEGORY_ID" Number(38,0),
  "ACTIVE" Number(1,0) NOT NULL,
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LCU_CC_STRUCTURE_ITEM_1" ON "LCU_CC_STRUCTURE_ITEM" ("CC_STRUCTURE_ITEM_ID")
/

ALTER TABLE "LCU_CC_STRUCTURE_ITEM" ADD CONSTRAINT "PK_LCU_CC_STRUCTURE_ITEM" PRIMARY KEY ("CC_STRUCTURE_ITEM_ID")
   USING INDEX "UIDX_LCU_CC_STRUCTURE_ITEM_1"
/

ALTER TABLE "LCU_CC_STRUCTURE_ITEM" ADD CONSTRAINT "AK_LCU_CC_STRUCTURE_ITEM_1" UNIQUE ("CC_STRUCTURE_ID","CUSTOMER_CATEGORY_ID")
/

ALTER TABLE "LCU_CC_STRUCTURE_ITEM" ADD CONSTRAINT "AK_LCU_CC_STRUCTURE_ITEM_2" UNIQUE ("CC_STRUCTURE_ID","SORT_ORDER")
/

CREATE TRIGGER "TI_LCU_CC_STRUCTURE_ITEM"
  BEFORE INSERT
  ON "LCU_CC_STRUCTURE_ITEM"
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

CREATE TRIGGER "TU_LCU_CC_STRUCTURE_ITEM"
  BEFORE UPDATE
  ON "LCU_CC_STRUCTURE_ITEM"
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

CREATE INDEX "IDX_LCU_CC_STRUCTURE_ITEM_1" ON "LCU_CC_STRUCTURE_ITEM" ("CC_STRUCTURE_ID") 
/
ALTER TABLE "LCU_CC_STRUCTURE_ITEM" ADD CONSTRAINT "REL_LCU_CC_STRUCTURE_ITEM_1" FOREIGN KEY ("CC_STRUCTURE_ID") REFERENCES "LCU_CC_STRUCTURE" ("CC_STRUCTURE_ID")
/
CREATE INDEX "IDX_LCU_CC_STRUCTURE_ITEM_2" ON "LCU_CC_STRUCTURE_ITEM" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LCU_CC_STRUCTURE_ITEM" ADD CONSTRAINT "REL_LCU_CC_STRUCTURE_ITEM_2" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/
CREATE INDEX "IDX_LCU_CC_STRUCTURE_ITEM_3" ON "LCU_CC_STRUCTURE_ITEM" ("PARENT_CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LCU_CC_STRUCTURE_ITEM" ADD CONSTRAINT "REL_LCU_CC_STRUCTURE_ITEM_3" FOREIGN KEY ("PARENT_CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/
CREATE INDEX "IDX_DPL_PLANNING_SHEET_2" ON "DPL_PLANNING_SHEET" ("CC_STRUCTURE_ID") 
/
ALTER TABLE "DPL_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_PLANNING_SHEET_2" FOREIGN KEY ("CC_STRUCTURE_ID") REFERENCES "LCU_CC_STRUCTURE" ("CC_STRUCTURE_ID")
/

commit;