/*
  Alter objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "DRE_ATTACHMENT_CONTEXT" DROP CONSTRAINT "REL_DRE_ATTACHMENT_CONTEXT_3"
/
ALTER TABLE "DRE_ATTACHMENT_CONTEXT" DROP CONSTRAINT "REL_DRE_ATTACHMENT_CONTEXT_4"
/
ALTER TABLE "DRE_ATTACHMENT_CONTEXT" DROP CONSTRAINT "DRE_AC_CHECK_1"
/
drop index IDX_DRE_ATTACHMENT_CONTEXT_3
/
drop index IDX_DRE_ATTACHMENT_CONTEXT_4
/

ALTER TABLE "DRE_ATTACHMENT_CONTEXT" rename column SCMR_ITEM_COMMENT_ID to SPECIAL_CMR_COMMENT_ID
/
ALTER TABLE "DRE_ATTACHMENT_CONTEXT" rename column UPE_ITEM_COMMENT_ID to UPE_COMMENT_ID
/

ALTER TABLE "DRE_ATTACHMENT_CONTEXT" ADD CONSTRAINT "DRE_AC_CHECK_1" CHECK (((PS_COMMENT_ID is not null) and 
(SS_ASSISTANT_COMMENT_ID is null) and
(SPECIAL_CMR_COMMENT_ID is null) and
(UPE_COMMENT_ID is null)) or

((PS_COMMENT_ID is null) and 
(SS_ASSISTANT_COMMENT_ID is not null) and
(SPECIAL_CMR_COMMENT_ID is null) and
(UPE_COMMENT_ID is null)) or

((PS_COMMENT_ID is null) and 
(SS_ASSISTANT_COMMENT_ID is null) and
(SPECIAL_CMR_COMMENT_ID is not null) and
(UPE_COMMENT_ID is null)) or

((PS_COMMENT_ID is null) and 
(SS_ASSISTANT_COMMENT_ID is null) and
(SPECIAL_CMR_COMMENT_ID is null) and
(UPE_COMMENT_ID is not null)) )
/


drop sequence S_LPL_SCMR_ITEM_COMMENT
/
drop sequence S_LPL_UPE_ITEM_COMMENT
/

drop table LPL_SCMR_ITEM_COMMENT
/
drop table LPL_UPE_ITEM_COMMENT
/


CREATE SEQUENCE "S_LPL_UPE_COMMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_SPECIAL_CMR_COMMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "LPL_UPE_COMMENT"(
  "UPE_COMMENT_ID" Number(38,0) NOT NULL,
  "UPE_ID" Number(38,0) NOT NULL,
  "UPE_COMMENT" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_UPE_COMMENT_1" ON "LPL_UPE_COMMENT" ("UPE_COMMENT_ID")
/

ALTER TABLE "LPL_UPE_COMMENT" ADD CONSTRAINT "PK_LPL_UPE_COMMENT" PRIMARY KEY ("UPE_COMMENT_ID")
   USING INDEX "UIDX_LPL_UPE_COMMENT_1"
/

CREATE TRIGGER "TI_LPL_UPE_COMMENT"
  BEFORE INSERT
  ON "LPL_UPE_COMMENT"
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

CREATE TRIGGER "TU_LPL_UPE_COMMENT"
  BEFORE UPDATE
  ON "LPL_UPE_COMMENT"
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



CREATE TABLE "LPL_SPECIAL_CMR_COMMENT"(
  "SPECIAL_CMR_COMMENT_ID" Number(38,0) NOT NULL,
  "SPECIAL_CAR_MODEL_RATIO_ID" Number(38,0) NOT NULL,
  "SPECIAL_CMR_COMMENT" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_SPECIAL_CMR_COMMENT_1" ON "LPL_SPECIAL_CMR_COMMENT" ("SPECIAL_CMR_COMMENT_ID")
/

ALTER TABLE "LPL_SPECIAL_CMR_COMMENT" ADD CONSTRAINT "PK_LPL_SPECIAL_CMR_COMMENT" PRIMARY KEY ("SPECIAL_CMR_COMMENT_ID")
   USING INDEX "UIDX_LPL_SPECIAL_CMR_COMMENT_1"
/

CREATE TRIGGER "TI_LPL_SPECIAL_CMR_COMMENT"
  BEFORE INSERT
  ON "LPL_SPECIAL_CMR_COMMENT"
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

CREATE TRIGGER "TU_LPL_SPECIAL_CMR_COMMENT"
  BEFORE UPDATE
  ON "LPL_SPECIAL_CMR_COMMENT"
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

CREATE INDEX "IDX_DRE_ATTACHMENT_CONTEXT_3" ON "DRE_ATTACHMENT_CONTEXT" ("SPECIAL_CMR_COMMENT_ID") 
/
ALTER TABLE "DRE_ATTACHMENT_CONTEXT" ADD CONSTRAINT "REL_DRE_ATTACHMENT_CONTEXT_3" FOREIGN KEY ("SPECIAL_CMR_COMMENT_ID") REFERENCES "LPL_SPECIAL_CMR_COMMENT" ("SPECIAL_CMR_COMMENT_ID")
/
CREATE INDEX "IDX_DRE_ATTACHMENT_CONTEXT_4" ON "DRE_ATTACHMENT_CONTEXT" ("UPE_COMMENT_ID") 
/
ALTER TABLE "DRE_ATTACHMENT_CONTEXT" ADD CONSTRAINT "REL_DRE_ATTACHMENT_CONTEXT_4" FOREIGN KEY ("UPE_COMMENT_ID") REFERENCES "LPL_UPE_COMMENT" ("UPE_COMMENT_ID")
/
CREATE INDEX "IDX_LPL_UPE_COMMENT_1" ON "LPL_UPE_COMMENT" ("UPE_ID") 
/
ALTER TABLE "LPL_UPE_COMMENT" ADD CONSTRAINT "REL_LPL_UPE_COMMENT_1" FOREIGN KEY ("UPE_ID") REFERENCES "LPL_UPE" ("UPE_ID")
/
CREATE INDEX "IDX_LPL_SPECIAL_CMR_COMMENT_1" ON "LPL_SPECIAL_CMR_COMMENT" ("SPECIAL_CAR_MODEL_RATIO_ID") 
/
ALTER TABLE "LPL_SPECIAL_CMR_COMMENT" ADD CONSTRAINT "REL_LPL_SPECIAL_CMR_COMMENT_1" FOREIGN KEY ("SPECIAL_CAR_MODEL_RATIO_ID") REFERENCES "LPL_SPECIAL_CAR_MODEL_RATIO" ("SPECIAL_CAR_MODEL_RATIO_ID")
/


