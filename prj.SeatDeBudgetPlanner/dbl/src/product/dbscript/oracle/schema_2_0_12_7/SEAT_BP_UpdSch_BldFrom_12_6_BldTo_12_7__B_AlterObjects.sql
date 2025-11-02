/*
  Alter objects

  (c) 2021 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_DPL_TRANSPORT_PP_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_TRANSPORT_PP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_LSY_TRANSSHIP_POINT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_TRANSPORT_PP_CAR_MODEL
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_TRANSPORT_PP_CM_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_STOCK_PP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_STOCK_PP_CAR_MODEL
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_STOCK_PP_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_STOCK_PP_CM_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_STOCK_PP_CC
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_STOCK_PP_CC_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_CORRECT_PP_CC_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_CORRECTION_PP_CC
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_CORRECT_PP_PC_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_CORRECTION_PP_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_CORRECTION_PP_PR_CODE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_CORRECTION_PP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_CORRECTION_PP_NA
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_CORRECT_PP_NA_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/



ALTER TABLE DSY_SYS_CONFIGURATION ADD NEXT_TRANSPORT_PP_NUMBER Integer
/
ALTER TABLE DSY_SYS_CONFIGURATION ADD NEXT_STOCK_PP_NUMBER Integer
/
ALTER TABLE DSY_SYS_CONFIGURATION ADD NEXT_CORRECTION_PP_NUMBER Integer
/

update DSY_SYS_CONFIGURATION
set NEXT_TRANSPORT_PP_NUMBER = 1000002,
    NEXT_STOCK_PP_NUMBER = 1000002,
    NEXT_CORRECTION_PP_NUMBER = 1000002;

commit;    


ALTER TABLE DSY_SYS_CONFIGURATION MODIFY NEXT_TRANSPORT_PP_NUMBER NOT NULL
/
ALTER TABLE DSY_SYS_CONFIGURATION MODIFY NEXT_STOCK_PP_NUMBER NOT NULL
/
ALTER TABLE DSY_SYS_CONFIGURATION MODIFY NEXT_CORRECTION_PP_NUMBER NOT NULL
/



CREATE TABLE DPL_TRANSPORT_PP_HISTORY(
  TRANSPORT_PP_HISTORY_ID Number(38,0) NOT NULL,
  TRANSPORT_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  TRANSSHIP_POINT_ID Number(38,0),
  VALID_SINCE Date,
  VALID_UNTIL Date,
  TRANSIT_IN_DAYS Integer NOT NULL,
  TRANSSHIP_IN_DAYS Integer NOT NULL,
  TRANSIT_TO_DEALER_IN_DAYS Integer NOT NULL,
  STOCK_OFFER_DELAY_IN_DAYS Integer NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  CHANGED_BY Number(38,0) NOT NULL,
  CHANGED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_TRANS_PP_HISTORY_1 ON DPL_TRANSPORT_PP_HISTORY (TRANSPORT_PP_HISTORY_ID)
/

CREATE INDEX IDX_DPL_TRANSPORT_PP_HISTORY_1 ON DPL_TRANSPORT_PP_HISTORY (TRANSPORT_PLANNING_PARAM_ID)
/

CREATE INDEX IDX_DPL_TRANSPORT_PP_HISTORY_2 ON DPL_TRANSPORT_PP_HISTORY (TRANSSHIP_POINT_ID)
/

CREATE INDEX IDX_DPL_TRANSPORT_PP_HISTORY_3 ON DPL_TRANSPORT_PP_HISTORY (CHANGED_BY)
/

ALTER TABLE DPL_TRANSPORT_PP_HISTORY ADD CONSTRAINT PK_DPL_TRANSPORT_PP_HISTORY PRIMARY KEY (TRANSPORT_PP_HISTORY_ID)
   USING INDEX UIDX_DPL_TRANS_PP_HISTORY_1
/

CREATE TRIGGER TI_DPL_TRANSPORT_PP_HISTORY
  BEFORE INSERT
  ON DPL_TRANSPORT_PP_HISTORY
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

CREATE TRIGGER TU_DPL_TRANSPORT_PP_HISTORY
  BEFORE UPDATE
  ON DPL_TRANSPORT_PP_HISTORY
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



CREATE TABLE DPL_TRANSPORT_PP(
  TRANSPORT_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  TRANSPORT_PLANNING_PARAM_CODE Varchar2(50 CHAR) NOT NULL,
  TRANSSHIP_POINT_ID Number(38,0),
  VALID_SINCE Date,
  VALID_UNTIL Date,
  TRANSIT_IN_DAYS Integer NOT NULL,
  TRANSSHIP_IN_DAYS Integer NOT NULL,
  TRANSIT_TO_DEALER_IN_DAYS Integer NOT NULL,
  IS_DEFAULT Number(1,0) NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_TRANSPORT_PP_1 ON DPL_TRANSPORT_PP (TRANSPORT_PLANNING_PARAM_ID)
/

CREATE INDEX IDX_DPL_TRANSPORT_PP_1 ON DPL_TRANSPORT_PP (TRANSSHIP_POINT_ID)
/

ALTER TABLE DPL_TRANSPORT_PP ADD CONSTRAINT PK_DPL_TRANSPORT_PP PRIMARY KEY (TRANSPORT_PLANNING_PARAM_ID)
   USING INDEX UIDX_DPL_TRANSPORT_PP_1
/

ALTER TABLE DPL_TRANSPORT_PP ADD CONSTRAINT AK_DPL_TRANSPORT_PP_1 UNIQUE (TRANSPORT_PLANNING_PARAM_CODE)
/

CREATE TRIGGER TI_DPL_TRANSPORT_PP
  BEFORE INSERT
  ON DPL_TRANSPORT_PP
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

CREATE TRIGGER TU_DPL_TRANSPORT_PP
  BEFORE UPDATE
  ON DPL_TRANSPORT_PP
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



CREATE TABLE LSY_TRANSSHIP_POINT(
  TRANSSHIP_POINT_ID Number(38,0) NOT NULL,
  TRANSSHIP_POINT_CODE Varchar2(30 CHAR) NOT NULL,
  TRANSSHIP_POINT_NAME Varchar2(50 CHAR) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_LSY_TRANSSHIP_POINT_1 ON LSY_TRANSSHIP_POINT (TRANSSHIP_POINT_ID)
/

ALTER TABLE LSY_TRANSSHIP_POINT ADD CONSTRAINT PK_LSY_TRANSSHIP_POINT PRIMARY KEY (TRANSSHIP_POINT_ID)
   USING INDEX UIDX_LSY_TRANSSHIP_POINT_1
/

CREATE TRIGGER TI_LSY_TRANSSHIP_POINT
  BEFORE INSERT
  ON LSY_TRANSSHIP_POINT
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

CREATE TRIGGER TU_LSY_TRANSSHIP_POINT
  BEFORE UPDATE
  ON LSY_TRANSSHIP_POINT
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



CREATE TABLE DPL_TRANSPORT_PP_CAR_MODEL(
  TRANSPORT_PP_CAR_MODEL_ID Number(38,0) NOT NULL,
  TRANSPORT_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  CAR_MODEL_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_TRANSPORT_PP_CM_1 ON DPL_TRANSPORT_PP_CAR_MODEL (TRANSPORT_PP_CAR_MODEL_ID)
/

CREATE INDEX IDX_DPL_TRANSPORT_PP_CM_1 ON DPL_TRANSPORT_PP_CAR_MODEL (TRANSPORT_PLANNING_PARAM_ID)
/

CREATE INDEX IDX_DPL_TRANSPORT_PP_CM_2 ON DPL_TRANSPORT_PP_CAR_MODEL (CAR_MODEL_ID)
/

ALTER TABLE DPL_TRANSPORT_PP_CAR_MODEL ADD CONSTRAINT PK_DPL_TRANSPORT_PP_CAR_MODEL PRIMARY KEY (TRANSPORT_PP_CAR_MODEL_ID)
   USING INDEX UIDX_DPL_TRANSPORT_PP_CM_1
/

ALTER TABLE DPL_TRANSPORT_PP_CAR_MODEL ADD CONSTRAINT AK_DPL_TRANSPORT_PP_CM_1 UNIQUE (TRANSPORT_PLANNING_PARAM_ID,CAR_MODEL_ID)
/

CREATE TRIGGER TI_DPL_TRANSPORT_PP_CAR_MODEL
  BEFORE INSERT
  ON DPL_TRANSPORT_PP_CAR_MODEL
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

CREATE TRIGGER TU_DPL_TRANSPORT_PP_CAR_MODEL
  BEFORE UPDATE
  ON DPL_TRANSPORT_PP_CAR_MODEL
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



CREATE TABLE DPL_TRANSPORT_PP_CM_HISTORY(
  TRANSPORT_PP_CM_HISTORY_ID Number(38,0) NOT NULL,
  TRANSPORT_PP_HISTORY_ID Number(38,0) NOT NULL,
  CAR_MODEL_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_TRANS_PP_CM_HISTORY_1 ON DPL_TRANSPORT_PP_CM_HISTORY (TRANSPORT_PP_CM_HISTORY_ID)
/

CREATE INDEX IDX_DPL_TRANS_PP_CM_HISTORY_1 ON DPL_TRANSPORT_PP_CM_HISTORY (TRANSPORT_PP_HISTORY_ID)
/

CREATE INDEX IDX_DPL_TRANS_PP_CM_HISTORY_2 ON DPL_TRANSPORT_PP_CM_HISTORY (CAR_MODEL_ID)
/

ALTER TABLE DPL_TRANSPORT_PP_CM_HISTORY ADD CONSTRAINT PK_DPL_TRANSPORT_PP_CM_HISTORY PRIMARY KEY (TRANSPORT_PP_CM_HISTORY_ID)
   USING INDEX UIDX_DPL_TRANS_PP_CM_HISTORY_1
/

ALTER TABLE DPL_TRANSPORT_PP_CM_HISTORY ADD CONSTRAINT AK_DPL_TRANS_PP_CM_HISTORY_1 UNIQUE (TRANSPORT_PP_HISTORY_ID,CAR_MODEL_ID)
/

CREATE TRIGGER TI_DPL_TRANSPORT_PP_CM_HISTORY
  BEFORE INSERT
  ON DPL_TRANSPORT_PP_CM_HISTORY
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

CREATE TRIGGER TU_DPL_TRANSPORT_PP_CM_HISTORY
  BEFORE UPDATE
  ON DPL_TRANSPORT_PP_CM_HISTORY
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



CREATE TABLE DPL_STOCK_PP(
  STOCK_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  STOCK_PLANNING_PARAM_CODE Varchar2(50 CHAR) NOT NULL,
  VALID_SINCE Date,
  VALID_UNTIL Date,
  STOCK_IN_DAYS Integer NOT NULL,
  IS_DEFAULT Number(1,0) NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_STOCK_PP_1 ON DPL_STOCK_PP (STOCK_PLANNING_PARAM_ID)
/

ALTER TABLE DPL_STOCK_PP ADD CONSTRAINT PK_DPL_STOCK_PP PRIMARY KEY (STOCK_PLANNING_PARAM_ID)
   USING INDEX UIDX_DPL_STOCK_PP_1
/

ALTER TABLE DPL_STOCK_PP ADD CONSTRAINT AK_DPL_STOCK_PP_1 UNIQUE (STOCK_PLANNING_PARAM_CODE)
/

CREATE TRIGGER TI_DPL_STOCK_PP
  BEFORE INSERT
  ON DPL_STOCK_PP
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

CREATE TRIGGER TU_DPL_STOCK_PP
  BEFORE UPDATE
  ON DPL_STOCK_PP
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



CREATE TABLE DPL_STOCK_PP_CAR_MODEL(
  STOCK_PP_CAR_MODEL_ID Number(38,0) NOT NULL,
  STOCK_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  CAR_MODEL_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_STOCK_PP_CM_1 ON DPL_STOCK_PP_CAR_MODEL (STOCK_PP_CAR_MODEL_ID)
/

CREATE INDEX IDX_DPL_STOCK_PP_CM_1 ON DPL_STOCK_PP_CAR_MODEL (STOCK_PLANNING_PARAM_ID)
/

CREATE INDEX IDX_DPL_STOCK_PP_CM_2 ON DPL_STOCK_PP_CAR_MODEL (CAR_MODEL_ID)
/

ALTER TABLE DPL_STOCK_PP_CAR_MODEL ADD CONSTRAINT PK_DPL_STOCK_PP_CAR_MODEL PRIMARY KEY (STOCK_PP_CAR_MODEL_ID)
   USING INDEX UIDX_DPL_STOCK_PP_CM_1
/

ALTER TABLE DPL_STOCK_PP_CAR_MODEL ADD CONSTRAINT AK_DPL_STOCK_PP_CM_1 UNIQUE (STOCK_PLANNING_PARAM_ID,CAR_MODEL_ID)
/

CREATE TRIGGER TI_DPL_STOCK_PP_CAR_MODEL
  BEFORE INSERT
  ON DPL_STOCK_PP_CAR_MODEL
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

CREATE TRIGGER TU_DPL_STOCK_PP_CAR_MODEL
  BEFORE UPDATE
  ON DPL_STOCK_PP_CAR_MODEL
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



CREATE TABLE DPL_STOCK_PP_HISTORY(
  STOCK_PP_HISTORY_ID Number(38,0) NOT NULL,
  STOCK_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  VALID_SINCE Date,
  VALID_UNTIL Date,
  STOCK_IN_DAYS Integer NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  CHANGED_BY Number(38,0) NOT NULL,
  CHANGED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_STOCK_PP_HISTORY_1 ON DPL_STOCK_PP_HISTORY (STOCK_PP_HISTORY_ID)
/

CREATE INDEX IDX_DPL_STOCK_PP_HISTORY_1 ON DPL_STOCK_PP_HISTORY (STOCK_PLANNING_PARAM_ID)
/

CREATE INDEX IDX_DPL_STOCK_PP_HISTORY_2 ON DPL_STOCK_PP_HISTORY (CHANGED_BY)
/

ALTER TABLE DPL_STOCK_PP_HISTORY ADD CONSTRAINT PK_DPL_STOCK_PP_HISTORY PRIMARY KEY (STOCK_PP_HISTORY_ID)
   USING INDEX UIDX_DPL_STOCK_PP_HISTORY_1
/

CREATE TRIGGER TI_DPL_STOCK_PP_HISTORY
  BEFORE INSERT
  ON DPL_STOCK_PP_HISTORY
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

CREATE TRIGGER TU_DPL_STOCK_PP_HISTORY
  BEFORE UPDATE
  ON DPL_STOCK_PP_HISTORY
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



CREATE TABLE DPL_STOCK_PP_CM_HISTORY(
  STOCK_PP_CM_HISTORY_ID Number(38,0) NOT NULL,
  STOCK_PP_HISTORY_ID Number(38,0) NOT NULL,
  CAR_MODEL_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_STOCK_PP_CM_HISTORY_1 ON DPL_STOCK_PP_CM_HISTORY (STOCK_PP_CM_HISTORY_ID)
/

CREATE INDEX IDX_DPL_STOCK_PP_CM_HISTORY_1 ON DPL_STOCK_PP_CM_HISTORY (STOCK_PP_HISTORY_ID)
/

CREATE INDEX IDX_DPL_STOCK_PP_CM_HISTORY_2 ON DPL_STOCK_PP_CM_HISTORY (CAR_MODEL_ID)
/

ALTER TABLE DPL_STOCK_PP_CM_HISTORY ADD CONSTRAINT PK_DPL_STOCK_PP_CM_HISTORY PRIMARY KEY (STOCK_PP_CM_HISTORY_ID)
   USING INDEX UIDX_DPL_STOCK_PP_CM_HISTORY_1
/

ALTER TABLE DPL_STOCK_PP_CM_HISTORY ADD CONSTRAINT AK_DPL_STOCK_PP_CM_HISTORY_1 UNIQUE (STOCK_PP_HISTORY_ID,CAR_MODEL_ID)
/

CREATE TRIGGER TI_DPL_STOCK_PP_CM_HISTORY
  BEFORE INSERT
  ON DPL_STOCK_PP_CM_HISTORY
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

CREATE TRIGGER TU_DPL_STOCK_PP_CM_HISTORY
  BEFORE UPDATE
  ON DPL_STOCK_PP_CM_HISTORY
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



CREATE TABLE DPL_STOCK_PP_CC(
  STOCK_PP_CC_ID Number(38,0) NOT NULL,
  STOCK_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  CUSTOMER_CATEGORY_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_STOCK_PP_CC_1 ON DPL_STOCK_PP_CC (STOCK_PP_CC_ID)
/

CREATE INDEX IDX_DPL_STOCK_PP_CC_1 ON DPL_STOCK_PP_CC (STOCK_PLANNING_PARAM_ID)
/

CREATE INDEX IDX_DPL_STOCK_PP_CC_2 ON DPL_STOCK_PP_CC (CUSTOMER_CATEGORY_ID)
/

ALTER TABLE DPL_STOCK_PP_CC ADD CONSTRAINT PK_DPL_STOCK_PP_CC PRIMARY KEY (STOCK_PP_CC_ID)
   USING INDEX UIDX_DPL_STOCK_PP_CC_1
/

ALTER TABLE DPL_STOCK_PP_CC ADD CONSTRAINT AK_DPL_STOCK_PP_CC_1 UNIQUE (STOCK_PLANNING_PARAM_ID,CUSTOMER_CATEGORY_ID)
/

CREATE TRIGGER TI_DPL_STOCK_PP_CC
  BEFORE INSERT
  ON DPL_STOCK_PP_CC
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

CREATE TRIGGER TU_DPL_STOCK_PP_CC
  BEFORE UPDATE
  ON DPL_STOCK_PP_CC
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



CREATE TABLE DPL_STOCK_PP_CC_HISTORY(
  STOCK_PP_CC_HISTORY_ID Number(38,0) NOT NULL,
  STOCK_PP_HISTORY_ID Number(38,0) NOT NULL,
  CUSTOMER_CATEGORY_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_STOCK_PP_CC_HISTORY_1 ON DPL_STOCK_PP_CC_HISTORY (STOCK_PP_CC_HISTORY_ID)
/

CREATE INDEX IDX_DPL_STOCK_PP_CC_HISTORY_1 ON DPL_STOCK_PP_CC_HISTORY (STOCK_PP_HISTORY_ID)
/

CREATE INDEX IDX_DPL_STOCK_PP_CC_HISTORY_2 ON DPL_STOCK_PP_CC_HISTORY (CUSTOMER_CATEGORY_ID)
/

ALTER TABLE DPL_STOCK_PP_CC_HISTORY ADD CONSTRAINT PK_DPL_STOCK_PP_CC_HISTORY PRIMARY KEY (STOCK_PP_CC_HISTORY_ID)
   USING INDEX UIDX_DPL_STOCK_PP_CC_HISTORY_1
/

ALTER TABLE DPL_STOCK_PP_CC_HISTORY ADD CONSTRAINT AK_DPL_STOCK_PP_CC_HISTORY_1 UNIQUE (STOCK_PP_HISTORY_ID,CUSTOMER_CATEGORY_ID)
/

CREATE TRIGGER TI_DPL_STOCK_PP_CC_HISTORY
  BEFORE INSERT
  ON DPL_STOCK_PP_CC_HISTORY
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

CREATE TRIGGER TU_DPL_STOCK_PP_CC_HISTORY
  BEFORE UPDATE
  ON DPL_STOCK_PP_CC_HISTORY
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



CREATE TABLE DPL_CORRECT_PP_CC_HISTORY(
  CORRECTION_PP_CC_HISTORY_ID Number(38,0) NOT NULL,
  CORRECTION_PP_HISTORY_ID Number(38,0) NOT NULL,
  CUSTOMER_CATEGORY_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_CORR_PP_CC_HISTORY_1 ON DPL_CORRECT_PP_CC_HISTORY (CORRECTION_PP_CC_HISTORY_ID)
/

CREATE INDEX IDX_DPL_CORR_PP_CC_HISTORY_1 ON DPL_CORRECT_PP_CC_HISTORY (CORRECTION_PP_HISTORY_ID)
/

CREATE INDEX IDX_DPL_CORR_PP_CC_HISTORY_2 ON DPL_CORRECT_PP_CC_HISTORY (CUSTOMER_CATEGORY_ID)
/

ALTER TABLE DPL_CORRECT_PP_CC_HISTORY ADD CONSTRAINT PK_DPL_CORRECT_PP_CC_HISTORY PRIMARY KEY (CORRECTION_PP_CC_HISTORY_ID)
   USING INDEX UIDX_DPL_CORR_PP_CC_HISTORY_1
/

ALTER TABLE DPL_CORRECT_PP_CC_HISTORY ADD CONSTRAINT AK_DPL_CORR_PP_CC_HISTORY_1 UNIQUE (CORRECTION_PP_HISTORY_ID,CUSTOMER_CATEGORY_ID)
/

CREATE TRIGGER TI_DPL_CORRECT_PP_CC_HISTORY
  BEFORE INSERT
  ON DPL_CORRECT_PP_CC_HISTORY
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

CREATE TRIGGER TU_DPL_CORRECT_PP_CC_HISTORY
  BEFORE UPDATE
  ON DPL_CORRECT_PP_CC_HISTORY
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



CREATE TABLE DPL_CORRECTION_PP_CC(
  CORRECTION_PP_CC_ID Number(38,0) NOT NULL,
  CORRECTION_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  CUSTOMER_CATEGORY_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_CORRECTION_PP_CC_1 ON DPL_CORRECTION_PP_CC (CORRECTION_PP_CC_ID)
/

CREATE INDEX IDX_DPL_CORRECTION_PP_CC_1 ON DPL_CORRECTION_PP_CC (CORRECTION_PLANNING_PARAM_ID)
/

CREATE INDEX IDX_DPL_CORRECTION_PP_CC_2 ON DPL_CORRECTION_PP_CC (CUSTOMER_CATEGORY_ID)
/

ALTER TABLE DPL_CORRECTION_PP_CC ADD CONSTRAINT PK_DPL_CORRECTION_PP_CC PRIMARY KEY (CORRECTION_PP_CC_ID)
   USING INDEX UIDX_DPL_CORRECTION_PP_CC_1
/

ALTER TABLE DPL_CORRECTION_PP_CC ADD CONSTRAINT AK_DPL_CORRECTION_PP_CC_1 UNIQUE (CORRECTION_PLANNING_PARAM_ID,CUSTOMER_CATEGORY_ID)
/

CREATE TRIGGER TI_DPL_CORRECTION_PP_CC
  BEFORE INSERT
  ON DPL_CORRECTION_PP_CC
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

CREATE TRIGGER TU_DPL_CORRECTION_PP_CC
  BEFORE UPDATE
  ON DPL_CORRECTION_PP_CC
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



CREATE TABLE DPL_CORRECT_PP_PC_HISTORY(
  CORRECTION_PP_PC_HISTORY_ID Number(38,0) NOT NULL,
  CORRECTION_PP_HISTORY_ID Number(38,0) NOT NULL,
  PR_CODE Varchar2(3 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_CORR_PP_PC_HISTORY_1 ON DPL_CORRECT_PP_PC_HISTORY (CORRECTION_PP_PC_HISTORY_ID)
/

CREATE INDEX IDX_DPL_CORR_PP_PC_HISTORY_1 ON DPL_CORRECT_PP_PC_HISTORY (CORRECTION_PP_HISTORY_ID)
/

ALTER TABLE DPL_CORRECT_PP_PC_HISTORY ADD CONSTRAINT PK_DPL_CORR_PP_PC_HISTORY PRIMARY KEY (CORRECTION_PP_PC_HISTORY_ID)
   USING INDEX UIDX_DPL_CORR_PP_PC_HISTORY_1
/

ALTER TABLE DPL_CORRECT_PP_PC_HISTORY ADD CONSTRAINT AK_DPL_CORR_PP_PC_HISTORY_1 UNIQUE (CORRECTION_PP_HISTORY_ID,PR_CODE)
/

CREATE TRIGGER TI_DPL_CORRECT_PP_PC_HISTORY
  BEFORE INSERT
  ON DPL_CORRECT_PP_PC_HISTORY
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

CREATE TRIGGER TU_DPL_CORRECT_PP_PC_HISTORY
  BEFORE UPDATE
  ON DPL_CORRECT_PP_PC_HISTORY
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



CREATE TABLE DPL_CORRECTION_PP_HISTORY(
  CORRECTION_PP_HISTORY_ID Number(38,0) NOT NULL,
  CORRECTION_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  PLANNING_PARAM_DISCRIMINATOR Char(1 ) NOT NULL
        CONSTRAINT PP_DISCRIMINATOR_CHECK CHECK (PLANNING_PARAM_DISCRIMINATOR in ('P', 'C', 'N')),
  VALID_SINCE Date,
  VALID_UNTIL Date,
  PLANNING_PARAMETER_TYPE Char(1 ) NOT NULL
        CONSTRAINT PP_TYPE_CHECK CHECK (PLANNING_PARAMETER_TYPE in ('T', 'P', 'D', 'S')),
  CORRECTION_IN_DAYS Integer NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  CHANGED_BY Number(38,0) NOT NULL,
  CHANGED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_CORRECT_PP_HISTORY_1 ON DPL_CORRECTION_PP_HISTORY (CORRECTION_PP_HISTORY_ID)
/

CREATE INDEX IDX_DPL_CORRECT_PP_HISTORY_1 ON DPL_CORRECTION_PP_HISTORY (CORRECTION_PLANNING_PARAM_ID)
/

CREATE INDEX IDX_DPL_CORRECT_PP_HISTORY_2 ON DPL_CORRECTION_PP_HISTORY (CHANGED_BY)
/

ALTER TABLE DPL_CORRECTION_PP_HISTORY ADD CONSTRAINT PK_DPL_CORRECTION_PP_HISTORY PRIMARY KEY (CORRECTION_PP_HISTORY_ID)
   USING INDEX UIDX_DPL_CORRECT_PP_HISTORY_1
/

CREATE TRIGGER TI_DPL_CORRECTION_PP_HISTORY
  BEFORE INSERT
  ON DPL_CORRECTION_PP_HISTORY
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

CREATE TRIGGER TU_DPL_CORRECTION_PP_HISTORY
  BEFORE UPDATE
  ON DPL_CORRECTION_PP_HISTORY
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



CREATE TABLE DPL_CORRECTION_PP_PR_CODE(
  CORRECTION_PP_PR_CODE_ID Number(38,0) NOT NULL,
  CORRECTION_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  PR_CODE Varchar2(3 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_CORRECTION_PP_PC_1 ON DPL_CORRECTION_PP_PR_CODE (CORRECTION_PP_PR_CODE_ID)
/

CREATE INDEX IDX_DPL_CORRECTION_PP_PC_1 ON DPL_CORRECTION_PP_PR_CODE (CORRECTION_PLANNING_PARAM_ID)
/

ALTER TABLE DPL_CORRECTION_PP_PR_CODE ADD CONSTRAINT PK_DPL_CORRECTION_PP_PR_CODE PRIMARY KEY (CORRECTION_PP_PR_CODE_ID)
   USING INDEX UIDX_DPL_CORRECTION_PP_PC_1
/

ALTER TABLE DPL_CORRECTION_PP_PR_CODE ADD CONSTRAINT AK_DPL_CORRECTION_PP_PC_1 UNIQUE (CORRECTION_PLANNING_PARAM_ID,PR_CODE)
/

CREATE TRIGGER TI_DPL_CORRECTION_PP_PR_CODE
  BEFORE INSERT
  ON DPL_CORRECTION_PP_PR_CODE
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

CREATE TRIGGER TU_DPL_CORRECTION_PP_PR_CODE
  BEFORE UPDATE
  ON DPL_CORRECTION_PP_PR_CODE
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


CREATE TABLE DPL_CORRECTION_PP(
  CORRECTION_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  CORRECTION_PLANNING_PARAM_CODE Varchar2(50 CHAR) NOT NULL,
  PLANNING_PARAM_DISCRIMINATOR Char(1 ) NOT NULL
        CONSTRAINT PP_DISCRIMINATOR_CHECK_2 CHECK (PLANNING_PARAM_DISCRIMINATOR in ('P', 'C', 'N')),
  VALID_SINCE Date,
  VALID_UNTIL Date,
  PLANNING_PARAMETER_TYPE Char(1 ) NOT NULL
        CONSTRAINT PP_TYPE_CHECK_2 CHECK (PLANNING_PARAMETER_TYPE in ('T', 'P', 'D', 'S')),
  CORRECTION_IN_DAYS Integer NOT NULL,
  IS_DEFAULT Number(1,0) NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_CORRECTION_PP_1 ON DPL_CORRECTION_PP (CORRECTION_PLANNING_PARAM_ID)
/

ALTER TABLE DPL_CORRECTION_PP ADD CONSTRAINT PK_DPL_CORRECTION_PP PRIMARY KEY (CORRECTION_PLANNING_PARAM_ID)
   USING INDEX UIDX_DPL_CORRECTION_PP_1
/

ALTER TABLE DPL_CORRECTION_PP ADD CONSTRAINT AK_DPL_CORRECTION_PP_1 UNIQUE (CORRECTION_PLANNING_PARAM_CODE)
/

CREATE TRIGGER TI_DPL_CORRECTION_PP
  BEFORE INSERT
  ON DPL_CORRECTION_PP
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

CREATE TRIGGER TU_DPL_CORRECTION_PP
  BEFORE UPDATE
  ON DPL_CORRECTION_PP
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



CREATE TABLE DPL_CORRECTION_PP_NA(
  CORRECTION_PP_NA_ID Number(38,0) NOT NULL,
  CORRECTION_PLANNING_PARAM_ID Number(38,0) NOT NULL,
  NADIN_ACTION_DEF_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_CORRECTION_PP_NA_1 ON DPL_CORRECTION_PP_NA (CORRECTION_PP_NA_ID)
/

CREATE INDEX IDX_DPL_CORRECTION_PP_NA_1 ON DPL_CORRECTION_PP_NA (CORRECTION_PLANNING_PARAM_ID)
/

CREATE INDEX IDX_DPL_CORRECTION_PP_NA_2 ON DPL_CORRECTION_PP_NA (NADIN_ACTION_DEF_ID)
/

ALTER TABLE DPL_CORRECTION_PP_NA ADD CONSTRAINT PK_DPL_CORRECTION_PP_NA PRIMARY KEY (CORRECTION_PP_NA_ID)
   USING INDEX UIDX_DPL_CORRECTION_PP_NA_1
/

ALTER TABLE DPL_CORRECTION_PP_NA ADD CONSTRAINT AK_DPL_CORRECTION_PP_NA_1 UNIQUE (CORRECTION_PLANNING_PARAM_ID,NADIN_ACTION_DEF_ID)
/

CREATE TRIGGER TI_DPL_CORRECTION_PP_NA
  BEFORE INSERT
  ON DPL_CORRECTION_PP_NA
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

CREATE TRIGGER TU_DPL_CORRECTION_PP_NA
  BEFORE UPDATE
  ON DPL_CORRECTION_PP_NA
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



CREATE TABLE DPL_CORRECT_PP_NA_HISTORY(
  CORRECTION_PP_NA_HISTORY_ID Number(38,0) NOT NULL,
  CORRECTION_PP_HISTORY_ID Number(38,0) NOT NULL,
  NADIN_ACTION_DEF_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_CORR_PP_NA_HISTORY_1 ON DPL_CORRECT_PP_NA_HISTORY (CORRECTION_PP_NA_HISTORY_ID)
/

CREATE INDEX IDX_DPL_CORR_PP_NA_HISTORY_1 ON DPL_CORRECT_PP_NA_HISTORY (CORRECTION_PP_HISTORY_ID)
/

CREATE INDEX IDX_DPL_CORR_PP_NA_HISTORY_2 ON DPL_CORRECT_PP_NA_HISTORY (NADIN_ACTION_DEF_ID)
/

ALTER TABLE DPL_CORRECT_PP_NA_HISTORY ADD CONSTRAINT PK_DPL_CORRECT_PP_NA_HISTORY PRIMARY KEY (CORRECTION_PP_NA_HISTORY_ID)
   USING INDEX UIDX_DPL_CORR_PP_NA_HISTORY_1
/

ALTER TABLE DPL_CORRECT_PP_NA_HISTORY ADD CONSTRAINT AK_DPL_CORR_PP_NA_HISTORY_1 UNIQUE (CORRECTION_PP_HISTORY_ID,NADIN_ACTION_DEF_ID)
/

CREATE TRIGGER TI_DPL_CORRECT_PP_NA_HISTORY
  BEFORE INSERT
  ON DPL_CORRECT_PP_NA_HISTORY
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

CREATE TRIGGER TU_DPL_CORRECT_PP_NA_HISTORY
  BEFORE UPDATE
  ON DPL_CORRECT_PP_NA_HISTORY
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




ALTER TABLE DPL_TRANSPORT_PP ADD CONSTRAINT REL_DPL_TRANSPORT_PP_1 FOREIGN KEY (TRANSSHIP_POINT_ID) REFERENCES LSY_TRANSSHIP_POINT (TRANSSHIP_POINT_ID)
/
ALTER TABLE DPL_TRANSPORT_PP_CAR_MODEL ADD CONSTRAINT REL_DPL_TRANSPORT_PP_CM_1 FOREIGN KEY (TRANSPORT_PLANNING_PARAM_ID) REFERENCES DPL_TRANSPORT_PP (TRANSPORT_PLANNING_PARAM_ID)
/
ALTER TABLE DPL_TRANSPORT_PP_CAR_MODEL ADD CONSTRAINT REL_DPL_TRANSPORT_PP_CM_2 FOREIGN KEY (CAR_MODEL_ID) REFERENCES LCA_CAR_MODEL (CAR_MODEL_ID)
/
ALTER TABLE DPL_TRANSPORT_PP_HISTORY ADD CONSTRAINT REL_DPL_TRANSPORT_PP_HISTORY_1 FOREIGN KEY (TRANSPORT_PLANNING_PARAM_ID) REFERENCES DPL_TRANSPORT_PP (TRANSPORT_PLANNING_PARAM_ID)
/
ALTER TABLE DPL_TRANSPORT_PP_HISTORY ADD CONSTRAINT REL_DPL_TRANSPORT_PP_HISTORY_2 FOREIGN KEY (TRANSSHIP_POINT_ID) REFERENCES LSY_TRANSSHIP_POINT (TRANSSHIP_POINT_ID)
/
ALTER TABLE DPL_TRANSPORT_PP_HISTORY ADD CONSTRAINT REL_DPL_TRANSPORT_PP_HISTORY_3 FOREIGN KEY (CHANGED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DPL_TRANSPORT_PP_CM_HISTORY ADD CONSTRAINT REL_DPL_TRANS_PP_CM_HISTORY_1 FOREIGN KEY (TRANSPORT_PP_HISTORY_ID) REFERENCES DPL_TRANSPORT_PP_HISTORY (TRANSPORT_PP_HISTORY_ID)
/
ALTER TABLE DPL_TRANSPORT_PP_CM_HISTORY ADD CONSTRAINT REL_DPL_TRANS_PP_CM_HISTORY_2 FOREIGN KEY (CAR_MODEL_ID) REFERENCES LCA_CAR_MODEL (CAR_MODEL_ID)
/
ALTER TABLE DPL_STOCK_PP_CAR_MODEL ADD CONSTRAINT REL_DPL_STOCK_PP_CM_1 FOREIGN KEY (STOCK_PLANNING_PARAM_ID) REFERENCES DPL_STOCK_PP (STOCK_PLANNING_PARAM_ID)
/
ALTER TABLE DPL_STOCK_PP_HISTORY ADD CONSTRAINT REL_DPL_STOCK_PP_HISTORY_1 FOREIGN KEY (STOCK_PLANNING_PARAM_ID) REFERENCES DPL_STOCK_PP (STOCK_PLANNING_PARAM_ID)
/
ALTER TABLE DPL_STOCK_PP_CM_HISTORY ADD CONSTRAINT REL_DPL_STOCK_PP_CM_HISTORY_1 FOREIGN KEY (STOCK_PP_HISTORY_ID) REFERENCES DPL_STOCK_PP_HISTORY (STOCK_PP_HISTORY_ID)
/
ALTER TABLE DPL_STOCK_PP_HISTORY ADD CONSTRAINT REL_DPL_STOCK_PP_HISTORY_2 FOREIGN KEY (CHANGED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DPL_STOCK_PP_CAR_MODEL ADD CONSTRAINT REL_DPL_STOCK_PP_CM_2 FOREIGN KEY (CAR_MODEL_ID) REFERENCES LCA_CAR_MODEL (CAR_MODEL_ID)
/
ALTER TABLE DPL_STOCK_PP_CM_HISTORY ADD CONSTRAINT REL_DPL_STOCK_PP_CM_HISTORY_2 FOREIGN KEY (CAR_MODEL_ID) REFERENCES LCA_CAR_MODEL (CAR_MODEL_ID)
/
ALTER TABLE DPL_STOCK_PP_CC ADD CONSTRAINT REL_DPL_STOCK_PP_CC_1 FOREIGN KEY (STOCK_PLANNING_PARAM_ID) REFERENCES DPL_STOCK_PP (STOCK_PLANNING_PARAM_ID)
/
ALTER TABLE DPL_STOCK_PP_CC ADD CONSTRAINT REL_DPL_STOCK_PP_CC_2 FOREIGN KEY (CUSTOMER_CATEGORY_ID) REFERENCES LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID)
/
ALTER TABLE DPL_STOCK_PP_CC_HISTORY ADD CONSTRAINT REL_DPL_STOCK_PP_CC_HISTORY_1 FOREIGN KEY (STOCK_PP_HISTORY_ID) REFERENCES DPL_STOCK_PP_HISTORY (STOCK_PP_HISTORY_ID)
/
ALTER TABLE DPL_STOCK_PP_CC_HISTORY ADD CONSTRAINT REL_DPL_STOCK_PP_CC_HISTORY_2 FOREIGN KEY (CUSTOMER_CATEGORY_ID) REFERENCES LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID)
/
ALTER TABLE DPL_CORRECT_PP_CC_HISTORY ADD CONSTRAINT REL_DPL_CORR_PP_CC_HISTORY_1 FOREIGN KEY (CORRECTION_PP_HISTORY_ID) REFERENCES DPL_CORRECTION_PP_HISTORY (CORRECTION_PP_HISTORY_ID)
/
ALTER TABLE DPL_CORRECTION_PP_CC ADD CONSTRAINT REL_DPL_CORRECTION_PP_CC_1 FOREIGN KEY (CORRECTION_PLANNING_PARAM_ID) REFERENCES DPL_CORRECTION_PP (CORRECTION_PLANNING_PARAM_ID)
/
ALTER TABLE DPL_CORRECT_PP_PC_HISTORY ADD CONSTRAINT REL_DPL_CORR_PP_PC_HISTORY_1 FOREIGN KEY (CORRECTION_PP_HISTORY_ID) REFERENCES DPL_CORRECTION_PP_HISTORY (CORRECTION_PP_HISTORY_ID)
/
ALTER TABLE DPL_CORRECTION_PP_HISTORY ADD CONSTRAINT REL_DPL_STOCK_PP_HISTORY_3 FOREIGN KEY (CORRECTION_PLANNING_PARAM_ID) REFERENCES DPL_CORRECTION_PP (CORRECTION_PLANNING_PARAM_ID)
/
ALTER TABLE DPL_CORRECTION_PP_PR_CODE ADD CONSTRAINT REL_DPL_CORRECTION_PP_PC_1 FOREIGN KEY (CORRECTION_PLANNING_PARAM_ID) REFERENCES DPL_CORRECTION_PP (CORRECTION_PLANNING_PARAM_ID)
/
ALTER TABLE DPL_CORRECTION_PP_CC ADD CONSTRAINT REL_DPL_CORRECTION_PP_CC_2 FOREIGN KEY (CUSTOMER_CATEGORY_ID) REFERENCES LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID)
/
ALTER TABLE DPL_CORRECT_PP_CC_HISTORY ADD CONSTRAINT REL_DPL_CORR_PP_CC_HISTORY_2 FOREIGN KEY (CUSTOMER_CATEGORY_ID) REFERENCES LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID)
/
ALTER TABLE DPL_CORRECTION_PP_NA ADD CONSTRAINT REL_DPL_CORRECTION_PP_NA_1 FOREIGN KEY (CORRECTION_PLANNING_PARAM_ID) REFERENCES DPL_CORRECTION_PP (CORRECTION_PLANNING_PARAM_ID)
/
ALTER TABLE DPL_CORRECTION_PP_NA ADD CONSTRAINT REL_DPL_CORRECTION_PP_NA_2 FOREIGN KEY (NADIN_ACTION_DEF_ID) REFERENCES ESR_NADIN_ACTION_DEF (NADIN_ACTION_DEF_ID)
/
ALTER TABLE DPL_CORRECT_PP_NA_HISTORY ADD CONSTRAINT REL_DPL_CORR_PP_NA_HISTORY_1 FOREIGN KEY (CORRECTION_PP_HISTORY_ID) REFERENCES DPL_CORRECTION_PP_HISTORY (CORRECTION_PP_HISTORY_ID)
/
ALTER TABLE DPL_CORRECT_PP_NA_HISTORY ADD CONSTRAINT REL_DPL_CORR_PP_NA_HISTORY_2 FOREIGN KEY (NADIN_ACTION_DEF_ID) REFERENCES ESR_NADIN_ACTION_DEF (NADIN_ACTION_DEF_ID)
/
