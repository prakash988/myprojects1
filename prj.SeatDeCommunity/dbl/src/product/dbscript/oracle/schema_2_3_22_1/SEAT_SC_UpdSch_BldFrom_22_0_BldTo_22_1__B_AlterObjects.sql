/*
  This script generates new database objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE "S_DSY_SALESMAN_STATUS_HISTORY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DSY_SALESMAN_STATUS_HISTORY"(
  "SALESMAN_STATUS_HISTORY_ID" Number(38,0) NOT NULL,
  "SALESMAN_ID" Number(38,0) NOT NULL,
  "STATUS_CHANGE_DATE" Date NOT NULL,
  "SALESMAN_TYPE" Char(1 ) NOT NULL
        CHECK (SALESMAN_TYPE in ('R', 'W', 'U')),
  "SALESMAN_STATUS" Char(1 ) NOT NULL
        CHECK (SALESMAN_STATUS in ('N', 'S', 'G', 'P')),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_SALESMAN_SH_1" ON "DSY_SALESMAN_STATUS_HISTORY" ("SALESMAN_STATUS_HISTORY_ID")
/

ALTER TABLE "DSY_SALESMAN_STATUS_HISTORY" ADD CONSTRAINT "PK_DSY_SALESMAN_SH" PRIMARY KEY ("SALESMAN_STATUS_HISTORY_ID")
   USING INDEX "UIDX_DSY_SALESMAN_SH_1"
/

CREATE TRIGGER "TI_DSY_SALESMAN_STATUS_HISTORY"
  BEFORE INSERT
  ON "DSY_SALESMAN_STATUS_HISTORY"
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

CREATE TRIGGER "TU_DSY_SALESMAN_STATUS_HISTORY"
  BEFORE UPDATE
  ON "DSY_SALESMAN_STATUS_HISTORY"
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

CREATE INDEX "IDX_DSY_SALESMAN_SH_1" ON "DSY_SALESMAN_STATUS_HISTORY" ("SALESMAN_ID") 
/
ALTER TABLE "DSY_SALESMAN_STATUS_HISTORY" ADD CONSTRAINT "REL_DSY_SALESMAN_SH_1" FOREIGN KEY ("SALESMAN_ID") REFERENCES "DSY_SALESMAN" ("SALESMAN_ID")
/

ALTER TABLE "DSY_SALESMAN" MODIFY ("SALESMAN_TYPE" NOT NULL)
/

ALTER TABLE "DSY_SALESMAN" MODIFY ("SALESMAN_STATUS" NOT NULL)
/