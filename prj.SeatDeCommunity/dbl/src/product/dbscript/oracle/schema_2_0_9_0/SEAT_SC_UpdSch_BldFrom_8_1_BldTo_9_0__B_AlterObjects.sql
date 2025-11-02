/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/

/* DSC_SALE_EVALUATION_GROUP */

DROP INDEX "IDX_DSC_SE_GROUP_1";
/
ALTER TABLE "DSC_SALE_EVALUATION_GROUP" DROP CONSTRAINT "REL_DSC_SE_GROUP_1"
/
ALTER TABLE "DSC_SALE_EVALUATION_GROUP" DROP CONSTRAINT "AK_DSC_SALE_EVALUATION_GROUP_2"
/
ALTER TABLE "DSC_SALE_EVALUATION_GROUP" rename column SALES_COMPETITION_ID to COMPETITION_ID;
/


/* DSC_COMPETITION */
CREATE TABLE "DSC_COMPETITION"(
  "COMPETITION_ID" Number(38,0) NOT NULL,
  "COMPETITION_NAME" NVarchar2(100) NOT NULL,
  "COMPETITION_CODE" Varchar2(30 ) NOT NULL,
  "COMPETITION_COMMENT" NClob,
  "COMPETITION_TYPE" Char(1 ) NOT NULL
        CHECK (COMPETITION_TYPE in ('C', 'S', 'A', 'D')),
  "DISPLAY_START_DATE" Date NOT NULL,
  "DISPLAY_END_DATE" Date NOT NULL,
  "EVALUATION_ACTIVE" Number(1,0) NOT NULL,
  "SORT_ORDER" Number(20,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

insert into DSC_COMPETITION (
  COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_CODE,
  COMPETITION_COMMENT,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  EVALUATION_ACTIVE,
  SORT_ORDER,
  CREATE_DATE,
  CREATE_USER_ID,
  CHANGE_DATE,
  CHANGE_USER_ID
)
select 
  SALES_COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_CODE,
  COMPETITION_COMMENT,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  SALE_EVALUATION_ACTIVE,
  SORT_ORDER,
  CREATE_DATE,
  CREATE_USER_ID,
  CHANGE_DATE,
  CHANGE_USER_ID
from DSC_SALES_COMPETITION

commit;


ALTER TABLE "DSC_SALES_COMPETITION" DROP CONSTRAINT "PK_DSC_SALES_COMPETITION"
/
DROP INDEX "UIDX_DSC_SALES_COMPETITION_1"
/

ALTER TABLE "DSC_SALES_COMPETITION" rename column SALES_COMPETITION_ID to COMPETITION_ID;
/
ALTER TABLE "DSC_SALES_COMPETITION" drop column COMPETITION_NAME;
/
ALTER TABLE "DSC_SALES_COMPETITION" drop column COMPETITION_CODE;
/
ALTER TABLE "DSC_SALES_COMPETITION" drop column COMPETITION_TYPE;
/
ALTER TABLE "DSC_SALES_COMPETITION" drop column DISPLAY_START_DATE;
/
ALTER TABLE "DSC_SALES_COMPETITION" drop column DISPLAY_END_DATE;
/
ALTER TABLE "DSC_SALES_COMPETITION" drop column SALE_EVALUATION_ACTIVE;
/
ALTER TABLE "DSC_SALES_COMPETITION" drop column SORT_ORDER;
/

CREATE UNIQUE INDEX "UIDX_DSC_SALES_COMPETITION_1" ON "DSC_SALES_COMPETITION" ("COMPETITION_ID")
/
ALTER TABLE "DSC_SALES_COMPETITION" ADD CONSTRAINT "PK_DSC_SALES_COMPETITION" PRIMARY KEY ("COMPETITION_ID")
   USING INDEX "UIDX_DSC_SALES_COMPETITION_1"
/


ALTER TABLE "DSY_DEALER_PARTNERSHIP" add (
  "MAIN_DEALER_ID" Number(38,0)
)
/

ALTER TABLE "DSC_SALE_EVALUATION_GROUP" ADD CONSTRAINT "AK_DSC_SALE_EVALUATION_GROUP_2" UNIQUE ("SALE_EVALUATION_TYPE", "COMPETITION_ID")
/


drop sequence S_DSC_SALES_COMPETITION;
/

CREATE SEQUENCE "S_DSC_COMPETITION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_DEALER_GROUP_DEF"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_DEALER_GROUP"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSC_DEALER_SALE_EVALUATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/



CREATE UNIQUE INDEX "UIDX_DSC_COMPETITION_1" ON "DSC_COMPETITION" ("COMPETITION_ID")
/

ALTER TABLE "DSC_COMPETITION" ADD CONSTRAINT "PK_DSC_COMPETITION" PRIMARY KEY ("COMPETITION_ID")
   USING INDEX "UIDX_DSC_COMPETITION_1"
/

ALTER TABLE "DSC_COMPETITION" ADD CONSTRAINT "AK_DSC_COMPETITION_1" UNIQUE ("COMPETITION_NAME")
/

ALTER TABLE "DSC_COMPETITION" ADD CONSTRAINT "AK_DSC_COMPETITION_2" UNIQUE ("COMPETITION_CODE")
/

CREATE TRIGGER "TI_DSC_COMPETITION"
  BEFORE INSERT
  ON "DSC_COMPETITION"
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

CREATE TRIGGER "TU_DSC_COMPETITION"
  BEFORE UPDATE
  ON "DSC_COMPETITION"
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



CREATE TABLE "DSC_DEALER_COMPETITION"(
  "COMPETITION_ID" Number(38,0) NOT NULL,
  "SALE_REPORTING_START_DATE" Date NOT NULL,
  "SALE_REPORTING_END_DATE" Date NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE INDEX "UIDX_DSC_DEALER_COMPETITION_1" ON "DSC_DEALER_COMPETITION" ("COMPETITION_ID")
/

ALTER TABLE "DSC_DEALER_COMPETITION" ADD CONSTRAINT "PK_DSC_DEALER_COMPETITION" PRIMARY KEY ("COMPETITION_ID")
   USING INDEX "UIDX_DSC_DEALER_COMPETITION_1"
/

CREATE TRIGGER "TI_DSC_DEALER_COMPETITION"
  BEFORE INSERT
  ON "DSC_DEALER_COMPETITION"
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

CREATE TRIGGER "TU_DSC_DEALER_COMPETITION"
  BEFORE UPDATE
  ON "DSC_DEALER_COMPETITION"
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



CREATE TABLE "DSC_DEALER_GROUP_DEF"(
  "DEALER_GROUP_DEF_ID" Number(38,0) NOT NULL,
  "COMPETITION_ID" Number(38,0) NOT NULL,
  "DEALER_GROUP_NAME" NVarchar2(100) NOT NULL,
  "DEALER_GROUP_CODE" Varchar2(30 ) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_DEALER_GROUP_DEF_1" ON "DSC_DEALER_GROUP_DEF" ("DEALER_GROUP_DEF_ID")
/

ALTER TABLE "DSC_DEALER_GROUP_DEF" ADD CONSTRAINT "PK_DSC_DEALER_GROUP_DEF" PRIMARY KEY ("DEALER_GROUP_DEF_ID")
   USING INDEX "UIDX_DSC_DEALER_GROUP_DEF_1"
/

ALTER TABLE "DSC_DEALER_GROUP_DEF" ADD CONSTRAINT "AK_DSC_DEALER_GROUP_DEF_1" UNIQUE ("COMPETITION_ID","DEALER_GROUP_NAME")
/

ALTER TABLE "DSC_DEALER_GROUP_DEF" ADD CONSTRAINT "AK_DSC_DEALER_GROUP_DEF_2" UNIQUE ("COMPETITION_ID","DEALER_GROUP_CODE")
/

CREATE TRIGGER "TI_DSC_DEALER_GROUP_DEF"
  BEFORE INSERT
  ON "DSC_DEALER_GROUP_DEF"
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

CREATE TRIGGER "TU_DSC_DEALER_GROUP_DEF"
  BEFORE UPDATE
  ON "DSC_DEALER_GROUP_DEF"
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



CREATE TABLE "DSC_DEALER_GROUP"(
  "DEALER_GROUP_ID" Number(38,0) NOT NULL,
  "DEALER_GROUP_DEF_ID" Number(38,0) NOT NULL,
  "DEALER_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_DEALER_GROUP_1" ON "DSC_DEALER_GROUP" ("DEALER_GROUP_ID")
/

ALTER TABLE "DSC_DEALER_GROUP" ADD CONSTRAINT "PK_DSC_DEALER_GROUP" PRIMARY KEY ("DEALER_GROUP_ID")
   USING INDEX "UIDX_DSC_DEALER_GROUP_1"
/

CREATE TRIGGER "TI_DSC_DEALER_GROUP"
  BEFORE INSERT
  ON "DSC_DEALER_GROUP"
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

CREATE TRIGGER "TU_DSC_DEALER_GROUP"
  BEFORE UPDATE
  ON "DSC_DEALER_GROUP"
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



CREATE TABLE "DSC_DEALER_SALE_EVALUATION"(
  "DEALER_SALE_EVALUATION_ID" Number(38,0) NOT NULL,
  "COMPETITION_ID" Number(38,0) NOT NULL,
  "DEALER_ID" Number(38,0) NOT NULL,
  "CURRENT_SALE_COUNT" Number(10,0),
  "COMPARED_SALE_COUNT" Number(10,0),  
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_DS_EVALUATION_1" ON "DSC_DEALER_SALE_EVALUATION" ("DEALER_SALE_EVALUATION_ID")
/

ALTER TABLE "DSC_DEALER_SALE_EVALUATION" ADD CONSTRAINT "PK_DSC_DS_EVALUATION" PRIMARY KEY ("DEALER_SALE_EVALUATION_ID")
   USING INDEX "UIDX_DSC_DS_EVALUATION_1"
/

CREATE TRIGGER "TI_DSC_DEALER_SALE_EVALUATION"
  BEFORE INSERT
  ON "DSC_DEALER_SALE_EVALUATION"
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

CREATE TRIGGER "TU_DSC_DEALER_SALE_EVALUATION"
  BEFORE UPDATE
  ON "DSC_DEALER_SALE_EVALUATION"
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

CREATE INDEX "IDX_DSC_SE_GROUP_1" ON "DSC_SALE_EVALUATION_GROUP" ("COMPETITION_ID") 
/
ALTER TABLE "DSC_SALE_EVALUATION_GROUP" ADD CONSTRAINT "REL_DSC_SE_GROUP_1" FOREIGN KEY ("COMPETITION_ID") REFERENCES "DSC_SALES_COMPETITION" ("COMPETITION_ID")
/
ALTER TABLE "DSC_SALES_COMPETITION" ADD CONSTRAINT "REL_DSC_SALES_COMPETITION_1" FOREIGN KEY ("COMPETITION_ID") REFERENCES "DSC_COMPETITION" ("COMPETITION_ID")
/
ALTER TABLE "DSC_DEALER_COMPETITION" ADD CONSTRAINT "REL_DSC_DEALER_COMPETITION_1" FOREIGN KEY ("COMPETITION_ID") REFERENCES "DSC_COMPETITION" ("COMPETITION_ID")
/
CREATE INDEX "IDX_DSC_DEALER_GROUP_DEF_1" ON "DSC_DEALER_GROUP_DEF" ("COMPETITION_ID") 
/
ALTER TABLE "DSC_DEALER_GROUP_DEF" ADD CONSTRAINT "REL_DSC_DEALER_GROUP_DEF_1" FOREIGN KEY ("COMPETITION_ID") REFERENCES "DSC_DEALER_COMPETITION" ("COMPETITION_ID")
/
CREATE INDEX "IDX_DSC_DEALER_GROUP_1" ON "DSC_DEALER_GROUP" ("DEALER_GROUP_DEF_ID") 
/
ALTER TABLE "DSC_DEALER_GROUP" ADD CONSTRAINT "REL_DSC_DEALER_GROUP_1" FOREIGN KEY ("DEALER_GROUP_DEF_ID") REFERENCES "DSC_DEALER_GROUP_DEF" ("DEALER_GROUP_DEF_ID")
/
CREATE INDEX "IDX_DSC_DEALER_GROUP_2" ON "DSC_DEALER_GROUP" ("DEALER_ID") 
/
ALTER TABLE "DSC_DEALER_GROUP" ADD CONSTRAINT "REL_DSC_DEALER_GROUP_2" FOREIGN KEY ("DEALER_ID") REFERENCES "DSY_DEALER" ("DEALER_ID")
/
CREATE INDEX "IDX_DSC_DS_EVALUATION_1" ON "DSC_DEALER_SALE_EVALUATION" ("COMPETITION_ID") 
/
ALTER TABLE "DSC_DEALER_SALE_EVALUATION" ADD CONSTRAINT "REL_DSC_DS_EVALUATION_1" FOREIGN KEY ("COMPETITION_ID") REFERENCES "DSC_DEALER_COMPETITION" ("COMPETITION_ID")
/
CREATE INDEX "IDX_DSC_DS_EVALUATION_2" ON "DSC_DEALER_SALE_EVALUATION" ("DEALER_ID") 
/
ALTER TABLE "DSC_DEALER_SALE_EVALUATION" ADD CONSTRAINT "REL_DSC_DS_EVALUATION_2" FOREIGN KEY ("DEALER_ID") REFERENCES "DSY_DEALER" ("DEALER_ID")
/
CREATE INDEX "IDX_DSY_DEALER_PARTNERSHIP_1" ON "DSY_DEALER_PARTNERSHIP" ("MAIN_DEALER_ID") 
/
ALTER TABLE "DSY_DEALER_PARTNERSHIP" ADD CONSTRAINT "REL_DSY_DEALER_PARTNERSHIP_1" FOREIGN KEY ("MAIN_DEALER_ID") REFERENCES "DSY_DEALER" ("DEALER_ID")
/

