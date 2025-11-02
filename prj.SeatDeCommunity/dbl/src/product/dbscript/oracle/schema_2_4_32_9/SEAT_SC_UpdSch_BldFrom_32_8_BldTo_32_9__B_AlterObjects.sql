/*
  Alter objects

  (c) 2017 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DCM_MEMBER ADD MEMBER_NAME Varchar2(200 ) 
/



update DCM_MEMBER
set MEMBER_NAME = (select trim(coalesce(u.FIRST_NAME, n' ') || n' ' || coalesce(u.LAST_NAME, n' ')) from DSY_USER u where u.USER_ID = DCM_MEMBER.USER_ID);

commit;


ALTER TABLE DCM_MEMBER MODIFY MEMBER_NAME NOT NULL
/



CREATE SEQUENCE S_DCM_MEMBER_SEARCH_QUERY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DCM_FTA_SEARCH_INDEX(
  FORUM_TOPIC_ARTICLE_ID Number(38,0) NOT NULL,
  FORUM_TOPIC_NAME Varchar2(100 ),
  ARTICLE_TEXT Clob,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_FTA_SEARCH_INDEX_1 ON DCM_FTA_SEARCH_INDEX (FORUM_TOPIC_ARTICLE_ID)
/

ALTER TABLE DCM_FTA_SEARCH_INDEX ADD CONSTRAINT PK_DCM_FTA_SEARCH_INDEX PRIMARY KEY (FORUM_TOPIC_ARTICLE_ID)
   USING INDEX UIDX_DCM_FTA_SEARCH_INDEX_1
/

CREATE TRIGGER TI_DCM_FTA_SEARCH_INDEX
  BEFORE INSERT
  ON DCM_FTA_SEARCH_INDEX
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

CREATE TRIGGER TU_DCM_FTA_SEARCH_INDEX
  BEFORE UPDATE
  ON DCM_FTA_SEARCH_INDEX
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



CREATE TABLE DCM_MEMBER_SEARCH_QUERY(
  MEMBER_SEARCH_QUERY_ID Number(38,0) NOT NULL,
  MEMBER_ID Number(38,0) NOT NULL,
  SEARCH_QUERY Varchar2(200 ) NOT NULL,
  LAST_USAGE_AT Date NOT NULL,
  USAGE_COUNT Integer NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCM_MEMBER_SEARCH_QUERY_1 ON DCM_MEMBER_SEARCH_QUERY (MEMBER_SEARCH_QUERY_ID)
/

CREATE INDEX IDX_DCM_MEMBER_SEARCH_QUERY_1 ON DCM_MEMBER_SEARCH_QUERY (MEMBER_ID)
/

ALTER TABLE DCM_MEMBER_SEARCH_QUERY ADD CONSTRAINT PK_DCM_MEMBER_SEARCH_QUERY PRIMARY KEY (MEMBER_SEARCH_QUERY_ID)
   USING INDEX UIDX_DCM_MEMBER_SEARCH_QUERY_1
/

ALTER TABLE DCM_MEMBER_SEARCH_QUERY ADD CONSTRAINT AK_DCM_MEMBER_SEARCH_QUERY_1 UNIQUE (MEMBER_ID,SEARCH_QUERY)
/

CREATE TRIGGER TI_DCM_MEMBER_SEARCH_QUERY
  BEFORE INSERT
  ON DCM_MEMBER_SEARCH_QUERY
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

CREATE TRIGGER TU_DCM_MEMBER_SEARCH_QUERY
  BEFORE UPDATE
  ON DCM_MEMBER_SEARCH_QUERY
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


ALTER TABLE DCM_FTA_SEARCH_INDEX ADD CONSTRAINT REL_DCM_FTA_SEARCH_INDEX_1 FOREIGN KEY (FORUM_TOPIC_ARTICLE_ID) REFERENCES DCM_FORUM_TOPIC_ARTICLE (FORUM_TOPIC_ARTICLE_ID)
/
ALTER TABLE DCM_MEMBER_SEARCH_QUERY ADD CONSTRAINT REL_DCM_MEMBER_SEARCH_QUERY_1 FOREIGN KEY (MEMBER_ID) REFERENCES DCM_MEMBER (MEMBER_ID)
/


insert into DCM_FTA_SEARCH_INDEX (
  FORUM_TOPIC_ARTICLE_ID,
  FORUM_TOPIC_NAME,
  ARTICLE_TEXT
)
select fta.FORUM_TOPIC_ARTICLE_ID, case when fta.IS_MAIN_ARTICLE = 1 then ft.FORUM_TOPIC_NAME else null end as FORUM_TOPIC_NAME, a.ARTICLE_TEXT
from DCM_FORUM_TOPIC_ARTICLE fta
     join DCM_FORUM_TOPIC ft on (ft.FORUM_TOPIC_ID = fta.FORUM_TOPIC_ID)
     join DCM_ARTICLE a on (a.ARTICLE_ID = fta.ARTICLE_ID);

commit;

