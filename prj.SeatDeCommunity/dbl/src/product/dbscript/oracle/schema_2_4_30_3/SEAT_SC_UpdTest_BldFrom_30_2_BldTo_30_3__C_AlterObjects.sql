
/*
  Alter objects

  (c) 2015 Baader Computer, Roman Kunovsky
*/

CREATE TABLE TSY_USER(
  PORTAL_USER_ID Number(38,0) NOT NULL,
  USER_SESSION_ID Number(38,0) NOT NULL,
  LOGIN_NAME NVarchar2(50) NOT NULL,
  FIRST_NAME NVarchar2(50) NOT NULL,
  LAST_NAME NVarchar2(50) NOT NULL,
  SALUTATION_TYPE Char(1 )
        CONSTRAINT SALUTATION_TYPE_CHECK CHECK (SALUTATION_TYPE in ('M', 'S', 'R', 'C', 'F', 'A')),
  DEALER_NUMBER NVarchar2(10) NOT NULL,
  REGION_CODES Varchar2(50 ),
  DISTRICT_CODES Varchar2(50 ),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_TSY_USER_1 ON TSY_USER (PORTAL_USER_ID)
/

CREATE UNIQUE INDEX UIDX_TSY_USER_2 ON TSY_USER (USER_SESSION_ID)
/

ALTER TABLE TSY_USER ADD CONSTRAINT PK_TSY_USER PRIMARY KEY (PORTAL_USER_ID)
   USING INDEX UIDX_TSY_USER_1
/

ALTER TABLE TSY_USER ADD CONSTRAINT AK_TSY_USER_1 UNIQUE (USER_SESSION_ID)
   USING INDEX UIDX_TSY_USER_2
/

CREATE TRIGGER TI_TSY_USER
  BEFORE INSERT
  ON TSY_USER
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

CREATE TRIGGER TU_TSY_USER
  BEFORE UPDATE
  ON TSY_USER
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


CREATE INDEX IDX_TSY_USER_ROLE_1 ON TSY_USER_ROLE (PORTAL_USER_ID) 
/
ALTER TABLE TSY_USER_ROLE ADD CONSTRAINT REL_TSY_USER_ROLE_1 FOREIGN KEY (PORTAL_USER_ID) REFERENCES TSY_USER (PORTAL_USER_ID)
/

