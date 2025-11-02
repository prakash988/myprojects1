/*
  Alter objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/


/* DRE_ATTACHEMENT_CONTEXT */

ALTER TABLE "DRE_ATTACHMENT_CONTEXT" DROP CONSTRAINT "REL_DRE_ATTACHMENT_CONTEXT_1"
/

ALTER TABLE "DRE_ATTACHMENT_CONTEXT" modify (PS_COMMENT_ID Number(38,0) NULL);
/

ALTER TABLE "DRE_ATTACHMENT_CONTEXT" add ("SS_ASSISTANT_COMMENT_ID" Number(38,0));
/

ALTER TABLE "DRE_ATTACHMENT_CONTEXT" ADD CONSTRAINT "DRE_AC_CHECK_1" CHECK ((PS_COMMENT_ID is not null) or (SS_ASSISTANT_COMMENT_ID is not null) )
/




/* DPL_PI_VERSION */

ALTER TABLE "DPL_PI_VERSION" add (
  "IS_TRANSMITTED_TO_DWH" Number(1,0) NULL
)
/

update DPL_PI_VERSION 
set IS_TRANSMITTED_TO_DWH = 0;
/

commit;
/

ALTER TABLE "DPL_PI_VERSION" modify (
  "IS_TRANSMITTED_TO_DWH" Number(1,0) NOT NULL
)
/

/* LPL_SPECIAL_CM_RATIO and LPL_SPECIAL_CM_RATIO_ITEM */

delete from LPL_SPECIAL_CM_RATIO_ITEM;
delete from LPL_SPECIAL_CAR_MODEL_RATIO;
commit;


/* LPL_SPECIAL_CM_RATIO */


ALTER TABLE "LPL_SPECIAL_CAR_MODEL_RATIO" DROP CONSTRAINT "AK_LPL_SPECIAL_CM_RATIO_1"
/

ALTER TABLE "LPL_SPECIAL_CAR_MODEL_RATIO" DROP CONSTRAINT "REL_LPL_SPECIAL_CM_RATIO_1"
/

DROP INDEX IDX_LPL_SPECIAL_CM_RATIO_1;
/

ALTER TABLE "LPL_SPECIAL_CAR_MODEL_RATIO" rename column CUSTOMER_CATEGORY_ID to SPECIAL_CMR_CC_CONTEXT_ID;
/

ALTER TABLE "LPL_SPECIAL_CAR_MODEL_RATIO" ADD CONSTRAINT "AK_LPL_SPECIAL_CM_RATIO_1" UNIQUE ("YEAR","SPECIAL_CMR_CC_CONTEXT_ID")
/


/* LPL_SPECIAL_CM_RATIO_ITEM */

ALTER TABLE "LPL_SPECIAL_CM_RATIO_ITEM" DROP CONSTRAINT "AK_LPL_SCM_RATIO_ITEM_1"
/
/*DROP INDEX "AK_LPL_SCM_RATIO_ITEM_1"*/



ALTER TABLE "LPL_SPECIAL_CM_RATIO_ITEM" MODIFY ("MONTH" NULL)
/

CREATE UNIQUE INDEX "UIDX_LPL_SCM_RATIO_ITEM_2" ON "LPL_SPECIAL_CM_RATIO_ITEM" ("SPECIAL_CAR_MODEL_RATIO_ID","CAR_MODEL_ID","MONTH")
/




/* NEW ENTITIES */

