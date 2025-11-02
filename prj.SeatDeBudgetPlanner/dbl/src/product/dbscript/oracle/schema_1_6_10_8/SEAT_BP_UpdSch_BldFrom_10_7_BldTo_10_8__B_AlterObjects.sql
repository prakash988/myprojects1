/*
  Alter objects

  (c) 2014 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_LCA_CAR_MODEL_SET
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE LCA_CAR_MODEL_SET(
  CAR_MODEL_SET_ID Number(38,0) NOT NULL,
  YEAR Number(4,0)
        CONSTRAINT YearConstraint CHECK (YEAR >= 1980 and YEAR < 2050),
  PLANNING_INSTRUMENT_TYPE Varchar2(10 )
        CONSTRAINT CHECK_PLANNING_INST_T_5 CHECK (PLANNING_INSTRUMENT_TYPE in ('VPR', 'TRIPR', 'VB',
'TRIB', 'FS', 'VFC', 'TRIFC')),
  DATA_SOURCE_TYPE Char(2 )
        CONSTRAINT CHECK_DATA_SOURCE_TYPE_6 CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA', 'PR')),
  ACTIVE Number(1,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_LCA_CAR_MODEL_SET_1 ON LCA_CAR_MODEL_SET (CAR_MODEL_SET_ID)
/

ALTER TABLE LCA_CAR_MODEL_SET ADD CONSTRAINT PK_LCA_CAR_MODEL_SET PRIMARY KEY (CAR_MODEL_SET_ID)
   USING INDEX UIDX_LCA_CAR_MODEL_SET_1
/

CREATE TRIGGER TI_LCA_CAR_MODEL_SET
  BEFORE INSERT
  ON LCA_CAR_MODEL_SET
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

CREATE TRIGGER TU_LCA_CAR_MODEL_SET
  BEFORE UPDATE
  ON LCA_CAR_MODEL_SET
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


ALTER TABLE LCA_CAR_MODEL_CONTEXT ADD (
  CAR_MODEL_SET_ID Number(38,0) NULL
)
/





