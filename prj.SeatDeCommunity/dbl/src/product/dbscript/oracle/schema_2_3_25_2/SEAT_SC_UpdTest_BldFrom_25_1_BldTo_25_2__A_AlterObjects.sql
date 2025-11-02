/*
  This script generates new database objects

  (c) 2013 Baader Computer, Roman Kunovsky
*/

DROP TABLE TSC_DEALER_KPI
/

DROP SEQUENCE S_TSC_DEALER_KPI
/

CREATE SEQUENCE "S_TSY_DEALER_KPI"
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE TABLE TSY_DEALER_KPI(
  DEALER_KPI_ID Number(38,0) NOT NULL,
  DEALER_NUMBER NVarchar2(10) NOT NULL,
  DEALER_KPI_TYPE Varchar2(10 ) NOT NULL
        CONSTRAINT DEALER_KPI_TYPE_CHECK CHECK (DEALER_KPI_TYPE in ('CSA', 'TDO', 'CSIAS')),
  WAVE_START_DATE Date NOT NULL,
  WAVE_END_DATE Date NOT NULL,
  WAVE_MONTH Date,
  WAVE_QUARTER Date,
  WAVE_DESCRIPTION NVarchar2(50) NOT NULL,
  RESULT_INPUT_DATE Date,
  RESPONDENT_COUNT Number(10,0),
  REFERENCE_VALUE Number(10,2) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

-- Create indexes for table TSY_DEALER_KPI

CREATE UNIQUE INDEX "UIDX_TSY_DEALER_KPI_1" ON "TSY_DEALER_KPI" ("DEALER_KPI_ID")
/

-- Add keys for table TSY_DEALER_KPI

ALTER TABLE "TSY_DEALER_KPI" ADD CONSTRAINT "PK_TSY_DEALER_KPI" PRIMARY KEY ("DEALER_KPI_ID")
   USING INDEX "UIDX_TSY_DEALER_KPI_1"
/

-- Create triggers for table TSY_DEALER_KPI

CREATE TRIGGER "TI_TSY_DEALER_KPI"
  BEFORE INSERT
  ON "TSY_DEALER_KPI"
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

CREATE TRIGGER "TU_TSY_DEALER_KPI"
  BEFORE UPDATE
  ON "TSY_DEALER_KPI"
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




CREATE OR REPLACE VIEW V_ESR_DWH_DEALER_KPI
  (DEALER_NUMBER,
DEALER_KPI_TYPE,
WAVE_START_DATE,
WAVE_END_DATE,
WAVE_MONTH,
WAVE_QUARTER,
WAVE_DESCRIPTION,
RESULT_INPUT_DATE,
RESPONDENT_COUNT,
REFERENCE_VALUE)

 AS
  select
  DEALER_NUMBER,
  DEALER_KPI_TYPE,
  WAVE_START_DATE,
  WAVE_END_DATE,
  WAVE_MONTH,
  WAVE_QUARTER,
  WAVE_DESCRIPTION,
  RESULT_INPUT_DATE,
  RESPONDENT_COUNT,
  REFERENCE_VALUE
from TSY_DEALER_KPI  
/

