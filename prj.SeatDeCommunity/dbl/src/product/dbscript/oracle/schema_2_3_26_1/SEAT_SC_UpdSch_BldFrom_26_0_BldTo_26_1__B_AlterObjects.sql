/*
  This script generates new database objects

  (c) 2013 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_DCF_DEALER_BONUS_RELEASE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DCF_DEALER_BONUS_RELEASE(
  DEALER_BONUS_RELEASE_ID Number(38,0) NOT NULL,
  DEALER_ID Number(38,0) NOT NULL,
  BONUS_TYPE Varchar2(20 ) NOT NULL
        CONSTRAINT DEALER_BONUS_TYPE_CHECK CHECK (BONUS_TYPE in ('T13')),
  BONUS_RELEASE_TYPE Char(1 ) NOT NULL
        CONSTRAINT DEALER_BONUS_RELEASE_TYPE CHECK (BONUS_RELEASE_TYPE in ('A', 'R', 'U')),
  RELEASED_BY Number(38,0) NOT NULL,
  RELEASED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCF_DBR_1 ON DCF_DEALER_BONUS_RELEASE (DEALER_BONUS_RELEASE_ID)
/

ALTER TABLE DCF_DEALER_BONUS_RELEASE ADD CONSTRAINT PK_DCF_DEALER_BONUS_RELEASE PRIMARY KEY (DEALER_BONUS_RELEASE_ID)
   USING INDEX UIDX_DCF_DBR_1
/

ALTER TABLE DCF_DEALER_BONUS_RELEASE ADD CONSTRAINT AK_DCF_DEALER_BONUS_RELEASE_1 UNIQUE (DEALER_ID,BONUS_TYPE)
/

CREATE TRIGGER TI_DCF_DEALER_BONUS_RELEASE
  BEFORE INSERT
  ON DCF_DEALER_BONUS_RELEASE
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

CREATE TRIGGER TU_DCF_DEALER_BONUS_RELEASE
  BEFORE UPDATE
  ON DCF_DEALER_BONUS_RELEASE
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

CREATE VIEW V_PS_TOLEDO_2013_BONUS_RELEASE
  (DEALER_NUMBER,
BONUS_RELEASE_TYPE)  

 AS
  select 
  d.DEALER_NUMBER as DEALER_NUMBER,
  dbr.BONUS_RELEASE_TYPE as BONUS_RELEASE_TYPE  
from DCF_DEALER_BONUS_RELEASE dbr 
     join DSY_DEALER d on (d.DEALER_ID = dbr.DEALER_ID)
where dbr.BONUS_TYPE = 'T13'      
/
CREATE INDEX IDX_DCF_DBR_1 ON DCF_DEALER_BONUS_RELEASE (DEALER_ID) 
/
ALTER TABLE DCF_DEALER_BONUS_RELEASE ADD CONSTRAINT REL_DCF_DBR_1 FOREIGN KEY (DEALER_ID) REFERENCES DSY_DEALER (DEALER_ID)
/
CREATE INDEX IDX_DCF_DBR_2 ON DCF_DEALER_BONUS_RELEASE (RELEASED_BY) 
/
ALTER TABLE DCF_DEALER_BONUS_RELEASE ADD CONSTRAINT REL_DCF_DBR_2 FOREIGN KEY (RELEASED_BY) REFERENCES DSY_USER (USER_ID)
/