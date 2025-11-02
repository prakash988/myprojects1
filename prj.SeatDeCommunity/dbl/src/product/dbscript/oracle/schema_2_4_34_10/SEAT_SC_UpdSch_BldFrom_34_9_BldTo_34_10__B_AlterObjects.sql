/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_DCM_COMMUNITY_HIGHLIGHT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DCM_COMMUNITY_HIGHLIGHT(
  COMMUNITY_HIGHLIGHT_ID Number(38,0) NOT NULL,
  ARTICLE_ID Number(38,0) NOT NULL,
  IMAGE_ID Number(38,0) NOT NULL,
  LINK_URL Varchar2(300 ) NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CHANGED_BY Number(38,0) NOT NULL,
  CHANGED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_COMMUNITY_HIGHLIGHT_1 ON DCM_COMMUNITY_HIGHLIGHT (COMMUNITY_HIGHLIGHT_ID)
/

CREATE INDEX IDX_DCM_COMMUNITY_HIGHLIGHT_1 ON DCM_COMMUNITY_HIGHLIGHT (IMAGE_ID)
/

CREATE INDEX IDX_DCM_COMMUNITY_HIGHLIGHT_2 ON DCM_COMMUNITY_HIGHLIGHT (ARTICLE_ID)
/

CREATE INDEX IDX_DCM_COMMUNITY_HIGHLIGHT_3 ON DCM_COMMUNITY_HIGHLIGHT (CHANGED_BY)
/

ALTER TABLE DCM_COMMUNITY_HIGHLIGHT ADD CONSTRAINT PK_DCM_COMMUNITY_HIGHLIGHT PRIMARY KEY (COMMUNITY_HIGHLIGHT_ID)
   USING INDEX UIDX_DCM_COMMUNITY_HIGHLIGHT_1
/

CREATE TRIGGER TI_DCM_COMMUNITY_HIGHLIGHT
  BEFORE INSERT
  ON DCM_COMMUNITY_HIGHLIGHT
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

CREATE TRIGGER TU_DCM_COMMUNITY_HIGHLIGHT
  BEFORE UPDATE
  ON DCM_COMMUNITY_HIGHLIGHT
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

CREATE VIEW V_COMMUNITY_HIGHLIGHT_FOR_GRID
  (COMMUNITY_HIGHLIGHT_ID,
TITLE,
TEXT,
IMAGE_ID,
LINK_URL,
SORT_ORDER,
ACTIVE,
CHANGED_BY_USER_NAME,
CHANGED_AT)
 AS
select 
  ch.COMMUNITY_HIGHLIGHT_ID as COMMUNITY_HIGHLIGHT_ID,
  a.ARTICLE_TITLE as TITLE,
  a.ARTICLE_TEXT as TEXT,
  ch.IMAGE_ID as IMAGE_ID,
  ch.LINK_URL as LINK_URL,
  ch.SORT_ORDER as SORT_ORDER,
  ch.ACTIVE as ACTIVE,
  resolveDisplayName(u.FIRST_NAME, u.LAST_NAME) as CHANGED_BY_USER_NAME,
  ch.CHANGED_AT as CHANGED_AT  

from DCM_COMMUNITY_HIGHLIGHT ch
     join DCM_ARTICLE a on (a.ARTICLE_ID = ch.ARTICLE_ID)
     join DSY_USER u on (u.USER_ID = ch.CHANGED_BY)
/


ALTER TABLE DCM_COMMUNITY_HIGHLIGHT ADD CONSTRAINT REL_DCM_COMMUNITY_HIGHLIGHT_1 FOREIGN KEY (IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DCM_COMMUNITY_HIGHLIGHT ADD CONSTRAINT REL_DCM_COMMUNITY_HIGHLIGHT_2 FOREIGN KEY (ARTICLE_ID) REFERENCES DCM_ARTICLE (ARTICLE_ID)
/
ALTER TABLE DCM_COMMUNITY_HIGHLIGHT ADD CONSTRAINT REL_DCM_COMMUNITY_HIGHLIGHT_3 FOREIGN KEY (CHANGED_BY) REFERENCES DSY_USER (USER_ID)
/
