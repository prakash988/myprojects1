/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/



ALTER TABLE DCM_MEMBER ADD SIGNATURE Varchar2(100 );

ALTER TABLE DCM_MEMBER ADD HOBBY_DESCRIPTION Varchar2(200 );

ALTER TABLE DCM_MEMBER ADD EMAIL_NOTIFICATION_TYPE Char(1 )
        CONSTRAINT EMAIL_NOTIFICATION_TYPE_CHECK CHECK (EMAIL_NOTIFICATION_TYPE in ('N', 'D', 'W', 'M'));
        
update DCM_MEMBER
set EMAIL_NOTIFICATION_TYPE = 'N';

commit;

ALTER TABLE DCM_MEMBER MODIFY EMAIL_NOTIFICATION_TYPE NOT NULL;


CREATE SEQUENCE S_DCM_MEMBER_CONTACT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DRE_SYSTEM_IMAGE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DCM_ACTIVITY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DCM_MEMBER_CONTACT(
  MEMBER_CONTACT_ID Number(38,0) NOT NULL,
  MEMBER_ID Number(38,0) NOT NULL,
  CONTACT_ID Number(38,0) NOT NULL,
  CONTACT_STATE Char(1 ) NOT NULL
        CONSTRAINT MEMBER_CONTACT_STATE_CHECK CHECK (CONTACT_STATE in ('R', 'A', 'F', 'D')),
  CONTACT_STATE_CHANGED_BY Number(38,0) NOT NULL,
  CONTACT_STATE_CHANGED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_MEMBER_CONTACT_1 ON DCM_MEMBER_CONTACT (MEMBER_CONTACT_ID)
/

CREATE INDEX IDX_DCM_MEMBER_CONTACT_1 ON DCM_MEMBER_CONTACT (MEMBER_ID)
/

CREATE INDEX IDX_DCM_MEMBER_CONTACT_2 ON DCM_MEMBER_CONTACT (CONTACT_ID)
/

CREATE INDEX IDX_DCM_MEMBER_CONTACT_3 ON DCM_MEMBER_CONTACT (CONTACT_STATE_CHANGED_BY)
/

ALTER TABLE DCM_MEMBER_CONTACT ADD CONSTRAINT PK_DCM_MEMBER_CONTACT PRIMARY KEY (MEMBER_CONTACT_ID)
   USING INDEX UIDX_DCM_MEMBER_CONTACT_1
/

CREATE TRIGGER TI_DCM_MEMBER_CONTACT
  BEFORE INSERT
  ON DCM_MEMBER_CONTACT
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

CREATE TRIGGER TU_DCM_MEMBER_CONTACT
  BEFORE UPDATE
  ON DCM_MEMBER_CONTACT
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



CREATE TABLE DRE_SYSTEM_IMAGE(
  SYSTEM_IMAGE_ID Number(38,0) NOT NULL,
  SYSTEM_IMAGE_TYPE Char(1 ) NOT NULL
        CONSTRAINT SYSTEM_IMAGE_TYPE_CHECK CHECK (SYSTEM_IMAGE_TYPE in ('M', 'F')),
  IMAGE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DRE_SYSTEM_IMAGE_1 ON DRE_SYSTEM_IMAGE (SYSTEM_IMAGE_ID)
/

CREATE INDEX IDX_DRE_SYSTEM_IMAGE_1 ON DRE_SYSTEM_IMAGE (IMAGE_ID)
/

ALTER TABLE DRE_SYSTEM_IMAGE ADD CONSTRAINT PK_DRE_SYSTEM_IMAGE PRIMARY KEY (SYSTEM_IMAGE_ID)
   USING INDEX UIDX_DRE_SYSTEM_IMAGE_1
/

ALTER TABLE DRE_SYSTEM_IMAGE ADD CONSTRAINT AK_DRE_SYSTEM_IMAGE_1 UNIQUE (SYSTEM_IMAGE_TYPE)
/

CREATE TRIGGER TI_DRE_SYSTEM_IMAGE
  BEFORE INSERT
  ON DRE_SYSTEM_IMAGE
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

CREATE TRIGGER TU_DRE_SYSTEM_IMAGE
  BEFORE UPDATE
  ON DRE_SYSTEM_IMAGE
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



CREATE TABLE DCM_ACTIVITY(
  ACTIVITY_ID Number(38,0) NOT NULL,
  ACTIVITY_TYPE Char(1 ) NOT NULL
        CONSTRAINT COMMUNITY_ACTIVITY_TYPE_CHECK CHECK (ACTIVITY_TYPE in ('M', 'D', 'I', 'A', 'R')),
  ACTIVITY_BY Number(38,0) NOT NULL,
  ACTIVITY_AT Date NOT NULL,
  ACTIVITY_DESCRIPTION Varchar2(200 ),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_ACTIVITY_1 ON DCM_ACTIVITY (ACTIVITY_ID)
/

CREATE INDEX IDX_DCM_ACTIVITY_1 ON DCM_ACTIVITY (ACTIVITY_BY)
/

ALTER TABLE DCM_ACTIVITY ADD CONSTRAINT PK_DCM_ACTIVITY PRIMARY KEY (ACTIVITY_ID)
   USING INDEX UIDX_DCM_ACTIVITY_1
/

CREATE TRIGGER TI_DCM_ACTIVITY
  BEFORE INSERT
  ON DCM_ACTIVITY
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

CREATE TRIGGER TU_DCM_ACTIVITY
  BEFORE UPDATE
  ON DCM_ACTIVITY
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



CREATE TABLE DCM_MEMBER_ACTIVITY(
  ACTIVITY_ID Number(38,0) NOT NULL,
  MEMBER_ID Number(38,0) NOT NULL,
  IMAGE_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_MEMBER_ACTIVITY_1 ON DCM_MEMBER_ACTIVITY (ACTIVITY_ID)
/

CREATE INDEX IDX_DCM_MEMBER_ACTIVITY_1 ON DCM_MEMBER_ACTIVITY (MEMBER_ID)
/

CREATE INDEX IDX_DCM_MEMBER_ACTIVITY_2 ON DCM_MEMBER_ACTIVITY (IMAGE_ID)
/

ALTER TABLE DCM_MEMBER_ACTIVITY ADD CONSTRAINT PK_DCM_MEMBER_ACTIVITY PRIMARY KEY (ACTIVITY_ID)
   USING INDEX UIDX_DCM_MEMBER_ACTIVITY_1
/

CREATE TRIGGER TI_DCM_MEMBER_ACTIVITY
  BEFORE INSERT
  ON DCM_MEMBER_ACTIVITY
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

CREATE TRIGGER TU_DCM_MEMBER_ACTIVITY
  BEFORE UPDATE
  ON DCM_MEMBER_ACTIVITY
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



CREATE TABLE DCM_FTA_ACTIVITY(
  ACTIVITY_ID Number(38,0) NOT NULL,
  FORUM_TOPIC_ARTICLE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_FTA_ACTIVITY_1 ON DCM_FTA_ACTIVITY (ACTIVITY_ID)
/

CREATE INDEX IDX_DCM_FTA_ACTIVITY_1 ON DCM_FTA_ACTIVITY (FORUM_TOPIC_ARTICLE_ID)
/

ALTER TABLE DCM_FTA_ACTIVITY ADD CONSTRAINT PK_DCM_FTA_ACTIVITY PRIMARY KEY (ACTIVITY_ID)
   USING INDEX UIDX_DCM_FTA_ACTIVITY_1
/

CREATE TRIGGER TI_DCM_FTA_ACTIVITY
  BEFORE INSERT
  ON DCM_FTA_ACTIVITY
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

CREATE TRIGGER TU_DCM_FTA_ACTIVITY
  BEFORE UPDATE
  ON DCM_FTA_ACTIVITY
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



ALTER TABLE DCM_MEMBER_CONTACT ADD CONSTRAINT REL_DCM_MEMBER_CONTACT_1 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DCM_MEMBER_CONTACT ADD CONSTRAINT REL_DCM_MEMBER_CONTACT_2 FOREIGN KEY (CONTACT_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DCM_MEMBER_CONTACT ADD CONSTRAINT REL_DCM_MEMBER_CONTACT_3 FOREIGN KEY (CONTACT_STATE_CHANGED_BY) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DRE_SYSTEM_IMAGE ADD CONSTRAINT REL_DRE_SYSTEM_IMAGE_1 FOREIGN KEY (IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DCM_ACTIVITY ADD CONSTRAINT REL_DCM_ACTIVITY_1 FOREIGN KEY (ACTIVITY_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DCM_MEMBER_ACTIVITY ADD CONSTRAINT REL_DCM_MEMBER_ACTIVITY_1 FOREIGN KEY (ACTIVITY_ID) REFERENCES DCM_ACTIVITY (ACTIVITY_ID)
/
ALTER TABLE DCM_MEMBER_ACTIVITY ADD CONSTRAINT REL_DCM_MEMBER_ACTIVITY_2 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DCM_MEMBER_ACTIVITY ADD CONSTRAINT REL_DCM_MEMBER_ACTIVITY_3 FOREIGN KEY (IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DCM_FTA_ACTIVITY ADD CONSTRAINT REL_DCM_FTA_ACTIVITY_1 FOREIGN KEY (ACTIVITY_ID) REFERENCES DCM_ACTIVITY (ACTIVITY_ID)
/
ALTER TABLE DCM_FTA_ACTIVITY ADD CONSTRAINT REL_DCM_FTA_ACTIVITY_2 FOREIGN KEY (FORUM_TOPIC_ARTICLE_ID) REFERENCES DCM_FORUM_TOPIC_ARTICLE (FORUM_TOPIC_ARTICLE_ID)
/
