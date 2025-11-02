/*
  This script generates new database objects

  (c) 2013 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DSY_SYSTEM_CONFIGURATION" ADD (
  "LT_SHOW_ONLY_SALESMAN_GROUPS" Number(1,0) NULL,
  "LT_TOP_SALESMEN_COUNT" Number(2,0) NULL
)
/

ALTER TABLE "DSC_TROPHY_SE_GROUP" ADD (
  "SALESMAN_GROUP_DEF_ID" Number(38,0)
)
/
ALTER TABLE "DSC_TROPHY_SE_GROUP" DROP CONSTRAINT "AK_DSC_TROPHY_SE_GROUP_1"
/


ALTER TABLE "DSC_TROPHY_STEP" ADD (
  "PERCENTAGE" Number(10,2)
)
/

ALTER TABLE "DSC_TROPHY" ADD (
  "TROPHY_CODE" Varchar2(50 ),
  "TROPHY_TYPE_NEW" Char(1 ) NULL
)
/

ALTER TABLE "DSC_COMPETITION" ADD (
  "EVALUATION_START_DATE" Date NULL,
  "EVALUATION_END_DATE" Date NULL
)
/



CREATE SEQUENCE "S_DSC_TROPHY_CONDITION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSY_HOT_NEWS"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DSC_TROPHY_CONDITION"(
  "TROPHY_CONDITION_ID" Number(38,0) NOT NULL,
  "TROPHY_ID" Number(38,0) NOT NULL,
  "TROPHY_CONDITION_TYPE" Char(2 ) NOT NULL
        CHECK (TROPHY_CONDITION_TYPE in ('CL', 'CM', 'EL', 'CC', 'DD')),
  "STRING_VALUE" Varchar2(50 ),
  "INTEGER_VALUE" Number(10,0),
  "LOGICAL_VALUE" Number(1,0),
  "ALLOWED" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0),
  CONSTRAINT "ConditionValueCheck" CHECK (((STRING_VALUE is not null) and (INTEGER_VALUE is null) and (LOGICAL_VALUE is null)) or
((STRING_VALUE is null) and (INTEGER_VALUE is not null) and (LOGICAL_VALUE is null)) or
((STRING_VALUE is null) and (INTEGER_VALUE is null) and (LOGICAL_VALUE is not null)))
)
/

CREATE UNIQUE INDEX "UIDX_DSC_TROPHY_CONDITION_1" ON "DSC_TROPHY_CONDITION" ("TROPHY_CONDITION_ID")
/

ALTER TABLE "DSC_TROPHY_CONDITION" ADD CONSTRAINT "PK_DSC_TROPHY_CONDITION" PRIMARY KEY ("TROPHY_CONDITION_ID")
   USING INDEX "UIDX_DSC_TROPHY_CONDITION_1"
/

CREATE TRIGGER "TI_DSC_TROPHY_CONDITION"
  BEFORE INSERT
  ON "DSC_TROPHY_CONDITION"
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

CREATE TRIGGER "TU_DSC_TROPHY_CONDITION"
  BEFORE UPDATE
  ON "DSC_TROPHY_CONDITION"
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



CREATE TABLE "DSC_COMPARATIVE_TROPHY"(
  "TROPHY_ID" Number(38,0) NOT NULL,
  "TROPHY_COMPARISON_TYPE" Char(1 ) NOT NULL
        CHECK (TROPHY_COMPARISON_TYPE in ('S')),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_COMPARATIVE_TROPHY_1" ON "DSC_COMPARATIVE_TROPHY" ("TROPHY_ID")
/

ALTER TABLE "DSC_COMPARATIVE_TROPHY" ADD CONSTRAINT "PK_DSC_COMPARATIVE_TROPHY" PRIMARY KEY ("TROPHY_ID")
   USING INDEX "UIDX_DSC_COMPARATIVE_TROPHY_1"
/

CREATE TRIGGER "TI_DSC_COMPARATIVE_TROPHY"
  BEFORE INSERT
  ON "DSC_COMPARATIVE_TROPHY"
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

CREATE TRIGGER "TU_DSC_COMPARATIVE_TROPHY"
  BEFORE UPDATE
  ON "DSC_COMPARATIVE_TROPHY"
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


CREATE TABLE "DSY_HOT_NEWS"(
  "HOT_NEWS_ID" Number(38,0) NOT NULL,
  "COMPETITION_GROUP_TYPE" Char(1 ) NOT NULL
        CHECK (COMPETITION_GROUP_TYPE in ('S', 'D')),
  "VALID_SINCE" Date NOT NULL,
  "VALID_UNTIL" Date NOT NULL,
  "TEXT" NClob NOT NULL,
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_HOT_NEWS_1" ON "DSY_HOT_NEWS" ("HOT_NEWS_ID")
/

ALTER TABLE "DSY_HOT_NEWS" ADD CONSTRAINT "PK_DSY_HOT_NEWS" PRIMARY KEY ("HOT_NEWS_ID")
   USING INDEX "UIDX_DSY_HOT_NEWS_1"
/

ALTER TABLE "DSY_HOT_NEWS" ADD CONSTRAINT "AK_DSY_HOT_NEWS_1" UNIQUE ("COMPETITION_GROUP_TYPE","SORT_ORDER")
/

CREATE TRIGGER "TI_DSY_HOT_NEWS"
  BEFORE INSERT
  ON "DSY_HOT_NEWS"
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

CREATE TRIGGER "TU_DSY_HOT_NEWS"
  BEFORE UPDATE
  ON "DSY_HOT_NEWS"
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

CREATE INDEX "IDX_DSC_TROPHY_CONDITION_1" ON "DSC_TROPHY_CONDITION" ("TROPHY_ID") 
/
ALTER TABLE "DSC_TROPHY_CONDITION" ADD CONSTRAINT "REL_DSC_TROPHY_CONDITION_1" FOREIGN KEY ("TROPHY_ID") REFERENCES "DSC_TROPHY" ("TROPHY_ID")
/
ALTER TABLE "DSC_COMPARATIVE_TROPHY" ADD CONSTRAINT "REL_DSC_COMPARATIVE_TROPHY_1" FOREIGN KEY ("TROPHY_ID") REFERENCES "DSC_TROPHY" ("TROPHY_ID")
/
CREATE INDEX "IDX_DSC_TROPHY_SE_GROUP_4" ON "DSC_TROPHY_SE_GROUP" ("SALESMAN_GROUP_DEF_ID") 
/
ALTER TABLE "DSC_TROPHY_SE_GROUP" ADD CONSTRAINT "REL_DSC_TROPHY_SE_GROUP_4" FOREIGN KEY ("SALESMAN_GROUP_DEF_ID") REFERENCES "DSC_SALESMAN_GROUP_DEF" ("SALESMAN_GROUP_DEF_ID")
/



