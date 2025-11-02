/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/



DROP SEQUENCE S_DCM_FORUM_THEME_SETTING
/

DROP SEQUENCE S_DCM_FORUM_THEME_ARTICLE
/

DROP SEQUENCE S_DCM_FORUM_THEME
/

ALTER TABLE DCM_FORUM_THEME_SETTING DROP CONSTRAINT REL_DCM_FORUM_THEME_SETTING_2
/

ALTER TABLE DCM_FORUM_THEME_SETTING DROP CONSTRAINT REL_DCM_FORUM_THEME_SETTING_1
/

ALTER TABLE DCM_FORUM_THEME_ARTICLE DROP CONSTRAINT REL_DCM_FORUM_THEME_ARTICLE_2
/

ALTER TABLE DCM_FORUM_THEME_ARTICLE DROP CONSTRAINT REL_DCM_FORUM_THEME_ARTICLE_1
/

ALTER TABLE DCM_FORUM_THEME DROP CONSTRAINT REL_DCM_FORUM_THEME_1
/

DROP TRIGGER TU_DCM_FORUM_THEME_SETTING
/

DROP TRIGGER TI_DCM_FORUM_THEME_SETTING
/

DROP INDEX IDX_DCM_FORUM_THEME_SETTING_2
/

DROP INDEX IDX_DCM_FORUM_THEME_SETTING_1
/

ALTER TABLE DCM_FORUM_THEME_SETTING DROP CONSTRAINT PK_DCM_FORUM_THEME_SETTING
/

DROP INDEX UIDX_DCM_FORUM_THEME_SETTING_1
/

DROP TABLE DCM_FORUM_THEME_SETTING
/

DROP TRIGGER TU_DCM_FORUM_THEME_ARTICLE
/

DROP TRIGGER TI_DCM_FORUM_THEME_ARTICLE
/

DROP INDEX IDX_DCM_FORUM_THEME_ARTICLE_2
/

DROP INDEX IDX_DCM_FORUM_THEME_ARTICLE_1
/

ALTER TABLE DCM_FORUM_THEME_ARTICLE DROP CONSTRAINT PK_DCM_FORUM_THEME_ARTICLE
/

DROP INDEX UIDX_DCM_FORUM_THEME_ARTICLE_1
/

ALTER TABLE DCM_FORUM_THEME_ARTICLE DROP CONSTRAINT AK_DCM_FORUM_THEME_ARTICLE_1
/

DROP TABLE DCM_FORUM_THEME_ARTICLE
/

DROP TRIGGER TU_DCM_FORUM_THEME
/

DROP TRIGGER TI_DCM_FORUM_THEME
/

DROP INDEX IDX_DCM_FORUM_THEME_1
/

ALTER TABLE DCM_FORUM_THEME DROP CONSTRAINT PK_DCM_FORUM_THEME_1
/

DROP INDEX UIDX_DCM_FORUM_THEME_1
/

ALTER TABLE DCM_FORUM_THEME DROP CONSTRAINT AK_DCM_FORUM_THEME_1
/

DROP TABLE DCM_FORUM_THEME
/

