/*
  Alter objects

  (c) 2024 Baader Computer, Simon Kohout
*/




CREATE TABLE DSC_SPINNING_WHEEL_PERIOD(
  LOTTERY_PERIOD_ID Number(38,0) NOT NULL,
  SPINNING_WHEEL_PERIOD_STATE Char(1 ) NOT NULL
        CONSTRAINT SW_PERIOD_STATE_CHECK CHECK (SPINNING_WHEEL_PERIOD_STATE in ('I', 'R', 'P')),
  SPINNING_WHEEL_THEME Char(1 ) NOT NULL
        CONSTRAINT SW_THEME_CHECK CHECK (SPINNING_WHEEL_THEME in ('S','C')),
  COINS_PER_ATTEMPT Integer NOT NULL,
  EXTRA_COINS_PER_EXTRA_ATTEMPT Integer NOT NULL,
  MINIMAL_COINS_FOR_WIN Integer NOT NULL,
  MINIMAL_NO_WINNING_DRAWS Integer NOT NULL,
  MAXIMAL_DRAWS_PER_DAY Integer,
  MAXIMAL_WON_PRIZES Integer,
  TOP_LINE NVarchar2(100),
  TITLE NVarchar2(100),
  SUBTITLE NVarchar2(100),
  DESCRIPTION NVarchar2(2000),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SW_PERIOD_1 ON DSC_SPINNING_WHEEL_PERIOD (LOTTERY_PERIOD_ID)
/

CREATE TRIGGER TI_DSC_SPINNING_WHEEL_PERIOD
  BEFORE INSERT
  ON DSC_SPINNING_WHEEL_PERIOD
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

CREATE TRIGGER TU_DSC_SPINNING_WHEEL_PERIOD
  BEFORE UPDATE
  ON DSC_SPINNING_WHEEL_PERIOD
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

ALTER TABLE DSC_SPINNING_WHEEL_PERIOD ADD CONSTRAINT REL_DSC_SW_PERIOD_1 FOREIGN KEY (LOTTERY_PERIOD_ID) REFERENCES DSC_LOTTERY_PERIOD (LOTTERY_PERIOD_ID)
/

ALTER TABLE DSC_LOTTERY ADD CONSTRAINT CHECK_LOTTERY_TYPE CHECK (LOTTERY_TYPE IN ('S', 'W'))
/
