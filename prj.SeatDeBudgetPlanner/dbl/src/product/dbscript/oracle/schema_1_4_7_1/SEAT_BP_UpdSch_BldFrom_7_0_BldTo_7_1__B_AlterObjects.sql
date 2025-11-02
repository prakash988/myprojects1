/*
  Alter objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "DPL_VA_FORERUN_ORDER_ITEM" rename column ORDER_STATUS_VALUE to VOLUME_VALUE_FROM_OS;
ALTER TABLE "DPL_VA_FORERUN_ORDER_ITEM" rename column ORDER_STATUS_VALUE_RATE to VOLUME_VALUE_RATE_FROM_OS;
ALTER TABLE "DPL_VA_FORERUN_ORDER_ITEM" rename column UNSOLD_IMPORT_STOCK_VALUE to VOLUME_VALUE_FROM_UIS;
ALTER TABLE "DPL_VA_FORERUN_ORDER_ITEM" rename column UNSOLD_IMPORT_STOCK_VALUE_RATE to VOLUME_VALUE_RATE_FROM_UIS;
ALTER TABLE "DPL_VA_FORERUN_ORDER_ITEM" rename column UNSOLD_DEALER_STOCK_VALUE to VOLUME_VALUE_FROM_UDS;
ALTER TABLE "DPL_VA_FORERUN_ORDER_ITEM" rename column UNSOLD_DEALER_STOCK_VALUE_RATE to VOLUME_VALUE_RATE_FROM_UDS;

drop table DPL_VA_ORDER_STATUS;
drop sequence S_DPL_VA_ORDER_STATUS;


CREATE SEQUENCE "S_DPL_VA_ORDER_STATUS_ITEM"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DPL_VA_ORDER_STATUS_ITEM"(
  "VA_ORDER_STATUS_ITEM_ID" Number(38,0) NOT NULL,
  "VOLUME_ASSISTANT_ID" Number(38,0) NOT NULL,
  "VALUE_CONTEXT_ID" Number(38,0) NOT NULL,
  "ORDER_STATUS" Char(2 ) NOT NULL
        CHECK (ORDER_STATUS in (
  'OD' /* Ordered */,
  'SH' /* Scheduled */,
  'IP' /* In production */,
  'IT' /* In tranfer */,
  'PR' /* Produced */,
  'IM' /* Imported transport */,
  'DR',
  'DT',
  'AD'
)),
  "SCHEDULED_YEAR" Number(4,0)
        CHECK (SCHEDULED_YEAR >= 1980 and SCHEDULED_YEAR < 2050),
  "SCHEDULED_WEEK" Number(2,0)
        CHECK (SCHEDULED_WEEK >= 1 and SCHEDULED_WEEK <= 53),
  "VALUE" Number(10,0),
  "SERIAL_MODEL_PORTION" Number(10,0),
  "SPECIAL_MODEL_PORTION" Number(10,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_VA_OS_ITEM_1" ON "DPL_VA_ORDER_STATUS_ITEM" ("VA_ORDER_STATUS_ITEM_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_VA_OS_ITEM_2" ON "DPL_VA_ORDER_STATUS_ITEM" ("VOLUME_ASSISTANT_ID","VALUE_CONTEXT_ID","ORDER_STATUS","SCHEDULED_YEAR","SCHEDULED_WEEK")
/

ALTER TABLE "DPL_VA_ORDER_STATUS_ITEM" ADD CONSTRAINT "PK_DPL_VA_OS_ITEM" PRIMARY KEY ("VA_ORDER_STATUS_ITEM_ID")
   USING INDEX "UIDX_DPL_VA_OS_ITEM_1"
/

CREATE TRIGGER "TI_DPL_VA_ORDER_STATUS_ITEM"
  BEFORE INSERT
  ON "DPL_VA_ORDER_STATUS_ITEM"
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

CREATE TRIGGER "TU_DPL_VA_ORDER_STATUS_ITEM"
  BEFORE UPDATE
  ON "DPL_VA_ORDER_STATUS_ITEM"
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

CREATE INDEX "IDX_DPL_VA_OS_ITEM_1" ON "DPL_VA_ORDER_STATUS_ITEM" ("VOLUME_ASSISTANT_ID") 
/
ALTER TABLE "DPL_VA_ORDER_STATUS_ITEM" ADD CONSTRAINT "REL_DPL_VA_OS_ITEM_1" FOREIGN KEY ("VOLUME_ASSISTANT_ID") REFERENCES "DPL_VOLUME_ASSISTANT" ("VOLUME_ASSISTANT_ID")
/
CREATE INDEX "IDX_DPL_VA_OS_ITEM_2" ON "DPL_VA_ORDER_STATUS_ITEM" ("VALUE_CONTEXT_ID") 
/
ALTER TABLE "DPL_VA_ORDER_STATUS_ITEM" ADD CONSTRAINT "REL_DPL_VA_OS_ITEM_2" FOREIGN KEY ("VALUE_CONTEXT_ID") REFERENCES "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID")
/

