/*
  Alter objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/

/* Alter DPL_SS_ASSISTANT */

alter table DPL_SS_ASSISTANT rename constraint PK_DPL_SS_ASSISTENT to PK_DPL_SS_ASSISTANT;
/
drop index IDX_DPL_SS_ASSISTENT_1;
/
drop index IDX_DPL_SS_ASSISTENT_2;
/
alter index UIDX_DPL_SS_ASSISTENT_1 rename to UIDX_DPL_SS_ASSISTANT_1;
/
drop index UIDX_DPL_SS_ASSISTENT_2;
/
alter table DPL_SS_ASSISTANT drop column PLANNING_SHEET_ID;
/
alter table DPL_SS_ASSISTANT drop column VALUE_CONTEXT_ID;
/
alter table DPL_SS_ASSISTANT drop column "MONTH";
/
alter table DPL_SS_ASSISTANT drop column "YEAR";
/


drop trigger TI_DPL_SS_ASSISTENT;
/
drop trigger TU_DPL_SS_ASSISTENT;
/

CREATE TRIGGER "TI_DPL_SS_ASSISTANT"
  BEFORE INSERT
  ON "DPL_SS_ASSISTANT"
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

CREATE TRIGGER "TU_DPL_SS_ASSISTANT"
  BEFORE UPDATE
  ON "DPL_SS_ASSISTANT"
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



/* Alter DPL_SS_ASSISTANT_ACTION */

alter table DPL_SS_ASSISTANT_ACTION modify PLANNING_SHEET_ID NOT NULL;
/
alter table DPL_SS_ASSISTANT_ACTION modify VALUE_CONTEXT_ID NOT NULL;
/
alter table DPL_SS_ASSISTANT_ACTION add CONSTRAINT "MONTH_YEAR_CHECK_2" CHECK ((MONTH is not null and YEAR is null) or 
(MONTH is null and YEAR is not null));
/


alter table DPL_SS_ASSISTANT_ACTION drop constraint AK_DPL_SS_ASSISTENT_ACTION_1;
/
alter table DPL_SS_ASSISTANT_ACTION drop constraint AK_DPL_SS_ASSISTENT_ACTION_2;
/
alter table DPL_SS_ASSISTANT_ACTION rename constraint PK_DPL_SS_ASSISTENT_ACTION to PK_DPL_SS_ASSISTANT_ACTION;
/
alter table DPL_SS_ASSISTANT_ACTION drop constraint REL_DPL_SS_ASSISTENT_ACTION_1;
/
alter table DPL_SS_ASSISTANT_ACTION drop constraint REL_DPL_SS_ASSISTENT_ACTION_2;
/
drop index IDX_DPL_SS_ASSISTENT_ACTION_1;
/
drop index IDX_DPL_SS_ASSISTENT_ACTION_2;
/
alter index UIDX_DPL_SS_ASSISTENT_ACTION_1 rename to UIDX_DPL_SS_ASSISTANT_ACTION_1;
/
alter table DPL_SS_ASSISTANT_ACTION drop column SS_ASSISTANT_ID;
/
alter table DPL_SS_ASSISTANT_ACTION drop column ACTION_NAME;
/
alter table DPL_SS_ASSISTANT_ACTION drop column SORT_ORDER;
/


CREATE INDEX "IDX_DPL_SS_ASSISTANT_ACTION_1" ON "DPL_SS_ASSISTANT_ACTION" ("PLANNING_SHEET_ID") 
/
ALTER TABLE "DPL_SS_ASSISTANT_ACTION" ADD CONSTRAINT "REL_DPL_SS_ASSISTANT_ACTION_1" FOREIGN KEY ("PLANNING_SHEET_ID") REFERENCES "DPL_SS_PLANNING_SHEET" ("PLANNING_SHEET_ID")
/
CREATE INDEX "IDX_DPL_SS_ASSISTANT_ACTION_2" ON "DPL_SS_ASSISTANT_ACTION" ("GS_ACTION_DEF_ID") 
/
ALTER TABLE "DPL_SS_ASSISTANT_ACTION" ADD CONSTRAINT "REL_DPL_SS_ASSISTANT_ACTION_2" FOREIGN KEY ("GS_ACTION_DEF_ID") REFERENCES "ESR_GS_ACTION_DEF" ("GS_ACTION_DEF_ID")
/
CREATE INDEX "IDX_DPL_SS_ASSISTANT_ACTION_3" ON "DPL_SS_ASSISTANT_ACTION" ("VALUE_CONTEXT_ID") 
/
ALTER TABLE "DPL_SS_ASSISTANT_ACTION" ADD CONSTRAINT "REL_DPL_SS_ASSISTANT_ACTION_3" FOREIGN KEY ("VALUE_CONTEXT_ID") REFERENCES "LPL_VALUE_CONTEXT" ("VALUE_CONTEXT_ID")
/




drop trigger TI_DPL_SS_ASSISTENT_ACTION;
/
drop trigger TU_DPL_SS_ASSISTENT_ACTION;
/

CREATE TRIGGER "TI_DPL_SS_ASSISTANT_ACTION"
  BEFORE INSERT
  ON "DPL_SS_ASSISTANT_ACTION"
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

CREATE TRIGGER "TU_DPL_SS_ASSISTANT_ACTION"
  BEFORE UPDATE
  ON "DPL_SS_ASSISTANT_ACTION"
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





