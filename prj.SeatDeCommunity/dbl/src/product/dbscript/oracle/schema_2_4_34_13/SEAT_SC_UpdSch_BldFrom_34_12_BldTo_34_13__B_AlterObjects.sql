/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DCM_ACTIVITY DROP CONSTRAINT COMMUNITY_ACTIVITY_TYPE_CHECK
/

ALTER TABLE DCM_ACTIVITY ADD CONSTRAINT COMMUNITY_ACTIVITY_TYPE_CHECK CHECK (ACTIVITY_TYPE in ('M', 'D', 'I', 'A', 'R', 'G', 'N', 'C'))
/


ALTER TABLE DCM_GALLERY DROP CONSTRAINT REL_DCM_GALLERY_2
/

DROP INDEX IDX_DCM_GALLERY_2
/

ALTER TABLE DCM_GALLERY_MEDIA DROP CONSTRAINT REL_DCM_GALLERY_MEDIA_4
/

DROP INDEX IDX_DCM_GALLERY_MEDIA_4
/


ALTER TABLE DCM_GALLERY ADD MEMBER_ID Number(38,0) 
/

CREATE INDEX IDX_DCM_GALLERY_2 ON DCM_GALLERY (MEMBER_ID)
/


update DCM_GALLERY
set MEMBER_ID = (select m.MEMBER_ID from DCM_MEMBER m where m.USER_ID = CREATED_BY);

commit;


ALTER TABLE DCM_GALLERY DROP COLUMN CREATED_BY
/
ALTER TABLE DCM_GALLERY MODIFY MEMBER_ID Number(38,0) NOT NULL
/




ALTER TABLE DCM_GALLERY_MEDIA ADD MEMBER_ID Number(38,0) 
/

CREATE INDEX IDX_DCM_GALLERY_MEDIA_4 ON DCM_GALLERY_MEDIA (MEMBER_ID)
/

update DCM_GALLERY_MEDIA
set MEMBER_ID = (select m.MEMBER_ID from DCM_MEMBER m where m.USER_ID = CREATED_BY);

commit;

ALTER TABLE DCM_GALLERY_MEDIA DROP COLUMN CREATED_BY
/
ALTER TABLE DCM_GALLERY_MEDIA MODIFY MEMBER_ID Number(38,0) NOT NULL
/



