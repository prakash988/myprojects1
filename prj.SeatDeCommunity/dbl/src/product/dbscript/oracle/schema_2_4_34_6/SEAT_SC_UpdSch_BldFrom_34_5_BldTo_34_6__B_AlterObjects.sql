/*
  Alter objects

  (c) 2018 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DSY_USER ADD STATE Char(1) CONSTRAINT USER_STATE_CHECK CHECK (STATE in ('A', 'I', 'W'))
/

update DSY_USER
set STATE = case when ACTIVE = 1 then 'A' else 'I' end;

commit;

ALTER TABLE DSY_USER MODIFY STATE Char(1) NOT NULL
/

ALTER TABLE DSY_USER DROP COLUMN ACTIVE
/


CREATE SEQUENCE S_DSY_USER_STATE_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSY_USER_STATE_HISTORY(
  USER_STATE_HISTORY_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  STATE Char(1 ) NOT NULL
        CONSTRAINT USER_STATE_CHECK_2 CHECK (STATE in ('A', 'I', 'W')),
  CHANGED_BY Number(38,0) NOT NULL,
  CHANGED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_USER_STATE_HISTORY_1 ON DSY_USER_STATE_HISTORY (USER_STATE_HISTORY_ID)
/

CREATE INDEX IDX_DSY_USER_STATE_HISTORY_1 ON DSY_USER_STATE_HISTORY (USER_ID)
/

CREATE INDEX IDX_DSY_USER_STATE_HISTORY_2 ON DSY_USER_STATE_HISTORY (CHANGED_BY)
/

ALTER TABLE DSY_USER_STATE_HISTORY ADD CONSTRAINT PK_DSY_USER_STATE_HISTORY PRIMARY KEY (USER_STATE_HISTORY_ID)
   USING INDEX UIDX_DSY_USER_STATE_HISTORY_1
/

CREATE TRIGGER TI_DSY_USER_STATE_HISTORY
  BEFORE INSERT
  ON DSY_USER_STATE_HISTORY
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

CREATE TRIGGER TU_DSY_USER_STATE_HISTORY
  BEFORE UPDATE
  ON DSY_USER_STATE_HISTORY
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



ALTER TABLE DSY_USER_STATE_HISTORY ADD CONSTRAINT REL_DSY_USER_STATE_HISTORY_1 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DSY_USER_STATE_HISTORY ADD CONSTRAINT REL_DSY_USER_STATE_HISTORY_2 FOREIGN KEY (CHANGED_BY) REFERENCES DSY_USER (USER_ID)
/
