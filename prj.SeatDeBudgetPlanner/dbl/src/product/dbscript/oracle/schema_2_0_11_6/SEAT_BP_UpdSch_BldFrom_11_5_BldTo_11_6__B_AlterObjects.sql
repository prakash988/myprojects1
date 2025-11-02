/*
  Alter objects

  (c) 2020 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_LPA_PA_PARAMETER
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_LPA_PAP_APPROVAL_USER_ROLE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_LPA_PACC_APPROVAL_USER_ROLE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE LPA_PA_PARAMETER(
  PROMOTE_ACTION_PARAMETER_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_TYPE_GROUP_ID Number(38,0),
  PROMOTE_ACTION_TYPE_ID Number(38,0),
  PROMOTE_ACTION_SECTION_TYPE Char(1 )
        CONSTRAINT PA_SECTION_TYPE_CHECK_2 CHECK (PROMOTE_ACTION_SECTION_TYPE in ('B', 'T')),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_LPA_PA_PARAMETER_1 ON LPA_PA_PARAMETER (PROMOTE_ACTION_PARAMETER_ID)
/

CREATE INDEX IDX_LPA_PA_PARAMETER_1 ON LPA_PA_PARAMETER (PROMOTE_ACTION_TYPE_GROUP_ID)
/

CREATE INDEX IDX_LPA_PA_PARAMETER_2 ON LPA_PA_PARAMETER (PROMOTE_ACTION_TYPE_ID)
/

CREATE UNIQUE INDEX UIDX_LPA_PA_PARAMETER_2 ON LPA_PA_PARAMETER (PROMOTE_ACTION_TYPE_GROUP_ID,PROMOTE_ACTION_TYPE_ID,PROMOTE_ACTION_SECTION_TYPE)
/

ALTER TABLE LPA_PA_PARAMETER ADD CONSTRAINT PK_LPA_PA_PARAMETER PRIMARY KEY (PROMOTE_ACTION_PARAMETER_ID)
   USING INDEX UIDX_LPA_PA_PARAMETER_1
/

CREATE TRIGGER TI_LPA_PA_PARAMETER
  BEFORE INSERT
  ON LPA_PA_PARAMETER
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

CREATE TRIGGER TU_LPA_PA_PARAMETER
  BEFORE UPDATE
  ON LPA_PA_PARAMETER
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



CREATE TABLE LPA_PAP_APPROVAL_USER_ROLE(
  PAP_APPROVAL_USER_ROLE_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_PARAMETER_ID Number(38,0) NOT NULL,
  USER_ROLE_DEF_ID Number(38,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE INDEX UIDX_LPA_PAPA_USER_ROLE_1 ON LPA_PAP_APPROVAL_USER_ROLE (PAP_APPROVAL_USER_ROLE_ID)
/

CREATE INDEX IDX_LPA_PAPA_USER_ROLE_1 ON LPA_PAP_APPROVAL_USER_ROLE (PROMOTE_ACTION_PARAMETER_ID)
/

CREATE INDEX IDX_LPA_PAPA_USER_ROLE_2 ON LPA_PAP_APPROVAL_USER_ROLE (USER_ROLE_DEF_ID)
/

ALTER TABLE LPA_PAP_APPROVAL_USER_ROLE ADD CONSTRAINT PK_LPA_PAP_APPROVAL_USER_ROLE PRIMARY KEY (PAP_APPROVAL_USER_ROLE_ID)
   USING INDEX UIDX_LPA_PAPA_USER_ROLE_1
/

ALTER TABLE LPA_PAP_APPROVAL_USER_ROLE ADD CONSTRAINT AK_LPA_PAPA_USER_ROLE_1 UNIQUE (PROMOTE_ACTION_PARAMETER_ID,USER_ROLE_DEF_ID)
/

ALTER TABLE LPA_PAP_APPROVAL_USER_ROLE ADD CONSTRAINT AK_LPA_PAPA_USER_ROLE_2 UNIQUE (PROMOTE_ACTION_PARAMETER_ID,SORT_ORDER)
/

CREATE TRIGGER TI_LPA_PAP_APPROVAL_USER_ROLE
  BEFORE INSERT
  ON LPA_PAP_APPROVAL_USER_ROLE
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

CREATE TRIGGER TU_LPA_PAP_APPROVAL_USER_ROLE
  BEFORE UPDATE
  ON LPA_PAP_APPROVAL_USER_ROLE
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



CREATE TABLE LPA_PACC_APPROVAL_USER_ROLE(
  PACC_APPROVAL_USER_ROLE_ID Number(38,0) NOT NULL,
  CC_STRUCTURE_ITEM_ID Number(38,0) NOT NULL,
  USER_ROLE_DEF_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_LPA_PACCA_USER_ROLE_1 ON LPA_PACC_APPROVAL_USER_ROLE (PACC_APPROVAL_USER_ROLE_ID)
/

CREATE INDEX IDX_LPA_PACCA_USER_ROLE_1 ON LPA_PACC_APPROVAL_USER_ROLE (CC_STRUCTURE_ITEM_ID)
/

CREATE INDEX IDX_LPA_PACCA_USER_ROLE_2 ON LPA_PACC_APPROVAL_USER_ROLE (USER_ROLE_DEF_ID)
/

ALTER TABLE LPA_PACC_APPROVAL_USER_ROLE ADD CONSTRAINT PK_LPA_PACC_APPROVAL_USER_ROLE PRIMARY KEY (PACC_APPROVAL_USER_ROLE_ID)
   USING INDEX UIDX_LPA_PACCA_USER_ROLE_1
/

ALTER TABLE LPA_PACC_APPROVAL_USER_ROLE ADD CONSTRAINT AK_LPA_PACCA_USER_ROLE_1 UNIQUE (CC_STRUCTURE_ITEM_ID,USER_ROLE_DEF_ID)
/

CREATE TRIGGER TI_LPA_PACC_APPROVAL_USER_ROLE
  BEFORE INSERT
  ON LPA_PACC_APPROVAL_USER_ROLE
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

CREATE TRIGGER TU_LPA_PACC_APPROVAL_USER_ROLE
  BEFORE UPDATE
  ON LPA_PACC_APPROVAL_USER_ROLE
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

ALTER TABLE LPA_PA_PARAMETER ADD CONSTRAINT REL_LPA_PA_PARAMETER_1 FOREIGN KEY (PROMOTE_ACTION_TYPE_GROUP_ID) REFERENCES LPA_PA_TYPE_GROUP (PROMOTE_ACTION_TYPE_GROUP_ID)
/
ALTER TABLE LPA_PA_PARAMETER ADD CONSTRAINT REL_LPA_PA_PARAMETER_2 FOREIGN KEY (PROMOTE_ACTION_TYPE_ID) REFERENCES LPA_PROMOTE_ACTION_TYPE (PROMOTE_ACTION_TYPE_ID)
/
ALTER TABLE LPA_PAP_APPROVAL_USER_ROLE ADD CONSTRAINT REL_LPA_PAPA_USER_ROLE_1 FOREIGN KEY (PROMOTE_ACTION_PARAMETER_ID) REFERENCES LPA_PA_PARAMETER (PROMOTE_ACTION_PARAMETER_ID)
/
ALTER TABLE LPA_PAP_APPROVAL_USER_ROLE ADD CONSTRAINT REL_LPA_PAPA_USER_ROLE_2 FOREIGN KEY (USER_ROLE_DEF_ID) REFERENCES LSY_USER_ROLE_DEF (USER_ROLE_DEF_ID)
/
ALTER TABLE LPA_PACC_APPROVAL_USER_ROLE ADD CONSTRAINT REL_LPA_PACCA_USER_ROLE_1 FOREIGN KEY (CC_STRUCTURE_ITEM_ID) REFERENCES LCU_CC_STRUCTURE_ITEM (CC_STRUCTURE_ITEM_ID)
/
ALTER TABLE LPA_PACC_APPROVAL_USER_ROLE ADD CONSTRAINT REL_LPA_PACCA_USER_ROLE_2 FOREIGN KEY (USER_ROLE_DEF_ID) REFERENCES LSY_USER_ROLE_DEF (USER_ROLE_DEF_ID)
/
