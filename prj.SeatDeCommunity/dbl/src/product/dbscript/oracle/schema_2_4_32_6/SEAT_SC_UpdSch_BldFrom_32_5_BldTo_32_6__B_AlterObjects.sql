/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DCM_FORUM ADD SORT_ORDER Number(20,0);

update DCM_FORUM
set SORT_ORDER = FORUM_ID;

commit;

ALTER TABLE DCM_FORUM MODIFY SORT_ORDER Number(20,0) NOT NULL;

ALTER TABLE DCM_FORUM ADD CONSTRAINT AK_DCM_FORUM_2 UNIQUE (SORT_ORDER)
/



ALTER TABLE DCM_FORUM_CATEGORY ADD IS_PINNED Number(1,0);
ALTER TABLE DCM_FORUM_CATEGORY ADD PIN_CHANGED_AT Date;

update DCM_FORUM_CATEGORY
set IS_PINNED = 0, PIN_CHANGED_AT = CREATE_DATE;

commit;

ALTER TABLE DCM_FORUM_CATEGORY MODIFY IS_PINNED Number(1,0) NOT NULL;
ALTER TABLE DCM_FORUM_CATEGORY MODIFY PIN_CHANGED_AT Date NOT NULL;



ALTER TABLE DCM_FORUM_TOPIC ADD IS_PINNED Number(1,0);
ALTER TABLE DCM_FORUM_TOPIC ADD PIN_CHANGED_AT Date;

update DCM_FORUM_TOPIC
set IS_PINNED = 0, PIN_CHANGED_AT = CREATE_DATE;

commit;

ALTER TABLE DCM_FORUM_TOPIC MODIFY IS_PINNED Number(1,0) NOT NULL;
ALTER TABLE DCM_FORUM_TOPIC MODIFY PIN_CHANGED_AT Date NOT NULL;



CREATE SEQUENCE S_DCM_MEMBER_IMAGE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DCM_MEMBER_IMAGE(
  MEMBER_IMAGE_ID Number(38,0) NOT NULL,
  MEMBER_ID Number(38,0) NOT NULL,
  IMAGE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_MEMBER_IMAGE_1 ON DCM_MEMBER_IMAGE (MEMBER_IMAGE_ID)
/

CREATE INDEX IDX_DCM_MEMBER_IMAGE_1 ON DCM_MEMBER_IMAGE (MEMBER_ID)
/

CREATE INDEX IDX_DCM_MEMBER_IMAGE_2 ON DCM_MEMBER_IMAGE (IMAGE_ID)
/

ALTER TABLE DCM_MEMBER_IMAGE ADD CONSTRAINT PK_DCM_MEMBER_IMAGE PRIMARY KEY (MEMBER_IMAGE_ID)
   USING INDEX UIDX_DCM_MEMBER_IMAGE_1
/

ALTER TABLE DCM_MEMBER_IMAGE ADD CONSTRAINT AK_DCM_MEMBER_IMAGE_1 UNIQUE (MEMBER_ID,IMAGE_ID)
/

CREATE TRIGGER TI_DCM_MEMBER_IMAGE
  BEFORE INSERT
  ON DCM_MEMBER_IMAGE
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

CREATE TRIGGER TU_DCM_MEMBER_IMAGE
  BEFORE UPDATE
  ON DCM_MEMBER_IMAGE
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



ALTER TABLE DCM_MEMBER_IMAGE ADD CONSTRAINT REL_DCM_MEMBER_IMAGE_1 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/
ALTER TABLE DCM_MEMBER_IMAGE ADD CONSTRAINT REL_DCM_MEMBER_IMAGE_2 FOREIGN KEY (IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/


