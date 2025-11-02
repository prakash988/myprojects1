/*
  Alter objects

  (c) 2020 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_DBU_BUDGET_FRAMEWORK
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DBU_BUDGET_FRAMEWORK(
  BUDGET_FRAMEWORK_ID Number(38,0) NOT NULL,
  PLANNING_YEAR_ID Number(38,0) NOT NULL,
  CAR_BRAND Char(1 ) NOT NULL
        CONSTRAINT CAR_BRAND_CHECK_7 CHECK (CAR_BRAND in ('S', 'C')),
  FORECAST Varchar2(100 CHAR),
  DESCRIPTION Varchar2(2000 CHAR),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DBU_BUDGET_FRAMEWORK_1 ON DBU_BUDGET_FRAMEWORK (BUDGET_FRAMEWORK_ID)
/

CREATE INDEX IDX_DBU_BUDGET_FRAMEWORK_1 ON DBU_BUDGET_FRAMEWORK (PLANNING_YEAR_ID)
/

ALTER TABLE DBU_BUDGET_FRAMEWORK ADD CONSTRAINT PK_DBU_BUDGET_FRAMEWORK PRIMARY KEY (BUDGET_FRAMEWORK_ID)
   USING INDEX UIDX_DBU_BUDGET_FRAMEWORK_1
/

CREATE TRIGGER TI_DBU_BUDGET_FRAMEWORK
  BEFORE INSERT
  ON DBU_BUDGET_FRAMEWORK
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

CREATE TRIGGER TU_DBU_BUDGET_FRAMEWORK
  BEFORE UPDATE
  ON DBU_BUDGET_FRAMEWORK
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

CREATE VIEW V_BUDGET_FRAMEWORK_FOR_GRID
  (BUDGET_FRAMEWORK_ID,
YEAR,
CAR_BRAND,
FORECAST,
DESCRIPTION)
 AS
  
select 
  bf.BUDGET_FRAMEWORK_ID as BUDGET_FRAMEWORK_ID,
  py.YEAR as YEAR,
  bf.CAR_BRAND as CAR_BRAND,
  bf.FORECAST,
  bf.DESCRIPTION as DESCRIPTION

from DBU_BUDGET_FRAMEWORK bf
     join DPL_PLANNING_YEAR py on (py.PLANNING_YEAR_ID = bf.PLANNING_YEAR_ID)

/

ALTER TABLE DBU_BUDGET_FRAMEWORK ADD CONSTRAINT REL_DBU_BUDGET_FRAMEWORK_1 FOREIGN KEY (PLANNING_YEAR_ID) REFERENCES DPL_PLANNING_YEAR (PLANNING_YEAR_ID)
/
