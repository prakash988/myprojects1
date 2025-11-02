/*
  Alter objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DRE_ATTACHMENT_CONTEXT" add (
  "SCMR_ITEM_COMMENT_ID" Number(38,0),
  "UPE_ITEM_COMMENT_ID" Number(38,0)
)
/

ALTER TABLE "DRE_ATTACHMENT_CONTEXT" DROP CONSTRAINT "DRE_AC_CHECK_1"
/

ALTER TABLE "DRE_ATTACHMENT_CONTEXT" ADD CONSTRAINT "DRE_AC_CHECK_1" CHECK (((PS_COMMENT_ID is not null) and 
(SS_ASSISTANT_COMMENT_ID is null) and
(SCMR_ITEM_COMMENT_ID is null) and
(UPE_ITEM_COMMENT_ID is null)) or

((PS_COMMENT_ID is null) and 
(SS_ASSISTANT_COMMENT_ID is not null) and
(SCMR_ITEM_COMMENT_ID is null) and
(UPE_ITEM_COMMENT_ID is null)) or

((PS_COMMENT_ID is null) and 
(SS_ASSISTANT_COMMENT_ID is null) and
(SCMR_ITEM_COMMENT_ID is not null) and
(UPE_ITEM_COMMENT_ID is null)) or

((PS_COMMENT_ID is null) and 
(SS_ASSISTANT_COMMENT_ID is null) and
(SCMR_ITEM_COMMENT_ID is null) and
(UPE_ITEM_COMMENT_ID is not null)) )
/



CREATE SEQUENCE "S_LPL_SCMR_ITEM_HISTORY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_UPE_ITEM_COMMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_SCMR_ITEM_COMMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "LPL_SCMR_ITEM_HISTORY"(
  "SCMR_ITEM_HISTORY_ID" Number(38,0) NOT NULL,
  "SPECIAL_CM_RATIO_ITEM_ID" Number(38,0) NOT NULL,
  "VOLUME_VALUE_RATE" Number(10,2),
  "DESCRIPTION" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_SCMR_ITEM_HISTORY_1" ON "LPL_SCMR_ITEM_HISTORY" ("SCMR_ITEM_HISTORY_ID")
/

ALTER TABLE "LPL_SCMR_ITEM_HISTORY" ADD CONSTRAINT "PK_LPL_SCMR_ITEM_HISTORY" PRIMARY KEY ("SCMR_ITEM_HISTORY_ID")
   USING INDEX "UIDX_LPL_SCMR_ITEM_HISTORY_1"
/

CREATE TRIGGER "TI_LPL_SCMR_ITEM_HISTORY"
  BEFORE INSERT
  ON "LPL_SCMR_ITEM_HISTORY"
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

CREATE TRIGGER "TU_LPL_SCMR_ITEM_HISTORY"
  BEFORE UPDATE
  ON "LPL_SCMR_ITEM_HISTORY"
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



CREATE TABLE "LPL_UPE_ITEM_COMMENT"(
  "UPE_ITEM_COMMENT_ID" Number(38,0) NOT NULL,
  "UPE_ITEM_ID" Number(38,0) NOT NULL,
  "UPE_ITEM_COMMENT" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_UPE_ITEM_COMMENT_1" ON "LPL_UPE_ITEM_COMMENT" ("UPE_ITEM_COMMENT_ID")
/

ALTER TABLE "LPL_UPE_ITEM_COMMENT" ADD CONSTRAINT "PK_LPL_UPE_ITEM_COMMENT" PRIMARY KEY ("UPE_ITEM_COMMENT_ID")
   USING INDEX "UIDX_LPL_UPE_ITEM_COMMENT_1"
/

CREATE TRIGGER "TI_LPL_UPE_ITEM_COMMENT"
  BEFORE INSERT
  ON "LPL_UPE_ITEM_COMMENT"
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

CREATE TRIGGER "TU_LPL_UPE_ITEM_COMMENT"
  BEFORE UPDATE
  ON "LPL_UPE_ITEM_COMMENT"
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



CREATE TABLE "LPL_SCMR_ITEM_COMMENT"(
  "SCMR_ITEM_COMMENT_ID" Number(38,0) NOT NULL,
  "SPECIAL_CM_RATIO_ITEM_ID" Number(38,0) NOT NULL,
  "SCMR_ITEM_COMMENT" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_SCMR_ITEM_COMMENT_1" ON "LPL_SCMR_ITEM_COMMENT" ("SCMR_ITEM_COMMENT_ID")
/

ALTER TABLE "LPL_SCMR_ITEM_COMMENT" ADD CONSTRAINT "PK_LPL_SCMR_ITEM_COMMENT" PRIMARY KEY ("SCMR_ITEM_COMMENT_ID")
   USING INDEX "UIDX_LPL_SCMR_ITEM_COMMENT_1"
/

CREATE TRIGGER "TI_LPL_SCMR_ITEM_COMMENT"
  BEFORE INSERT
  ON "LPL_SCMR_ITEM_COMMENT"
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

CREATE TRIGGER "TU_LPL_SCMR_ITEM_COMMENT"
  BEFORE UPDATE
  ON "LPL_SCMR_ITEM_COMMENT"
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


CREATE INDEX "IDX_LPL_SCMR_ITEM_HISTORY_1" ON "LPL_SCMR_ITEM_HISTORY" ("SPECIAL_CM_RATIO_ITEM_ID") 
/
ALTER TABLE "LPL_SCMR_ITEM_HISTORY" ADD CONSTRAINT "REL_LPL_SCMR_ITEM_HISTORY_1" FOREIGN KEY ("SPECIAL_CM_RATIO_ITEM_ID") REFERENCES "LPL_SPECIAL_CM_RATIO_ITEM" ("SPECIAL_CM_RATIO_ITEM_ID")
/
CREATE INDEX "IDX_LPL_UPE_ITEM_COMMENT_1" ON "LPL_UPE_ITEM_COMMENT" ("UPE_ITEM_ID") 
/
ALTER TABLE "LPL_UPE_ITEM_COMMENT" ADD CONSTRAINT "REL_LPL_UPE_ITEM_COMMENT_1" FOREIGN KEY ("UPE_ITEM_ID") REFERENCES "LPL_UPE_ITEM" ("UPE_ITEM_ID")
/
CREATE INDEX "IDX_LPL_SCMR_ITEM_COMMENT_1" ON "LPL_SCMR_ITEM_COMMENT" ("SPECIAL_CM_RATIO_ITEM_ID") 
/
ALTER TABLE "LPL_SCMR_ITEM_COMMENT" ADD CONSTRAINT "REL_LPL_SCMR_ITEM_COMMENT_1" FOREIGN KEY ("SPECIAL_CM_RATIO_ITEM_ID") REFERENCES "LPL_SPECIAL_CM_RATIO_ITEM" ("SPECIAL_CM_RATIO_ITEM_ID")
/
CREATE INDEX "IDX_DRE_ATTACHMENT_CONTEXT_3" ON "DRE_ATTACHMENT_CONTEXT" ("SCMR_ITEM_COMMENT_ID") 
/
ALTER TABLE "DRE_ATTACHMENT_CONTEXT" ADD CONSTRAINT "REL_DRE_ATTACHMENT_CONTEXT_3" FOREIGN KEY ("SCMR_ITEM_COMMENT_ID") REFERENCES "LPL_SCMR_ITEM_COMMENT" ("SCMR_ITEM_COMMENT_ID")
/
CREATE INDEX "IDX_DRE_ATTACHMENT_CONTEXT_4" ON "DRE_ATTACHMENT_CONTEXT" ("UPE_ITEM_COMMENT_ID") 
/
ALTER TABLE "DRE_ATTACHMENT_CONTEXT" ADD CONSTRAINT "REL_DRE_ATTACHMENT_CONTEXT_4" FOREIGN KEY ("UPE_ITEM_COMMENT_ID") REFERENCES "LPL_UPE_ITEM_COMMENT" ("UPE_ITEM_COMMENT_ID")
/

