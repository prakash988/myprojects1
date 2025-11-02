/*
  Alter objects

  (c) 2015 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DSC_COMPETITION ADD (
  MASTER_COMPETITION_ID Number(38,0)
)
/


CREATE TABLE ESY_SALESMAN(
  PORTAL_USER_ID Number(38,0) NOT NULL,
  SEAT_NUMBER NVarchar2(30) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_ESY_SALESMAN_1 ON ESY_SALESMAN (PORTAL_USER_ID)
/

CREATE UNIQUE INDEX UIDX_ESY_SALESMAN_2 ON ESY_SALESMAN (SEAT_NUMBER)
/

ALTER TABLE ESY_SALESMAN ADD CONSTRAINT PK_ESY_SALESMAN PRIMARY KEY (PORTAL_USER_ID)
   USING INDEX UIDX_ESY_SALESMAN_1
/

ALTER TABLE ESY_SALESMAN ADD CONSTRAINT AK_ESY_SALESMAN_1 UNIQUE (SEAT_NUMBER)
   USING INDEX UIDX_ESY_SALESMAN_2
/

CREATE TRIGGER TI_ESY_SALESMAN
  BEFORE INSERT
  ON ESY_SALESMAN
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

CREATE TRIGGER TU_ESY_SALESMAN
  BEFORE UPDATE
  ON ESY_SALESMAN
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


CREATE VIEW V_ESR_DWH_SALESMAN
  (PORTAL_USER_ID,
SEAT_NUMBER)
 AS
  select
  s.PORTAL_USER_ID as PORTAL_USER_ID,
  s.SEAT_NUMBER as SEAT_NUMBER 
from ESY_SALESMAN s
/


CREATE INDEX IDX_DSC_COMPETITION_1 ON DSC_COMPETITION (MASTER_COMPETITION_ID) 
/
ALTER TABLE DSC_COMPETITION ADD CONSTRAINT REL_DSC_COMPETITION_1 FOREIGN KEY (MASTER_COMPETITION_ID) REFERENCES DSC_COMPETITION (COMPETITION_ID)
/


