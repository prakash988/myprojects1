/*
  Alter objects

  (c) 2022 Baader Computer, Simon Kohout
*/

CREATE SEQUENCE "S_DSC_SALE_FORCE_VALIDATION"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DSC_SALE_FORCE_VALIDATION"(
  "SALE_FORCE_VALIDATION_ID" Number(38,0) NOT NULL,
  "SALE_REGISTRATION_ID" Number(38,0) NOT NULL,
  "COMPETITION_ID" Number(38,0) NOT NULL,
  "DESCRIPTION" Varchar2(500 ),
  "CREATED_BY" Number(38,0) NOT NULL,
  "CREATED_AT" Date NOT NULL,
  "CHANGED_BY" Number(38,0) NOT NULL,
  "CHANGED_AT" Date NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE INDEX "IDX_DSC_SFV_1" ON "DSC_SALE_FORCE_VALIDATION" ("SALE_REGISTRATION_ID")
/

CREATE INDEX "IDX_DSC_SFV_2" ON "DSC_SALE_FORCE_VALIDATION" ("COMPETITION_ID")
/

CREATE INDEX "IDX_DSC_SFV_3" ON "DSC_SALE_FORCE_VALIDATION" ("CREATED_BY")
/

CREATE INDEX "IDX_DSC_SFV_4" ON "DSC_SALE_FORCE_VALIDATION" ("CHANGED_BY")
/

CREATE UNIQUE INDEX "UIDX_DSC_SFV_2" ON "DSC_SALE_FORCE_VALIDATION" ("SALE_REGISTRATION_ID","COMPETITION_ID")
/

CREATE UNIQUE INDEX "UIDX_DSC_SFV_1" ON "DSC_SALE_FORCE_VALIDATION" ("SALE_FORCE_VALIDATION_ID")
/

ALTER TABLE "DSC_SALE_FORCE_VALIDATION" ADD CONSTRAINT "PK_DSC_SALE_FORCE_VALIDATION" PRIMARY KEY ("SALE_FORCE_VALIDATION_ID")
/

CREATE TRIGGER "TI_DSC_SALE_FORCE_VALIDATION"
  BEFORE INSERT
  ON "DSC_SALE_FORCE_VALIDATION"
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

CREATE TRIGGER "TU_DSC_SALE_FORCE_VALIDATION"
  BEFORE UPDATE
  ON "DSC_SALE_FORCE_VALIDATION"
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

ALTER TABLE "DSC_SALE_FORCE_VALIDATION" ADD CONSTRAINT "REL_DSC_SFV_1" FOREIGN KEY ("SALE_REGISTRATION_ID") REFERENCES "DSC_SALE_REGISTRATION" ("SALE_REGISTRATION_ID")
/
ALTER TABLE "DSC_SALE_FORCE_VALIDATION" ADD CONSTRAINT "REL_DSC_SFV_2" FOREIGN KEY ("COMPETITION_ID") REFERENCES "DSC_SALES_COMPETITION" ("COMPETITION_ID")
/
ALTER TABLE "DSC_SALE_FORCE_VALIDATION" ADD CONSTRAINT "REL_DSC_SFV_3" FOREIGN KEY ("CREATED_BY") REFERENCES "DSY_USER" ("USER_ID")
/
ALTER TABLE "DSC_SALE_FORCE_VALIDATION" ADD CONSTRAINT "REL_DSC_SFV_4" FOREIGN KEY ("CHANGED_BY") REFERENCES "DSY_USER" ("USER_ID")
/



