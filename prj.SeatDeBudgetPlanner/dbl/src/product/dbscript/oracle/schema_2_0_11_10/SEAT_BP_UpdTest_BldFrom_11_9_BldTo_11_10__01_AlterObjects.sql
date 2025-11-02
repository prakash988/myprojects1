/*
  Alter objects

  (c) 2020 Baader Computer, Roman Kunovsky
*/

ALTER TABLE TPL_GS_ACTION_CC DROP CONSTRAINT REL_TPL_GS_ACTION_CC_1
/

ALTER TABLE TPL_GS_AD_ATTACHMENT DROP CONSTRAINT REL_TPL_GS_AD_ATTACHMENT_2
/

ALTER TABLE TPL_GS_AD_ATTACHMENT DROP CONSTRAINT REL_TPL_GS_AD_ATTACHMENT_1
/

ALTER TABLE TPL_GS_APPLICATION DROP CONSTRAINT REL_TPL_GS_ACTION_DEF_1
/

DROP TRIGGER TU_TPL_GS_ACTION_CC
/

DROP TRIGGER TI_TPL_GS_ACTION_CC
/

DROP INDEX IDX_TPL_GS_ACTION_CC_1
/

ALTER TABLE TPL_GS_ACTION_CC DROP CONSTRAINT PK_TPL_GS_ACTION_CC
/

DROP INDEX UIDX_TPL_GS_ACTION_CC_1
/

ALTER TABLE TPL_GS_ACTION_CC DROP CONSTRAINT AK_TPL_GS_ACTION_CC_1
/

DROP TABLE TPL_GS_ACTION_CC
/

DROP TRIGGER TU_TPL_GS_AD_ATTACHMENT
/

DROP TRIGGER TI_TPL_GS_AD_ATTACHMENT
/

DROP INDEX IDX_TPL_GS_AD_ATTACHMENT_2
/

DROP INDEX IDX_TPL_GS_AD_ATTACHMENT_1
/

ALTER TABLE TPL_GS_AD_ATTACHMENT DROP CONSTRAINT PK_TPL_GS_AD_ATTACHMENT
/

DROP INDEX UIDX_TPL_GS_AD_ATTACHMENT_1
/

DROP TABLE TPL_GS_AD_ATTACHMENT
/

DROP TRIGGER TU_TPL_GS_ATTACHMENT
/

DROP TRIGGER TI_TPL_GS_ATTACHMENT
/

ALTER TABLE TPL_GS_ATTACHMENT DROP CONSTRAINT PK_TPL_GS_ATTACHMENT
/

DROP INDEX UIDX_TPL_GS_ATTACHMENT_1
/

DROP TABLE TPL_GS_ATTACHMENT
/

DROP TRIGGER TU_TPL_GS_APPLICATION
/

DROP TRIGGER TI_TPL_GS_APPLICATION
/

DROP INDEX IDX_TPL_GS_ACTION_DEF_1
/

ALTER TABLE TPL_GS_APPLICATION DROP CONSTRAINT PK_TPL_GS_APPLICATION
/


DROP INDEX UIDX_TPL_GS_APPLICATION
/

DROP TABLE TPL_GS_APPLICATION
/

DROP TRIGGER TU_TPL_GS_ACTION_DEF
/

DROP TRIGGER TI_TPL_GS_ACTION_DEF
/

ALTER TABLE TPL_GS_ACTION_DEF DROP CONSTRAINT PK_TPL_GS_ACTION_DEF
/

DROP INDEX UIDX_TPL_GS_ACTION_DEF
/

DROP TABLE TPL_GS_ACTION_DEF
/

