/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_DSY_USER_ACCOUNT_GROUP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DSY_USER_ACCOUNT_GROUP_ITEM
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSY_USER_ACCOUNT_GROUP(
  USER_ACCOUNT_GROUP_ID Number(38,0) NOT NULL,
  USER_ACCOUNT_GROUP_NUMBER Varchar2(30 ) NOT NULL,
  PARENT_USER_ACCOUNT_GROUP_ID Number(38,0),
  CREATED_BY Number(38,0) NOT NULL,
  CREATED_AT Date NOT NULL,
  MASTER_UA_GROUP_ITEM_ID Number(38,0),
  SLAVE_UA_GROUP_ITEM_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_USER_ACCOUNT_GROUP_1 ON DSY_USER_ACCOUNT_GROUP (USER_ACCOUNT_GROUP_ID)
/

CREATE INDEX IDX_DSY_USER_ACCOUNT_GROUP_1 ON DSY_USER_ACCOUNT_GROUP (PARENT_USER_ACCOUNT_GROUP_ID)
/

CREATE INDEX IDX_DSY_USER_ACCOUNT_GROUP_2 ON DSY_USER_ACCOUNT_GROUP (CREATED_BY)
/

CREATE INDEX IDX_DSY_USER_ACCOUNT_GROUP_3 ON DSY_USER_ACCOUNT_GROUP (MASTER_UA_GROUP_ITEM_ID)
/

CREATE INDEX IDX_DSY_USER_ACCOUNT_GROUP_4 ON DSY_USER_ACCOUNT_GROUP (SLAVE_UA_GROUP_ITEM_ID)
/

ALTER TABLE DSY_USER_ACCOUNT_GROUP ADD CONSTRAINT PK_DSY_USER_ACCOUNT_GROUP PRIMARY KEY (USER_ACCOUNT_GROUP_ID)
   USING INDEX UIDX_DSY_USER_ACCOUNT_GROUP_1
/

ALTER TABLE DSY_USER_ACCOUNT_GROUP ADD CONSTRAINT AK_DSY_USER_ACCOUNT_GROUP_1 UNIQUE (USER_ACCOUNT_GROUP_NUMBER)
/

CREATE TRIGGER TI_DSY_USER_ACCOUNT_GROUP
  BEFORE INSERT
  ON DSY_USER_ACCOUNT_GROUP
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

CREATE TRIGGER TU_DSY_USER_ACCOUNT_GROUP
  BEFORE UPDATE
  ON DSY_USER_ACCOUNT_GROUP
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



CREATE TABLE DSY_USER_ACCOUNT_GROUP_ITEM(
  USER_ACCOUNT_GROUP_ITEM_ID Number(38,0) NOT NULL,
  USER_ACCOUNT_GROUP_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/


CREATE UNIQUE INDEX UIDX_DSY_UA_GROUP_ITEM_1 ON DSY_USER_ACCOUNT_GROUP_ITEM (USER_ACCOUNT_GROUP_ITEM_ID)
/

CREATE INDEX IDX_DSY_UA_GROUP_ITEM_1 ON DSY_USER_ACCOUNT_GROUP_ITEM (USER_ACCOUNT_GROUP_ID)
/

CREATE INDEX IDX_DSY_UA_GROUP_ITEM_2 ON DSY_USER_ACCOUNT_GROUP_ITEM (USER_ID)
/

ALTER TABLE DSY_USER_ACCOUNT_GROUP_ITEM ADD CONSTRAINT PK_DSY_USER_ACCOUNT_GROUP_ITEM PRIMARY KEY (USER_ACCOUNT_GROUP_ITEM_ID)
   USING INDEX UIDX_DSY_UA_GROUP_ITEM_1
/

ALTER TABLE DSY_USER_ACCOUNT_GROUP_ITEM ADD CONSTRAINT AK_DSY_UA_GROUP_ITEM_1 UNIQUE (USER_ACCOUNT_GROUP_ID,USER_ID)
/

CREATE TRIGGER TI_DSY_USER_ACCOUNT_GROUP_ITEM
  BEFORE INSERT
  ON DSY_USER_ACCOUNT_GROUP_ITEM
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

CREATE TRIGGER TU_DSY_USER_ACCOUNT_GROUP_ITEM
  BEFORE UPDATE
  ON DSY_USER_ACCOUNT_GROUP_ITEM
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



CREATE VIEW V_USER_ACCOUNT_GROUP_FOR_GRID AS
select
  uag.USER_ACCOUNT_GROUP_ID as USER_ACCOUNT_GROUP_ID,
  uag.USER_ACCOUNT_GROUP_NUMBER as USER_ACCOUNT_GROUP_NUMBER,
  mu.USER_ID as MASTER_USER_ID,  
  case
    when md.DEALER_ID is not null
      then resolveDisplayName(mu.FIRST_NAME, mu.LAST_NAME) || ' (' || cast(md.DEALER_NAME as varchar2(100)) || ' ' || cast(md.DEALER_NUMBER as varchar2(10)) || ')'
      else resolveDisplayName(mu.FIRST_NAME, mu.LAST_NAME) 
  end as MASTER_USER_NAME,

  su.USER_ID as SLAVE_USER_ID,  
  case
    when sd.DEALER_ID is not null
      then resolveDisplayName(su.FIRST_NAME, su.LAST_NAME) || ' (' || cast(sd.DEALER_NAME as varchar2(100)) || ' ' || cast(sd.DEALER_NUMBER as varchar2(10)) || ')'
      else resolveDisplayName(su.FIRST_NAME, su.LAST_NAME) 
  end as SLAVE_USER_NAME,
  
  resolveDisplayName(cu.FIRST_NAME, cu.LAST_NAME) as CREATED_BY_USER_NAME,
  uag.CREATED_AT as CREATED_AT

from DSY_USER_ACCOUNT_GROUP uag
     join DSY_USER_ACCOUNT_GROUP_ITEM muagi on (muagi.USER_ACCOUNT_GROUP_ITEM_ID = uag.MASTER_UA_GROUP_ITEM_ID) 
     join DSY_USER_ACCOUNT_GROUP_ITEM suagi on (suagi.USER_ACCOUNT_GROUP_ITEM_ID = uag.SLAVE_UA_GROUP_ITEM_ID)
     join DSY_USER mu on (mu.USER_ID = muagi.USER_ID) 
     join DSY_USER su on (su.USER_ID = suagi.USER_ID)
     join DSY_USER cu on (cu.USER_ID = uag.CREATED_BY)
     left outer join DSY_SALESMAN ms on (ms.SALESMAN_ID = mu.USER_ID)
     left outer join DSY_DEALER md on (md.DEALER_ID = ms.DEALER_ID)
     left outer join DSY_SALESMAN ss on (ss.SALESMAN_ID = su.USER_ID)
     left outer join DSY_DEALER sd on (sd.DEALER_ID = ss.DEALER_ID)
     
/


ALTER TABLE DSY_USER_ACCOUNT_GROUP ADD CONSTRAINT REL_DSY_USER_ACCOUNT_GROUP_1 FOREIGN KEY (PARENT_USER_ACCOUNT_GROUP_ID) REFERENCES DSY_USER_ACCOUNT_GROUP (USER_ACCOUNT_GROUP_ID)
/
ALTER TABLE DSY_USER_ACCOUNT_GROUP ADD CONSTRAINT REL_DSY_USER_ACCOUNT_GROUP_2 FOREIGN KEY (CREATED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DSY_USER_ACCOUNT_GROUP_ITEM ADD CONSTRAINT REL_DSY_UA_GROUP_ITEM_1 FOREIGN KEY (USER_ACCOUNT_GROUP_ID) REFERENCES DSY_USER_ACCOUNT_GROUP (USER_ACCOUNT_GROUP_ID)
/
ALTER TABLE DSY_USER_ACCOUNT_GROUP_ITEM ADD CONSTRAINT REL_DSY_UA_GROUP_ITEM_2 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DSY_USER_ACCOUNT_GROUP ADD CONSTRAINT REL_DSY_USER_ACCOUNT_GROUP_3 FOREIGN KEY (MASTER_UA_GROUP_ITEM_ID) REFERENCES DSY_USER_ACCOUNT_GROUP_ITEM (USER_ACCOUNT_GROUP_ITEM_ID)
/
ALTER TABLE DSY_USER_ACCOUNT_GROUP ADD CONSTRAINT REL_DSY_USER_ACCOUNT_GROUP_4 FOREIGN KEY (SLAVE_UA_GROUP_ITEM_ID) REFERENCES DSY_USER_ACCOUNT_GROUP_ITEM (USER_ACCOUNT_GROUP_ITEM_ID)
/
