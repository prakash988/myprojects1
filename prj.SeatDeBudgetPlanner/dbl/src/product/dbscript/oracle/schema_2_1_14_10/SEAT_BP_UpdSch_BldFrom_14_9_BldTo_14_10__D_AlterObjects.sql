/*
  Alter objects

  (c) 2023 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_LCU_CCS_ITEM_CONTEXT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DPL_PBV_PS_DEALER
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE FUNCTION resolveCcsVersion(aYear Integer, 
aMajor Integer,
aMinor Integer)
RETURN VarChar2
AS
  locVersion VarChar2(100);
BEGIN
  if (aYear is null) then
    locVersion := 'x';
  else               
    locVersion := to_char(aYear); 
  end if;
  
  locVersion := locVersion || '.';

  if (aMajor is null) then
    locVersion := locVersion || 'x';
  else               
    locVersion := locVersion || to_char(aMajor); 
  end if;
  
  locVersion := locVersion || '.';

  if (aMinor is null) then
    locVersion := locVersion || 'x';
  else               
    locVersion := locVersion || to_char(aMinor); 
  end if;
  
  return locVersion;
END;
/


ALTER TABLE LCU_CC_STRUCTURE ADD YEAR Number(4,0) CONSTRAINT YEAR_CHECK_26 CHECK (YEAR >= 1980 and YEAR < 2050)
/
ALTER TABLE LCU_CC_STRUCTURE ADD MAJOR_VERSION Integer
/
ALTER TABLE LCU_CC_STRUCTURE ADD MINOR_VERSION Integer
/


CREATE TABLE LCU_CCS_ITEM_CONTEXT(
  CCS_ITEM_CONTEXT_ID Number(38,0) NOT NULL,
  CC_STRUCTURE_ITEM_ID Number(38,0) NOT NULL,
  DATA_SOURCE_TYPE Char(2 ) NOT NULL
        CONSTRAINT DATA_SOURCE_TYPE_CHECK_11 CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA', 'PR')),
  IS_DEFAULT_PLANNING_CC Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE INDEX IDX_LCU_CCS_ITEM_CONTEXT_1 ON LCU_CCS_ITEM_CONTEXT (CC_STRUCTURE_ITEM_ID)
/

CREATE UNIQUE INDEX UIDX_LCU_CCS_ITEM_CONTEXT_1 ON LCU_CCS_ITEM_CONTEXT (CCS_ITEM_CONTEXT_ID)
/

ALTER TABLE LCU_CCS_ITEM_CONTEXT ADD CONSTRAINT PK_LCU_CCS_ITEM_CONTEXT PRIMARY KEY (CCS_ITEM_CONTEXT_ID)
   USING INDEX UIDX_LCU_CCS_ITEM_CONTEXT_1
/

CREATE TRIGGER TI_LCU_CCS_ITEM_CONTEXT
  BEFORE INSERT
  ON LCU_CCS_ITEM_CONTEXT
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

CREATE TRIGGER TU_LCU_CCS_ITEM_CONTEXT
  BEFORE UPDATE
  ON LCU_CCS_ITEM_CONTEXT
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



CREATE TABLE DPL_PBV_PS_DEALER(
  PBV_PS_DEALER_ID Number(38,0) NOT NULL,
  PBV_PLANNING_SECTION_ID Number(38,0) NOT NULL,
  DEALER_ID Number(38,0) NOT NULL,
  DEALER_TYPE Char(1 ) NOT NULL
        CONSTRAINT PBV_COND_DEALER_TYPE_CHECK_1 CHECK (DEALER_TYPE in ('S', 'U')),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPL_PBV_PS_DEALER_1 ON DPL_PBV_PS_DEALER (PBV_PS_DEALER_ID)
/

CREATE INDEX IDX_DPL_PBV_PS_DEALER_1 ON DPL_PBV_PS_DEALER (PBV_PLANNING_SECTION_ID)
/

CREATE INDEX IDX_DPL_PBV_PS_DEALER_2 ON DPL_PBV_PS_DEALER (DEALER_ID)
/

ALTER TABLE DPL_PBV_PS_DEALER ADD CONSTRAINT PK_DPL_PBV_PS_DEALER PRIMARY KEY (PBV_PS_DEALER_ID)
   USING INDEX UIDX_DPL_PBV_PS_DEALER_1
/

ALTER TABLE DPL_PBV_PS_DEALER ADD CONSTRAINT AK_DPL_PBV_PS_DEALER_1 UNIQUE (PBV_PLANNING_SECTION_ID,DEALER_ID,DEALER_TYPE)
/

CREATE TRIGGER TI_DPL_PBV_PS_DEALER
  BEFORE INSERT
  ON DPL_PBV_PS_DEALER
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

CREATE TRIGGER TU_DPL_PBV_PS_DEALER
  BEFORE UPDATE
  ON DPL_PBV_PS_DEALER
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

CREATE OR REPLACE VIEW V_CC_STRUCTURE_FOR_GRID
  (CC_STRUCTURE_ID,
CC_STRUCTURE_CODE,
CC_STRUCTURE_NAME,
CC_STRUCTURE_VERSION,
STATE,  
ACTIVE,  
VALID_SINCE,  
VALID_UNTIL,  
CREATED_BY_USER_NAME,
CREATED_AT,
CHANGED_BY_USER_NAME,
CHANGED_AT)
 AS
  select
  ccs.CC_STRUCTURE_ID as CC_STRUCTURE_ID,
  ccs.CC_STRUCTURE_CODE as CC_STRUCTURE_CODE,
  ccs.CC_STRUCTURE_NAME as CC_STRUCTURE_NAME, 
  resolveCcsVersion(ccs.YEAR, ccs.MAJOR_VERSION, ccs.MINOR_VERSION) as CC_STRUCTURE_VERSION,
  ccs.STATE as STATE,  
  ccs.ACTIVE as ACTIVE,  
  ccs.VALID_SINCE as VALID_SINCE,  
  ccs.VALID_UNTIL as VALID_UNTIL,  
  resolveDisplayName(cru.FIRST_NAME, cru.LAST_NAME) as CREATED_BY_USER_NAME,
  ccs.CREATED_AT as CREATED_AT,
  resolveDisplayName(chu.FIRST_NAME, chu.LAST_NAME) as CHANGED_BY_USER_NAME,
  ccs.CHANGED_AT as CHANGED_AT

from LCU_CC_STRUCTURE ccs
     join DSY_USER cru on (cru.USER_ID = ccs.CREATED_BY)
     join DSY_USER chu on (chu.USER_ID = ccs.CHANGED_BY)

/


ALTER TABLE LCU_CCS_ITEM_CONTEXT ADD CONSTRAINT REL_LCU_CCS_ITEM_CONTEXT_1 FOREIGN KEY (CC_STRUCTURE_ITEM_ID) REFERENCES LCU_CC_STRUCTURE_ITEM (CC_STRUCTURE_ITEM_ID)
/
ALTER TABLE DPL_PBV_PS_DEALER ADD CONSTRAINT REL_DPL_PBV_PS_DEALER_1 FOREIGN KEY (PBV_PLANNING_SECTION_ID) REFERENCES DPL_PBV_PLANNING_SECTION (PBV_PLANNING_SECTION_ID)
/
ALTER TABLE DPL_PBV_PS_DEALER ADD CONSTRAINT REL_DPL_PBV_PS_DEALER_2 FOREIGN KEY (DEALER_ID) REFERENCES DSY_DEALER (DEALER_ID)
/
