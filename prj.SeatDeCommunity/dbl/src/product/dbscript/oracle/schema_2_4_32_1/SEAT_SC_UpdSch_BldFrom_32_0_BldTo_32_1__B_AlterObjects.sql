/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/



CREATE SEQUENCE S_DRE_IMAGE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DRE_RESPONSIVE_IMAGE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_MEMBER
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_ARTICLE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_ARTICLE_LIKE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_FORUM
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_FORUM_CATEGORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_FORUM_THEME
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_FORUM_THEME_ARTICLE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_FORUM_THEME_SETTING
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DRE_IMAGE(
  IMAGE_ID Number(38,0) NOT NULL,
  FILE_NAME Varchar2(255 ) NOT NULL,
  TEMPORAL Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DRE_IMAGE_1 ON DRE_IMAGE (IMAGE_ID)
/

ALTER TABLE DRE_IMAGE ADD CONSTRAINT PK_DRE_IMAGE PRIMARY KEY (IMAGE_ID)
   USING INDEX UIDX_DRE_IMAGE_1
/

CREATE TRIGGER TI_DRE_IMAGE
  BEFORE INSERT
  ON DRE_IMAGE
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

CREATE TRIGGER TU_DRE_IMAGE
  BEFORE UPDATE
  ON DRE_IMAGE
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



CREATE TABLE DRE_RESPONSIVE_IMAGE(
  RESPONSIVE_IMAGE_ID Number(38,0) NOT NULL,
  IMAGE_ID Number(38,0) NOT NULL,
  RESOURCE_DATA_ID Number(38,0) NOT NULL,
  IMAGE_TYPE Char(1 ) NOT NULL
        CONSTRAINT IMAGE_TYPE_CHECK CHECK (IMAGE_TYPE in ('S', 'M', 'L')),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DRE_RESPONSIVE_IMAGE_1 ON DRE_RESPONSIVE_IMAGE (RESPONSIVE_IMAGE_ID)
/

CREATE INDEX IDX_DRE_RESPONSIVE_IMAGE_1 ON DRE_RESPONSIVE_IMAGE (IMAGE_ID)
/

CREATE INDEX IDX_DRE_RESPONSIVE_IMAGE_2 ON DRE_RESPONSIVE_IMAGE (RESOURCE_DATA_ID)
/

ALTER TABLE DRE_RESPONSIVE_IMAGE ADD CONSTRAINT PK_DRE_RESPONSIVE_IMAGE PRIMARY KEY (RESPONSIVE_IMAGE_ID)
   USING INDEX UIDX_DRE_RESPONSIVE_IMAGE_1
/

ALTER TABLE DRE_RESPONSIVE_IMAGE ADD CONSTRAINT AK_DRE_RESPONSIVE_IMAGE_1 UNIQUE (IMAGE_ID,RESOURCE_DATA_ID)
/

ALTER TABLE DRE_RESPONSIVE_IMAGE ADD CONSTRAINT AK_DRE_RESPONSIVE_IMAGE_2 UNIQUE (IMAGE_ID,IMAGE_TYPE)
/

CREATE TRIGGER TI_DRE_RESPONSIVE_IMAGE
  BEFORE INSERT
  ON DRE_RESPONSIVE_IMAGE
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

CREATE TRIGGER TU_DRE_RESPONSIVE_IMAGE
  BEFORE UPDATE
  ON DRE_RESPONSIVE_IMAGE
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



CREATE TABLE DCM_MEMBER(
  MEMBER_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  IMAGE_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_MEMBER_1 ON DCM_MEMBER (MEMBER_ID)
/

CREATE UNIQUE INDEX UIDX_DCM_MEMBER_2 ON DCM_MEMBER (USER_ID)
/

CREATE INDEX IDX_DCM_MEMBER_1 ON DCM_MEMBER (IMAGE_ID)
/

ALTER TABLE DCM_MEMBER ADD CONSTRAINT PK_DCM_MEMBER PRIMARY KEY (MEMBER_ID)
   USING INDEX UIDX_DCM_MEMBER_1
/

ALTER TABLE DCM_MEMBER ADD CONSTRAINT AK_DCM_MEMBER_1 UNIQUE (USER_ID)
   USING INDEX UIDX_DCM_MEMBER_2
/

CREATE TRIGGER TI_DCM_MEMBER
  BEFORE INSERT
  ON DCM_MEMBER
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

CREATE TRIGGER TU_DCM_MEMBER
  BEFORE UPDATE
  ON DCM_MEMBER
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



CREATE TABLE DCM_ARTICLE(
  ARTICLE_ID Number(38,0) NOT NULL,
  ARTICLE_TITLE Varchar2(100 ) NOT NULL,
  ARTICLE_TEXT Clob NOT NULL,
  MEMBER_ID Number(38,0) NOT NULL,
  CREATED_AT Date NOT NULL,
  CHANGED_AT Date,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_ARTICLE_1 ON DCM_ARTICLE (ARTICLE_ID)
/

CREATE INDEX IDX_DCM_ARTICLE_1 ON DCM_ARTICLE (MEMBER_ID)
/

ALTER TABLE DCM_ARTICLE ADD CONSTRAINT PK_DCM_ARTICLE PRIMARY KEY (ARTICLE_ID)
   USING INDEX UIDX_DCM_ARTICLE_1
/

CREATE TRIGGER TI_DCM_ARTICLE
  BEFORE INSERT
  ON DCM_ARTICLE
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

CREATE TRIGGER TU_DCM_ARTICLE
  BEFORE UPDATE
  ON DCM_ARTICLE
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



CREATE TABLE DCM_ARTICLE_LIKE(
  ARTICLE_LIKE_ID Number(38,0) NOT NULL,
  ARTICLE_ID Number(38,0) NOT NULL,
  MEMBER_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_ARTICLE_LIKE_1 ON DCM_ARTICLE_LIKE (ARTICLE_LIKE_ID)
/

CREATE INDEX IDX_DCM_ARTICLE_LIKE_1 ON DCM_ARTICLE_LIKE (ARTICLE_ID)
/

CREATE INDEX IDX_DCM_ARTICLE_LIKE_2 ON DCM_ARTICLE_LIKE (MEMBER_ID)
/

ALTER TABLE DCM_ARTICLE_LIKE ADD CONSTRAINT PK_DCM_ARTICLE_LIKE PRIMARY KEY (ARTICLE_LIKE_ID)
   USING INDEX UIDX_DCM_ARTICLE_LIKE_1
/

CREATE TRIGGER TI_DCM_ARTICLE_LIKE
  BEFORE INSERT
  ON DCM_ARTICLE_LIKE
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

CREATE TRIGGER TU_DCM_ARTICLE_LIKE
  BEFORE UPDATE
  ON DCM_ARTICLE_LIKE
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



CREATE TABLE DCM_FORUM(
  FORUM_ID Number(38,0) NOT NULL,
  FORUM_NAME Varchar2(100 ) NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  VISIBLE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_FORUM_1 ON DCM_FORUM (FORUM_ID)
/

ALTER TABLE DCM_FORUM ADD CONSTRAINT PK_DCM_FORUM PRIMARY KEY (FORUM_ID)
   USING INDEX UIDX_DCM_FORUM_1
/

ALTER TABLE DCM_FORUM ADD CONSTRAINT AK_DCM_FORUM_1 UNIQUE (FORUM_NAME)
/

CREATE TRIGGER TI_DCM_FORUM
  BEFORE INSERT
  ON DCM_FORUM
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

CREATE TRIGGER TU_DCM_FORUM
  BEFORE UPDATE
  ON DCM_FORUM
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



CREATE TABLE DCM_FORUM_CATEGORY(
  FORUM_CATEGORY_ID Number(38,0) NOT NULL,
  FORUM_ID Number(38,0) NOT NULL,
  FORUM_CATEGORY_NAME Varchar2(100 ) NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  VISIBLE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_FORUM_CATEGORY_1 ON DCM_FORUM_CATEGORY (FORUM_CATEGORY_ID)
/

CREATE INDEX IDX_DCM_FORUM_CATEGORY_1 ON DCM_FORUM_CATEGORY (FORUM_ID)
/

ALTER TABLE DCM_FORUM_CATEGORY ADD CONSTRAINT PK_DCM_FORUM_CATEGORY PRIMARY KEY (FORUM_CATEGORY_ID)
   USING INDEX UIDX_DCM_FORUM_CATEGORY_1
/

ALTER TABLE DCM_FORUM_CATEGORY ADD CONSTRAINT AK_DCM_FORUM_CATEGORY_1 UNIQUE (FORUM_ID,FORUM_CATEGORY_NAME)
/

CREATE TRIGGER TI_DCM_FORUM_CATEGORY
  BEFORE INSERT
  ON DCM_FORUM_CATEGORY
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

CREATE TRIGGER TU_DCM_FORUM_CATEGORY
  BEFORE UPDATE
  ON DCM_FORUM_CATEGORY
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



CREATE TABLE DCM_FORUM_THEME(
  FORUM_THEME_ID Number(38,0) NOT NULL,
  FORUM_CATEGORY_ID Number(38,0) NOT NULL,
  FORUM_THEME_NAME Varchar2(100 ) NOT NULL,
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

CREATE UNIQUE INDEX UIDX_DCM_FORUM_THEME_1 ON DCM_FORUM_THEME (FORUM_THEME_ID)
/

CREATE INDEX IDX_DCM_FORUM_THEME_1 ON DCM_FORUM_THEME (FORUM_CATEGORY_ID)
/

ALTER TABLE DCM_FORUM_THEME ADD CONSTRAINT PK_DCM_FORUM_THEME_1 PRIMARY KEY (FORUM_THEME_ID)
   USING INDEX UIDX_DCM_FORUM_THEME_1
/

ALTER TABLE DCM_FORUM_THEME ADD CONSTRAINT AK_DCM_FORUM_THEME_1 UNIQUE (FORUM_CATEGORY_ID,FORUM_THEME_NAME)
/

CREATE TRIGGER TI_DCM_FORUM_THEME
  BEFORE INSERT
  ON DCM_FORUM_THEME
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

CREATE TRIGGER TU_DCM_FORUM_THEME
  BEFORE UPDATE
  ON DCM_FORUM_THEME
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



CREATE TABLE DCM_FORUM_THEME_ARTICLE(
  FORUM_THEME_ARTICLE_ID Number(38,0) NOT NULL,
  FORUM_THEME_ID Number(38,0) NOT NULL,
  ARTICLE_ID Number(38,0) NOT NULL,
  IS_MAIN_ARTICLE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_FORUM_THEME_ARTICLE_1 ON DCM_FORUM_THEME_ARTICLE (FORUM_THEME_ARTICLE_ID)
/

CREATE INDEX IDX_DCM_FORUM_THEME_ARTICLE_1 ON DCM_FORUM_THEME_ARTICLE (FORUM_THEME_ID)
/

CREATE INDEX IDX_DCM_FORUM_THEME_ARTICLE_2 ON DCM_FORUM_THEME_ARTICLE (ARTICLE_ID)
/

ALTER TABLE DCM_FORUM_THEME_ARTICLE ADD CONSTRAINT PK_DCM_FORUM_THEME_ARTICLE PRIMARY KEY (FORUM_THEME_ARTICLE_ID)
   USING INDEX UIDX_DCM_FORUM_THEME_ARTICLE_1
/

ALTER TABLE DCM_FORUM_THEME_ARTICLE ADD CONSTRAINT AK_DCM_FORUM_THEME_ARTICLE_1 UNIQUE (FORUM_THEME_ID,ARTICLE_ID)
/

CREATE TRIGGER TI_DCM_FORUM_THEME_ARTICLE
  BEFORE INSERT
  ON DCM_FORUM_THEME_ARTICLE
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

CREATE TRIGGER TU_DCM_FORUM_THEME_ARTICLE
  BEFORE UPDATE
  ON DCM_FORUM_THEME_ARTICLE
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



CREATE TABLE DCM_FORUM_THEME_SETTING(
  FORUM_THEME_SETTING_ID Number(38,0) NOT NULL,
  FORUM_THEME_ID Number(38,0) NOT NULL,
  MEMBER_ID Number(38,0) NOT NULL,
  IS_FAVOURITE Number(1,0) NOT NULL,
  IS_NOTIFIED Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_FORUM_THEME_SETTING_1 ON DCM_FORUM_THEME_SETTING (FORUM_THEME_SETTING_ID)
/

CREATE INDEX IDX_DCM_FORUM_THEME_SETTING_1 ON DCM_FORUM_THEME_SETTING (FORUM_THEME_ID)
/

CREATE INDEX IDX_DCM_FORUM_THEME_SETTING_2 ON DCM_FORUM_THEME_SETTING (MEMBER_ID)
/

ALTER TABLE DCM_FORUM_THEME_SETTING ADD CONSTRAINT PK_DCM_FORUM_THEME_SETTING PRIMARY KEY (FORUM_THEME_SETTING_ID)
   USING INDEX UIDX_DCM_FORUM_THEME_SETTING_1
/

CREATE TRIGGER TI_DCM_FORUM_THEME_SETTING
  BEFORE INSERT
  ON DCM_FORUM_THEME_SETTING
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

CREATE TRIGGER TU_DCM_FORUM_THEME_SETTING
  BEFORE UPDATE
  ON DCM_FORUM_THEME_SETTING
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


ALTER TABLE DRE_RESPONSIVE_IMAGE ADD CONSTRAINT REL_DRE_RESPONSIVE_IMAGE_1 FOREIGN KEY (IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DRE_RESPONSIVE_IMAGE ADD CONSTRAINT REL_DRE_RESPONSIVE_IMAGE_2 FOREIGN KEY (RESOURCE_DATA_ID) REFERENCES DRE_RESOURCE_DATA (RESOURCE_DATA_ID)
/
ALTER TABLE DCM_MEMBER ADD CONSTRAINT REL_DCM_MEMBER_1 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DCM_MEMBER ADD CONSTRAINT REL_DCM_MEMBER_2 FOREIGN KEY (IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DCM_ARTICLE ADD CONSTRAINT REL_DCM_ARTICLE_1 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DCM_ARTICLE_LIKE ADD CONSTRAINT REL_DCM_ARTICLE_LIKE_1 FOREIGN KEY (ARTICLE_ID) REFERENCES DCM_ARTICLE (ARTICLE_ID)
/
ALTER TABLE DCM_ARTICLE_LIKE ADD CONSTRAINT REL_DCM_ARTICLE_LIKE_2 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DCM_FORUM_CATEGORY ADD CONSTRAINT REL_DCM_FORUM_CATEGORY_1 FOREIGN KEY (FORUM_ID) REFERENCES DCM_FORUM (FORUM_ID)
/
ALTER TABLE DCM_FORUM_THEME ADD CONSTRAINT REL_DCM_FORUM_THEME_1 FOREIGN KEY (FORUM_CATEGORY_ID) REFERENCES DCM_FORUM_CATEGORY (FORUM_CATEGORY_ID)
/
ALTER TABLE DCM_FORUM_THEME_ARTICLE ADD CONSTRAINT REL_DCM_FORUM_THEME_ARTICLE_1 FOREIGN KEY (FORUM_THEME_ID) REFERENCES DCM_FORUM_THEME (FORUM_THEME_ID)
/
ALTER TABLE DCM_FORUM_THEME_ARTICLE ADD CONSTRAINT REL_DCM_FORUM_THEME_ARTICLE_2 FOREIGN KEY (ARTICLE_ID) REFERENCES DCM_ARTICLE (ARTICLE_ID)
/
ALTER TABLE DCM_FORUM_THEME_SETTING ADD CONSTRAINT REL_DCM_FORUM_THEME_SETTING_1 FOREIGN KEY (FORUM_THEME_ID) REFERENCES DCM_FORUM_THEME (FORUM_THEME_ID)
/
ALTER TABLE DCM_FORUM_THEME_SETTING ADD CONSTRAINT REL_DCM_FORUM_THEME_SETTING_2 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
