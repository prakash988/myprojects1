/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DCM_ARTICLE ADD ARTICLE_ABSTRACT Clob
/


CREATE SEQUENCE S_DCM_GALLERY_SETTING
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DCM_GALLERY_SETTING(
  GALLERY_SETTING_ID Number(38,0) NOT NULL,
  GALLERY_ID Number(38,0) NOT NULL,
  MEMBER_ID Number(38,0) NOT NULL,
  IS_FAVOURITE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_GALLERY_SETTING_1 ON DCM_GALLERY_SETTING (GALLERY_SETTING_ID)
/

CREATE INDEX IDX_DCM_GALLERY_SETTING_1 ON DCM_GALLERY_SETTING (GALLERY_ID)
/

CREATE INDEX IDX_DCM_GALLERY_SETTING_2 ON DCM_GALLERY_SETTING (MEMBER_ID)
/

ALTER TABLE DCM_GALLERY_SETTING ADD CONSTRAINT PK_DCM_GALLERY_SETTING PRIMARY KEY (GALLERY_SETTING_ID)
   USING INDEX UIDX_DCM_GALLERY_SETTING_1
/

ALTER TABLE DCM_GALLERY_SETTING ADD CONSTRAINT AK_DCM_GALLERY_SETTING_1 UNIQUE (GALLERY_ID,MEMBER_ID)
/

CREATE TRIGGER TI_DCM_GALLERY_SETTING
  BEFORE INSERT
  ON DCM_GALLERY_SETTING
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

CREATE TRIGGER TU_DCM_GALLERY_SETTING
  BEFORE UPDATE
  ON DCM_GALLERY_SETTING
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


ALTER TABLE DCM_GALLERY_SETTING ADD CONSTRAINT REL_DCM_GALLERY_SETTING_1 FOREIGN KEY (GALLERY_ID) REFERENCES DCM_GALLERY (GALLERY_ID)
/
ALTER TABLE DCM_GALLERY_SETTING ADD CONSTRAINT REL_DCM_GALLERY_SETTING_2 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
