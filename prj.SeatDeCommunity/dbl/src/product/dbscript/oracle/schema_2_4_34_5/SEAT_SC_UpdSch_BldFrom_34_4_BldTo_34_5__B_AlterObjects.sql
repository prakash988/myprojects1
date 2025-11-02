/*
  Alter objects

  (c) 2018 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_DSC_USER_AGREEMENT
 INCREMENT BY 1
 START WITH 1
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

declare
  nextId int;

begin
  select S_DSC_SALESMAN_AGREEMENT.nextval into nextId from dual;
  execute immediate 'alter sequence S_DSC_USER_AGREEMENT increment by '|| nextId;
  select S_DSC_USER_AGREEMENT.nextval into nextId from dual;
  execute immediate 'alter sequence S_DSC_USER_AGREEMENT increment by 1';
end;
/

select S_DSC_USER_AGREEMENT.nextval from dual;


DROP SEQUENCE S_DSC_SALESMAN_AGREEMENT
/





ALTER TABLE DSC_SALESMAN_AGREEMENT DROP CONSTRAINT REL_DSC_SALESMAN_AGREEMENT_2
/

ALTER TABLE DSC_SALESMAN_AGREEMENT DROP CONSTRAINT REL_DSC_SALESMAN_AGREEMENT_1
/

DROP TRIGGER TU_DSC_SALESMAN_AGREEMENT
/

DROP TRIGGER TI_DSC_SALESMAN_AGREEMENT
/

DROP INDEX IDX_DSC_SALESMAN_AGREEMENT_2
/

DROP INDEX IDX_DSC_SALESMAN_AGREEMENT_1
/

ALTER TABLE DSC_SALESMAN_AGREEMENT DROP CONSTRAINT PK_DSC_SALESMAN_AGREEMENT
/

DROP INDEX UIDX_DSC_SALESMAN_AGREEMENT_1
/

ALTER TABLE DSC_SALESMAN_AGREEMENT DROP CONSTRAINT AK_DSC_SALESMAN_AGREEMENT_1
/

ALTER TABLE DSC_SALESMAN_AGREEMENT RENAME TO DSC_USER_AGREEMENT
/

ALTER TABLE DSC_USER_AGREEMENT RENAME COLUMN SALESMAN_AGREEMENT_ID TO USER_AGREEMENT_ID
/

ALTER TABLE DSC_USER_AGREEMENT RENAME COLUMN SALESMAN_ID TO USER_ID
/

CREATE UNIQUE INDEX UIDX_DSC_USER_AGREEMENT_1 ON DSC_USER_AGREEMENT (USER_AGREEMENT_ID)
/

CREATE INDEX IDX_DSC_USER_AGREEMENT_2 ON DSC_USER_AGREEMENT (AGREEMENT_ID)
/

CREATE INDEX IDX_DSC_USER_AGREEMENT_1 ON DSC_USER_AGREEMENT (USER_ID)
/

ALTER TABLE DSC_USER_AGREEMENT ADD CONSTRAINT PK_DSC_USER_AGREEMENT PRIMARY KEY (USER_AGREEMENT_ID)
   USING INDEX UIDX_DSC_USER_AGREEMENT_1
/

ALTER TABLE DSC_USER_AGREEMENT ADD CONSTRAINT AK_DSC_USER_AGREEMENT_1 UNIQUE (USER_ID,AGREEMENT_ID)
/

CREATE TRIGGER TI_DSC_USER_AGREEMENT
  BEFORE INSERT
  ON DSC_USER_AGREEMENT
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

CREATE TRIGGER TU_DSC_USER_AGREEMENT
  BEFORE UPDATE
  ON DSC_USER_AGREEMENT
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


ALTER TABLE DSC_USER_AGREEMENT ADD CONSTRAINT REL_DSC_USER_AGREEMENT_2 FOREIGN KEY (AGREEMENT_ID) REFERENCES LSC_AGREEMENT (AGREEMENT_ID)
/
ALTER TABLE DSC_USER_AGREEMENT ADD CONSTRAINT REL_DSC_USER_AGREEMENT_1 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
