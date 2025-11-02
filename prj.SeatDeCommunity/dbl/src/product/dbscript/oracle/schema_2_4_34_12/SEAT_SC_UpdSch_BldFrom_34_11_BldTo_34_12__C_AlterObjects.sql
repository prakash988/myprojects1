/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_DCM_GALLERY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_KEYWORD
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_GALLERY_KEYWORD
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_GALLERY_MEDIA
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_GALLERY_MEDIA_KEYWORD
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_GALLERY_MEDIA_LIKE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DCM_GALLERY_MEDIA_ARTICLE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DCM_GALLERY(
  GALLERY_ID Number(38,0) NOT NULL,
  GALLERY_NAME Varchar2(100 ) NOT NULL,
  GALLERY_DESCRIPTION Varchar2(100 ),
  THUMBNAIL_IMAGE_ID Number(38,0),
  ACTIVE Number(1,0) NOT NULL,
  VISIBLE Number(1,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATED_BY Number(38,0) NOT NULL,
  CREATED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_GALLERY_1 ON DCM_GALLERY (GALLERY_ID)
/

CREATE INDEX IDX_DCM_GALLERY_1 ON DCM_GALLERY (THUMBNAIL_IMAGE_ID)
/

CREATE INDEX IDX_DCM_GALLERY_2 ON DCM_GALLERY (CREATED_BY)
/

ALTER TABLE DCM_GALLERY ADD CONSTRAINT PK_DCM_GALLERY PRIMARY KEY (GALLERY_ID)
   USING INDEX UIDX_DCM_GALLERY_1
/

CREATE TRIGGER TI_DCM_GALLERY
  BEFORE INSERT
  ON DCM_GALLERY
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

CREATE TRIGGER TU_DCM_GALLERY
  BEFORE UPDATE
  ON DCM_GALLERY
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



CREATE TABLE DCM_KEYWORD(
  KEYWORD_ID Number(38,0) NOT NULL,
  KEYWORD Varchar2(100 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_KEYWORD_1 ON DCM_KEYWORD (KEYWORD_ID)
/

CREATE UNIQUE INDEX UIDX_DCM_KEYWORD_2 ON DCM_KEYWORD (KEYWORD)
/

ALTER TABLE DCM_KEYWORD ADD CONSTRAINT PK_DCM_KEYWORD PRIMARY KEY (KEYWORD_ID)
   USING INDEX UIDX_DCM_KEYWORD_1
/

ALTER TABLE DCM_KEYWORD ADD CONSTRAINT AK_DCM_KEYWORD_1 UNIQUE (KEYWORD)
   USING INDEX UIDX_DCM_KEYWORD_2
/

CREATE TRIGGER TI_DCM_KEYWORD
  BEFORE INSERT
  ON DCM_KEYWORD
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

CREATE TRIGGER TU_DCM_KEYWORD
  BEFORE UPDATE
  ON DCM_KEYWORD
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



CREATE TABLE DCM_GALLERY_KEYWORD(
  GALLERY_KEYWORD_ID Number(38,0) NOT NULL,
  GALLERY_ID Number(38,0) NOT NULL,
  KEYWORD_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_GALLERY_KEYWORD_1 ON DCM_GALLERY_KEYWORD (GALLERY_KEYWORD_ID)
/

CREATE INDEX IDX_DCM_GALLERY_KEYWORD_1 ON DCM_GALLERY_KEYWORD (GALLERY_ID)
/

CREATE INDEX IDX_DCM_GALLERY_KEYWORD_2 ON DCM_GALLERY_KEYWORD (KEYWORD_ID)
/

ALTER TABLE DCM_GALLERY_KEYWORD ADD CONSTRAINT PK_DCM_GALLERY_KEYWORD PRIMARY KEY (GALLERY_KEYWORD_ID)
   USING INDEX UIDX_DCM_GALLERY_KEYWORD_1
/

ALTER TABLE DCM_GALLERY_KEYWORD ADD CONSTRAINT AK_DCM_GALLERY_KEYWORD_1 UNIQUE (GALLERY_ID,KEYWORD_ID)
/

CREATE TRIGGER TI_DCM_GALLERY_KEYWORD
  BEFORE INSERT
  ON DCM_GALLERY_KEYWORD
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

CREATE TRIGGER TU_DCM_GALLERY_KEYWORD
  BEFORE UPDATE
  ON DCM_GALLERY_KEYWORD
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



CREATE TABLE DCM_GALLERY_MEDIA(
  GALLERY_MEDIA_ID Number(38,0) NOT NULL,
  GALLERY_ID Number(38,0) NOT NULL,
  MEDIA_NAME Varchar2(100 ),
  MEDIA_DESCRIPTION Varchar2(100 ),
  IMAGE_ID Number(38,0) NOT NULL,
  THUMBNAIL_IMAGE_ID Number(38,0) NOT NULL,
  VISIBLE Number(1,0) NOT NULL,
  IS_MAIN_MEDIA Number(1,0) NOT NULL,
  IS_DOWNLOAD_ALLOWED Number(1,0) NOT NULL,
  CREATED_BY Number(38,0) NOT NULL,
  CREATED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_GALLERY_MEDIA_1 ON DCM_GALLERY_MEDIA (GALLERY_MEDIA_ID)
/

CREATE INDEX IDX_DCM_GALLERY_MEDIA_1 ON DCM_GALLERY_MEDIA (GALLERY_ID)
/

CREATE INDEX IDX_DCM_GALLERY_MEDIA_2 ON DCM_GALLERY_MEDIA (IMAGE_ID)
/

CREATE INDEX IDX_DCM_GALLERY_MEDIA_3 ON DCM_GALLERY_MEDIA (THUMBNAIL_IMAGE_ID)
/

CREATE INDEX IDX_DCM_GALLERY_MEDIA_4 ON DCM_GALLERY_MEDIA (CREATED_BY)
/

ALTER TABLE DCM_GALLERY_MEDIA ADD CONSTRAINT PK_DCM_GALLERY_MEDIA PRIMARY KEY (GALLERY_MEDIA_ID)
   USING INDEX UIDX_DCM_GALLERY_MEDIA_1
/

ALTER TABLE DCM_GALLERY_MEDIA ADD CONSTRAINT AK_DCM_GALLERY_MEDIA_1 UNIQUE (GALLERY_ID,IMAGE_ID)
/

CREATE TRIGGER TI_DCM_GALLERY_MEDIA
  BEFORE INSERT
  ON DCM_GALLERY_MEDIA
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

CREATE TRIGGER TU_DCM_GALLERY_MEDIA
  BEFORE UPDATE
  ON DCM_GALLERY_MEDIA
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



CREATE TABLE DCM_GALLERY_MEDIA_KEYWORD(
  GALLERY_MEDIA_KEYWORD_ID Number(38,0) NOT NULL,
  GALLERY_MEDIA_ID Number(38,0) NOT NULL,
  KEYWORD_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_GM_KEYWORD_1 ON DCM_GALLERY_MEDIA_KEYWORD (GALLERY_MEDIA_KEYWORD_ID)
/

CREATE INDEX IDX_DCM_GM_KEYWORD_1 ON DCM_GALLERY_MEDIA_KEYWORD (GALLERY_MEDIA_ID)
/

CREATE INDEX IDX_DCM_GM_KEYWORD_2 ON DCM_GALLERY_MEDIA_KEYWORD (KEYWORD_ID)
/

ALTER TABLE DCM_GALLERY_MEDIA_KEYWORD ADD CONSTRAINT PK_DCM_GALLERY_MEDIA_KEYWORD PRIMARY KEY (GALLERY_MEDIA_KEYWORD_ID)
   USING INDEX UIDX_DCM_GM_KEYWORD_1
/

ALTER TABLE DCM_GALLERY_MEDIA_KEYWORD ADD CONSTRAINT AK_DCM_GALLERY_MEDIA_KEYWORD_1 UNIQUE (GALLERY_MEDIA_ID,KEYWORD_ID)
/

CREATE TRIGGER TI_DCM_GALLERY_MEDIA_KEYWORD
  BEFORE INSERT
  ON DCM_GALLERY_MEDIA_KEYWORD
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

CREATE TRIGGER TU_DCM_GALLERY_MEDIA_KEYWORD
  BEFORE UPDATE
  ON DCM_GALLERY_MEDIA_KEYWORD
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



CREATE TABLE DCM_GALLERY_MEDIA_LIKE(
  GALLERY_MEDIA_LIKE_ID Number(38,0) NOT NULL,
  GALLERY_MEDIA_ID Number(38,0) NOT NULL,
  MEMBER_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_GALLERY_MEDIA_LIKE_1 ON DCM_GALLERY_MEDIA_LIKE (GALLERY_MEDIA_LIKE_ID)
/

CREATE INDEX IDX_DCM_GALLERY_MEDIA_LIKE_1 ON DCM_GALLERY_MEDIA_LIKE (GALLERY_MEDIA_ID)
/

CREATE INDEX IDX_DCM_GALLERY_MEDIA_LIKE_2 ON DCM_GALLERY_MEDIA_LIKE (MEMBER_ID)
/

ALTER TABLE DCM_GALLERY_MEDIA_LIKE ADD CONSTRAINT PK_DCM_GALLERY_MEDIA_LIKE PRIMARY KEY (GALLERY_MEDIA_LIKE_ID)
   USING INDEX UIDX_DCM_GALLERY_MEDIA_LIKE_1
/


ALTER TABLE DCM_GALLERY_MEDIA_LIKE ADD CONSTRAINT AK_DCM_GALLERY_MEDIA_LIKE_1 UNIQUE (GALLERY_MEDIA_ID,MEMBER_ID)
/

CREATE TRIGGER TI_DCM_GALLERY_MEDIA_LIKE
  BEFORE INSERT
  ON DCM_GALLERY_MEDIA_LIKE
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

CREATE TRIGGER TU_DCM_GALLERY_MEDIA_LIKE
  BEFORE UPDATE
  ON DCM_GALLERY_MEDIA_LIKE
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



CREATE TABLE DCM_GALLERY_MEDIA_ARTICLE(
  GALLERY_MEDIA_ARTICLE_ID Number(38,0) NOT NULL,
  GALLERY_MEDIA_ID Number(38,0) NOT NULL,
  ARTICLE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_GM_ARTICLE_1 ON DCM_GALLERY_MEDIA_ARTICLE (GALLERY_MEDIA_ARTICLE_ID)
/

CREATE INDEX IDX_DCM_GM_ARTICLE_1 ON DCM_GALLERY_MEDIA_ARTICLE (GALLERY_MEDIA_ID)
/

CREATE INDEX IDX_DCM_GM_ARTICLE_2 ON DCM_GALLERY_MEDIA_ARTICLE (ARTICLE_ID)
/

ALTER TABLE DCM_GALLERY_MEDIA_ARTICLE ADD CONSTRAINT PK_DCM_GALLERY_MEDIA_ARTICLE PRIMARY KEY (GALLERY_MEDIA_ARTICLE_ID)
   USING INDEX UIDX_DCM_GM_ARTICLE_1
/

ALTER TABLE DCM_GALLERY_MEDIA_ARTICLE ADD CONSTRAINT AK_DCM_GALLERY_MEDIA_ARTICLE_1 UNIQUE (GALLERY_MEDIA_ID,ARTICLE_ID)
/

CREATE TRIGGER TI_DCM_GALLERY_MEDIA_ARTICLE
  BEFORE INSERT
  ON DCM_GALLERY_MEDIA_ARTICLE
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

CREATE TRIGGER TU_DCM_GALLERY_MEDIA_ARTICLE
  BEFORE UPDATE
  ON DCM_GALLERY_MEDIA_ARTICLE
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



CREATE TABLE DCM_GM_SEARCH_INDEX(
  GALLERY_MEDIA_ID Number(38,0) NOT NULL,
  MEDIA_NAME Varchar2(100 ),
  MEDIA_DESCRIPTION Varchar2(100 ),
  KEYWORDS Varchar2(200 ),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_GM_SEARCH_INDEX_1 ON DCM_GM_SEARCH_INDEX (GALLERY_MEDIA_ID)
/

ALTER TABLE DCM_GM_SEARCH_INDEX ADD CONSTRAINT PK_DCM_GM_SEARCH_INDEX PRIMARY KEY (GALLERY_MEDIA_ID)
   USING INDEX UIDX_DCM_GM_SEARCH_INDEX_1
/

CREATE TRIGGER TI_DCM_GM_SEARCH_INDEX
  BEFORE INSERT
  ON DCM_GM_SEARCH_INDEX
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

CREATE TRIGGER TU_DCM_GM_SEARCH_INDEX
  BEFORE UPDATE
  ON DCM_GM_SEARCH_INDEX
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



CREATE TABLE DCM_GALLERY_MEDIA_ACTIVITY(
  ACTIVITY_ID Number(38,0) NOT NULL,
  GALLERY_MEDIA_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE INDEX UIDX_DCM_GM_ACTIVITY_1 ON DCM_GALLERY_MEDIA_ACTIVITY (ACTIVITY_ID)
/

CREATE INDEX IDX_DCM_GM_ACTIVITY_2 ON DCM_GALLERY_MEDIA_ACTIVITY (GALLERY_MEDIA_ID)
/

ALTER TABLE DCM_GALLERY_MEDIA_ACTIVITY ADD CONSTRAINT PK_DCM_GALLERY_MEDIA_ACTIVITY PRIMARY KEY (ACTIVITY_ID)
   USING INDEX UIDX_DCM_GM_ACTIVITY_1
/

CREATE TRIGGER TI_DCM_GALLERY_MEDIA_ACTIVITY
  BEFORE INSERT
  ON DCM_GALLERY_MEDIA_ACTIVITY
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

CREATE TRIGGER TU_DCM_GALLERY_MEDIA_ACTIVITY
  BEFORE UPDATE
  ON DCM_GALLERY_MEDIA_ACTIVITY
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


ALTER TABLE DCM_GALLERY ADD CONSTRAINT REL_DCM_GALLERY_1 FOREIGN KEY (THUMBNAIL_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA ADD CONSTRAINT REL_DCM_GALLERY_MEDIA_1 FOREIGN KEY (GALLERY_ID) REFERENCES DCM_GALLERY (GALLERY_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA ADD CONSTRAINT REL_DCM_GALLERY_MEDIA_2 FOREIGN KEY (IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA ADD CONSTRAINT REL_DCM_GALLERY_MEDIA_3 FOREIGN KEY (THUMBNAIL_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA ADD CONSTRAINT REL_DCM_GALLERY_MEDIA_4 FOREIGN KEY (CREATED_BY) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DCM_GALLERY ADD CONSTRAINT REL_DCM_GALLERY_2 FOREIGN KEY (CREATED_BY) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA_LIKE ADD CONSTRAINT REL_DCM_GM_LIKE_1 FOREIGN KEY (GALLERY_MEDIA_ID) REFERENCES DCM_GALLERY_MEDIA (GALLERY_MEDIA_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA_LIKE ADD CONSTRAINT REL_DCM_GM_LIKE_2 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA_ARTICLE ADD CONSTRAINT REL_DCM_GM_ARTICLE_1 FOREIGN KEY (GALLERY_MEDIA_ID) REFERENCES DCM_GALLERY_MEDIA (GALLERY_MEDIA_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA_ARTICLE ADD CONSTRAINT REL_DCM_GM_ARTICLE_2 FOREIGN KEY (ARTICLE_ID) REFERENCES DCM_ARTICLE (ARTICLE_ID)
/
ALTER TABLE DCM_GM_SEARCH_INDEX ADD CONSTRAINT REL_DCM_GM_SEARCH_INDEX_1 FOREIGN KEY (GALLERY_MEDIA_ID) REFERENCES DCM_GALLERY_MEDIA (GALLERY_MEDIA_ID)
/
ALTER TABLE DCM_GALLERY_KEYWORD ADD CONSTRAINT REL_DCM_GALLERY_KEYWORD_1 FOREIGN KEY (GALLERY_ID) REFERENCES DCM_GALLERY (GALLERY_ID)
/
ALTER TABLE DCM_GALLERY_KEYWORD ADD CONSTRAINT REL_DCM_GALLERY_KEYWORD_2 FOREIGN KEY (KEYWORD_ID) REFERENCES DCM_KEYWORD (KEYWORD_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA_KEYWORD ADD CONSTRAINT REL_DCM_GM_KEYWORD_1 FOREIGN KEY (GALLERY_MEDIA_ID) REFERENCES DCM_GALLERY_MEDIA (GALLERY_MEDIA_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA_KEYWORD ADD CONSTRAINT REL_DCM_GM_KEYWORD_2 FOREIGN KEY (KEYWORD_ID) REFERENCES DCM_KEYWORD (KEYWORD_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA_ACTIVITY ADD CONSTRAINT REL_DCM_GM_ACTIVITY_1 FOREIGN KEY (ACTIVITY_ID) REFERENCES DCM_ACTIVITY (ACTIVITY_ID)
/
ALTER TABLE DCM_GALLERY_MEDIA_ACTIVITY ADD CONSTRAINT REL_DCM_GM_ACTIVITY_2 FOREIGN KEY (GALLERY_MEDIA_ID) REFERENCES DCM_GALLERY_MEDIA (GALLERY_MEDIA_ID)
/
