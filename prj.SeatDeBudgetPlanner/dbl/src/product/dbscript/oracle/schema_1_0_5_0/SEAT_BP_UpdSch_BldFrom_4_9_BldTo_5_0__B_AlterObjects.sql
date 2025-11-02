/*
  Alter objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "DPL_PS_VOLUME_VALUE" add (
  "SERIAL_MODEL_PORTION" Number(10,0),
  "SPECIAL_MODEL_PORTION" Number(10,0)
)
/

ALTER TABLE "DPL_PS_VOLUME_VALUE" ADD CONSTRAINT "PS_VOLUME_VALUE_CHECK" CHECK (((SERIAL_MODEL_PORTION is null) and 
 (SPECIAL_MODEL_PORTION is null)) or
((SERIAL_MODEL_PORTION is not null) and 
 (SPECIAL_MODEL_PORTION is null) and (SERIAL_MODEL_PORTION = VALUE)) or
((SERIAL_MODEL_PORTION is null) and 
 (SPECIAL_MODEL_PORTION is not null) and (SPECIAL_MODEL_PORTION = VALUE)) or
(SERIAL_MODEL_PORTION + SPECIAL_MODEL_PORTION = VALUE)
 )
/



CREATE SEQUENCE "S_LPL_SPECIAL_CAR_MODEL_RATIO"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_SPECIAL_CM_RATIO_ITEM"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "LPL_SPECIAL_CAR_MODEL_RATIO"(
  "SPECIAL_CAR_MODEL_RATIO_ID" Number(38,0) NOT NULL,
  "YEAR" Number(4,0) NOT NULL
        CHECK (YEAR >= 1980 and YEAR < 2050),
  "CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL,
  "DESCRIPTION" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_SPECIAL_CM_RATIO_1" ON "LPL_SPECIAL_CAR_MODEL_RATIO" ("SPECIAL_CAR_MODEL_RATIO_ID")
/

ALTER TABLE "LPL_SPECIAL_CAR_MODEL_RATIO" ADD CONSTRAINT "PK_LPL_SPECIAL_CM_RATIO" PRIMARY KEY ("SPECIAL_CAR_MODEL_RATIO_ID")
   USING INDEX "UIDX_LPL_SPECIAL_CM_RATIO_1"
/

ALTER TABLE "LPL_SPECIAL_CAR_MODEL_RATIO" ADD CONSTRAINT "AK_LPL_SPECIAL_CM_RATIO_1" UNIQUE ("YEAR","CUSTOMER_CATEGORY_ID")
/

CREATE TRIGGER "TI_LPL_SPECIAL_CAR_MODEL_RATIO"
  BEFORE INSERT
  ON "LPL_SPECIAL_CAR_MODEL_RATIO"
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

CREATE TRIGGER "TU_LPL_SPECIAL_CAR_MODEL_RATIO"
  BEFORE UPDATE
  ON "LPL_SPECIAL_CAR_MODEL_RATIO"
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



CREATE TABLE "LPL_SPECIAL_CM_RATIO_ITEM"(
  "SPECIAL_CM_RATIO_ITEM_ID" Number(38,0) NOT NULL,
  "SPECIAL_CAR_MODEL_RATIO_ID" Number(38,0) NOT NULL,
  "CAR_MODEL_ID" Number(38,0) NOT NULL,
  "MONTH" Char(2 ) NOT NULL
        CHECK (MONTH in ('01', '02', '03', '04', '05', '06', '07', 
'08', '09', '10', '11', '12')),
  "VOLUME_VALUE_RATE" Number(2,2),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_SCM_RATIO_ITEM_1" ON "LPL_SPECIAL_CM_RATIO_ITEM" ("SPECIAL_CM_RATIO_ITEM_ID")
/

ALTER TABLE "LPL_SPECIAL_CM_RATIO_ITEM" ADD CONSTRAINT "PK_LPL_SCM_RATIO_ITEM" PRIMARY KEY ("SPECIAL_CM_RATIO_ITEM_ID")
   USING INDEX "UIDX_LPL_SCM_RATIO_ITEM_1"
/

ALTER TABLE "LPL_SPECIAL_CM_RATIO_ITEM" ADD CONSTRAINT "AK_LPL_SCM_RATIO_ITEM_1" UNIQUE ("SPECIAL_CAR_MODEL_RATIO_ID","CAR_MODEL_ID","MONTH")
/

CREATE TRIGGER "TI_LPL_SPECIAL_CM_RATIO_ITEM"
  BEFORE INSERT
  ON "LPL_SPECIAL_CM_RATIO_ITEM"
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

CREATE TRIGGER "TU_LPL_SPECIAL_CM_RATIO_ITEM"
  BEFORE UPDATE
  ON "LPL_SPECIAL_CM_RATIO_ITEM"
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

CREATE INDEX "IDX_LPL_SCM_RATIO_ITEM_1" ON "LPL_SPECIAL_CM_RATIO_ITEM" ("SPECIAL_CAR_MODEL_RATIO_ID") 
/
ALTER TABLE "LPL_SPECIAL_CM_RATIO_ITEM" ADD CONSTRAINT "REL_LPL_SCM_RATIO_ITEM_1" FOREIGN KEY ("SPECIAL_CAR_MODEL_RATIO_ID") REFERENCES "LPL_SPECIAL_CAR_MODEL_RATIO" ("SPECIAL_CAR_MODEL_RATIO_ID")
/
CREATE INDEX "IDX_LPL_SCM_RATIO_ITEM_2" ON "LPL_SPECIAL_CM_RATIO_ITEM" ("CAR_MODEL_ID") 
/
ALTER TABLE "LPL_SPECIAL_CM_RATIO_ITEM" ADD CONSTRAINT "REL_LPL_SCM_RATIO_ITEM_2" FOREIGN KEY ("CAR_MODEL_ID") REFERENCES "LCA_CAR_MODEL" ("CAR_MODEL_ID")
/
CREATE INDEX "IDX_LPL_SPECIAL_CM_RATIO_1" ON "LPL_SPECIAL_CAR_MODEL_RATIO" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LPL_SPECIAL_CAR_MODEL_RATIO" ADD CONSTRAINT "REL_LPL_SPECIAL_CM_RATIO_1" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/