/* DPL_PLANNING_SHEET */
alter table DPL_PLANNING_SHEET rename column DATA_SOURCE_TYPE to DATA_SOURCE_TYPE_OLD;
alter table DPL_PLANNING_SHEET add ("DATA_SOURCE_TYPE" Char(2 ));
        
update DPL_PLANNING_SHEET
set DATA_SOURCE_TYPE = DATA_SOURCE_TYPE_OLD;
commit;

alter table DPL_PLANNING_SHEET modify ("DATA_SOURCE_TYPE" NOT NULL
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA')));
alter table DPL_PLANNING_SHEET drop column DATA_SOURCE_TYPE_OLD;


/* LCU_CC_CONTEXT */
alter table LCU_CC_CONTEXT rename column DATA_SOURCE_TYPE to DATA_SOURCE_TYPE_OLD;
alter table LCU_CC_CONTEXT add ("DATA_SOURCE_TYPE" Char(2 ));
        
update LCU_CC_CONTEXT
set DATA_SOURCE_TYPE = DATA_SOURCE_TYPE_OLD;
commit;

alter table LCU_CC_CONTEXT modify ("DATA_SOURCE_TYPE" 
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA')));
alter table LCU_CC_CONTEXT drop column DATA_SOURCE_TYPE_OLD;


/* LCA_CAR_MODEL_CONTEXT */
alter table LCA_CAR_MODEL_CONTEXT rename column DATA_SOURCE_TYPE to DATA_SOURCE_TYPE_OLD;
alter table LCA_CAR_MODEL_CONTEXT add ("DATA_SOURCE_TYPE" Char(2 ));
        
update LCA_CAR_MODEL_CONTEXT
set DATA_SOURCE_TYPE = DATA_SOURCE_TYPE_OLD;
commit;

alter table LCA_CAR_MODEL_CONTEXT modify ("DATA_SOURCE_TYPE" 
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA')));
alter table LCA_CAR_MODEL_CONTEXT drop column DATA_SOURCE_TYPE_OLD;


/* DPL_SS_ASSISTENT_ACTION */
alter table DPL_SS_ASSISTENT_ACTION rename column DATA_SOURCE_TYPE to DATA_SOURCE_TYPE_OLD;  
alter table DPL_SS_ASSISTENT_ACTION add ("DATA_SOURCE_TYPE" Char(2 ));
        
update DPL_SS_ASSISTENT_ACTION
set DATA_SOURCE_TYPE = DATA_SOURCE_TYPE_OLD;
commit;

alter table DPL_SS_ASSISTENT_ACTION modify ("DATA_SOURCE_TYPE" 
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA')));
alter table DPL_SS_ASSISTENT_ACTION drop column DATA_SOURCE_TYPE_OLD;

