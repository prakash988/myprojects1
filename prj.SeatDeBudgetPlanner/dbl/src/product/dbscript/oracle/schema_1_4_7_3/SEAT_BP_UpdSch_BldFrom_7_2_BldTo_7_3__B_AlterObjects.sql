/*
  Alter objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/


alter table DPL_VA_ORDER_STATUS_RELEVANCE rename to DPL_VA_OS_RELEVANCE;

CREATE SEQUENCE "S_DPL_PS_SB_VALUE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DPL_PS_SB_MARKET_VALUE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE TABLE "DPL_SB_PLANNING_SHEET"(
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "VOLUME_BASIS_VERSION_ID" Number(38,0),
  "FORECAST_SB_PLANNING_SHEET_ID" Number(38,0),
  "SEASONAL_CURVE_ID" Number(38,0),
  "STOCK_BALANCING_NAME" NVarchar2(50) NOT NULL,
  "STOCK_BALANCING_MODE" Char(1 ) NOT NULL
        CHECK (STOCK_BALANCING_MODE in ('P', 'I')),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SB_PLANNING_SHEET_1" ON "DPL_SB_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/

ALTER TABLE "DPL_SB_PLANNING_SHEET" ADD CONSTRAINT "PK_DPL_SB_PLANNING_SHEET" PRIMARY KEY ("PLANNING_SHEET_ID")
   USING INDEX "UIDX_DPL_SB_PLANNING_SHEET_1"
/

CREATE TRIGGER "TI_DPL_SB_PLANNING_SHEET"
  BEFORE INSERT
  ON "DPL_SB_PLANNING_SHEET"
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

CREATE TRIGGER "TU_DPL_SB_PLANNING_SHEET"
  BEFORE UPDATE
  ON "DPL_SB_PLANNING_SHEET"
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



CREATE TABLE "DPL_PS_SB_VALUE"(
  "PS_SB_VALUE_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "VALUE_CONTEXT_ID" Number(38,0) NOT NULL,
  "MONTH" Char(2 )
        CHECK (MONTH in ('01', '02', '03', '04', '05', '06', '07', 
'08', '09', '10', '11', '12')),
  "YEAR" Number(4,0)
        CHECK (YEAR >= 1980 and YEAR < 2050),
  "IMPORTER_STOCK" Number(10,0),
  "DEALER_STOCK" Number(10,0),
  "PRODUCTION" Number(10,0),
  "STOCK_INDEX" Number(10,4),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_SB_VALUE_1" ON "DPL_PS_SB_VALUE" ("PS_SB_VALUE_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_SB_VALUE_2" ON "DPL_PS_SB_VALUE" ("PLANNING_SHEET_ID","VALUE_CONTEXT_ID","MONTH","YEAR")
/

ALTER TABLE "DPL_PS_SB_VALUE" ADD CONSTRAINT "PK_DPL_PS_SB_VALUE" PRIMARY KEY ("PS_SB_VALUE_ID")
   USING INDEX "UIDX_DPL_PS_SB_VALUE_1"
/

CREATE TRIGGER "TI_DPL_PS_SB_VALUE"
  BEFORE INSERT
  ON "DPL_PS_SB_VALUE"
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

CREATE TRIGGER "TU_DPL_PS_SB_VALUE"
  BEFORE UPDATE
  ON "DPL_PS_SB_VALUE"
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



CREATE TABLE "DPL_PS_SB_MARKET_VALUE"(
  "PS_SB_MARKET_VALUE_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "MONTH" Char(2 )
        CHECK (MONTH in ('01', '02', '03', '04', '05', '06', '07', 
'08', '09', '10', '11', '12')),
  "YEAR" Number(4,0)
        CHECK (YEAR >= 1980 and YEAR < 2050),
  "BUDGET_VALUE" Number(10,0),
  "CURRENT_VALUE" Number(10,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_SB_MARKET_VALUE_1" ON "DPL_PS_SB_MARKET_VALUE" ("PS_SB_MARKET_VALUE_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_SB_MARKET_VALUE_2" ON "DPL_PS_SB_MARKET_VALUE" ("PLANNING_SHEET_ID","MONTH","YEAR")
/

ALTER TABLE "DPL_PS_SB_MARKET_VALUE" ADD CONSTRAINT "PK_DPL_PS_SB_MARKET_VALUE" PRIMARY KEY ("PS_SB_MARKET_VALUE_ID")
   USING INDEX "UIDX_DPL_PS_SB_MARKET_VALUE_1"
/

CREATE TRIGGER "TI_DPL_PS_SB_MARKET_VALUE"
  BEFORE INSERT
  ON "DPL_PS_SB_MARKET_VALUE"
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

CREATE TRIGGER "TU_DPL_PS_SB_MARKET_VALUE"
  BEFORE UPDATE
  ON "DPL_PS_SB_MARKET_VALUE"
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

ALTER TABLE "DPL_SB_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_SB_PS_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_PS_SB_VALUE_1" ON "DPL_PS_SB_VALUE" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PS_SB_VALUE" ADD CONSTRAINT "REL_DPL_PS_SB_VALUE_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_SB_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_PS_SB_VALUE_2" ON "DPL_PS_SB_VALUE" ("VALUE_CONTEXT_ID") 
/
ALTER TABLE "DPL_PS_SB_VALUE" ADD CONSTRAINT "REL_DPL_PS_SB_VALUE_2" FOREIGN KEY ("VALUE_CONTEXT_ID") REFERENCES "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID")
/
CREATE INDEX "IDX_PS_SB_MARKET_VALUE_1" ON "DPL_PS_SB_MARKET_VALUE" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PS_SB_MARKET_VALUE" ADD CONSTRAINT "REL_PS_SB_MARKET_VALUE_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_SB_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_SB_PS_2" ON "DPL_SB_PLANNING_SHEET" ("VOLUME_BASIS_VERSION_ID") 
/
ALTER TABLE "DPL_SB_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_SB_PS_2" FOREIGN KEY ("VOLUME_BASIS_VERSION_ID") REFERENCES "DPL_PI_VERSION" ("PI_VERSION_ID")
/
CREATE INDEX "IDX_DPL_SB_PS_3" ON "DPL_SB_PLANNING_SHEET" ("FORECAST_SB_PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_SB_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_SB_PS_3" FOREIGN KEY ("FORECAST_SB_PLANNING_SHEET_ID") REFERENCES "DPL_SB_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_SB_PS_4" ON "DPL_SB_PLANNING_SHEET" ("SEASONAL_CURVE_ID") 
/
ALTER TABLE "DPL_SB_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_SB_PS_4" FOREIGN KEY ("SEASONAL_CURVE_ID") REFERENCES "LPL_SEASONAL_CURVE" ("SEASONAL_CURVE_ID")
/

