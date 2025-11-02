/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/

delete from LCU_CUSTOMER_CATEGORY;
commit;

ALTER TABLE LCU_CUSTOMER_CATEGORY DROP CONSTRAINT AK_LCU_CUSTOMER_CATEGORY_1
/

DROP INDEX UIDX_LCU_CUSTOMER_CATEGORY_2
/

ALTER TABLE LCU_CUSTOMER_CATEGORY ADD SALESMAN_TYPE Char(1 ) NOT NULL
        CONSTRAINT SALESMAN_TYPE_CHECK_5 CHECK (SALESMAN_TYPE in ('R', 'W', 'U'))
/

CREATE UNIQUE INDEX UIDX_LCU_CUSTOMER_CATEGORY_2 ON LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_CODE,SALESMAN_TYPE)
/

ALTER TABLE LCU_CUSTOMER_CATEGORY ADD CONSTRAINT AK_LCU_CUSTOMER_CATEGORY_1 UNIQUE (CUSTOMER_CATEGORY_CODE,SALESMAN_TYPE)
   USING INDEX UIDX_LCU_CUSTOMER_CATEGORY_2
/




CREATE SEQUENCE S_ESC_UNASSIGNED_DESY_CAR
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE ESC_UNASSIGNED_DESY_CAR(
  UNASSIGNED_DESY_CAR_ID Number(38,0) NOT NULL,
  COMMISSION_NUMBER Varchar2(6 ) NOT NULL,
  COMMISSION_YEAR Number(4,0) NOT NULL,
  SALESMAN_NUMBER NVarchar2(30) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_ESC_UNASSIGNED_DESY_CAR_1 ON ESC_UNASSIGNED_DESY_CAR (UNASSIGNED_DESY_CAR_ID)
/

CREATE UNIQUE INDEX UIDX_ESC_UNASSIGNED_DESY_CAR_2 ON ESC_UNASSIGNED_DESY_CAR (COMMISSION_NUMBER,COMMISSION_YEAR,SALESMAN_NUMBER)
/

ALTER TABLE ESC_UNASSIGNED_DESY_CAR ADD CONSTRAINT PK_ESC_UNASSIGNED_DESY_CAR PRIMARY KEY (UNASSIGNED_DESY_CAR_ID)
   USING INDEX UIDX_ESC_UNASSIGNED_DESY_CAR_1
/

ALTER TABLE ESC_UNASSIGNED_DESY_CAR ADD CONSTRAINT AK_ESC_UNASSIGNED_DESY_CAR UNIQUE (COMMISSION_NUMBER,COMMISSION_YEAR,SALESMAN_NUMBER)
   USING INDEX UIDX_ESC_UNASSIGNED_DESY_CAR_2
/

CREATE TRIGGER TI_ESC_UNASSIGNED_DESY_CAR
  BEFORE INSERT
  ON ESC_UNASSIGNED_DESY_CAR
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

CREATE TRIGGER TU_ESC_UNASSIGNED_DESY_CAR
  BEFORE UPDATE
  ON ESC_UNASSIGNED_DESY_CAR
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