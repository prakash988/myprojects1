/*
  Alter objects

  (c) 2021 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_LCU_CCS_COMPATIBILITY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE LCU_CCS_COMPATIBILITY(
  CC_STRUCTURE_COMPATIBILITY_ID Number(38,0) NOT NULL,
  CC_STRUCTURE_ID Number(38,0) NOT NULL,
  COMPATIBLE_CC_STRUCTURE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_LCU_CCS_COMPATIBILITY_1 ON LCU_CCS_COMPATIBILITY (CC_STRUCTURE_COMPATIBILITY_ID)
/

CREATE INDEX IDX_LCU_CCS_COMPATIBILITY_1 ON LCU_CCS_COMPATIBILITY (CC_STRUCTURE_ID)
/

CREATE INDEX IDX_LCU_CCS_COMPATIBILITY_2 ON LCU_CCS_COMPATIBILITY (COMPATIBLE_CC_STRUCTURE_ID)
/

ALTER TABLE LCU_CCS_COMPATIBILITY ADD CONSTRAINT PK_LCU_CCS_COMPATIBILITY PRIMARY KEY (CC_STRUCTURE_COMPATIBILITY_ID)
   USING INDEX UIDX_LCU_CCS_COMPATIBILITY_1
/

ALTER TABLE LCU_CCS_COMPATIBILITY ADD CONSTRAINT AK_LCU_CCS_COMPATIBILITY_1 UNIQUE (CC_STRUCTURE_ID,COMPATIBLE_CC_STRUCTURE_ID)
/

CREATE TRIGGER TI_LCU_CCS_COMPATIBILITY
  BEFORE INSERT
  ON LCU_CCS_COMPATIBILITY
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

CREATE TRIGGER TU_LCU_CCS_COMPATIBILITY
  BEFORE UPDATE
  ON LCU_CCS_COMPATIBILITY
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


ALTER TABLE LCU_CCS_COMPATIBILITY ADD CONSTRAINT REL_LCU_CCS_COMPATIBILITY_1 FOREIGN KEY (CC_STRUCTURE_ID) REFERENCES LCU_CC_STRUCTURE (CC_STRUCTURE_ID)
/
ALTER TABLE LCU_CCS_COMPATIBILITY ADD CONSTRAINT REL_LCU_CCS_COMPATIBILITY_2 FOREIGN KEY (COMPATIBLE_CC_STRUCTURE_ID) REFERENCES LCU_CC_STRUCTURE (CC_STRUCTURE_ID)
/
