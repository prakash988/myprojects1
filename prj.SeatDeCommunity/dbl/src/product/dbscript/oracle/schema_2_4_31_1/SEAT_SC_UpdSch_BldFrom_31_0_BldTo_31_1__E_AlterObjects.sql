/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DSC_TROPHY ADD TROPHY_TYPE_NEW Char(1 ) NULL
/

update DSC_TROPHY
set TROPHY_TYPE_NEW = TROPHY_TYPE; 

commit;


ALTER TABLE DSC_TROPHY DROP (TROPHY_TYPE)
/
ALTER TABLE DSC_TROPHY RENAME COLUMN TROPHY_TYPE_NEW TO TROPHY_TYPE
/
ALTER TABLE DSC_TROPHY MODIFY (TROPHY_TYPE CONSTRAINT TROPHY_TYPE_CHECK CHECK (TROPHY_TYPE in ('C', 'M', 'U', '0', 'I')))
/
ALTER TABLE DSC_TROPHY MODIFY (TROPHY_TYPE NOT NULL)
/



ALTER TABLE DSC_TROPHY_CONDITION rename column TROPHY_CONDITION_TYPE to TROPHY_CONDITION_TYPE_2
/

ALTER TABLE DSC_TROPHY_CONDITION ADD (TROPHY_CONDITION_TYPE Char(2 ) 
        CONSTRAINT TROPHY_CONDITION_TYPE_CHECK CHECK (TROPHY_CONDITION_TYPE in ('CL', 'CM', 'EL', 'PR', 'CC', 'DD', 'RT', 'IP')))
/

update DSC_TROPHY_CONDITION
set TROPHY_CONDITION_TYPE = TROPHY_CONDITION_TYPE_2
/

commit;
/

ALTER TABLE DSC_TROPHY_CONDITION MODIFY TROPHY_CONDITION_TYPE Char(2 ) NOT NULL
/


ALTER TABLE DSC_TROPHY_CONDITION DROP COLUMN TROPHY_CONDITION_TYPE_2
/



CREATE TABLE DSC_INCREMENT_TROPHY(
  TROPHY_ID Number(38,0) NOT NULL,
  INCREMENT_VALUE Number(10,0) NOT NULL,
  INCREMENT_POINTS Number(1,0) NOT NULL,
  INCREMENT_LOTTERY_TICKETS Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_INCREMENT_TROPHY_1 ON DSC_INCREMENT_TROPHY (TROPHY_ID)
/

ALTER TABLE DSC_INCREMENT_TROPHY ADD CONSTRAINT PK_DSC_INCREMENT_TROPHY PRIMARY KEY (TROPHY_ID)
   USING INDEX UIDX_DSC_INCREMENT_TROPHY_1
/

CREATE TRIGGER TI_DSC_INCREMENT_TROPHY
  BEFORE INSERT
  ON DSC_INCREMENT_TROPHY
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

CREATE TRIGGER TU_DSC_INCREMENT_TROPHY
  BEFORE UPDATE
  ON DSC_INCREMENT_TROPHY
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

ALTER TABLE DSC_INCREMENT_TROPHY ADD CONSTRAINT REL_DSC_INCREMENT_TROPHY_1 FOREIGN KEY (TROPHY_ID) REFERENCES DSC_TROPHY (TROPHY_ID)
/