CREATE SEQUENCE S_DCM_FORUM_TOPIC
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DCM_FORUM_TOPIC_ARTICLE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DCM_FORUM_TOPIC_SETTING
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DCM_FORUM_TOPIC(
  FORUM_TOPIC_ID Number(38,0) NOT NULL,
  FORUM_CATEGORY_ID Number(38,0) NOT NULL,
  FORUM_TOPIC_NAME Varchar2(100 ) NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  VISIBLE Number(1,0) NOT NULL,
  VISIBLE_SINCE Date,
  IS_RESPONSE_ALLOWED Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_FORUM_TOPIC_1 ON DCM_FORUM_TOPIC (FORUM_TOPIC_ID)
/

CREATE INDEX IDX_DCM_FORUM_TOPIC_1 ON DCM_FORUM_TOPIC (FORUM_CATEGORY_ID)
/

ALTER TABLE DCM_FORUM_TOPIC ADD CONSTRAINT PK_DCM_FORUM_TOPIC_1 PRIMARY KEY (FORUM_TOPIC_ID)
   USING INDEX UIDX_DCM_FORUM_TOPIC_1
/

ALTER TABLE DCM_FORUM_TOPIC ADD CONSTRAINT AK_DCM_FORUM_TOPIC_1 UNIQUE (FORUM_CATEGORY_ID,FORUM_TOPIC_NAME)
/

CREATE TRIGGER TI_DCM_FORUM_TOPIC
  BEFORE INSERT
  ON DCM_FORUM_TOPIC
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

CREATE TRIGGER TU_DCM_FORUM_TOPIC
  BEFORE UPDATE
  ON DCM_FORUM_TOPIC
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



CREATE TABLE DCM_FORUM_TOPIC_ARTICLE(
  FORUM_TOPIC_ARTICLE_ID Number(38,0) NOT NULL,
  FORUM_TOPIC_ID Number(38,0) NOT NULL,
  ARTICLE_ID Number(38,0) NOT NULL,
  IS_MAIN_ARTICLE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_FORUM_TOPIC_ARTICLE_1 ON DCM_FORUM_TOPIC_ARTICLE (FORUM_TOPIC_ARTICLE_ID)
/

CREATE INDEX IDX_DCM_FORUM_TOPIC_ARTICLE_1 ON DCM_FORUM_TOPIC_ARTICLE (FORUM_TOPIC_ID)
/

CREATE INDEX IDX_DCM_FORUM_TOPIC_ARTICLE_2 ON DCM_FORUM_TOPIC_ARTICLE (ARTICLE_ID)
/

ALTER TABLE DCM_FORUM_TOPIC_ARTICLE ADD CONSTRAINT PK_DCM_FORUM_TOPIC_ARTICLE PRIMARY KEY (FORUM_TOPIC_ARTICLE_ID)
   USING INDEX UIDX_DCM_FORUM_TOPIC_ARTICLE_1
/

ALTER TABLE DCM_FORUM_TOPIC_ARTICLE ADD CONSTRAINT AK_DCM_FORUM_TOPIC_ARTICLE_1 UNIQUE (FORUM_TOPIC_ID,ARTICLE_ID)
/

CREATE TRIGGER TI_DCM_FORUM_TOPIC_ARTICLE
  BEFORE INSERT
  ON DCM_FORUM_TOPIC_ARTICLE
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

CREATE TRIGGER TU_DCM_FORUM_TOPIC_ARTICLE
  BEFORE UPDATE
  ON DCM_FORUM_TOPIC_ARTICLE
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



CREATE TABLE DCM_FORUM_TOPIC_SETTING(
  FORUM_TOPIC_SETTING_ID Number(38,0) NOT NULL,
  FORUM_TOPIC_ID Number(38,0) NOT NULL,
  MEMBER_ID Number(38,0) NOT NULL,
  IS_FAVOURITE Number(1,0) NOT NULL,
  IS_NOTIFIED Number(1,0) NOT NULL,
  VISIT_COUNT Integer NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_FORUM_TOPIC_SETTING_1 ON DCM_FORUM_TOPIC_SETTING (FORUM_TOPIC_SETTING_ID)
/

CREATE INDEX IDX_DCM_FORUM_TOPIC_SETTING_1 ON DCM_FORUM_TOPIC_SETTING (FORUM_TOPIC_ID)
/

CREATE INDEX IDX_DCM_FORUM_TOPIC_SETTING_2 ON DCM_FORUM_TOPIC_SETTING (MEMBER_ID)
/

ALTER TABLE DCM_FORUM_TOPIC_SETTING ADD CONSTRAINT PK_DCM_FORUM_TOPIC_SETTING PRIMARY KEY (FORUM_TOPIC_SETTING_ID)
   USING INDEX UIDX_DCM_FORUM_TOPIC_SETTING_1
/

ALTER TABLE DCM_FORUM_TOPIC_SETTING ADD CONSTRAINT AK_DCM_FORUM_TOPIC_SETTING_1 UNIQUE (FORUM_TOPIC_ID,MEMBER_ID)
/

CREATE TRIGGER TI_DCM_FORUM_TOPIC_SETTING
  BEFORE INSERT
  ON DCM_FORUM_TOPIC_SETTING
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

CREATE TRIGGER TU_DCM_FORUM_TOPIC_SETTING
  BEFORE UPDATE
  ON DCM_FORUM_TOPIC_SETTING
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



ALTER TABLE DCM_FORUM_TOPIC ADD CONSTRAINT REL_DCM_FORUM_TOPIC_1 FOREIGN KEY (FORUM_CATEGORY_ID) REFERENCES DCM_FORUM_CATEGORY (FORUM_CATEGORY_ID)
/
ALTER TABLE DCM_FORUM_TOPIC_ARTICLE ADD CONSTRAINT REL_DCM_FORUM_TOPIC_ARTICLE_1 FOREIGN KEY (FORUM_TOPIC_ID) REFERENCES DCM_FORUM_TOPIC (FORUM_TOPIC_ID)
/
ALTER TABLE DCM_FORUM_TOPIC_ARTICLE ADD CONSTRAINT REL_DCM_FORUM_TOPIC_ARTICLE_2 FOREIGN KEY (ARTICLE_ID) REFERENCES DCM_ARTICLE (ARTICLE_ID)
/
ALTER TABLE DCM_FORUM_TOPIC_SETTING ADD CONSTRAINT REL_DCM_FORUM_TOPIC_SETTING_1 FOREIGN KEY (FORUM_TOPIC_ID) REFERENCES DCM_FORUM_TOPIC (FORUM_TOPIC_ID)
/
ALTER TABLE DCM_FORUM_TOPIC_SETTING ADD CONSTRAINT REL_DCM_FORUM_TOPIC_SETTING_2 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
