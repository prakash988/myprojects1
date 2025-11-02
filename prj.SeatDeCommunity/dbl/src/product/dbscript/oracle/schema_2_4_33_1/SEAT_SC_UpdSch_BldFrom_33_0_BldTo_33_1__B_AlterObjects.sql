/*
  Alter objects

  (c) 2017 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DRE_RESPONSIVE_IMAGE DROP CONSTRAINT IMAGE_TYPE_CHECK
/

ALTER TABLE DRE_RESPONSIVE_IMAGE ADD CONSTRAINT IMAGE_TYPE_CHECK CHECK (IMAGE_TYPE in ('S', 'M', 'L', 'O'))
/

ALTER TABLE DRE_RESPONSIVE_IMAGE ADD (
  WIDTH Integer,
  HEIGHT Integer
)
/

CREATE SEQUENCE S_DSY_CUSTOM_WIDGET
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSY_CUSTOM_WIDGET(
  CUSTOM_WIDGET_ID Number(38,0) NOT NULL,
  WIDGET_POSITION Char(2 )
        CONSTRAINT CUSTOM_WIDGET_POSITION_CHECK CHECK (WIDGET_POSITION in ('LT', 'LB', 'RT', 'RB')),
  TITLE Varchar2(100 ),
  IMAGE_ID Number(38,0),
  TEXT Varchar2(500 ),
  IS_LINK Number(1,0) NOT NULL,
  LINK_TYPE Char(1 )
        CONSTRAINT CUSTOM_WIDGET_LINK_TYPE_CHECK CHECK (LINK_TYPE in ('P', 'C')),
  LINK_URL Varchar2(300 ),
  ACTIVE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_CUSTOM_WIDGET_1 ON DSY_CUSTOM_WIDGET (CUSTOM_WIDGET_ID)
/

CREATE INDEX IDX_DSY_CUSTOM_WIDGET_1 ON DSY_CUSTOM_WIDGET (IMAGE_ID)
/

ALTER TABLE DSY_CUSTOM_WIDGET ADD CONSTRAINT PK_DSY_CUSTOM_WIDGET PRIMARY KEY (CUSTOM_WIDGET_ID)
   USING INDEX UIDX_DSY_CUSTOM_WIDGET_1
/

CREATE TRIGGER TI_DSY_CUSTOM_WIDGET
  BEFORE INSERT
  ON DSY_CUSTOM_WIDGET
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

CREATE TRIGGER TU_DSY_CUSTOM_WIDGET
  BEFORE UPDATE
  ON DSY_CUSTOM_WIDGET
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


ALTER TABLE DSY_CUSTOM_WIDGET ADD CONSTRAINT REL_DSY_CUSTOM_WIDGET_1 FOREIGN KEY (IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