CREATE SEQUENCE S_TPA_VKF_INCENTIVE_ACTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_TPA_VKF_APPLICATION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_TPA_VKF_BANK_ACTION_GROUP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_TPA_VKF_BANK_SUBVENTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_TPA_VKF_CAR
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_TPA_VKF_CAR_NADIN_ACTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE TPA_VKF_INCENTIVE_ACTION(
  VKF_INCENTIVE_ACTION_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_ID Number(38,0),
  YEAR Number(4,0)
        CONSTRAINT YEAR_CHECK_20 CHECK (YEAR >= 1980 and YEAR < 2050),
  ACTION_CODE Varchar2(30 ),
  ACTION_NAME Varchar2(100 ),
  VALID_SINCE Date,
  VALID_UNTIL Date,
  ACTION_STATE Char(1 )
        CONSTRAINT EXT_INCEN_ACTION_STATE_CHECK_2 CHECK (ACTION_STATE in ('D', 'N', 'F', 'B', 'A', 'C', 'X')),
  ACCOUNT_NAME Varchar2(100 ),
  BUDGET_NAME Varchar2(100 ),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/



CREATE UNIQUE INDEX UIDX_TPA_VKF_IA_1 ON TPA_VKF_INCENTIVE_ACTION (VKF_INCENTIVE_ACTION_ID)
/

CREATE INDEX IDX_TPA_VKF_INCENTIVE_ACTION_1 ON TPA_VKF_INCENTIVE_ACTION (PROMOTE_ACTION_ID)
/

ALTER TABLE TPA_VKF_INCENTIVE_ACTION ADD CONSTRAINT PK_TPA_VKF_INCENTIVE_ACTION PRIMARY KEY (VKF_INCENTIVE_ACTION_ID)
   USING INDEX UIDX_TPA_VKF_IA_1
/

CREATE TRIGGER TI_TPA_VKF_INCENTIVE_ACTION
  BEFORE INSERT
  ON TPA_VKF_INCENTIVE_ACTION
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

CREATE TRIGGER TU_TPA_VKF_INCENTIVE_ACTION
  BEFORE UPDATE
  ON TPA_VKF_INCENTIVE_ACTION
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


CREATE TABLE TPA_VKF_APPLICATION(
  VKF_APPLICATION_ID Number(38,0) NOT NULL,
  VKF_INCENTIVE_ACTION_ID Number(38,0),
  APPLICATION_STATE Char(1 )
        CONSTRAINT EXT_APPLICATION_STATE_CHECK CHECK (APPLICATION_STATE in ('N', 'G', 'B', 'E', 'A', 'L')),
  AMOUNT Integer,
  DEALER_NUMBER Varchar2(10 ),
  COMMISSION_NUMBER Varchar2(6 ),
  COMMISSION_YEAR Number(4,0)
        CONSTRAINT YEAR_CHECK_21 CHECK (COMMISSION_YEAR >= 1980 and COMMISSION_YEAR < 2050),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_TPA_VKF_APPLICATION_1 ON TPA_VKF_APPLICATION (VKF_APPLICATION_ID)
/

CREATE INDEX IDX_TPA_VKF_APPLICATION_1 ON TPA_VKF_APPLICATION (VKF_INCENTIVE_ACTION_ID)
/

ALTER TABLE TPA_VKF_APPLICATION ADD CONSTRAINT PK_TPA_VKF_APPLICATION PRIMARY KEY (VKF_APPLICATION_ID)
   USING INDEX UIDX_TPA_VKF_APPLICATION_1
/

CREATE TRIGGER TI_TPA_VKF_APPLICATION
  BEFORE INSERT
  ON TPA_VKF_APPLICATION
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

CREATE TRIGGER TU_TPA_VKF_APPLICATION
  BEFORE UPDATE
  ON TPA_VKF_APPLICATION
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






CREATE TABLE TPA_VKF_BANK_ACTION_GROUP(
  VKF_BANK_ACTION_GROUP_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_ID Number(38,0),
  ACTION_GROUP_NAME Varchar2(100 ),
  VALID_SINCE Date,
  VALID_UNTIL Date,
  PROMOTION_TYPE_NAME Varchar2(100 ),
  RESPONSIBLE_USER_ROLE_NAME Varchar2(100 ),
  INVOICE_RECIPIENT_UR_NAME Varchar2(100 ),
  INVOICE_ISSUER_NAME Varchar2(100 ),
  CREATED_BY_USER_NAME Varchar2(100 ),
  CREATED_AT Date,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_TPA_VKF_BA_GROUP_1 ON TPA_VKF_BANK_ACTION_GROUP (VKF_BANK_ACTION_GROUP_ID)
/

CREATE INDEX IDX_TPA_VKF_BA_GROUP_1 ON TPA_VKF_BANK_ACTION_GROUP (PROMOTE_ACTION_ID)
/

ALTER TABLE TPA_VKF_BANK_ACTION_GROUP ADD CONSTRAINT PK_TPA_VKF_BANK_ACTION_GROUP PRIMARY KEY (VKF_BANK_ACTION_GROUP_ID)
   USING INDEX UIDX_TPA_VKF_BA_GROUP_1
/

CREATE TRIGGER TI_TPA_VKF_BANK_ACTION_GROUP
  BEFORE INSERT
  ON TPA_VKF_BANK_ACTION_GROUP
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

CREATE TRIGGER TU_TPA_VKF_BANK_ACTION_GROUP
  BEFORE UPDATE
  ON TPA_VKF_BANK_ACTION_GROUP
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


CREATE TABLE TPA_VKF_BANK_SUBVENTION(
  VKF_BANK_SUBVENTION_ID Number(38,0) NOT NULL,
  VKF_BANK_ACTION_GROUP_ID Number(38,0),
  AMOUNT Integer,
  DEALER_NUMBER Varchar2(10 ),
  COMMISSION_NUMBER Varchar2(6 ),
  COMMISSION_YEAR Number(4,0)
        CONSTRAINT YEAR_CHECK_22 CHECK (COMMISSION_YEAR >= 1980 and COMMISSION_YEAR < 2050),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_TPA_VKF_BANK_SUBVENTION_1 ON TPA_VKF_BANK_SUBVENTION (VKF_BANK_SUBVENTION_ID)
/

CREATE INDEX IDX_TPA_VKF_BANK_SUBVENTION_1 ON TPA_VKF_BANK_SUBVENTION (VKF_BANK_ACTION_GROUP_ID)
/

ALTER TABLE TPA_VKF_BANK_SUBVENTION ADD CONSTRAINT PK_TPA_VKF_BANK_SUBVENTION PRIMARY KEY (VKF_BANK_SUBVENTION_ID)
   USING INDEX UIDX_TPA_VKF_BANK_SUBVENTION_1
/

CREATE TRIGGER TI_TPA_VKF_BANK_SUBVENTION
  BEFORE INSERT
  ON TPA_VKF_BANK_SUBVENTION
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

CREATE TRIGGER TU_TPA_VKF_BANK_SUBVENTION
  BEFORE UPDATE
  ON TPA_VKF_BANK_SUBVENTION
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



CREATE TABLE TPA_VKF_CAR(
  VKF_CAR_ID Number(38,0) NOT NULL,
  COMMISSION_NUMBER Varchar2(6 ) NOT NULL,
  COMMISSION_YEAR Number(4,0) NOT NULL
        CONSTRAINT YEAR_CHECK_23 CHECK (COMMISSION_YEAR >= 1980 and COMMISSION_YEAR < 2050),
  CAR_BRAND Char(1 )
        CONSTRAINT CAR_BRAND_CHECK_2 CHECK (CAR_BRAND in ('S', 'C')),
  CAR_MODEL_CODE Varchar2(30 ),
  CUSTOMER_CATEGORY_CODE Varchar2(30 ),
  DEALER_NUMBER Varchar2(5 ),
  AK_DATE Date,
  AE_DATE Date,
  INVOICE_DATE Date,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_TPA_VKF_CAR_1 ON TPA_VKF_CAR (VKF_CAR_ID)
/

ALTER TABLE TPA_VKF_CAR ADD CONSTRAINT PK_TPA_VKF_CAR PRIMARY KEY (VKF_CAR_ID)
   USING INDEX UIDX_TPA_VKF_CAR_1
/

ALTER TABLE TPA_VKF_CAR ADD CONSTRAINT AK_TPA_VKF_CAR_1 UNIQUE (COMMISSION_NUMBER,COMMISSION_YEAR)
/

CREATE TRIGGER TI_TPA_VKF_CAR
  BEFORE INSERT
  ON TPA_VKF_CAR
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

CREATE TRIGGER TU_TPA_VKF_CAR
  BEFORE UPDATE
  ON TPA_VKF_CAR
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



CREATE TABLE TPA_VKF_CAR_NADIN_ACTION(
  VKF_CAR_NADIN_ACTION_ID Number(38,0) NOT NULL,
  VKF_CAR_ID Number(38,0) NOT NULL,
  COMMISSION_NUMBER Varchar2(6 ) NOT NULL,
  COMMISSION_YEAR Number(4,0) NOT NULL
        CONSTRAINT YEAR_CHECK_24 CHECK (COMMISSION_YEAR >= 1980 and COMMISSION_YEAR < 2050),
  NADIN_ACTION_CODE Varchar2(100 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_TPA_VKF_CAR_NADIN_ACT_1 ON TPA_VKF_CAR_NADIN_ACTION (VKF_CAR_NADIN_ACTION_ID)
/

CREATE INDEX IDX_TPA_VKF_CAR_NADIN_ACTION_1 ON TPA_VKF_CAR_NADIN_ACTION (VKF_CAR_ID)
/

CREATE INDEX IDX_TPA_VKF_CAR_NADIN_ACTION_2 ON TPA_VKF_CAR_NADIN_ACTION (COMMISSION_NUMBER,COMMISSION_YEAR)
/

ALTER TABLE TPA_VKF_CAR_NADIN_ACTION ADD CONSTRAINT PK_TPA_VKF_CAR_NADIN_ACTION PRIMARY KEY (VKF_CAR_NADIN_ACTION_ID)
   USING INDEX UIDX_TPA_VKF_CAR_NADIN_ACT_1
/

CREATE TRIGGER TI_TPA_VKF_CAR_NADIN_ACTION
  BEFORE INSERT
  ON TPA_VKF_CAR_NADIN_ACTION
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

CREATE TRIGGER TU_TPA_VKF_CAR_NADIN_ACTION
  BEFORE UPDATE
  ON TPA_VKF_CAR_NADIN_ACTION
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


CREATE VIEW V_ESR_VKF_INCENTIVE_ACTION
  (VKF_INCENTIVE_ACTION_ID, 
PROMOTE_ACTION_ID,
YEAR,
ACTION_CODE,
ACTION_NAME,
VALID_SINCE,
VALID_UNTIL,
ACTION_STATE,
ACCOUNT_NAME,
BUDGET_NAME)

 AS
  select 
  ia.VKF_INCENTIVE_ACTION_ID as VKF_INCENTIVE_ACTION_ID, 
  ia.PROMOTE_ACTION_ID as PROMOTE_ACTION_ID,
  ia.YEAR as YEAR,
  ia.ACTION_CODE as ACTION_CODE,
  ia.ACTION_NAME as ACTION_NAME,
  ia.VALID_SINCE as VALID_SINCE,
  ia.VALID_UNTIL as VALID_UNTIL,
  ia.ACTION_STATE as ACTION_STATE,
  ia.ACCOUNT_NAME as ACCOUNT_NAME,
  ia.BUDGET_NAME as BUDGET_NAME
 from TPA_VKF_INCENTIVE_ACTION ia
/

CREATE VIEW V_ESR_VKF_APPLICATION
  (VKF_APPLICATION_ID,       
VKF_INCENTIVE_ACTION_ID,
APPLICATION_STATE,
AMOUNT,
DEALER_NUMBER,
COMMISSION_NUMBER,
COMMISSION_YEAR)

 AS
  select
  a.VKF_APPLICATION_ID as VKF_APPLICATION_ID,       
  a.VKF_INCENTIVE_ACTION_ID as VKF_INCENTIVE_ACTION_ID,
  a.APPLICATION_STATE as APPLICATION_STATE,
  a.AMOUNT as AMOUNT,
  a.DEALER_NUMBER as DEALER_NUMBER,
  a.COMMISSION_NUMBER as COMMISSION_NUMBER,
  a.COMMISSION_YEAR as COMMISSION_YEAR 

from TPA_VKF_APPLICATION a
/


CREATE VIEW V_ESR_VKF_BANK_ACTION_GROUP
  (VKF_BANK_ACTION_GROUP_ID,
PROMOTE_ACTION_ID,
ACTION_GROUP_NAME,
VALID_SINCE,
VALID_UNTIL,
PROMOTION_TYPE_NAME,
RESPONSIBLE_USER_ROLE_NAME,
INVOICE_RECIPIENT_UR_NAME,
INVOICE_ISSUER_NAME,
CREATED_BY_USER_NAME,
CREATED_AT)

 AS
  select
  bag.VKF_BANK_ACTION_GROUP_ID as VKF_BANK_ACTION_GROUP_ID,
  bag.PROMOTE_ACTION_ID as PROMOTE_ACTION_ID,
  bag.ACTION_GROUP_NAME as ACTION_GROUP_NAME,
  bag.VALID_SINCE as VALID_SINCE,
  bag.VALID_UNTIL as VALID_UNTIL,
  bag.PROMOTION_TYPE_NAME as PROMOTION_TYPE_NAME,
  bag.RESPONSIBLE_USER_ROLE_NAME as RESPONSIBLE_USER_ROLE_NAME,
  bag.INVOICE_RECIPIENT_UR_NAME as INVOICE_RECIPIENT_UR_NAME,
  bag.INVOICE_ISSUER_NAME as INVOICE_ISSUER_NAME,
  bag.CREATED_BY_USER_NAME as CREATED_BY_USER_NAME,
  bag.CREATED_AT as CREATED_AT
  
from TPA_VKF_BANK_ACTION_GROUP bag  
/


CREATE VIEW V_ESR_VKF_BANK_SUBVENTION
  (VKF_BANK_SUBVENTION_ID, 
VKF_BANK_ACTION_GROUP_ID,
AMOUNT,
DEALER_NUMBER,
COMMISSION_NUMBER,
COMMISSION_YEAR)

 AS
  select
  bs.VKF_BANK_SUBVENTION_ID as VKF_BANK_SUBVENTION_ID, 
  bs.VKF_BANK_ACTION_GROUP_ID as VKF_BANK_ACTION_GROUP_ID,
  bs.AMOUNT as AMOUNT,
  bs.DEALER_NUMBER as DEALER_NUMBER,
  bs.COMMISSION_NUMBER as COMMISSION_NUMBER,
  bs.COMMISSION_YEAR as COMMISSION_YEAR 

from TPA_VKF_BANK_SUBVENTION bs
/


CREATE VIEW V_ESR_VKF_CAR
  (COMMISSION_NUMBER,
COMMISSION_YEAR,
CAR_BRAND,
CAR_MODEL_CODE,
CUSTOMER_CATEGORY_CODE,
DEALER_NUMBER,
AK_DATE,
AE_DATE,
INVOICE_DATE)

 AS
  select 
  c.COMMISSION_NUMBER as COMMISSION_NUMBER,
  c.COMMISSION_YEAR as COMMISSION_YEAR,
  c.CAR_BRAND as CAR_BRAND,
  c.CAR_MODEL_CODE as CAR_MODEL_CODE,
  c.CUSTOMER_CATEGORY_CODE as CUSTOMER_CATEGORY_CODE,
  c.DEALER_NUMBER as DEALER_NUMBER,
  c.AK_DATE as AK_DATE,
  c.AE_DATE as AE_DATE,
  c.INVOICE_DATE as INVOICE_DATE
from TPA_VKF_CAR c  
/

CREATE VIEW V_ESR_VKF_CAR_NADIN_ACTION
  (COMMISSION_NUMBER,
COMMISSION_YEAR,
NADIN_ACTION_CODE)

 AS
  select 
  cna.COMMISSION_NUMBER as COMMISSION_NUMBER,
  cna.COMMISSION_YEAR as COMMISSION_YEAR,
  cna.NADIN_ACTION_CODE as NADIN_ACTION_CODE
from TPA_VKF_CAR_NADIN_ACTION cna  
/



ALTER TABLE TPA_VKF_INCENTIVE_ACTION ADD CONSTRAINT REL_TPA_VKF_INCENTIVE_ACTION_1 FOREIGN KEY (PROMOTE_ACTION_ID) REFERENCES DPA_PROMOTE_ACTION (PROMOTE_ACTION_ID)
/
ALTER TABLE TPA_VKF_APPLICATION ADD CONSTRAINT REL_TPA_VKF_APPLICATION_1 FOREIGN KEY (VKF_INCENTIVE_ACTION_ID) REFERENCES TPA_VKF_INCENTIVE_ACTION (VKF_INCENTIVE_ACTION_ID)
/
ALTER TABLE TPA_VKF_BANK_ACTION_GROUP ADD CONSTRAINT REL_TPA_VKF_BA_GROUP_1 FOREIGN KEY (PROMOTE_ACTION_ID) REFERENCES DPA_PROMOTE_ACTION (PROMOTE_ACTION_ID)
/
ALTER TABLE TPA_VKF_BANK_SUBVENTION ADD CONSTRAINT REL_TPA_VKF_BANK_SUBVENTION_1 FOREIGN KEY (VKF_BANK_ACTION_GROUP_ID) REFERENCES TPA_VKF_BANK_ACTION_GROUP (VKF_BANK_ACTION_GROUP_ID)
/
ALTER TABLE TPA_VKF_CAR_NADIN_ACTION ADD CONSTRAINT REL_TPA_VKF_CAR_NADIN_ACTION_1 FOREIGN KEY (VKF_CAR_ID) REFERENCES TPA_VKF_CAR (VKF_CAR_ID)
/


