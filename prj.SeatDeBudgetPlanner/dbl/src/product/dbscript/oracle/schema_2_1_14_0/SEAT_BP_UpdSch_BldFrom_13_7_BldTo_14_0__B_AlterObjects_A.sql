/*
  Alter objects

  (c) 2022 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_DPA_TOC_CATEGORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPA_TOC_TEXT_BLOCK
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPA_PA_TOC_TEXT_BLOCK
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPA_TOC_TEXT_BLOCK_TRN
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


ALTER TABLE DPA_PA_SECTION_DOCUMENT DROP CONSTRAINT PA_SECTION_DOCUMENT_TYPE_CHECK
/
ALTER TABLE DPA_PA_SECTION_DOCUMENT ADD CONSTRAINT PA_SECTION_DOCUMENT_TYPE_CHECK CHECK (DOCUMENT_TYPE in ('P', 'D', 'I', 'C'))
/


CREATE TABLE DPA_TOC_CATEGORY(
  TOC_CATEGORY_ID Number(38,0) NOT NULL,
  CATEGORY_NAME Varchar2(100 CHAR) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPA_TOC_CATEGORY_1 ON DPA_TOC_CATEGORY (TOC_CATEGORY_ID)
/

ALTER TABLE DPA_TOC_CATEGORY ADD CONSTRAINT PK_DPA_TOC_CATEGORY PRIMARY KEY (TOC_CATEGORY_ID)
   USING INDEX UIDX_DPA_TOC_CATEGORY_1
/

CREATE TRIGGER TI_DPA_TOC_CATEGORY
  BEFORE INSERT
  ON DPA_TOC_CATEGORY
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

CREATE TRIGGER TU_DPA_TOC_CATEGORY
  BEFORE UPDATE
  ON DPA_TOC_CATEGORY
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



CREATE TABLE DPA_TOC_TEXT_BLOCK(
  TOC_TEXT_BLOCK_ID Number(38,0) NOT NULL,
  TOC_TEXT_BLOCK_CODE Varchar2(30 CHAR) NOT NULL,
  TOC_CATEGORY_ID Number(38,0) NOT NULL,
  KEYWORD Varchar2(200 CHAR),
  ACTIVE Number(1,0) NOT NULL,
  IS_FOR_INTERNAL Number(1,0) NOT NULL,
  IS_FOR_DEALER Number(1,0) NOT NULL,
  IS_FOR_CUSTOMER Number(1,0) NOT NULL,
  FORMATTED_TEXT Clob NOT NULL,
  PLAIN_TEXT Clob,
  CREATED_BY Number(38,0) NOT NULL,
  CREATED_AT Date NOT NULL,
  CHANGED_BY Number(38,0) NOT NULL,
  CHANGED_AT Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPA_TOC_TEXT_BLOCK_1 ON DPA_TOC_TEXT_BLOCK (TOC_TEXT_BLOCK_ID)
/

CREATE UNIQUE INDEX IDX_DPA_TOC_TEXT_BLOCK_1 ON DPA_TOC_TEXT_BLOCK (TOC_CATEGORY_ID)
/

CREATE INDEX IDX_DPA_TOC_TEXT_BLOCK_2 ON DPA_TOC_TEXT_BLOCK (CREATED_BY)
/

CREATE INDEX IDX_DPA_TOC_TEXT_BLOCK_3 ON DPA_TOC_TEXT_BLOCK (CHANGED_BY)
/

ALTER TABLE DPA_TOC_TEXT_BLOCK ADD CONSTRAINT PK_DPA_TOC_TEXT_BLOCK PRIMARY KEY (TOC_TEXT_BLOCK_ID)
   USING INDEX UIDX_DPA_TOC_TEXT_BLOCK_1
/

ALTER TABLE DPA_TOC_TEXT_BLOCK ADD CONSTRAINT AK_DPA_TOC_TEXT_BLOCK_1 UNIQUE (TOC_TEXT_BLOCK_CODE)
/

CREATE TRIGGER TI_DPA_TOC_TEXT_BLOCK
  BEFORE INSERT
  ON DPA_TOC_TEXT_BLOCK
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

CREATE TRIGGER TU_DPA_TOC_TEXT_BLOCK
  BEFORE UPDATE
  ON DPA_TOC_TEXT_BLOCK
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



CREATE TABLE DPA_PA_TOC_TEXT_BLOCK(
  PA_TOC_TEXT_BLOCK_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_VERSION_ID Number(38,0) NOT NULL,
  TOC_TEXT_BLOCK_ID Number(38,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPA_PA_TOC_TEXT_BLOCK_1 ON DPA_PA_TOC_TEXT_BLOCK (PA_TOC_TEXT_BLOCK_ID)
/

CREATE INDEX IDX_DPA_PA_TOC_TEXT_BLOCK_1 ON DPA_PA_TOC_TEXT_BLOCK (PROMOTE_ACTION_VERSION_ID)
/

CREATE INDEX IDX_DPA_PA_TOC_TEXT_BLOCK_2 ON DPA_PA_TOC_TEXT_BLOCK (TOC_TEXT_BLOCK_ID)
/

ALTER TABLE DPA_PA_TOC_TEXT_BLOCK ADD CONSTRAINT PK_DPA_PA_TOC_TEXT_BLOCK PRIMARY KEY (PA_TOC_TEXT_BLOCK_ID)
   USING INDEX UIDX_DPA_PA_TOC_TEXT_BLOCK_1
/

ALTER TABLE DPA_PA_TOC_TEXT_BLOCK ADD CONSTRAINT AK_DPA_PA_TOC_TEXT_BLOCK_1 UNIQUE (PROMOTE_ACTION_VERSION_ID,TOC_TEXT_BLOCK_ID)
/

ALTER TABLE DPA_PA_TOC_TEXT_BLOCK ADD CONSTRAINT AK_DPA_PA_TOC_TEXT_BLOCK_2 UNIQUE (PROMOTE_ACTION_VERSION_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DPA_PA_TOC_TEXT_BLOCK
  BEFORE INSERT
  ON DPA_PA_TOC_TEXT_BLOCK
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

CREATE TRIGGER TU_DPA_PA_TOC_TEXT_BLOCK
  BEFORE UPDATE
  ON DPA_PA_TOC_TEXT_BLOCK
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



CREATE TABLE DPA_TOC_TEXT_BLOCK_TRN(
  TOC_TEXT_BLOCK_TRN_ID Number(38,0) NOT NULL,
  TOC_TEXT_BLOCK_ID Number(38,0) NOT NULL,
  TRANSACTION_ID Number(38,0) NOT NULL,
  IS_SELECTED Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPA_TOC_TEXT_BLOCK_TRN_1 ON DPA_TOC_TEXT_BLOCK_TRN (TOC_TEXT_BLOCK_TRN_ID)
/

CREATE INDEX IDX_DPA_TOC_TEXT_BLOCK_TRN_1 ON DPA_TOC_TEXT_BLOCK_TRN (TOC_TEXT_BLOCK_ID)
/

CREATE INDEX IDX_DPA_TOC_TEXT_BLOCK_TRN_2 ON DPA_TOC_TEXT_BLOCK_TRN (TRANSACTION_ID)
/

ALTER TABLE DPA_TOC_TEXT_BLOCK_TRN ADD CONSTRAINT PK_DPA_TOC_TEXT_BLOCK_TRN PRIMARY KEY (TOC_TEXT_BLOCK_TRN_ID)
   USING INDEX UIDX_DPA_TOC_TEXT_BLOCK_TRN_1
/

CREATE TRIGGER TI_DPA_TOC_TEXT_BLOCK_TRN
  BEFORE INSERT
  ON DPA_TOC_TEXT_BLOCK_TRN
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

CREATE TRIGGER TU_DPA_TOC_TEXT_BLOCK_TRN
  BEFORE UPDATE
  ON DPA_TOC_TEXT_BLOCK_TRN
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


CREATE VIEW V_TOC_TEXT_BLOCK_FOR_GRID
  (TOC_TEXT_BLOCK_ID,  
TOC_TEXT_BLOCK_CODE,
CATEGORY_NAME,
KEYWORD,
ACTIVE,
IS_USED,
IS_FOR_INTERNAL,
IS_FOR_DEALER,
IS_FOR_CUSTOMER,
FORMATTED_TEXT,
PLAIN_TEXT,        
CREATED_BY_USER_NAME,
CREATED_AT,
CHANGED_BY_USER_NAME,
CHANGED_AT)

 AS
  select
  tb.TOC_TEXT_BLOCK_ID as TOC_TEXT_BLOCK_ID,  
  tb.TOC_TEXT_BLOCK_CODE as TOC_TEXT_BLOCK_CODE,
  tc.CATEGORY_NAME as CATEGORY_NAME,
  tb.KEYWORD as KEYWORD,
  tb.ACTIVE as ACTIVE,        
  case when exists (select 1 
                    from DPA_PA_TOC_TEXT_BLOCK patb
                         join DPA_PROMOTE_ACTION_VERSION pav on (pav.PROMOTE_ACTION_VERSION_ID = patb.PROMOTE_ACTION_VERSION_ID) 
                    where patb.TOC_TEXT_BLOCK_ID = tb.TOC_TEXT_BLOCK_ID and pav.PROMOTE_ACTION_VERSION_STATE in ('P', 'R')) then 1 else 0 end as IS_USED,
  tb.IS_FOR_INTERNAL as IS_FOR_INTERNAL,
  tb.IS_FOR_DEALER as IS_FOR_DEALER,
  tb.IS_FOR_CUSTOMER as IS_FOR_CUSTOMER,
  tb.FORMATTED_TEXT as FORMATTED_TEXT,
  tb.PLAIN_TEXT as PLAIN_TEXT,        
  resolveDisplayName(cru.FIRST_NAME, cru.LAST_NAME) as CREATED_BY_USER_NAME,
  tb.CREATED_AT as CREATED_AT,
  resolveDisplayName(chu.FIRST_NAME, chu.LAST_NAME) as CHANGED_BY_USER_NAME,
  tb.CHANGED_AT as CHANGED_AT

from DPA_TOC_TEXT_BLOCK tb
     join DPA_TOC_CATEGORY tc on (tc.TOC_CATEGORY_ID = tb.TOC_CATEGORY_ID)
     join DSY_USER cru on (cru.USER_ID = tb.CREATED_BY)
     join DSY_USER chu on (chu.USER_ID = tb.CHANGED_BY)
/

ALTER TABLE DPA_TOC_TEXT_BLOCK ADD CONSTRAINT REL_DPA_TOC_TEXT_BLOCK_1 FOREIGN KEY (TOC_CATEGORY_ID) REFERENCES DPA_TOC_CATEGORY (TOC_CATEGORY_ID)
/
ALTER TABLE DPA_TOC_TEXT_BLOCK ADD CONSTRAINT REL_DPA_TOC_TEXT_BLOCK_2 FOREIGN KEY (CREATED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DPA_TOC_TEXT_BLOCK ADD CONSTRAINT REL_DPA_TOC_TEXT_BLOCK_3 FOREIGN KEY (CHANGED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DPA_PA_TOC_TEXT_BLOCK ADD CONSTRAINT REL_DPA_PA_TOC_TEXT_BLOCK_1 FOREIGN KEY (PROMOTE_ACTION_VERSION_ID) REFERENCES DPA_PROMOTE_ACTION_VERSION (PROMOTE_ACTION_VERSION_ID)
/
ALTER TABLE DPA_PA_TOC_TEXT_BLOCK ADD CONSTRAINT REL_DPA_PA_TOC_TEXT_BLOCK_2 FOREIGN KEY (TOC_TEXT_BLOCK_ID) REFERENCES DPA_TOC_TEXT_BLOCK (TOC_TEXT_BLOCK_ID)
/
ALTER TABLE DPA_TOC_TEXT_BLOCK_TRN ADD CONSTRAINT REL_DPA_TOC_TEXT_BLOCK_TRN_1 FOREIGN KEY (TOC_TEXT_BLOCK_ID) REFERENCES DPA_TOC_TEXT_BLOCK (TOC_TEXT_BLOCK_ID)
/
ALTER TABLE DPA_TOC_TEXT_BLOCK_TRN ADD CONSTRAINT REL_DPA_TOC_TEXT_BLOCK_TRN_2 FOREIGN KEY (TRANSACTION_ID) REFERENCES DSY_TRANSACTION (TRANSACTION_ID)
/
