/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_LCA_CAR_MODEL
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_LCU_CUSTOMER_CATEGORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


ALTER TABLE  DSC_PRESALE_REGISTRATION RENAME COLUMN CAR_MODEL_EQUIPMENT_NAME TO CAR_EQUIPMENT_LINE_NAME
/


CREATE TABLE LCA_CAR_MODEL(
  CAR_MODEL_ID Number(38,0) NOT NULL,
  CAR_MODEL_CODE Varchar2(30 ) NOT NULL,
  CAR_MODEL_NAME NVarchar2(100) NOT NULL,
  CAR_EQUIPMENT_LINE_NAME NVarchar2(100),
  CAR_ENGINE_NAME NVarchar2(100),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_LCA_CAR_MODEL_1 ON LCA_CAR_MODEL (CAR_MODEL_ID)
/

CREATE UNIQUE INDEX UIDX_LCA_CAR_MODEL_2 ON LCA_CAR_MODEL (CAR_MODEL_CODE)
/

ALTER TABLE LCA_CAR_MODEL ADD CONSTRAINT PK_LCA_CAR_MODEL PRIMARY KEY (CAR_MODEL_ID)
   USING INDEX UIDX_LCA_CAR_MODEL_1
/

ALTER TABLE LCA_CAR_MODEL ADD CONSTRAINT AK_LCA_CAR_MODEL_1 UNIQUE (CAR_MODEL_CODE)
   USING INDEX UIDX_LCA_CAR_MODEL_2
/

CREATE TRIGGER TI_LCA_CAR_MODEL
  BEFORE INSERT
  ON LCA_CAR_MODEL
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

CREATE TRIGGER TU_LCA_CAR_MODEL
  BEFORE UPDATE
  ON LCA_CAR_MODEL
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



CREATE TABLE LCU_CUSTOMER_CATEGORY(
  CUSTOMER_CATEGORY_ID Number(38,0) NOT NULL,
  CUSTOMER_CATEGORY_CODE Varchar2(30 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_LCU_CUSTOMER_CATEGORY_1 ON LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_ID)
/

CREATE UNIQUE INDEX UIDX_LCU_CUSTOMER_CATEGORY_2 ON LCU_CUSTOMER_CATEGORY (CUSTOMER_CATEGORY_CODE)
/

ALTER TABLE LCU_CUSTOMER_CATEGORY ADD CONSTRAINT PK_LCU_CUSTOMER_CATEGORY PRIMARY KEY (CUSTOMER_CATEGORY_ID)
   USING INDEX UIDX_LCU_CUSTOMER_CATEGORY_1
/

ALTER TABLE LCU_CUSTOMER_CATEGORY ADD CONSTRAINT AK_LCU_CUSTOMER_CATEGORY_1 UNIQUE (CUSTOMER_CATEGORY_CODE)
   USING INDEX UIDX_LCU_CUSTOMER_CATEGORY_2
/

CREATE TRIGGER TI_LCU_CUSTOMER_CATEGORY
  BEFORE INSERT
  ON LCU_CUSTOMER_CATEGORY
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

CREATE TRIGGER TU_LCU_CUSTOMER_CATEGORY
  BEFORE UPDATE
  ON LCU_CUSTOMER_CATEGORY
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



