/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/



ALTER TABLE DSY_USER ADD DEALER_NUMBER NVarchar2(10)
/


CREATE SEQUENCE S_DSY_USER_SESSION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSY_USER_ROLE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_LSY_USER_ROLE_DEF
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSY_USER_SESSION(
  USER_SESSION_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  USER_ROLE_DEF_ID Number(38,0) NOT NULL,
  APPLICATION_MODULE Char(1 ) NOT NULL
        CONSTRAINT APPLICATION_MODULE_CHECK_2 CHECK (APPLICATION_MODULE in ('C', 'S', 'D', 'J', 'W')),
  LOGIN_DATE Date NOT NULL,
  LAST_ACTIVITY_AT Date NOT NULL,
  LOGOUT_DATE Date,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_USER_SESSION_1 ON DSY_USER_SESSION (USER_SESSION_ID)
/

CREATE INDEX IDX_DSY_USER_SESSION_1 ON DSY_USER_SESSION (USER_ID)
/

CREATE INDEX IDX_DSY_USER_SESSION_2 ON DSY_USER_SESSION (USER_ROLE_DEF_ID)
/

ALTER TABLE DSY_USER_SESSION ADD CONSTRAINT PK_DSY_USER_SESSION PRIMARY KEY (USER_SESSION_ID)
   USING INDEX UIDX_DSY_USER_SESSION_1
/

CREATE TRIGGER TI_DSY_USER_SESSION
  BEFORE INSERT
  ON DSY_USER_SESSION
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

CREATE TRIGGER TU_DSY_USER_SESSION
  BEFORE UPDATE
  ON DSY_USER_SESSION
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



CREATE TABLE DSY_USER_ROLE(
  USER_ROLE_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  USER_ROLE_DEF_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_USER_ROLE_1 ON DSY_USER_ROLE (USER_ROLE_ID)
/

CREATE INDEX IDX_DSY_USER_ROLE_1 ON DSY_USER_ROLE (USER_ID)
/

CREATE INDEX IDX_DSY_USER_ROLE_2 ON DSY_USER_ROLE (USER_ROLE_DEF_ID)
/

ALTER TABLE DSY_USER_ROLE ADD CONSTRAINT PK_DSY_USER_ROLE PRIMARY KEY (USER_ROLE_ID)
   USING INDEX UIDX_DSY_USER_ROLE_1
/

ALTER TABLE DSY_USER_ROLE ADD CONSTRAINT AK_DSY_USER_ROLE_1 UNIQUE (USER_ID,USER_ROLE_DEF_ID)
/

CREATE TRIGGER TI_DSY_USER_ROLE
  BEFORE INSERT
  ON DSY_USER_ROLE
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

CREATE TRIGGER TU_DSY_USER_ROLE
  BEFORE UPDATE
  ON DSY_USER_ROLE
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



CREATE TABLE LSY_USER_ROLE_DEF(
  USER_ROLE_DEF_ID Number(38,0) NOT NULL,
  USER_ROLE_CODE Varchar2(30 ) NOT NULL,
  USER_ROLE_NAME Varchar2(50 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_LSY_USER_ROLE_DEF_1 ON LSY_USER_ROLE_DEF (USER_ROLE_DEF_ID)
/

ALTER TABLE LSY_USER_ROLE_DEF ADD CONSTRAINT PK_LSY_USER_ROLE_DEF PRIMARY KEY (USER_ROLE_DEF_ID)
   USING INDEX UIDX_LSY_USER_ROLE_DEF_1
/

ALTER TABLE LSY_USER_ROLE_DEF ADD CONSTRAINT AK_LSY_USER_ROLE_DEF_1 UNIQUE (USER_ROLE_CODE)
/

CREATE TRIGGER TI_LSY_USER_ROLE_DEF
  BEFORE INSERT
  ON LSY_USER_ROLE_DEF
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

CREATE TRIGGER TU_LSY_USER_ROLE_DEF
  BEFORE UPDATE
  ON LSY_USER_ROLE_DEF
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



ALTER TABLE DSY_USER_ROLE ADD CONSTRAINT REL_DSY_USER_ROLE_2 FOREIGN KEY (USER_ROLE_DEF_ID) REFERENCES LSY_USER_ROLE_DEF (USER_ROLE_DEF_ID)
/
ALTER TABLE DSY_USER_ROLE ADD CONSTRAINT REL_DSY_USER_ROLE_1 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DSY_USER_SESSION ADD CONSTRAINT REL_DSY_USER_SESSION_1 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DSY_USER_SESSION ADD CONSTRAINT REL_DSY_USER_SESSION_2 FOREIGN KEY (USER_ROLE_DEF_ID) REFERENCES LSY_USER_ROLE_DEF (USER_ROLE_DEF_ID)
/
