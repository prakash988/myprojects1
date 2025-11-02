/*
  Alter objects

  (c) 2021 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_DBU_BA_PAT_BUDGET_GROUP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_LPA_PAT_BUDGET_GROUP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/



ALTER TABLE DBU_BUDGET_ANALYSIS ADD BUDGET_ANALYSIS_TYPE Char(1 ) 
      CONSTRAINT BUDGET_ANALYSIS_TYPE_CHECK CHECK (BUDGET_ANALYSIS_TYPE in ('M', 'P', 'U'))
/      

update DBU_BUDGET_ANALYSIS
set BUDGET_ANALYSIS_TYPE = 'M';

commit;

ALTER TABLE DBU_BUDGET_ANALYSIS MODIFY BUDGET_ANALYSIS_TYPE Char(1 ) NOT NULL
/


ALTER TABLE DBU_BUDGET_ANALYSIS DROP CONSTRAINT BA_KPI_TYPE_CHECK
/
ALTER TABLE DBU_BUDGET_ANALYSIS ADD CONSTRAINT BA_KPI_TYPE_CHECK CHECK (KPI_TYPE in ('A', 'T', 'C', 'P', 'E', 'U'))
/

ALTER TABLE DBU_BUDGET_ANALYSIS ADD CONSTRAINT CHECK_DBU_BUDGET_ANALYSIS_3 CHECK ((BUDGET_ANALYSIS_TYPE = 'M' and KPI_TYPE in ('A', 'T', 'C')) or
(BUDGET_ANALYSIS_TYPE = 'P' and KPI_TYPE in ('P', 'E')) or
(BUDGET_ANALYSIS_TYPE = 'U' and KPI_TYPE in ('U')))
/





CREATE TABLE DBU_BA_PAT_BUDGET_GROUP(
  BA_PAT_BUDGET_GROUP_ID Number(38,0) NOT NULL,
  BUDGET_ANALYSIS_ID Number(38,0) NOT NULL,
  PA_TYPE_BUDGET_GROUP_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DBU_BA_PAT_BUDGET_GROUP_1 ON DBU_BA_PAT_BUDGET_GROUP (BA_PAT_BUDGET_GROUP_ID)
/

CREATE INDEX IDX_DBU_BA_PAT_BUDGET_GROUP_1 ON DBU_BA_PAT_BUDGET_GROUP (BUDGET_ANALYSIS_ID)
/

CREATE INDEX IDX_DBU_BA_PAT_BUDGET_GROUP_2 ON DBU_BA_PAT_BUDGET_GROUP (PA_TYPE_BUDGET_GROUP_ID)
/

ALTER TABLE DBU_BA_PAT_BUDGET_GROUP ADD CONSTRAINT PK_DBU_BA_PAT_BUDGET_GROUP PRIMARY KEY (BA_PAT_BUDGET_GROUP_ID)
   USING INDEX UIDX_DBU_BA_PAT_BUDGET_GROUP_1
/

ALTER TABLE DBU_BA_PAT_BUDGET_GROUP ADD CONSTRAINT AK_DBU_BA_PAT_BUDGET_GROUP_1 UNIQUE (BUDGET_ANALYSIS_ID,PA_TYPE_BUDGET_GROUP_ID)
/

CREATE TRIGGER TI_DBU_BA_PAT_BUDGET_GROUP
  BEFORE INSERT
  ON DBU_BA_PAT_BUDGET_GROUP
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

CREATE TRIGGER TU_DBU_BA_PAT_BUDGET_GROUP
  BEFORE UPDATE
  ON DBU_BA_PAT_BUDGET_GROUP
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



CREATE TABLE LPA_PAT_BUDGET_GROUP(
  PA_TYPE_BUDGET_GROUP_ID Number(38,0) NOT NULL,
  PAT_BUDGET_GROUP_NAME Varchar2(100 CHAR) NOT NULL,
  PROMOTE_ACTION_TYPE_GROUP_ID Number(38,0),
  PROMOTE_ACTION_TYPE_ID Number(38,0),
  IS_PENETRATION_SUPPORTED Number(1,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0),
  CONSTRAINT CHECK_LPA_PAT_BUDGET_GROUP_1 CHECK ((PROMOTE_ACTION_TYPE_GROUP_ID is not null and PROMOTE_ACTION_TYPE_ID is null) or
(PROMOTE_ACTION_TYPE_GROUP_ID is null and PROMOTE_ACTION_TYPE_ID is not null))
)
/

CREATE UNIQUE INDEX UIDX_LPA_PAT_BUDGET_GROUP_1 ON LPA_PAT_BUDGET_GROUP (PA_TYPE_BUDGET_GROUP_ID)
/

CREATE INDEX IDX_LPA_PAT_BUDGET_GROUP_1 ON LPA_PAT_BUDGET_GROUP (PROMOTE_ACTION_TYPE_GROUP_ID)
/

CREATE INDEX IDX_LPA_PAT_BUDGET_GROUP_2 ON LPA_PAT_BUDGET_GROUP (PROMOTE_ACTION_TYPE_ID)
/

ALTER TABLE LPA_PAT_BUDGET_GROUP ADD CONSTRAINT PK_LPA_PAT_BUDGET_GROUP PRIMARY KEY (PA_TYPE_BUDGET_GROUP_ID)
   USING INDEX UIDX_LPA_PAT_BUDGET_GROUP_1
/

ALTER TABLE LPA_PAT_BUDGET_GROUP ADD CONSTRAINT AK_LPA_PAT_BUDGET_GROUP_1 UNIQUE (SORT_ORDER)
/

CREATE TRIGGER TI_LPA_PAT_BUDGET_GROUP
  BEFORE INSERT
  ON LPA_PAT_BUDGET_GROUP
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

CREATE TRIGGER TU_LPA_PAT_BUDGET_GROUP
  BEFORE UPDATE
  ON LPA_PAT_BUDGET_GROUP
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


CREATE OR REPLACE VIEW V_BUDGET_ANALYSIS_FOR_GRID
  (BUDGET_ANALYSIS_ID,
YEAR,
CAR_BRAND,
BUDGET_ANALYSIS_TYPE,
BUDGET_ANALYSIS_NAME,
VALID_SINCE, 
VALID_UNTIL,
VISIBILITY_TYPE,  
CREATED_BY_USER_ID,
CREATED_BY_USER_NAME,
CREATED_AT,
CHANGED_BY_USER_NAME,
CHANGED_AT)
 AS
  
select 
  ba.BUDGET_ANALYSIS_ID as BUDGET_ANALYSIS_ID,
  py.YEAR as YEAR,
  ba.CAR_BRAND as CAR_BRAND,
  ba.BUDGET_ANALYSIS_TYPE as BUDGET_ANALYSIS_TYPE,
  ba.BUDGET_ANALYSIS_NAME as BUDGET_ANALYSIS_NAME,
  ba.VALID_SINCE as VALID_SINCE, 
  ba.VALID_UNTIL as VALID_UNTIL,
  ba.VISIBILITY_TYPE as VISIBILITY_TYPE,   
  ba.CREATED_BY as CREATED_BY_USER_ID, 
  resolveDisplayName(cru.FIRST_NAME, cru.LAST_NAME) as CREATED_BY_USER_NAME,
  ba.CREATED_AT as CREATED_AT,
  resolveDisplayName(chu.FIRST_NAME, chu.LAST_NAME) as CHANGED_BY_USER_NAME,
  ba.CHANGED_AT as CHANGED_AT

from DBU_BUDGET_ANALYSIS ba
     join DPL_PLANNING_YEAR py on (py.PLANNING_YEAR_ID = ba.PLANNING_YEAR_ID)
     join DSY_USER cru on (cru.USER_ID = ba.CREATED_BY)
     join DSY_USER chu on (chu.USER_ID = ba.CHANGED_BY)
/


ALTER TABLE LPA_PAT_BUDGET_GROUP ADD CONSTRAINT REL_LPA_PAT_BUDGET_GROUP_1 FOREIGN KEY (PROMOTE_ACTION_TYPE_GROUP_ID) REFERENCES LPA_PA_TYPE_GROUP (PROMOTE_ACTION_TYPE_GROUP_ID)
/
ALTER TABLE LPA_PAT_BUDGET_GROUP ADD CONSTRAINT REL_LPA_PAT_BUDGET_GROUP_2 FOREIGN KEY (PROMOTE_ACTION_TYPE_ID) REFERENCES LPA_PROMOTE_ACTION_TYPE (PROMOTE_ACTION_TYPE_ID)
/
ALTER TABLE DBU_BA_PAT_BUDGET_GROUP ADD CONSTRAINT REL_DBU_BA_PAT_BUDGET_GROUP_1 FOREIGN KEY (BUDGET_ANALYSIS_ID) REFERENCES DBU_BUDGET_ANALYSIS (BUDGET_ANALYSIS_ID)
/
ALTER TABLE DBU_BA_PAT_BUDGET_GROUP ADD CONSTRAINT REL_DBU_BA_PAT_BUDGET_GROUP_2 FOREIGN KEY (PA_TYPE_BUDGET_GROUP_ID) REFERENCES LPA_PAT_BUDGET_GROUP (PA_TYPE_BUDGET_GROUP_ID)
/

