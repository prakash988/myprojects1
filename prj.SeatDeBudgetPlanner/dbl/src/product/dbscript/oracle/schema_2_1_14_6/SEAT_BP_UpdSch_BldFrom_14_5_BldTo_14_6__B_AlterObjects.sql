/*
  Alter objects

  (c) 2023 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_DPA_PA_ANALYSIS_ITEM
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DPA_PA_ANALYSIS_ITEM(
  PA_ANALYSIS_ITEM_ID Number(38,0) NOT NULL,
  PROMOTE_ACTION_SECTION_ID Number(38,0) NOT NULL,
  VALUE_LEVEL_ID Number(38,0) NOT NULL,
  MONTH Char(2 ) NOT NULL
        CHECK (MONTH in ('01', '02', '03', '04', '05', '06', '07', 
'08', '09', '10', '11', '12')),
  PLANNED_UNITS Number(25,5),
  FORECAST_UNITS Number(25,5),
  ACTUAL_UNITS Number(25,5),
  PLANNED_UPE Number(25,5),
  FORECAST_UPE Number(25,5),
  ACTUAL_UPE Number(25,5),
  PLANNED_AMOUNT_PER_UNIT Number(25,5),
  FORECAST_AMOUNT_PER_UNIT Number(25,5),
  ACTUAL_AMOUNT_PER_UNIT Number(25,5),
  PLANNED_AMOUNT Number(25,5),
  FORECAST_AMOUNT Number(25,5),
  ACTUAL_AMOUNT Number(25,5),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DPA_PA_ANALYSIS_ITEM_1 ON DPA_PA_ANALYSIS_ITEM (PA_ANALYSIS_ITEM_ID)
/

CREATE INDEX IDX_DPA_PA_ANALYSIS_ITEM_1 ON DPA_PA_ANALYSIS_ITEM (PROMOTE_ACTION_SECTION_ID)
/

CREATE INDEX IDX_DPA_PA_ANALYSIS_ITEM_2 ON DPA_PA_ANALYSIS_ITEM (VALUE_LEVEL_ID)
/

ALTER TABLE DPA_PA_ANALYSIS_ITEM ADD CONSTRAINT PK_DPA_PA_ANALYSIS_ITEM PRIMARY KEY (PA_ANALYSIS_ITEM_ID)
   USING INDEX UIDX_DPA_PA_ANALYSIS_ITEM_1
/

ALTER TABLE DPA_PA_ANALYSIS_ITEM ADD CONSTRAINT AK_DPL_PA_ANALYSIS_ITEM_1 UNIQUE (PROMOTE_ACTION_SECTION_ID,VALUE_LEVEL_ID,MONTH)
/

CREATE TRIGGER TI_DPA_PA_ANALYSIS_ITEM
  BEFORE INSERT
  ON DPA_PA_ANALYSIS_ITEM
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

CREATE TRIGGER TU_DPA_PA_ANALYSIS_ITEM
  BEFORE UPDATE
  ON DPA_PA_ANALYSIS_ITEM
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

ALTER TABLE DPA_PA_ANALYSIS_ITEM ADD CONSTRAINT REL_DPA_PA_ANALYSIS_ITEM_1 FOREIGN KEY (PROMOTE_ACTION_SECTION_ID) REFERENCES DPA_PROMOTE_ACTION_SECTION (PROMOTE_ACTION_SECTION_ID)
/
ALTER TABLE DPA_PA_ANALYSIS_ITEM ADD CONSTRAINT REL_DPA_PA_ANALYSIS_ITEM_2 FOREIGN KEY (VALUE_LEVEL_ID) REFERENCES LPL_VALUE_LEVEL (VALUE_LEVEL_ID)
/