CREATE SEQUENCE S_DCM_ARTICLE_IMAGE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE TABLE DCM_ARTICLE_IMAGE(
  ARTICLE_IMAGE_ID Number(38,0) NOT NULL,
  ARTICLE_ID Number(38,0) NOT NULL,
  IMAGE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_ARTICLE_IMAGE_1 ON DCM_ARTICLE_IMAGE (ARTICLE_IMAGE_ID)
/

CREATE INDEX IDX_DCM_ARTICLE_IMAGE_1 ON DCM_ARTICLE_IMAGE (ARTICLE_ID)
/

CREATE INDEX IDX_DCM_ARTICLE_IMAGE_2 ON DCM_ARTICLE_IMAGE (IMAGE_ID)
/

ALTER TABLE DCM_ARTICLE_IMAGE ADD CONSTRAINT PK_DCM_ARTICLE_IMAGE PRIMARY KEY (ARTICLE_IMAGE_ID)
   USING INDEX UIDX_DCM_ARTICLE_IMAGE_1
/

ALTER TABLE DCM_ARTICLE_IMAGE ADD CONSTRAINT AK_DCM_ARTICLE_IMAGE_1 UNIQUE (ARTICLE_ID,IMAGE_ID)
/

CREATE TRIGGER TI_DCM_ARTICLE_IMAGE
  BEFORE INSERT
  ON DCM_ARTICLE_IMAGE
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

CREATE TRIGGER TU_DCM_ARTICLE_IMAGE
  BEFORE UPDATE
  ON DCM_ARTICLE_IMAGE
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



CREATE TABLE DCM_GALLERY_ACTIVITY(
  ACTIVITY_ID Number(38,0) NOT NULL,
  GALLERY_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_GALLERY_ACTIVITY_1 ON DCM_GALLERY_ACTIVITY (ACTIVITY_ID)
/

CREATE INDEX IDX_DCM_GALLERY_ACTIVITY_2 ON DCM_GALLERY_ACTIVITY (GALLERY_ID)
/

ALTER TABLE DCM_GALLERY_ACTIVITY ADD CONSTRAINT PK_DCM_GALLERY_ACTIVITY PRIMARY KEY (ACTIVITY_ID)
   USING INDEX UIDX_DCM_GALLERY_ACTIVITY_1
/

CREATE TRIGGER TI_DCM_GALLERY_ACTIVITY
  BEFORE INSERT
  ON DCM_GALLERY_ACTIVITY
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

CREATE TRIGGER TU_DCM_GALLERY_ACTIVITY
  BEFORE UPDATE
  ON DCM_GALLERY_ACTIVITY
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



CREATE TABLE DCM_GMA_ACTIVITY(
  ACTIVITY_ID Number(38,0) NOT NULL,
  GALLERY_MEDIA_ARTICLE_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_GMA_ACTIVITY_1 ON DCM_GMA_ACTIVITY (ACTIVITY_ID)
/

CREATE INDEX IDX_DCM_GMA_ACTIVITY_2 ON DCM_GMA_ACTIVITY (GALLERY_MEDIA_ARTICLE_ID)
/


ALTER TABLE DCM_GMA_ACTIVITY ADD CONSTRAINT PK_DCM_GMA_ACTIVITY PRIMARY KEY (ACTIVITY_ID)
   USING INDEX UIDX_DCM_GMA_ACTIVITY_1
/

CREATE TRIGGER TI_DCM_GMA_ACTIVITY
  BEFORE INSERT
  ON DCM_GMA_ACTIVITY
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

CREATE TRIGGER TU_DCM_GMA_ACTIVITY
  BEFORE UPDATE
  ON DCM_GMA_ACTIVITY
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



ALTER TABLE DCM_GALLERY_MEDIA ADD CONSTRAINT REL_DCM_GALLERY_MEDIA_4 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DCM_GALLERY ADD CONSTRAINT REL_DCM_GALLERY_2 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/


ALTER TABLE DCM_ARTICLE_IMAGE ADD CONSTRAINT REL_DCM_ARTICLE_IMAGE_1 FOREIGN KEY (ARTICLE_ID) REFERENCES DCM_ARTICLE (ARTICLE_ID)
/
ALTER TABLE DCM_ARTICLE_IMAGE ADD CONSTRAINT REL_DCM_ARTICLE_IMAGE_2 FOREIGN KEY (IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DCM_GALLERY_ACTIVITY ADD CONSTRAINT REL_DCM_GALLERY_ACTIVITY_1 FOREIGN KEY (ACTIVITY_ID) REFERENCES DCM_ACTIVITY (ACTIVITY_ID)
/
ALTER TABLE DCM_GALLERY_ACTIVITY ADD CONSTRAINT REL_DCM_GALLERY_ACTIVITY_2 FOREIGN KEY (GALLERY_ID) REFERENCES DCM_GALLERY (GALLERY_ID)
/
ALTER TABLE DCM_GMA_ACTIVITY ADD CONSTRAINT REL_DCM_GMA_ACTIVITY_1 FOREIGN KEY (ACTIVITY_ID) REFERENCES DCM_ACTIVITY (ACTIVITY_ID)
/
ALTER TABLE DCM_GMA_ACTIVITY ADD CONSTRAINT REL_DCM_GMA_ACTIVITY_2 FOREIGN KEY (GALLERY_MEDIA_ARTICLE_ID) REFERENCES DCM_GALLERY_MEDIA_ARTICLE (GALLERY_MEDIA_ARTICLE_ID)
/
