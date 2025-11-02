/*
  Alter objects

  (c) 2021 Baader Computer, Simon Kohout
*/

ALTER TABLE DBU_BA_PROMOTE_ACTION ADD (
"PREFERRED_PA_VERSION_ID" Number(38,0)
)
/

ALTER TABLE DBU_BA_PROMOTE_ACTION drop ("PREFERRED_VERSION_NUMBER")
/

CREATE INDEX "IDX_DBU_BA_PROMOTE_ACTION_3" ON "DBU_BA_PROMOTE_ACTION" ("PREFERRED_PA_VERSION_ID")
/

ALTER TABLE "DBU_BA_PROMOTE_ACTION" ADD CONSTRAINT "REL_DBU_BA_PROMOTE_ACTION_3" FOREIGN KEY ("PREFERRED_PA_VERSION_ID") 
REFERENCES "DPA_PROMOTE_ACTION_VERSION" ("PROMOTE_ACTION_VERSION_ID");
/

CREATE SEQUENCE "S_DBU_BA_PROMOTE_ACTION_TRN"
    INCREMENT BY 1
    START WITH 1000000 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DBU_BA_PROMOTE_ACTION_TRN"
(
    "BA_PROMOTE_ACTION_TRN_ID" Number(38,0) NOT NULL,
    "BA_PROMOTE_ACTION_ID"     Number(38,0) NOT NULL,
    "TRANSACTION_ID"           Number(38,0) NOT NULL,
    "PREFERRED_PA_VERSION_ID"  Number(38,0),
    "IS_SELECTED"              Number(1,0),
    "CREATE_DATE"              Timestamp(3),
    "CREATE_USER_ID"           Number(38,0),
    "CHANGE_DATE"              Timestamp(3),
    "CHANGE_USER_ID"           Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DBU_BA_PA_TRN_1" ON "DBU_BA_PROMOTE_ACTION_TRN" ("BA_PROMOTE_ACTION_TRN_ID")
/

CREATE INDEX "IDX_BA_PROMOTE_ACTION_TRN_1" ON "DBU_BA_PROMOTE_ACTION_TRN" ("TRANSACTION_ID")
/

CREATE INDEX "IDX_BA_PROMOTE_ACTION_TRN_2" ON "DBU_BA_PROMOTE_ACTION_TRN" ("PREFERRED_PA_VERSION_ID")
/

CREATE INDEX "IDX_BA_PROMOTE_ACTION_TRN_3" ON "DBU_BA_PROMOTE_ACTION_TRN" ("BA_PROMOTE_ACTION_ID")
/
ALTER TABLE "DBU_BA_PROMOTE_ACTION_TRN"ADD CONSTRAINT "PK_DBU_BA_PROMOTE_ACTION_TRN" PRIMARY KEY ("BA_PROMOTE_ACTION_TRN_ID")
/

CREATE TRIGGER "TI_DBU_BA_PROMOTE_ACTION_TRN"
  BEFORE INSERT
  ON "DBU_BA_PROMOTE_ACTION_TRN"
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

CREATE TRIGGER "TU_DBU_BA_PROMOTE_ACTION_TRN"
  BEFORE UPDATE
  ON "DBU_BA_PROMOTE_ACTION_TRN"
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

ALTER TABLE "DBU_BA_PROMOTE_ACTION_TRN" ADD CONSTRAINT "REL_DBU_BA_PA_TRN_1" FOREIGN KEY ("TRANSACTION_ID") REFERENCES "DSY_TRANSACTION" ("TRANSACTION_ID")
/
ALTER TABLE "DBU_BA_PROMOTE_ACTION_TRN" ADD CONSTRAINT "REL_DBU_PROMOTE_ACTION_TRN_1" FOREIGN KEY ("PREFERRED_PA_VERSION_ID") REFERENCES "DPA_PROMOTE_ACTION_VERSION" ("PROMOTE_ACTION_VERSION_ID")
/
ALTER TABLE "DBU_BA_PROMOTE_ACTION_TRN" ADD CONSTRAINT "REL_DBU_PROMOTE_ACTION_TRN_2" FOREIGN KEY ("BA_PROMOTE_ACTION_ID") REFERENCES "DBU_BA_PROMOTE_ACTION" ("BA_PROMOTE_ACTION_ID")

