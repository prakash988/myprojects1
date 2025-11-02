/*
  Alter objects

  (c) 2015 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_DSC_DUEL_CHALLENGE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_CHLNG_PARTICIPANT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_DUEL_CHALLENGE(
  DUEL_CHALLENGE_ID Number(38,0) NOT NULL,
  DUEL_ID Number(38,0) NOT NULL,
  DUEL_MATCH_ID Number(38,0),
  DUEL_MATCH_GROUP_NUMBER Number(4,0) NOT NULL,
  DUEL_CHALLENGE_STATE Char(1 ) NOT NULL
        CONSTRAINT CHECK_DUEL_CHALLENGE_STATE CHECK (DUEL_CHALLENGE_STATE in ('I', 'C', 'R')),
  INIVITATION_DATE Date NOT NULL,
  CONFIRMATION_DATE Date,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0),
  CONSTRAINT CHECK_DSC_DUEL_CHALLANGE_1 CHECK (((DUEL_CHALLENGE_STATE = 'C') and (DUEL_MATCH_ID is not null)) or
((DUEL_CHALLENGE_STATE <> 'C') and (DUEL_MATCH_ID is null))),
  CONSTRAINT CHECK_DSC_DUEL_CHALLANGE_2 CHECK (((DUEL_CHALLENGE_STATE = 'I' and CONFIRMATION_DATE is null)) or
((DUEL_CHALLENGE_STATE <> 'I' and CONFIRMATION_DATE is not null)))
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_CHALLENGE_1 ON DSC_DUEL_CHALLENGE (DUEL_CHALLENGE_ID)
/

ALTER TABLE DSC_DUEL_CHALLENGE ADD CONSTRAINT PK_DSC_DUEL_CHALLENGE PRIMARY KEY (DUEL_CHALLENGE_ID)
   USING INDEX UIDX_DSC_DUEL_CHALLENGE_1
/

CREATE TRIGGER TI_DSC_DUEL_CHALLENGE
  BEFORE INSERT
  ON DSC_DUEL_CHALLENGE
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

CREATE TRIGGER TU_DSC_DUEL_CHALLENGE
  BEFORE UPDATE
  ON DSC_DUEL_CHALLENGE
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



CREATE TABLE DSC_DUEL_CHLNG_PARTICIPANT(
  DUEL_CHALLENGE_PARTICIPANT_ID Number(38,0) NOT NULL,
  DUEL_CHALLENGE_ID Number(38,0) NOT NULL,
  SALESMAN_ID Number(38,0) NOT NULL,
  CHALLENGER Number(1,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DC_PARTICIPANT_1 ON DSC_DUEL_CHLNG_PARTICIPANT (DUEL_CHALLENGE_PARTICIPANT_ID)
/

ALTER TABLE DSC_DUEL_CHLNG_PARTICIPANT ADD CONSTRAINT PK_DSC_DC_PARTICIPANT PRIMARY KEY (DUEL_CHALLENGE_PARTICIPANT_ID)
   USING INDEX UIDX_DSC_DC_PARTICIPANT_1
/

ALTER TABLE DSC_DUEL_CHLNG_PARTICIPANT ADD CONSTRAINT AK_DSC_DC_PARTICIPANT_1 UNIQUE (DUEL_CHALLENGE_ID,SALESMAN_ID)
/

ALTER TABLE DSC_DUEL_CHLNG_PARTICIPANT ADD CONSTRAINT AK_DSC_DC_PARTICIPANT_2 UNIQUE (DUEL_CHALLENGE_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DSC_DUEL_CHLNG_PARTICIPANT
  BEFORE INSERT
  ON DSC_DUEL_CHLNG_PARTICIPANT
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

CREATE TRIGGER TU_DSC_DUEL_CHLNG_PARTICIPANT
  BEFORE UPDATE
  ON DSC_DUEL_CHLNG_PARTICIPANT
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


ALTER TABLE DSC_DUEL_RACE MODIFY (DUEL_MATCH_GROUP_NUMBER NOT NULL)
/
CREATE INDEX IDX_DSC_DUEL_CHALLENGE_1 ON DSC_DUEL_CHALLENGE (DUEL_ID) 
/
ALTER TABLE DSC_DUEL_CHALLENGE ADD CONSTRAINT REL_DSC_DUEL_CHALLENGE_1 FOREIGN KEY (DUEL_ID) REFERENCES DSC_DUEL (DUEL_ID)
/
CREATE INDEX IDX_DSC_DUEL_CHALLENGE_2 ON DSC_DUEL_CHALLENGE (DUEL_MATCH_ID) 
/
ALTER TABLE DSC_DUEL_CHALLENGE ADD CONSTRAINT REL_DSC_DUEL_CHALLENGE_2 FOREIGN KEY (DUEL_MATCH_ID) REFERENCES DSC_DUEL_MATCH (DUEL_MATCH_ID)
/
CREATE INDEX IDX_DSC_DC_PARTICIPANT_1 ON DSC_DUEL_CHLNG_PARTICIPANT (DUEL_CHALLENGE_ID) 
/
ALTER TABLE DSC_DUEL_CHLNG_PARTICIPANT ADD CONSTRAINT REL_DSC_DC_PARTICIPANT_1 FOREIGN KEY (DUEL_CHALLENGE_ID) REFERENCES DSC_DUEL_CHALLENGE (DUEL_CHALLENGE_ID)
/
CREATE INDEX IDX_DSC_DC_PARTICIPANT_2 ON DSC_DUEL_CHLNG_PARTICIPANT (SALESMAN_ID) 
/
ALTER TABLE DSC_DUEL_CHLNG_PARTICIPANT ADD CONSTRAINT REL_DSC_DC_PARTICIPANT_2 FOREIGN KEY (SALESMAN_ID) REFERENCES DSY_SALESMAN (SALESMAN_ID)
/