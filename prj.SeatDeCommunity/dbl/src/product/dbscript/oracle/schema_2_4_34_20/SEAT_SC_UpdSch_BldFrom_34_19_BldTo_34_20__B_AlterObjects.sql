/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DRE_SYSTEM_IMAGE DROP CONSTRAINT SYSTEM_IMAGE_TYPE_CHECK
/

ALTER TABLE DRE_SYSTEM_IMAGE ADD CONSTRAINT SYSTEM_IMAGE_TYPE_CHECK CHECK (SYSTEM_IMAGE_TYPE in ('M', 'F', 'T'))
/


ALTER TABLE DSC_TROPHY_STEP ADD (
  TROPHY_IMAGE_ID Number(38,0)
)  
/

CREATE INDEX IDX_DSC_TROPHY_STEP_2 ON DSC_TROPHY_STEP (TROPHY_IMAGE_ID)
/


CREATE SEQUENCE S_DSY_USER_DISTRICT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE SEQUENCE S_DSY_USER_REGION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSY_USER_DISTRICT(
  USER_DISTRICT_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  DISTRICT_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_USER_DISTRICT_1 ON DSY_USER_DISTRICT (USER_DISTRICT_ID)
/

CREATE INDEX IDX_DSY_USER_DISTRICT_1 ON DSY_USER_DISTRICT (USER_ID)
/

CREATE INDEX IDX_DSY_USER_DISTRICT_2 ON DSY_USER_DISTRICT (DISTRICT_ID)
/

ALTER TABLE DSY_USER_DISTRICT ADD CONSTRAINT PK_DSY_USER_DISTRICT PRIMARY KEY (USER_DISTRICT_ID)
   USING INDEX UIDX_DSY_USER_DISTRICT_1
/

ALTER TABLE DSY_USER_DISTRICT ADD CONSTRAINT AK_DSY_USER_DISTRICT_1 UNIQUE (USER_ID,DISTRICT_ID)
/

CREATE TRIGGER TI_DSY_USER_DISTRICT
  BEFORE INSERT
  ON DSY_USER_DISTRICT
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

CREATE TRIGGER TU_DSY_USER_DISTRICT
  BEFORE UPDATE
  ON DSY_USER_DISTRICT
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



CREATE TABLE DSY_USER_REGION(
  USER_REGION_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  REGION_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_USER_REGION_1 ON DSY_USER_REGION (USER_REGION_ID)
/

CREATE INDEX IDX_DSY_USER_REGION_1 ON DSY_USER_REGION (USER_ID)
/

CREATE INDEX IDX_DSY_USER_REGION_2 ON DSY_USER_REGION (REGION_ID)
/

ALTER TABLE DSY_USER_REGION ADD CONSTRAINT PK_DSY_USER_REGION PRIMARY KEY (USER_REGION_ID)
   USING INDEX UIDX_DSY_USER_REGION_1
/

ALTER TABLE DSY_USER_REGION ADD CONSTRAINT AK_DSY_USER_REGION_1 UNIQUE (USER_ID,REGION_ID)
/

CREATE TRIGGER TI_DSY_USER_REGION
  BEFORE INSERT
  ON DSY_USER_REGION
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

CREATE TRIGGER TU_DSY_USER_REGION
  BEFORE UPDATE
  ON DSY_USER_REGION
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



ALTER TABLE DSC_PRIZE_DEFINITION DROP CONSTRAINT CHECK_DSC_PRIZE_DEFINITION_2
/

ALTER TABLE DSC_PRIZE_DEFINITION DROP CONSTRAINT PRIZE_REF_DEADLINE_TYPE_CHECK
/

update DSC_PRIZE_DEFINITION
set PRIZE_REFUSAL_DEADLINE_TYPE = case when PRIZE_REFUSAL_DEADLINE_TYPE = 'M' then 'H' else PRIZE_REFUSAL_DEADLINE_TYPE end;  

commit;


ALTER TABLE DSC_PRIZE_DEFINITION ADD CONSTRAINT PRIZE_REF_DEADLINE_TYPE_CHECK CHECK (PRIZE_REFUSAL_DEADLINE_TYPE in ('N', 'H', 'D', 'A'))
/

ALTER TABLE DSC_PRIZE_DEFINITION ADD CONSTRAINT CHECK_DSC_PRIZE_DEFINITION_2 CHECK ((PRIZE_REFUSAL_DEADLINE_TYPE = 'N' and REFUSAL_DEADLINE is null and REFUSAL_DECISION_PERIOD is null) or
(PRIZE_REFUSAL_DEADLINE_TYPE = 'A' and REFUSAL_DEADLINE is not null and REFUSAL_DECISION_PERIOD is null) or
(PRIZE_REFUSAL_DEADLINE_TYPE in ('H', 'D') and REFUSAL_DEADLINE is null and REFUSAL_DECISION_PERIOD is not null))
/



ALTER TABLE DSC_TROPHY_STEP ADD CONSTRAINT REL_DSC_TROPHY_STEP_2 FOREIGN KEY (TROPHY_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSY_USER_DISTRICT ADD CONSTRAINT REL_DSY_USER_DISTRICT_1 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DSY_USER_DISTRICT ADD CONSTRAINT REL_DSY_USER_DISTRICT_2 FOREIGN KEY (DISTRICT_ID) REFERENCES DSY_DISTRICT (DISTRICT_ID)
/
ALTER TABLE DSY_USER_REGION ADD CONSTRAINT REL_DSY_USER_REGION_1 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DSY_USER_REGION ADD CONSTRAINT REL_DSY_USER_REGION_2 FOREIGN KEY (REGION_ID) REFERENCES DSY_REGION (REGION_ID)
/
