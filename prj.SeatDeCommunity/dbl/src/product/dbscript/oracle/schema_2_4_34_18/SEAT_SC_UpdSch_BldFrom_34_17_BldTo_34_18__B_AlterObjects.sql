/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DSC_LOTTERY_PRIZE_CATEGORY ADD BUSINESS_SALESMAN_PRIZE_COUNT Number(38,0) 
/

update DSC_LOTTERY_PRIZE_CATEGORY 
set BUSINESS_SALESMAN_PRIZE_COUNT = PRIZE_TOTAL_COUNT;

commit;


ALTER TABLE DSC_LOTTERY_PRIZE_CATEGORY MODIFY BUSINESS_SALESMAN_PRIZE_COUNT Number(38,0) NOT NULL
/

ALTER TABLE DSC_LOTTERY_PRIZE_CATEGORY ADD CONSTRAINT CHECK_DSC_LP_CATEGORY_1 CHECK (PRIZE_TOTAL_COUNT >= BUSINESS_SALESMAN_PRIZE_COUNT)
/


CREATE SEQUENCE S_DSY_EMAIL
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DSC_PRIZE_NOTIFICATION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSY_EMAIL(
  EMAIL_ID Number(38,0) NOT NULL,
  EMAIL_FROM Varchar2(1000 ) NOT NULL,
  EMAIL_TO Varchar2(1000 ),
  EMAIL_CC Varchar2(1000 ),
  EMAIL_BCC Varchar2(1000 ),
  SUBJECT Varchar2(300 ) NOT NULL,
  BODY Clob NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_EMAIL_1 ON DSY_EMAIL (EMAIL_ID)
/

ALTER TABLE DSY_EMAIL ADD CONSTRAINT PK_DSY_EMAIL PRIMARY KEY (EMAIL_ID)
   USING INDEX UIDX_DSY_EMAIL_1
/

CREATE TRIGGER TI_DSY_EMAIL
  BEFORE INSERT
  ON DSY_EMAIL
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

CREATE TRIGGER TU_DSY_EMAIL
  BEFORE UPDATE
  ON DSY_EMAIL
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



CREATE TABLE DSC_PRIZE_NOTIFICATION(
  PRIZE_NOTIFICATION_ID Number(38,0) NOT NULL,
  PRIZE_ID Number(38,0) NOT NULL,
  EMAIL_NOTIFICATION_TYPE Char(1 ) NOT NULL
        CONSTRAINT PRIZE_EMAIL_NOTIF_TYPE_CHECK CHECK (EMAIL_NOTIFICATION_TYPE in ('R', 'E', 'M')),
  EMAIL_ID Number(38,0) NOT NULL,
  SENT_BY Number(38,0) NOT NULL,
  SENT_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_PRIZE_NOTIFICATION_1 ON DSC_PRIZE_NOTIFICATION (PRIZE_NOTIFICATION_ID)
/

CREATE INDEX IDX_DSC_PRIZE_NOTIFICATION_1 ON DSC_PRIZE_NOTIFICATION (PRIZE_ID)
/

CREATE INDEX IDX_DSC_PRIZE_NOTIFICATION_2 ON DSC_PRIZE_NOTIFICATION (EMAIL_ID)
/

CREATE INDEX IDX_DSC_PRIZE_NOTIFICATION_3 ON DSC_PRIZE_NOTIFICATION (SENT_BY)
/


ALTER TABLE DSC_PRIZE_NOTIFICATION ADD CONSTRAINT PK_DSC_PRIZE_NOTIFICATION PRIMARY KEY (PRIZE_NOTIFICATION_ID)
   USING INDEX UIDX_DSC_PRIZE_NOTIFICATION_1
/

ALTER TABLE DSC_PRIZE_NOTIFICATION ADD CONSTRAINT AK_DSC_PRIZE_NOTIFICATION_1 UNIQUE (PRIZE_ID,EMAIL_NOTIFICATION_TYPE)
/

CREATE TRIGGER TI_DSC_PRIZE_NOTIFICATION
  BEFORE INSERT
  ON DSC_PRIZE_NOTIFICATION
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

CREATE TRIGGER TU_DSC_PRIZE_NOTIFICATION
  BEFORE UPDATE
  ON DSC_PRIZE_NOTIFICATION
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


ALTER TABLE DSC_PRIZE_NOTIFICATION ADD CONSTRAINT REL_DSC_PRIZE_NOTIFICATION_1 FOREIGN KEY (PRIZE_ID) REFERENCES DSC_PRIZE (PRIZE_ID)
/
ALTER TABLE DSC_PRIZE_NOTIFICATION ADD CONSTRAINT REL_DSC_PRIZE_NOTIFICATION_2 FOREIGN KEY (EMAIL_ID) REFERENCES DSY_EMAIL (EMAIL_ID)
/
ALTER TABLE DSC_PRIZE_NOTIFICATION ADD CONSTRAINT REL_DSC_PRIZE_NOTIFICATION_3 FOREIGN KEY (SENT_BY) REFERENCES DSY_USER (USER_ID)
/

