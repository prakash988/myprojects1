/*
  This script generates new database objects

  (c) 2014 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_DSC_DEALER_PARTICIPATION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_DEALER_PARTICIPATION(
  DEALER_PARTICIPATION_ID Number(38,0) NOT NULL,
  COMPETITION_ID Number(38,0) NOT NULL,
  DEALER_ID Number(38,0) NOT NULL,
  CANCELED Number(1,0) NOT NULL,
  CANCEL_DESCRIPTION NClob,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DEALER_PARTICIP_1 ON DSC_DEALER_PARTICIPATION (DEALER_PARTICIPATION_ID)
/

ALTER TABLE DSC_DEALER_PARTICIPATION ADD CONSTRAINT PK_DSC_DEALER_PARTICIPATION PRIMARY KEY (DEALER_PARTICIPATION_ID)
/

ALTER TABLE DSC_DEALER_PARTICIPATION ADD CONSTRAINT AK_DSC_DEALER_PARTICIPATION_1 UNIQUE (COMPETITION_ID,DEALER_ID)
/

CREATE TRIGGER TI_DSC_DEALER_PARTICIPATION
  BEFORE INSERT
  ON DSC_DEALER_PARTICIPATION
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

CREATE TRIGGER TU_DSC_DEALER_PARTICIPATION
  BEFORE UPDATE
  ON DSC_DEALER_PARTICIPATION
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

CREATE INDEX IDX_DSC_DEALER_PARTICIP_1 ON DSC_DEALER_PARTICIPATION (COMPETITION_ID) 
/
ALTER TABLE DSC_DEALER_PARTICIPATION ADD CONSTRAINT REL_DSC_DEALER_PARTICIP_1 FOREIGN KEY (COMPETITION_ID) REFERENCES DSC_DEALER_COMPETITION (COMPETITION_ID)
/
CREATE INDEX IDX_DSC_DEALER_PARTICIP_2 ON DSC_DEALER_PARTICIPATION (DEALER_ID) 
/
ALTER TABLE DSC_DEALER_PARTICIPATION ADD CONSTRAINT REL_DSC_DEALER_PARTICIP_2 FOREIGN KEY (DEALER_ID) REFERENCES DSY_DEALER (DEALER_ID)
/