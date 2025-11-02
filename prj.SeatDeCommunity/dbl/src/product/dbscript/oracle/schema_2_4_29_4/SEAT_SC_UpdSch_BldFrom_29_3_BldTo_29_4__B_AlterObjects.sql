/*
  Alter objects

  (c) 2014 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DSC_DUEL_RACE_EVALUATION ADD (
  UPE Number(10,2)
)
/


CREATE SEQUENCE S_DSC_DUEL_MATCH_EVALUATION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_DUEL_MATCH_EVALUATION(
  DUEL_MATCH_EVALUATION_ID Number(38,0) NOT NULL,
  DUEL_SE_GROUP_ID Number(38,0) NOT NULL,
  DUEL_MATCH_ID Number(38,0) NOT NULL,
  SALESMAN_ID Number(38,0) NOT NULL,
  POINTS Number(10,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_ME_1 ON DSC_DUEL_MATCH_EVALUATION (DUEL_MATCH_EVALUATION_ID)
/

ALTER TABLE DSC_DUEL_MATCH_EVALUATION ADD CONSTRAINT PK_DSC_DUEL_MATCH_EVALUATION PRIMARY KEY (DUEL_MATCH_EVALUATION_ID)
   USING INDEX UIDX_DSC_DUEL_ME_1
/

ALTER TABLE DSC_DUEL_MATCH_EVALUATION ADD CONSTRAINT AK_DSC_DUEL_MATCH_EVALUATION_1 UNIQUE (DUEL_SE_GROUP_ID,DUEL_MATCH_ID,SALESMAN_ID)
/

CREATE TRIGGER TI_DSC_DUEL_MATCH_EVALUATION
  BEFORE INSERT
  ON DSC_DUEL_MATCH_EVALUATION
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

CREATE TRIGGER TU_DSC_DUEL_MATCH_EVALUATION
  BEFORE UPDATE
  ON DSC_DUEL_MATCH_EVALUATION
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



CREATE INDEX IDX_DSC_DUEL_ME_1 ON DSC_DUEL_MATCH_EVALUATION (DUEL_SE_GROUP_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_EVALUATION ADD CONSTRAINT REL_DSC_DUEL_ME_1 FOREIGN KEY (DUEL_SE_GROUP_ID) REFERENCES DSC_DUEL_SE_GROUP (DUEL_SE_GROUP_ID)
/
CREATE INDEX IDX_DSC_DUEL_ME_2 ON DSC_DUEL_MATCH_EVALUATION (DUEL_MATCH_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_EVALUATION ADD CONSTRAINT REL_DSC_DUEL_ME_2 FOREIGN KEY (DUEL_MATCH_ID) REFERENCES DSC_DUEL_MATCH (DUEL_MATCH_ID)
/
CREATE INDEX IDX_DSC_DUEL_ME_3 ON DSC_DUEL_MATCH_EVALUATION (SALESMAN_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_EVALUATION ADD CONSTRAINT REL_DSC_DUEL_ME_3 FOREIGN KEY (SALESMAN_ID) REFERENCES DSY_SALESMAN (SALESMAN_ID)
/