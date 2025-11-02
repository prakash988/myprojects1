/*
  Alter objects

  (c) 2017 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DSC_TROPHY DROP CONSTRAINT TROPHY_TYPE_CHECK
/

ALTER TABLE DSC_TROPHY ADD CONSTRAINT TROPHY_TYPE_CHECK CHECK (TROPHY_TYPE in ('C', 'M', 'U', '0', 'I', 'A', 'R'))
/


CREATE SEQUENCE S_DSC_REPLICA_TROPHY_STEP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_AGREEMENT_TROPHY(
  TROPHY_ID Number(38,0) NOT NULL,
  AGREEMENT_ID Number(38,0) NOT NULL,
  AGREEMENT_DATE Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_AGREEMENT_TROPHY_1 ON DSC_AGREEMENT_TROPHY (TROPHY_ID)
/

CREATE INDEX IDX_DSC_AGREEMENT_TROPHY_1 ON DSC_AGREEMENT_TROPHY (AGREEMENT_ID)
/

ALTER TABLE DSC_AGREEMENT_TROPHY ADD CONSTRAINT PK_DSC_AGREEMENT_TROPHY PRIMARY KEY (TROPHY_ID)
   USING INDEX UIDX_DSC_AGREEMENT_TROPHY_1
/

CREATE TRIGGER TI_DSC_AGREEMENT_TROPHY
  BEFORE INSERT
  ON DSC_AGREEMENT_TROPHY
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

CREATE TRIGGER TU_DSC_AGREEMENT_TROPHY
  BEFORE UPDATE
  ON DSC_AGREEMENT_TROPHY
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



CREATE TABLE DSC_REPLICA_TROPHY(
  TROPHY_ID Number(38,0) NOT NULL,
  REPLICATE_POINTS Number(1,0) NOT NULL,
  REPLICATE_COINS Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_REPLICA_TROPHY_1 ON DSC_REPLICA_TROPHY (TROPHY_ID)
/

ALTER TABLE DSC_REPLICA_TROPHY ADD CONSTRAINT PK_DSC_REPLICA_TROPHY PRIMARY KEY (TROPHY_ID)
   USING INDEX UIDX_DSC_REPLICA_TROPHY_1
/

CREATE TRIGGER TI_DSC_REPLICA_TROPHY
  BEFORE INSERT
  ON DSC_REPLICA_TROPHY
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

CREATE TRIGGER TU_DSC_REPLICA_TROPHY
  BEFORE UPDATE
  ON DSC_REPLICA_TROPHY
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



CREATE TABLE DSC_REPLICA_TROPHY_STEP(
  REPLICA_TROPHY_STEP_ID Number(38,0) NOT NULL,
  TROPHY_ID Number(38,0) NOT NULL,
  SALESMAN_ID Number(38,0) NOT NULL,
  POINTS Number(10,0),
  COINS Number(10,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_REPLICA_TROPHY_STEP_1 ON DSC_REPLICA_TROPHY_STEP (REPLICA_TROPHY_STEP_ID)
/

CREATE INDEX IDX_DSC_REPLICA_TROPHY_STEP_1 ON DSC_REPLICA_TROPHY_STEP (TROPHY_ID)
/

CREATE INDEX IDX_DSC_REPLICA_TROPHY_STEP_2 ON DSC_REPLICA_TROPHY_STEP (SALESMAN_ID)
/

ALTER TABLE DSC_REPLICA_TROPHY_STEP ADD CONSTRAINT PK_DSC_REPLICA_TROPHY_STEP PRIMARY KEY (REPLICA_TROPHY_STEP_ID)
   USING INDEX UIDX_DSC_REPLICA_TROPHY_STEP_1
/

ALTER TABLE DSC_REPLICA_TROPHY_STEP ADD CONSTRAINT AK_DSC_REPLICA_TROPHY_STEP_1 UNIQUE (TROPHY_ID,SALESMAN_ID)
/

CREATE TRIGGER TI_DSC_REPLICA_TROPHY_STEP
  BEFORE INSERT
  ON DSC_REPLICA_TROPHY_STEP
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

CREATE TRIGGER TU_DSC_REPLICA_TROPHY_STEP
  BEFORE UPDATE
  ON DSC_REPLICA_TROPHY_STEP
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


ALTER TABLE DSC_AGREEMENT_TROPHY ADD CONSTRAINT REL_DSC_AGREEMENT_TROPHY_1 FOREIGN KEY (TROPHY_ID) REFERENCES DSC_TROPHY (TROPHY_ID)
/
ALTER TABLE DSC_AGREEMENT_TROPHY ADD CONSTRAINT REL_DSC_AGREEMENT_TROPHY_2 FOREIGN KEY (AGREEMENT_ID) REFERENCES LSC_AGREEMENT (AGREEMENT_ID)
/
ALTER TABLE DSC_REPLICA_TROPHY ADD CONSTRAINT REL_DSC_REPLICA_TROPHY_1 FOREIGN KEY (TROPHY_ID) REFERENCES DSC_TROPHY (TROPHY_ID)
/
ALTER TABLE DSC_REPLICA_TROPHY_STEP ADD CONSTRAINT REL_DSC_REPLICA_TROPHY_STEP_1 FOREIGN KEY (TROPHY_ID) REFERENCES DSC_REPLICA_TROPHY (TROPHY_ID)
/
ALTER TABLE DSC_REPLICA_TROPHY_STEP ADD CONSTRAINT REL_DSC_REPLICA_TROPHY_STEP_2 FOREIGN KEY (SALESMAN_ID) REFERENCES DSY_SALESMAN (SALESMAN_ID)
/

