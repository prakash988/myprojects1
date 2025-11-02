/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */


ALTER TABLE "DPL_SS_PLANNING_SHEET" add (
  "ROOT_CUSTOMER_CATEGORY_ID" Number(38,0) NULL
)
/

ALTER TABLE "LCU_CUSTOMER_CATEGORY" add (
  "IS_ROOT_SS_CUSTOMER_CATEGORY" Number(1,0) NULL
)
/


CREATE TABLE "DPL_PS_SS_VALUE"(
  "PS_SS_VALUE_ID" Number(38,0) NOT NULL,
  "PLANNING_SHEET_ID" Number(38,0) NOT NULL,
  "VALUE_CONTEXT_ID" Number(38,0) NOT NULL,
  "MONTH" Char(2 )
        CHECK (MONTH in ('01', '02', '03', '04', '05', '06', '07', 
'08', '09', '10', '11', '12')),
  "YEAR" Number(4,0)
        CHECK (YEAR >= 1980 and YEAR < 2050),
  "TOTAL_PRICE" Number(10,2),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0),
  CONSTRAINT "MonthYearConstraint" CHECK ((MONTH is not null and YEAR is null) or 
(MONTH is null and YEAR is not null))
)
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_SS_VALUE_1" ON "DPL_PS_SS_VALUE" ("PS_SS_VALUE_ID")
/

CREATE UNIQUE INDEX "UIDX_DPL_PS_SS_VALUE_2" ON "DPL_PS_SS_VALUE" ("PLANNING_SHEET_ID","VALUE_CONTEXT_ID","MONTH","YEAR")
/

ALTER TABLE "DPL_PS_SS_VALUE" ADD CONSTRAINT "PK_DPL_PS_SS_VALUE" PRIMARY KEY ("PS_SS_VALUE_ID")
   USING INDEX "UIDX_DPL_PS_SS_VALUE_1"
/

CREATE TRIGGER "TI_DPL_PS_SS_VALUE"
  BEFORE INSERT
  ON "DPL_PS_SS_VALUE"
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

CREATE TRIGGER "TU_DPL_PS_SS_VALUE"
  BEFORE UPDATE
  ON "DPL_PS_SS_VALUE"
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


CREATE INDEX "IDX_DPL_SS_PS_2" ON "DPL_SS_PLANNING_SHEET" ("ROOT_CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "DPL_SS_PLANNING_SHEET" ADD CONSTRAINT "REL_DPL_SS_PS_2" FOREIGN KEY ("ROOT_CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/

CREATE INDEX "IDX_DPL_PS_SS_VALUE_1" ON "DPL_PS_SS_VALUE" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_PS_SS_VALUE" ADD CONSTRAINT "REL_DPL_PS_SS_VALUE_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_SS_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_PS_SS_VALUE_2" ON "DPL_PS_SS_VALUE" ("VALUE_CONTEXT_ID") 
/
ALTER TABLE "DPL_PS_SS_VALUE" ADD CONSTRAINT "REL_DPL_PS_SS_VALUE_2" FOREIGN KEY ("VALUE_CONTEXT_ID") REFERENCES "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID")
/


