/*
  Alter objects

  (c) 2017 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DSC_LP_PARAM_VALUE DROP CONSTRAINT REL_DSC_LP_PARAM_VALUE_2
/

ALTER TABLE DSC_LP_PARAM_VALUE DROP CONSTRAINT REL_DSC_LP_PARAM_VALUE_1
/

DROP INDEX IDX_DSC_LP_PARAM_VALUE_2
/

DROP INDEX IDX_DSC_LP_PARAM_VALUE_1
/

ALTER TABLE DSC_LP_PARAM_VALUE DROP CONSTRAINT AK_DSC_LP_PARAM_VALUE_1
/


DROP TABLE DSC_LP_PARAM_VALUE
/




CREATE TABLE DSC_LP_PARAM_VALUE(
  LOTTERY_PRIZE_PARAM_VALUE_ID Number(38,0) NOT NULL,
  LOTTERY_DRAW_ID Number(38,0) NOT NULL,
  LOTTERY_PRIZE_PARAM_DEF_ID Number(38,0) NOT NULL,
  VALUE Varchar2(200 ),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_LP_PARAM_VALUE_1 ON DSC_LP_PARAM_VALUE (LOTTERY_PRIZE_PARAM_VALUE_ID)
/

CREATE INDEX IDX_DSC_LP_PARAM_VALUE_1 ON DSC_LP_PARAM_VALUE (LOTTERY_DRAW_ID)
/

CREATE INDEX IDX_DSC_LP_PARAM_VALUE_2 ON DSC_LP_PARAM_VALUE (LOTTERY_PRIZE_PARAM_DEF_ID)
/

ALTER TABLE DSC_LP_PARAM_VALUE ADD CONSTRAINT PK_DSC_LP_PARAM_VALUE PRIMARY KEY (LOTTERY_PRIZE_PARAM_VALUE_ID)
   USING INDEX UIDX_DSC_LP_PARAM_VALUE_1
/

ALTER TABLE DSC_LP_PARAM_VALUE ADD CONSTRAINT AK_DSC_LP_PARAM_VALUE_1 UNIQUE (LOTTERY_DRAW_ID,LOTTERY_PRIZE_PARAM_DEF_ID)
/

CREATE TRIGGER TI_DSC_LP_PARAM_VALUE
  BEFORE INSERT
  ON DSC_LP_PARAM_VALUE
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

CREATE TRIGGER TU_DSC_LP_PARAM_VALUE
  BEFORE UPDATE
  ON DSC_LP_PARAM_VALUE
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


ALTER TABLE DSC_LP_PARAM_VALUE ADD CONSTRAINT REL_DSC_LP_PARAM_VALUE_1 FOREIGN KEY (LOTTERY_DRAW_ID) REFERENCES DSC_LOTTERY_DRAW (LOTTERY_DRAW_ID)
/
ALTER TABLE DSC_LP_PARAM_VALUE ADD CONSTRAINT REL_DSC_LP_PARAM_VALUE_2 FOREIGN KEY (LOTTERY_PRIZE_PARAM_DEF_ID) REFERENCES DSC_LOTTERY_PRIZE_PARAM_DEF (LOTTERY_PRIZE_PARAM_DEF_ID)
/
