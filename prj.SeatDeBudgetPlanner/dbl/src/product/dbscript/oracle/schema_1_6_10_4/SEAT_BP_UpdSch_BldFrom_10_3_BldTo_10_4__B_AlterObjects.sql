/*
  Alter objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "DPL_SB_PLANNING_SHEET" add (
  "STOCK_BALANCING_TYPE" Char(1 ) NULL
)
/

update DPL_SB_PLANNING_SHEET
set STOCK_BALANCING_TYPE = 'S';
/

commit;
/

ALTER TABLE "DPL_SB_PLANNING_SHEET" MODIFY ("STOCK_BALANCING_TYPE" NOT NULL CHECK (STOCK_BALANCING_TYPE in ('S', 'F')))
/


CREATE SEQUENCE "S_LRP_REPORT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LRP_REPORT_CC_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "LRP_REPORT"(
  "REPORT_ID" Number(38,0) NOT NULL,
  "REPORT_NAME" NVarchar2(50) NOT NULL,
  "REPORT_CODE" Varchar2(30 ) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LRP_REPORT_1" ON "LRP_REPORT" ("REPORT_ID")
/

ALTER TABLE "LRP_REPORT" ADD CONSTRAINT "PK_LRP_REPORT" PRIMARY KEY ("REPORT_ID")
   USING INDEX "UIDX_LRP_REPORT_1"
/

ALTER TABLE "LRP_REPORT" ADD CONSTRAINT "AK_LRP_REPORT_1" UNIQUE ("REPORT_CODE")
/

CREATE TRIGGER "TI_LRP_REPORT"
  BEFORE INSERT
  ON "LRP_REPORT"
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

CREATE TRIGGER "TU_LRP_REPORT"
  BEFORE UPDATE
  ON "LRP_REPORT"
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



CREATE TABLE "LRP_REPORT_CC_CONTEXT"(
  "REPORT_CC_CONTEXT_ID" Number(38,0) NOT NULL,
  "REPORT_ID" Number(38,0) NOT NULL,
  "CC_STRUCTURE_ID" Number(38,0) NOT NULL,
  "CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "COLOR" Varchar2(6 ),  
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LRP_REPORT_CC_CONTEXT_1" ON "LRP_REPORT_CC_CONTEXT" ("REPORT_CC_CONTEXT_ID")
/

ALTER TABLE "LRP_REPORT_CC_CONTEXT" ADD CONSTRAINT "PK_LRP_REPORT_CC_CONTEXT" PRIMARY KEY ("REPORT_CC_CONTEXT_ID")
   USING INDEX "UIDX_LRP_REPORT_CC_CONTEXT_1"
/

CREATE TRIGGER "TI_LRP_REPORT_CC_CONTEXT"
  BEFORE INSERT
  ON "LRP_REPORT_CC_CONTEXT"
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

CREATE TRIGGER "TU_LRP_REPORT_CC_CONTEXT"
  BEFORE UPDATE
  ON "LRP_REPORT_CC_CONTEXT"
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

CREATE INDEX "IDX_LRP_REPORT_CC_CONTEXT_1" ON "LRP_REPORT_CC_CONTEXT" ("REPORT_ID") 
/
ALTER TABLE "LRP_REPORT_CC_CONTEXT" ADD CONSTRAINT "REL_LRP_REPORT_CC_CONTEXT_1" FOREIGN KEY ("REPORT_ID") REFERENCES "LRP_REPORT" ("REPORT_ID")
/
CREATE INDEX "IDX_LRP_REPORT_CC_CONTEXT_2" ON "LRP_REPORT_CC_CONTEXT" ("CC_STRUCTURE_ID") 
/
ALTER TABLE "LRP_REPORT_CC_CONTEXT" ADD CONSTRAINT "REL_LRP_REPORT_CC_CONTEXT_2" FOREIGN KEY ("CC_STRUCTURE_ID") REFERENCES "LCU_CC_STRUCTURE" ("CC_STRUCTURE_ID")
/
CREATE INDEX "IDX_LRP_REPORT_CC_CONTEXT_3" ON "LRP_REPORT_CC_CONTEXT" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LRP_REPORT_CC_CONTEXT" ADD CONSTRAINT "REL_LRP_REPORT_CC_CONTEXT_3" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/

