/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "LSY_SYSTEM_MESSAGE" add (
  "COMPETITION_GROUP_TYPE" Char(1 ) NULL
)
/

update "LSY_SYSTEM_MESSAGE"
set COMPETITION_GROUP_TYPE='S';

commit;

ALTER TABLE "LSY_SYSTEM_MESSAGE" MODIFY ("COMPETITION_GROUP_TYPE" CHECK (COMPETITION_GROUP_TYPE in ('S', 'D')) NOT NULL)
/


ALTER TABLE "LSC_AGREEMENT" add (
  "COMPETITION_GROUP_TYPE" Char(1 ) NULL
)
/

update "LSC_AGREEMENT" 
set COMPETITION_GROUP_TYPE='S';

commit;

ALTER TABLE "LSC_AGREEMENT" MODIFY ("COMPETITION_GROUP_TYPE" CHECK (COMPETITION_GROUP_TYPE in ('S', 'D')) NOT NULL)
/



ALTER TABLE "DSY_DEALER" add (
  "CITY" NVarchar2(50),
  "ZIP" Varchar2(10 )
)
/





CREATE SEQUENCE "S_DSC_DEALER_AGREEMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DSC_DEALER_AGREEMENT"(
  "DEALER_AGREEMENT_ID" Number(38,0) NOT NULL,
  "DEALER_ID" Number(38,0) NOT NULL,
  "AGREEMENT_ID" Number(38,0) NOT NULL,
  "AGREEMENT_DATE" Date NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSC_DEALER_AGREEMENT_1" ON "DSC_DEALER_AGREEMENT" ("DEALER_AGREEMENT_ID")
/

ALTER TABLE "DSC_DEALER_AGREEMENT" ADD CONSTRAINT "PK_DSC_DEALER_AGREEMENT" PRIMARY KEY ("DEALER_AGREEMENT_ID")
   USING INDEX "UIDX_DSC_DEALER_AGREEMENT_1"
/

ALTER TABLE "DSC_DEALER_AGREEMENT" ADD CONSTRAINT "AK_DSC_DEALER_AGREEMENT_1" UNIQUE ("DEALER_ID","AGREEMENT_ID")
/

CREATE TRIGGER "TI_DSC_DEALER_AGREEMENT"
  BEFORE INSERT
  ON "DSC_DEALER_AGREEMENT"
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

CREATE TRIGGER "TU_DSC_DEALER_AGREEMENT"
  BEFORE UPDATE
  ON "DSC_DEALER_AGREEMENT"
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

CREATE INDEX "IDX_DSC_DEALER_AGREEMENT_1" ON "DSC_DEALER_AGREEMENT" ("DEALER_ID") 
/
ALTER TABLE "DSC_DEALER_AGREEMENT" ADD CONSTRAINT "REL_DSC_DEALER_AGREEMENT_1" FOREIGN KEY ("DEALER_ID") REFERENCES "DSY_DEALER" ("DEALER_ID")
/
CREATE INDEX "IDX_DSC_DEALER_AGREEMENT_2" ON "DSC_DEALER_AGREEMENT" ("AGREEMENT_ID") 
/
ALTER TABLE "DSC_DEALER_AGREEMENT" ADD CONSTRAINT "REL_DSC_DEALER_AGREEMENT_2" FOREIGN KEY ("AGREEMENT_ID") REFERENCES "LSC_AGREEMENT" ("AGREEMENT_ID")
/