CREATE SEQUENCE "S_DPL_SS_ASSISTANT_COMMENT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LSY_PROPERTY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_DSY_PROPERTY_VALUE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_SPECIAL_CMR_CC_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_UPE_CC_CONTEXT"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_UPE"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_UPE_ITEM"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE "S_LPL_UPE_ITEM_HISTORY"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE "DPL_SS_ASSISTANT_COMMENT"(
  "SS_ASSISTANT_COMMENT_ID" Number(38,0) NOT NULL,
  "SS_ASSISTANT_ID" Number(38,0) NOT NULL,
  "SS_ASSISTANT_COMMENT" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DPL_SS_AC_1" ON "DPL_SS_ASSISTANT_COMMENT" ("SS_ASSISTANT_COMMENT_ID")
/

ALTER TABLE "DPL_SS_ASSISTANT_COMMENT" ADD CONSTRAINT "PK_DPL_SS_ASSISTANT_COMMENT" PRIMARY KEY ("SS_ASSISTANT_COMMENT_ID")
   USING INDEX "UIDX_DPL_SS_AC_1"
/

CREATE TRIGGER "TI_DPL_SS_ASSISTANT_COMMENT"
  BEFORE INSERT
  ON "DPL_SS_ASSISTANT_COMMENT"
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

CREATE TRIGGER "TU_DPL_SS_ASSISTANT_COMMENT"
  BEFORE UPDATE
  ON "DPL_SS_ASSISTANT_COMMENT"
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



CREATE TABLE "LSY_PROPERTY"(
  "PROPERTY_ID" Number(38,0) NOT NULL,
  "PROPERTY_CODE" Varchar2(30 ) NOT NULL,
  "PROPERTY_DATA_TYPE" Char(1 ) NOT NULL
        CHECK (PROPERTY_DATA_TYPE in ('I', 'D', 'S', 'C')),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LSY_PROPERTY_1" ON "LSY_PROPERTY" ("PROPERTY_ID")
/

CREATE UNIQUE INDEX "UIDX_LSY_PROPERTY_2" ON "LSY_PROPERTY" ("PROPERTY_CODE")
/

ALTER TABLE "LSY_PROPERTY" ADD CONSTRAINT "PK_LSY_PROPERTY" PRIMARY KEY ("PROPERTY_ID")
   USING INDEX "UIDX_LSY_PROPERTY_1"
/

ALTER TABLE "LSY_PROPERTY" ADD CONSTRAINT "AK_LSY_PROPERTY_1" UNIQUE ("PROPERTY_CODE")
   USING INDEX "UIDX_LSY_PROPERTY_2"
/

CREATE TRIGGER "TI_LSY_PROPERTY"
  BEFORE INSERT
  ON "LSY_PROPERTY"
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

CREATE TRIGGER "TU_LSY_PROPERTY"
  BEFORE UPDATE
  ON "LSY_PROPERTY"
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



CREATE TABLE "DSY_PROPERTY_VALUE"(
  "PROPERTY_VALUE_ID" Number(38,0) NOT NULL,
  "INTEGER_VALUE" Number(10,0),
  "DATE_TIME_VALE" Date,
  "STRING_VALUE" NVarchar2(1000),
  "CLOB_VALUE" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_PROPERTY_VALUE_1" ON "DSY_PROPERTY_VALUE" ("PROPERTY_VALUE_ID")
/

ALTER TABLE "DSY_PROPERTY_VALUE" ADD CONSTRAINT "PK_DSY_PROPERTY_VALUE" PRIMARY KEY ("PROPERTY_VALUE_ID")
   USING INDEX "UIDX_DSY_PROPERTY_VALUE_1"
/

CREATE TRIGGER "TI_DSY_PROPERTY_VALUE"
  BEFORE INSERT
  ON "DSY_PROPERTY_VALUE"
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

CREATE TRIGGER "TU_DSY_PROPERTY_VALUE"
  BEFORE UPDATE
  ON "DSY_PROPERTY_VALUE"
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



CREATE TABLE "DSY_USER_PROPERTY_VALUE"(
  "PROPERTY_VALUE_ID" Number(38,0) NOT NULL,
  "PROPERTY_ID" Number(38,0) NOT NULL,
  "USER_ID" Number(38,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_DSY_USER_PROPERTY_VALUE_1" ON "DSY_USER_PROPERTY_VALUE" ("PROPERTY_VALUE_ID")
/

CREATE UNIQUE INDEX "UIDX_DSY_USER_PROPERTY_VALUE_2" ON "DSY_USER_PROPERTY_VALUE" ("PROPERTY_ID","USER_ID")
/

ALTER TABLE "DSY_USER_PROPERTY_VALUE" ADD CONSTRAINT "PK_DSY_USER_PROPERTY_VALUE" PRIMARY KEY ("PROPERTY_VALUE_ID")
   USING INDEX "UIDX_DSY_USER_PROPERTY_VALUE_1"
/

CREATE TRIGGER "TI_DSY_USER_PROPERTY_VALUE"
  BEFORE INSERT
  ON "DSY_USER_PROPERTY_VALUE"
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

CREATE TRIGGER "TU_DSY_USER_PROPERTY_VALUE"
  BEFORE UPDATE
  ON "DSY_USER_PROPERTY_VALUE"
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



CREATE TABLE "LPL_SPECIAL_CMR_CC_CONTEXT"(
  "SPECIAL_CMR_CC_CONTEXT_ID" Number(38,0) NOT NULL,
  "CC_STRUCTURE_ID" Number(38,0) NOT NULL,
  "CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_SPECIAL_CMR_CCC_1" ON "LPL_SPECIAL_CMR_CC_CONTEXT" ("SPECIAL_CMR_CC_CONTEXT_ID")
/

CREATE UNIQUE INDEX "UIDX_LPL_SPECIAL_CMR_CCC_2" ON "LPL_SPECIAL_CMR_CC_CONTEXT" ("CC_STRUCTURE_ID","CUSTOMER_CATEGORY_ID")
/

ALTER TABLE "LPL_SPECIAL_CMR_CC_CONTEXT" ADD CONSTRAINT "PK_LPL_SPECIAL_CMR_CCC" PRIMARY KEY ("SPECIAL_CMR_CC_CONTEXT_ID")
   USING INDEX "UIDX_LPL_SPECIAL_CMR_CCC_1"
/

ALTER TABLE "LPL_SPECIAL_CMR_CC_CONTEXT" ADD CONSTRAINT "AK_LPL_SPECIAL_CMR_CCC_1" UNIQUE ("CC_STRUCTURE_ID","CUSTOMER_CATEGORY_ID")
   USING INDEX "UIDX_LPL_SPECIAL_CMR_CCC_2"
/

CREATE TRIGGER "TI_LPL_SPECIAL_CMR_CC_CONTEXT"
  BEFORE INSERT
  ON "LPL_SPECIAL_CMR_CC_CONTEXT"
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

CREATE TRIGGER "TU_LPL_SPECIAL_CMR_CC_CONTEXT"
  BEFORE UPDATE
  ON "LPL_SPECIAL_CMR_CC_CONTEXT"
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



CREATE TABLE "LPL_UPE_CC_CONTEXT"(
  "UPE_CC_CONTEXT_ID" Number(38,0) NOT NULL,
  "CC_STRUCTURE_ID" Number(38,0) NOT NULL,
  "CUSTOMER_CATEGORY_ID" Number(38,0) NOT NULL,
  "ACTIVE" Number(1,0) NOT NULL,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_UPE_CC_CONTEXT_1" ON "LPL_UPE_CC_CONTEXT" ("UPE_CC_CONTEXT_ID")
/

CREATE UNIQUE INDEX "UIDX_LPL_UPE_CC_CONTEXT_2" ON "LPL_UPE_CC_CONTEXT" ("CC_STRUCTURE_ID","CUSTOMER_CATEGORY_ID")
/

ALTER TABLE "LPL_UPE_CC_CONTEXT" ADD CONSTRAINT "PK_LPL_UPE_CC_CONTEXT" PRIMARY KEY ("UPE_CC_CONTEXT_ID")
   USING INDEX "UIDX_LPL_UPE_CC_CONTEXT_1"
/

ALTER TABLE "LPL_UPE_CC_CONTEXT" ADD CONSTRAINT "AK_LPL_UPE_CC_CONTEXT_1" UNIQUE ("CC_STRUCTURE_ID","CUSTOMER_CATEGORY_ID")
   USING INDEX "UIDX_LPL_UPE_CC_CONTEXT_2"
/

CREATE TRIGGER "TI_LPL_UPE_CC_CONTEXT"
  BEFORE INSERT
  ON "LPL_UPE_CC_CONTEXT"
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

CREATE TRIGGER "TU_LPL_UPE_CC_CONTEXT"
  BEFORE UPDATE
  ON "LPL_UPE_CC_CONTEXT"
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



CREATE TABLE "LPL_UPE"(
  "UPE_ID" Number(38,0) NOT NULL,
  "YEAR" Number(4,0) NOT NULL
        CHECK (YEAR >= 1980 and YEAR < 2050),
  "UPE_CC_CONTEXT_ID" Number(38,0) NOT NULL,
  "DESCRIPTION" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_UPE_1" ON "LPL_UPE" ("UPE_ID")
/

ALTER TABLE "LPL_UPE" ADD CONSTRAINT "PK_LPL_UPE" PRIMARY KEY ("UPE_ID")
   USING INDEX "UIDX_LPL_UPE_1"
/

ALTER TABLE "LPL_UPE" ADD CONSTRAINT "AK_LPL_UPE_1" UNIQUE ("YEAR","UPE_CC_CONTEXT_ID")
/

CREATE TRIGGER "TI_LPL_UPE"
  BEFORE INSERT
  ON "LPL_UPE"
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

CREATE TRIGGER "TU_LPL_UPE"
  BEFORE UPDATE
  ON "LPL_UPE"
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



CREATE TABLE "LPL_UPE_ITEM"(
  "UPE_ITEM_ID" Number(38,0) NOT NULL,
  "UPE_ID" Number(38,0) NOT NULL,
  "CAR_MODEL_ID" Number(38,0) NOT NULL,
  "MONTH" Char(2 )
        CHECK (MONTH in ('01', '02', '03', '04', '05', '06', '07', 
'08', '09', '10', '11', '12')),
  "UPE" Number(20,2),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_PLP_UPE_ITEM_1" ON "LPL_UPE_ITEM" ("UPE_ITEM_ID")
/

ALTER TABLE "LPL_UPE_ITEM" ADD CONSTRAINT "PK_PLP_UPE_ITEM" PRIMARY KEY ("UPE_ITEM_ID")
   USING INDEX "UIDX_PLP_UPE_ITEM_1"
/

CREATE TRIGGER "TI_LPL_UPE_ITEM"
  BEFORE INSERT
  ON "LPL_UPE_ITEM"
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

CREATE TRIGGER "TU_LPL_UPE_ITEM"
  BEFORE UPDATE
  ON "LPL_UPE_ITEM"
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



CREATE TABLE "LPL_UPE_ITEM_HISTORY"(
  "UPE_ITEM_HISTORY_ID" Number(38,0) NOT NULL,
  "UPE_ITEM_ID" Number(38,0) NOT NULL,
  "UPE" Number(20,2),
  "DESCRIPTION" NClob,
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

CREATE UNIQUE INDEX "UIDX_LPL_UPE_ITEM_HISTORY_1" ON "LPL_UPE_ITEM_HISTORY" ("UPE_ITEM_HISTORY_ID")
/

ALTER TABLE "LPL_UPE_ITEM_HISTORY" ADD CONSTRAINT "PK_LPL_UPE_ITEM_HISTORY" PRIMARY KEY ("UPE_ITEM_HISTORY_ID")
   USING INDEX "UIDX_LPL_UPE_ITEM_HISTORY_1"
/

CREATE TRIGGER "TI_LPL_UPE_ITEM_HISTORY"
  BEFORE INSERT
  ON "LPL_UPE_ITEM_HISTORY"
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

CREATE TRIGGER "TU_LPL_UPE_ITEM_HISTORY"
  BEFORE UPDATE
  ON "LPL_UPE_ITEM_HISTORY"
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

CREATE INDEX "IDX_DPL_SS_ASSISTANT_COMMENT_1" ON "DPL_SS_ASSISTANT_COMMENT" ("SS_ASSISTANT_ID") 
/
ALTER TABLE "DPL_SS_ASSISTANT_COMMENT" ADD CONSTRAINT "REL_DPL_SS_ASSISTANT_COMMENT_1" FOREIGN KEY ("SS_ASSISTANT_ID") REFERENCES "DPL_SS_ASSISTANT" ("SS_ASSISTANT_ID")
/
CREATE INDEX "IDX_DRE_ATTACHEMENT_CONTEXT_2" ON "DRE_ATTACHMENT_CONTEXT" ("SS_ASSISTANT_COMMENT_ID") 
/
ALTER TABLE "DRE_ATTACHMENT_CONTEXT" ADD CONSTRAINT "REL_DRE_ATTACHEMENT_CONTEXT_2" FOREIGN KEY ("SS_ASSISTANT_COMMENT_ID") REFERENCES "DPL_SS_ASSISTANT_COMMENT" ("SS_ASSISTANT_COMMENT_ID")
/
ALTER TABLE "DSY_USER_PROPERTY_VALUE" ADD CONSTRAINT "REL_DSY_USER_PROPERTY_VALUE_1" FOREIGN KEY ("PROPERTY_VALUE_ID") REFERENCES "DSY_PROPERTY_VALUE" ("PROPERTY_VALUE_ID")
/
CREATE INDEX "IDX_DSY_USER_PROPERTY_VALUE_2" ON "DSY_USER_PROPERTY_VALUE" ("PROPERTY_ID") 
/
ALTER TABLE "DSY_USER_PROPERTY_VALUE" ADD CONSTRAINT "REL_DSY_USER_PROPERTY_VALUE_2" FOREIGN KEY ("PROPERTY_ID") REFERENCES "LSY_PROPERTY" ("PROPERTY_ID")
/
CREATE INDEX "IDX_DSY_USER_PROPERTY_VALUE_3" ON "DSY_USER_PROPERTY_VALUE" ("USER_ID") 
/
ALTER TABLE "DSY_USER_PROPERTY_VALUE" ADD CONSTRAINT "REL_DSY_USER_PROPERTY_VALUE_3" FOREIGN KEY ("USER_ID") REFERENCES "DSY_USER" ("USER_ID")
/
CREATE INDEX "IDX_LPL_SPECIAL_CMR_CCC_1" ON "LPL_SPECIAL_CMR_CC_CONTEXT" ("CC_STRUCTURE_ID") 
/
ALTER TABLE "LPL_SPECIAL_CMR_CC_CONTEXT" ADD CONSTRAINT "REL_LPL_SPECIAL_CMR_CCC_1" FOREIGN KEY ("CC_STRUCTURE_ID") REFERENCES "LCU_CC_STRUCTURE" ("CC_STRUCTURE_ID")
/
CREATE INDEX "IDX_LPL_SPECIAL_CMR_CCC_2" ON "LPL_SPECIAL_CMR_CC_CONTEXT" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LPL_SPECIAL_CMR_CC_CONTEXT" ADD CONSTRAINT "REL_LPL_SPECIAL_CMR_CCC_2" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/
CREATE INDEX "IDX_LPL_UPE_CC_CONTEXT_1" ON "LPL_UPE_CC_CONTEXT" ("CC_STRUCTURE_ID") 
/
ALTER TABLE "LPL_UPE_CC_CONTEXT" ADD CONSTRAINT "REL_LPL_UPE_CC_CONTEXT_1" FOREIGN KEY ("CC_STRUCTURE_ID") REFERENCES "LCU_CC_STRUCTURE" ("CC_STRUCTURE_ID")
/
CREATE INDEX "IDX_LPL_UPE_CC_CONTEXT_2" ON "LPL_UPE_CC_CONTEXT" ("CUSTOMER_CATEGORY_ID") 
/
ALTER TABLE "LPL_UPE_CC_CONTEXT" ADD CONSTRAINT "REL_LPL_UPE_CC_CONTEXT_2" FOREIGN KEY ("CUSTOMER_CATEGORY_ID") REFERENCES "LCU_CUSTOMER_CATEGORY" ("CUSTOMER_CATEGORY_ID")
/
CREATE INDEX "IDX_LPL_UPE_ITEM_1" ON "LPL_UPE_ITEM" ("UPE_ID") 
/
ALTER TABLE "LPL_UPE_ITEM" ADD CONSTRAINT "REL_LPL_UPE_ITEM_1" FOREIGN KEY ("UPE_ID") REFERENCES "LPL_UPE" ("UPE_ID")
/
CREATE INDEX "IDX_LPL_UPE_ITEM_2" ON "LPL_UPE_ITEM" ("CAR_MODEL_ID") 
/
ALTER TABLE "LPL_UPE_ITEM" ADD CONSTRAINT "REL_LPL_UPE_ITEM_2" FOREIGN KEY ("CAR_MODEL_ID") REFERENCES "LCA_CAR_MODEL" ("CAR_MODEL_ID")
/
CREATE INDEX "IDX_LPL_UPE_ITEM_HISTORY_1" ON "LPL_UPE_ITEM_HISTORY" ("UPE_ITEM_ID") 
/
ALTER TABLE "LPL_UPE_ITEM_HISTORY" ADD CONSTRAINT "REL_LPL_UPE_ITEM_HISTORY_1" FOREIGN KEY ("UPE_ITEM_ID") REFERENCES "LPL_UPE_ITEM" ("UPE_ITEM_ID")
/
CREATE INDEX "IDX_LPL_UPE_1" ON "LPL_UPE" ("UPE_CC_CONTEXT_ID") 
/
ALTER TABLE "LPL_UPE" ADD CONSTRAINT "REL_LPL_UPE_1" FOREIGN KEY ("UPE_CC_CONTEXT_ID") REFERENCES "LPL_UPE_CC_CONTEXT" ("UPE_CC_CONTEXT_ID")
/

CREATE INDEX "IDX_LPL_SPECIAL_CM_RATIO_1" ON "LPL_SPECIAL_CAR_MODEL_RATIO" ("SPECIAL_CMR_CC_CONTEXT_ID") 
/
ALTER TABLE "LPL_SPECIAL_CAR_MODEL_RATIO" ADD CONSTRAINT "REL_LPL_SPECIAL_CM_RATIO_1" FOREIGN KEY ("SPECIAL_CMR_CC_CONTEXT_ID") REFERENCES "LPL_SPECIAL_CMR_CC_CONTEXT" ("SPECIAL_CMR_CC_CONTEXT_ID")
/


/* Modification of price fields */

ALTER TABLE "DPL_SS_AA_ITEM_HISTORY" MODIFY ("UPE" Number(20,2))
/











