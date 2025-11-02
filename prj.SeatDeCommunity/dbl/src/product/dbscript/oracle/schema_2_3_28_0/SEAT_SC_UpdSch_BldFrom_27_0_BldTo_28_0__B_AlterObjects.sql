/*
  Alter objects

  (c) 2014 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DSC_TROPHY_CONDITION rename column TROPHY_CONDITION_TYPE to TROPHY_CONDITION_TYPE_2
/

ALTER TABLE DSC_TROPHY_CONDITION ADD (TROPHY_CONDITION_TYPE Char(2 ) 
        CHECK (TROPHY_CONDITION_TYPE in ('CL', 'CM', 'EL', 'PR', 'CC', 'DD')))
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


ALTER TABLE DSC_SALE_REGISTRATION ADD (CAR_PR_CODES Varchar2(500 ))
/


CREATE SEQUENCE S_DSC_LOTTERY_DRAW_STRATEGY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_LOTTERY_DRAW_STRATEGY(
  LOTTERY_DRAW_STRATEGY_ID Number(38,0) NOT NULL,
  LOTTERY_ID Number(38,0) NOT NULL,
  SALESMAN_ID Number(38,0) NOT NULL,
  LOTTERY_DRAW_STRATEGY_CODE Varchar2(30 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_LOTTERY_DS_1 ON DSC_LOTTERY_DRAW_STRATEGY (LOTTERY_DRAW_STRATEGY_ID)
/

ALTER TABLE DSC_LOTTERY_DRAW_STRATEGY ADD CONSTRAINT PK_DSC_LOTTERY_DRAW_STRATEGY PRIMARY KEY (LOTTERY_DRAW_STRATEGY_ID)
   USING INDEX UIDX_DSC_LOTTERY_DS_1
/

ALTER TABLE DSC_LOTTERY_DRAW_STRATEGY ADD CONSTRAINT AK_DSC_LOTTERY_DRAW_STRATEGY_1 UNIQUE (LOTTERY_ID,SALESMAN_ID)
/

CREATE TRIGGER TI_DSC_LOTTERY_DRAW_STRATEGY
  BEFORE INSERT
  ON DSC_LOTTERY_DRAW_STRATEGY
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

CREATE TRIGGER TU_DSC_LOTTERY_DRAW_STRATEGY
  BEFORE UPDATE
  ON DSC_LOTTERY_DRAW_STRATEGY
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


CREATE INDEX IDX_DSC_LOTTERY_DS_1 ON DSC_LOTTERY_DRAW_STRATEGY (LOTTERY_ID) 
/
ALTER TABLE DSC_LOTTERY_DRAW_STRATEGY ADD CONSTRAINT REL_DSC_LOTTERY_DS_1 FOREIGN KEY (LOTTERY_ID) REFERENCES DSC_LOTTERY (LOTTERY_ID)
/
CREATE INDEX IDX_DSC_LOTTERY_DS_2 ON DSC_LOTTERY_DRAW_STRATEGY (SALESMAN_ID) 
/
ALTER TABLE DSC_LOTTERY_DRAW_STRATEGY ADD CONSTRAINT REL_DSC_LOTTERY_DS_2 FOREIGN KEY (SALESMAN_ID) REFERENCES DSY_SALESMAN (SALESMAN_ID)
/