
/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_TSY_CAR_BONUS_APPLICATION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

CREATE TABLE TSY_CAR_BONUS_APPLICATION(
  CAR_BONUS_APPLICATION_ID Number(38,0) NOT NULL,
  APPLICATION_NUMBER Long,
  APPLICATION_STATE Char(1 )
        CONSTRAINT CHECK_CBA_STATE_2 CHECK (APPLICATION_STATE in ('N', 'B', 'E', 'A', 'L')),
  ACTION_CODE Varchar2(50 ),
  DEALER_NUMBER NVarchar2(10),
  COMMISSION_NUMBER Varchar2(6 ),
  COMMISSION_YEAR Number(4,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_TSY_CBA_1 ON TSY_CAR_BONUS_APPLICATION (CAR_BONUS_APPLICATION_ID)
/

ALTER TABLE TSY_CAR_BONUS_APPLICATION ADD CONSTRAINT PK_TSY_CBA PRIMARY KEY (CAR_BONUS_APPLICATION_ID)
   USING INDEX UIDX_TSY_CBA_1
/

CREATE TRIGGER TI_TSY_CAR_BONUS_APPLICATION
  BEFORE INSERT
  ON TSY_CAR_BONUS_APPLICATION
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

CREATE TRIGGER TU_TSY_CAR_BONUS_APPLICATION
  BEFORE UPDATE
  ON TSY_CAR_BONUS_APPLICATION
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

CREATE VIEW V_ESR_GS_CAR_BONUS_APPLICATION
  (APPLICATION_NUMBER, 
APPLICATION_STATE,
ACTION_CODE,
DEALER_NUMBER,
COMMISSION_NUMBER,
COMMISSION_YEAR)

 AS
  select
  cba.APPLICATION_NUMBER as APPLICATION_NUMBER, 
  cba.APPLICATION_STATE as APPLICATION_STATE,
  cba.ACTION_CODE as ACTION_CODE,
  cba.DEALER_NUMBER as DEALER_NUMBER,
  cba.COMMISSION_NUMBER as COMMISSION_NUMBER,
  cba.COMMISSION_YEAR as COMMISSION_YEAR
from TSY_CAR_BONUS_APPLICATION cba  
/
