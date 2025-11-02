/*
  Alter objects

  (c) 2014 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_DSC_DUEL
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_SE_GROUP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_SALE_EVALUATION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_ROUND
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_RACE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DKB_KNOWLEDGE_BASE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DKB_QUESTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DKB_ANSWER
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_MATCH
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_MATCH_PARTICIPANT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_MATCH_RACE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_RACE_EVALUATION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_MATCH_BONUS
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_DUEL_MATCH_BONUS_ITEM
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DCH_CHAT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DCH_CHAT_MESSAGE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_DUEL(
  DUEL_ID Number(38,0) NOT NULL,
  DUEL_NAME NVarchar2(50) NOT NULL,
  DUEL_CODE Varchar2(30 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_1 ON DSC_DUEL (DUEL_ID)
/

ALTER TABLE DSC_DUEL ADD CONSTRAINT PK_DSC_DUEL PRIMARY KEY (DUEL_ID)
   USING INDEX UIDX_DSC_DUEL_1
/

ALTER TABLE DSC_DUEL ADD CONSTRAINT AK_DSC_DUEL_1 UNIQUE (DUEL_CODE)
/

CREATE TRIGGER TI_DSC_DUEL
  BEFORE INSERT
  ON DSC_DUEL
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

CREATE TRIGGER TU_DSC_DUEL
  BEFORE UPDATE
  ON DSC_DUEL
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



CREATE TABLE DSC_DUEL_SE_GROUP(
  DUEL_SE_GROUP_ID Number(38,0) NOT NULL,
  DUEL_ID Number(38,0) NOT NULL,
  SALE_EVALUATION_GROUP_ID Number(38,0) NOT NULL,
  KNOWLEDGE_BASE_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_SE_GROUP_1 ON DSC_DUEL_SE_GROUP (DUEL_SE_GROUP_ID)
/

ALTER TABLE DSC_DUEL_SE_GROUP ADD CONSTRAINT PK_DSC_DUEL_SE_GROUP PRIMARY KEY (DUEL_SE_GROUP_ID)
   USING INDEX UIDX_DSC_DUEL_SE_GROUP_1
/

ALTER TABLE DSC_DUEL_SE_GROUP ADD CONSTRAINT AK_DSC_DUEL_SE_GROUP_1 UNIQUE (DUEL_ID,SALE_EVALUATION_GROUP_ID)
/

CREATE TRIGGER TI_DSC_DUEL_SE_GROUP
  BEFORE INSERT
  ON DSC_DUEL_SE_GROUP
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

CREATE TRIGGER TU_DSC_DUEL_SE_GROUP
  BEFORE UPDATE
  ON DSC_DUEL_SE_GROUP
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



CREATE TABLE DSC_DUEL_SALE_EVALUATION(
  DUEL_SALE_EVALUATION_ID Number(38,0) NOT NULL,
  DUEL_SE_GROUP_ID Number(38,0) NOT NULL,
  SALE_EVALUATION_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_SE_1 ON DSC_DUEL_SALE_EVALUATION (DUEL_SALE_EVALUATION_ID)
/

ALTER TABLE DSC_DUEL_SALE_EVALUATION ADD CONSTRAINT PK_DSC_DUEL_SALE_EVALUATION PRIMARY KEY (DUEL_SALE_EVALUATION_ID)
   USING INDEX UIDX_DSC_DUEL_SE_1
/

ALTER TABLE DSC_DUEL_SALE_EVALUATION ADD CONSTRAINT AK_DSC_DUEL_SALE_EVALUATION_1 UNIQUE (DUEL_SE_GROUP_ID,SALE_EVALUATION_ID)
/

CREATE TRIGGER TI_DSC_DUEL_SALE_EVALUATION
  BEFORE INSERT
  ON DSC_DUEL_SALE_EVALUATION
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

CREATE TRIGGER TU_DSC_DUEL_SALE_EVALUATION
  BEFORE UPDATE
  ON DSC_DUEL_SALE_EVALUATION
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



CREATE TABLE DSC_DUEL_ROUND(
  DUEL_ROUND_ID Number(38,0) NOT NULL,
  DUEL_ID Number(38,0) NOT NULL,
  DUEL_ROUND_TYPE Char(1 ) NOT NULL
        CONSTRAINT DUEL_ROUND_TYPE_CHECK CHECK (DUEL_ROUND_TYPE in ('P', 'F')),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_ROUND_1 ON DSC_DUEL_ROUND (DUEL_ROUND_ID)
/

ALTER TABLE DSC_DUEL_ROUND ADD CONSTRAINT PK_DSC_DUEL_ROUND PRIMARY KEY (DUEL_ROUND_ID)
   USING INDEX UIDX_DSC_DUEL_ROUND_1
/

CREATE TRIGGER TI_DSC_DUEL_ROUND
  BEFORE INSERT
  ON DSC_DUEL_ROUND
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

CREATE TRIGGER TU_DSC_DUEL_ROUND
  BEFORE UPDATE
  ON DSC_DUEL_ROUND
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



CREATE TABLE DSC_DUEL_RACE(
  DUEL_RACE_ID Number(38,0) NOT NULL,
  DUEL_ROUND_ID Number(38,0) NOT NULL,
  DUEL_RACE_NAME NVarchar2(50) NOT NULL,
  DUEL_RACE_CODE Varchar2(30 ) NOT NULL,
  DUEL_RACE_START_DATE Date NOT NULL,
  DUEL_RACE_END_DATE Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_RACE_1 ON DSC_DUEL_RACE (DUEL_RACE_ID)
/

ALTER TABLE DSC_DUEL_RACE ADD CONSTRAINT PK_DSC_DUEL_RACE PRIMARY KEY (DUEL_RACE_ID)
   USING INDEX UIDX_DSC_DUEL_RACE_1
/

CREATE TRIGGER TI_DSC_DUEL_RACE
  BEFORE INSERT
  ON DSC_DUEL_RACE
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

CREATE TRIGGER TU_DSC_DUEL_RACE
  BEFORE UPDATE
  ON DSC_DUEL_RACE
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



CREATE TABLE DKB_KNOWLEDGE_BASE(
  KNOWLEDGE_BASE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DKB_KNOWLEDGE_BASE_1 ON DKB_KNOWLEDGE_BASE (KNOWLEDGE_BASE_ID)
/

ALTER TABLE DKB_KNOWLEDGE_BASE ADD CONSTRAINT PK_DKB_KNOWLEDGE_BASE PRIMARY KEY (KNOWLEDGE_BASE_ID)
   USING INDEX UIDX_DKB_KNOWLEDGE_BASE_1
/

CREATE TRIGGER TI_DKB_KNOWLEDGE_BASE
  BEFORE INSERT
  ON DKB_KNOWLEDGE_BASE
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

CREATE TRIGGER TU_DKB_KNOWLEDGE_BASE
  BEFORE UPDATE
  ON DKB_KNOWLEDGE_BASE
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



CREATE TABLE DKB_QUESTION(
  QUESTION_ID Number(38,0) NOT NULL,
  KNOWLEDGE_BASE_ID Number(38,0) NOT NULL,
  QUESTION_TEXT NVarchar2(2000) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE INDEX UIDX_DKB_QUESTION_1 ON DKB_QUESTION (QUESTION_ID)
/

ALTER TABLE DKB_QUESTION ADD CONSTRAINT PK_DKB_QUESTION PRIMARY KEY (QUESTION_ID)
   USING INDEX UIDX_DKB_QUESTION_1
/

CREATE TRIGGER TI_DKB_QUESTION
  BEFORE INSERT
  ON DKB_QUESTION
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

CREATE TRIGGER TU_DKB_QUESTION
  BEFORE UPDATE
  ON DKB_QUESTION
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



CREATE TABLE DKB_ANSWER(
  ANSWER_ID Number(38,0) NOT NULL,
  QUESTION_ID Number(38,0) NOT NULL,
  ANSWER_TEXT NVarchar2(2000) NOT NULL,
  IS_CORRECT Number(1,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DKB_ANSWER_1 ON DKB_ANSWER (ANSWER_ID)
/

ALTER TABLE DKB_ANSWER ADD CONSTRAINT PK_DKB_ANSWER PRIMARY KEY (ANSWER_ID)
   USING INDEX UIDX_DKB_ANSWER_1
/

ALTER TABLE DKB_ANSWER ADD CONSTRAINT AK_DKB_ANSWER_1 UNIQUE (QUESTION_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DKB_ANSWER
  BEFORE INSERT
  ON DKB_ANSWER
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

CREATE TRIGGER TU_DKB_ANSWER
  BEFORE UPDATE
  ON DKB_ANSWER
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



CREATE TABLE DSC_DUEL_MATCH(
  DUEL_MATCH_ID Number(38,0) NOT NULL,
  DUEL_ID Number(38,0) NOT NULL,
  CHAT_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_MATCH_1 ON DSC_DUEL_MATCH (DUEL_MATCH_ID)
/

ALTER TABLE DSC_DUEL_MATCH ADD CONSTRAINT PK_DSC_DUEL_MATCH PRIMARY KEY (DUEL_MATCH_ID)
   USING INDEX UIDX_DSC_DUEL_MATCH_1
/

CREATE TRIGGER TI_DSC_DUEL_MATCH
  BEFORE INSERT
  ON DSC_DUEL_MATCH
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

CREATE TRIGGER TU_DSC_DUEL_MATCH
  BEFORE UPDATE
  ON DSC_DUEL_MATCH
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



CREATE TABLE DSC_DUEL_MATCH_PARTICIPANT(
  DUEL_MATCH_PARTICIPANT_ID Number(38,0) NOT NULL,
  DUEL_MATCH_ID Number(38,0) NOT NULL,
  SALESMAN_ID Number(38,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE INDEX UIDX_DSC_DUEL_MP_1 ON DSC_DUEL_MATCH_PARTICIPANT (DUEL_MATCH_PARTICIPANT_ID)
/

ALTER TABLE DSC_DUEL_MATCH_PARTICIPANT ADD CONSTRAINT PK_DSC_DUEL_MP PRIMARY KEY (DUEL_MATCH_PARTICIPANT_ID)
   USING INDEX UIDX_DSC_DUEL_MP_1
/

ALTER TABLE DSC_DUEL_MATCH_PARTICIPANT ADD CONSTRAINT AK_DSC_DUEL_MP_1 UNIQUE (DUEL_MATCH_ID,SALESMAN_ID)
/

ALTER TABLE DSC_DUEL_MATCH_PARTICIPANT ADD CONSTRAINT AK_DSC_DUEL_ME_2 UNIQUE (DUEL_MATCH_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DSC_DUEL_MATCH_PARTICIPANT
  BEFORE INSERT
  ON DSC_DUEL_MATCH_PARTICIPANT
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

CREATE TRIGGER TU_DSC_DUEL_MATCH_PARTICIPANT
  BEFORE UPDATE
  ON DSC_DUEL_MATCH_PARTICIPANT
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



CREATE TABLE DSC_DUEL_MATCH_RACE(
  DUEL_MATCH_RACE_ID Number(38,0) NOT NULL,
  DUEL_MATCH_ID Number(38,0) NOT NULL,
  DUEL_RACE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_MATCH_RACE_1 ON DSC_DUEL_MATCH_RACE (DUEL_MATCH_RACE_ID)
/

ALTER TABLE DSC_DUEL_MATCH_RACE ADD CONSTRAINT PK_DSC_DUEL_MATCH_RACE PRIMARY KEY (DUEL_MATCH_RACE_ID)
   USING INDEX UIDX_DSC_DUEL_MATCH_RACE_1
/

ALTER TABLE DSC_DUEL_MATCH_RACE ADD CONSTRAINT AK_DSC_DUEL_MATCH_RACE_1 UNIQUE (DUEL_MATCH_ID,DUEL_RACE_ID)
/

CREATE TRIGGER TI_DSC_DUEL_MATCH_RACE
  BEFORE INSERT
  ON DSC_DUEL_MATCH_RACE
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

CREATE TRIGGER TU_DSC_DUEL_MATCH_RACE
  BEFORE UPDATE
  ON DSC_DUEL_MATCH_RACE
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



CREATE TABLE DSC_DUEL_RACE_EVALUATION(
  DUEL_RACE_EVALUATION_ID Number(38,0) NOT NULL,
  DUEL_SE_GROUP_ID Number(38,0) NOT NULL,
  DUEL_RACE_ID Number(38,0) NOT NULL,
  SALESMAN_ID Number(38,0) NOT NULL,
  RACE_POINTS Number(10,0),
  SALES_POINTS Number(10,0),
  BONUS_POINTS Number(10,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_RE_1 ON DSC_DUEL_RACE_EVALUATION (DUEL_RACE_EVALUATION_ID)
/

ALTER TABLE DSC_DUEL_RACE_EVALUATION ADD CONSTRAINT PK_DSC_DUEL_RACE_EVALUATION PRIMARY KEY (DUEL_RACE_EVALUATION_ID)
   USING INDEX UIDX_DSC_DUEL_RE_1
/

ALTER TABLE DSC_DUEL_RACE_EVALUATION ADD CONSTRAINT AK_DSC_DUEL_RACE_EVALUATION_1 UNIQUE (DUEL_SE_GROUP_ID,DUEL_RACE_ID,SALESMAN_ID)
/

CREATE TRIGGER TI_DSC_DUEL_RACE_EVALUATION
  BEFORE INSERT
  ON DSC_DUEL_RACE_EVALUATION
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

CREATE TRIGGER TU_DSC_DUEL_RACE_EVALUATION
  BEFORE UPDATE
  ON DSC_DUEL_RACE_EVALUATION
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



CREATE TABLE DSC_DUEL_MATCH_BONUS(
  DUEL_MATCH_BONUS_ID Number(38,0) NOT NULL,
  DUEL_MATCH_PARTICIPANT_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_MATCH_BONUS_1 ON DSC_DUEL_MATCH_BONUS (DUEL_MATCH_BONUS_ID)
/

ALTER TABLE DSC_DUEL_MATCH_BONUS ADD CONSTRAINT PK_DSC_DUEL_MATCH_BONUS PRIMARY KEY (DUEL_MATCH_BONUS_ID)
   USING INDEX UIDX_DSC_DUEL_MATCH_BONUS_1
/

CREATE TRIGGER TI_DSC_DUEL_MATCH_BONUS
  BEFORE INSERT
  ON DSC_DUEL_MATCH_BONUS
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

CREATE TRIGGER TU_DSC_DUEL_MATCH_BONUS
  BEFORE UPDATE
  ON DSC_DUEL_MATCH_BONUS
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



CREATE TABLE DSC_DUEL_MATCH_BONUS_ITEM(
  DUEL_MATCH_BONUS_ITEM_ID Number(38,0) NOT NULL,
  DUEL_MATCH_BONUS_ID Number(38,0) NOT NULL,
  QUESTION_ID Number(38,0) NOT NULL,
  ANSWER_ID Number(38,0),
  QUESTION_SELECTED_AT Date,
  QUESTION_ANSWERED_AT Date,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_DUEL_MBI_1 ON DSC_DUEL_MATCH_BONUS_ITEM (DUEL_MATCH_BONUS_ITEM_ID)
/

ALTER TABLE DSC_DUEL_MATCH_BONUS_ITEM ADD CONSTRAINT PK_DSC_DUEL_MBI PRIMARY KEY (DUEL_MATCH_BONUS_ITEM_ID)
   USING INDEX UIDX_DSC_DUEL_MBI_1
/

CREATE TRIGGER TI_DSC_DUEL_MATCH_BONUS_ITEM
  BEFORE INSERT
  ON DSC_DUEL_MATCH_BONUS_ITEM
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

CREATE TRIGGER TU_DSC_DUEL_MATCH_BONUS_ITEM
  BEFORE UPDATE
  ON DSC_DUEL_MATCH_BONUS_ITEM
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



CREATE TABLE DCH_CHAT(
  CHAT_ID Number(38,0) NOT NULL,
  CHAT_NAME NVarchar2(50),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCH_CHAT_1 ON DCH_CHAT (CHAT_ID)
/

ALTER TABLE DCH_CHAT ADD CONSTRAINT PK_DCH_CHAT PRIMARY KEY (CHAT_ID)
   USING INDEX UIDX_DCH_CHAT_1
/

CREATE TRIGGER TI_DCH_CHAT
  BEFORE INSERT
  ON DCH_CHAT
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

CREATE TRIGGER TU_DCH_CHAT
  BEFORE UPDATE
  ON DCH_CHAT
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



CREATE TABLE DCH_CHAT_MESSAGE(
  CHAT_MESSAGE_ID Number(38,0) NOT NULL,
  CHAT_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  MESSAGE NVarchar2(2000) NOT NULL,
  MESSAGE_DATE Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCH_CHAT_MESSAGE_1 ON DCH_CHAT_MESSAGE (CHAT_MESSAGE_ID)
/

ALTER TABLE DCH_CHAT_MESSAGE ADD CONSTRAINT PK_DCH_CHAT_MESSAGE PRIMARY KEY (CHAT_MESSAGE_ID)
   USING INDEX UIDX_DCH_CHAT_MESSAGE_1
/

CREATE TRIGGER TI_DCH_CHAT_MESSAGE
  BEFORE INSERT
  ON DCH_CHAT_MESSAGE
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

CREATE TRIGGER TU_DCH_CHAT_MESSAGE
  BEFORE UPDATE
  ON DCH_CHAT_MESSAGE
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

CREATE INDEX IDX_DSC_DUEL_SE_GROUP_1 ON DSC_DUEL_SE_GROUP (DUEL_ID) 
/
ALTER TABLE DSC_DUEL_SE_GROUP ADD CONSTRAINT REL_DSC_DUEL_SE_GROUP_1 FOREIGN KEY (DUEL_ID) REFERENCES DSC_DUEL (DUEL_ID)
/
CREATE INDEX IDX_DSC_DUEL_SE_GROUP_2 ON DSC_DUEL_SE_GROUP (SALE_EVALUATION_GROUP_ID) 
/
ALTER TABLE DSC_DUEL_SE_GROUP ADD CONSTRAINT REL_DSC_DUEL_SE_GROUP_2 FOREIGN KEY (SALE_EVALUATION_GROUP_ID) REFERENCES DSC_SALE_EVALUATION_GROUP (SALE_EVALUATION_GROUP_ID)
/
CREATE INDEX IDX_DSC_DUEL_SALE_EVALUATION_1 ON DSC_DUEL_SALE_EVALUATION (DUEL_SE_GROUP_ID) 
/
ALTER TABLE DSC_DUEL_SALE_EVALUATION ADD CONSTRAINT REL_DSC_DUEL_SALE_EVALUATION_1 FOREIGN KEY (DUEL_SE_GROUP_ID) REFERENCES DSC_DUEL_SE_GROUP (DUEL_SE_GROUP_ID)
/
CREATE INDEX IDX_DSC_DUEL_SALE_EVALUATION_2 ON DSC_DUEL_SALE_EVALUATION (SALE_EVALUATION_ID) 
/
ALTER TABLE DSC_DUEL_SALE_EVALUATION ADD CONSTRAINT REL_DSC_DUEL_SALE_EVALUATION_2 FOREIGN KEY (SALE_EVALUATION_ID) REFERENCES DSC_SALE_EVALUATION (SALE_EVALUATION_ID)
/
CREATE INDEX IDX_DSC_DUEL_ROUND_1 ON DSC_DUEL_ROUND (DUEL_ID) 
/
ALTER TABLE DSC_DUEL_ROUND ADD CONSTRAINT REL_DSC_DUEL_ROUND_1 FOREIGN KEY (DUEL_ID) REFERENCES DSC_DUEL (DUEL_ID)
/
CREATE INDEX IDX_DSC_DUEL_RACE_1 ON DSC_DUEL_RACE (DUEL_ROUND_ID) 
/
ALTER TABLE DSC_DUEL_RACE ADD CONSTRAINT REL_DSC_DUEL_RACE_1 FOREIGN KEY (DUEL_ROUND_ID) REFERENCES DSC_DUEL_ROUND (DUEL_ROUND_ID)
/
CREATE INDEX IDX_DKB_QUESTION_1 ON DKB_QUESTION (KNOWLEDGE_BASE_ID) 
/
ALTER TABLE DKB_QUESTION ADD CONSTRAINT REL_DKB_QUESTION_1 FOREIGN KEY (KNOWLEDGE_BASE_ID) REFERENCES DKB_KNOWLEDGE_BASE (KNOWLEDGE_BASE_ID)
/
CREATE INDEX IDX_DKB_ANSWER_1 ON DKB_ANSWER (QUESTION_ID) 
/
ALTER TABLE DKB_ANSWER ADD CONSTRAINT REL_DKB_ANSWER_1 FOREIGN KEY (QUESTION_ID) REFERENCES DKB_QUESTION (QUESTION_ID)
/
CREATE INDEX IDX_DSC_DUEL_SE_GROUP_3 ON DSC_DUEL_SE_GROUP (KNOWLEDGE_BASE_ID) 
/
ALTER TABLE DSC_DUEL_SE_GROUP ADD CONSTRAINT REL_DSC_DUEL_SE_GROUP_3 FOREIGN KEY (KNOWLEDGE_BASE_ID) REFERENCES DKB_KNOWLEDGE_BASE (KNOWLEDGE_BASE_ID)
/
CREATE INDEX IDX_DSC_DUEL_MATCH_1 ON DSC_DUEL_MATCH (DUEL_ID) 
/
ALTER TABLE DSC_DUEL_MATCH ADD CONSTRAINT REL_DSC_DUEL_MATCH_1 FOREIGN KEY (DUEL_ID) REFERENCES DSC_DUEL (DUEL_ID)
/
CREATE INDEX IDX_DSC_DUEL_MP_1 ON DSC_DUEL_MATCH_PARTICIPANT (DUEL_MATCH_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_PARTICIPANT ADD CONSTRAINT REL_DSC_DUEL_MP_1 FOREIGN KEY (DUEL_MATCH_ID) REFERENCES DSC_DUEL_MATCH (DUEL_MATCH_ID)
/
CREATE INDEX IDX_DSC_DUEL_MP_2 ON DSC_DUEL_MATCH_PARTICIPANT (SALESMAN_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_PARTICIPANT ADD CONSTRAINT REL_DSC_DUEL_MP_2 FOREIGN KEY (SALESMAN_ID) REFERENCES DSY_SALESMAN (SALESMAN_ID)
/
CREATE INDEX IDX_DSC_DUEL_MATCH_RACE_1 ON DSC_DUEL_MATCH_RACE (DUEL_MATCH_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_RACE ADD CONSTRAINT REL_DSC_DUEL_MATCH_RACE_1 FOREIGN KEY (DUEL_MATCH_ID) REFERENCES DSC_DUEL_MATCH (DUEL_MATCH_ID)
/
CREATE INDEX IDX_DSC_DUEL_MATCH_RACE_2 ON DSC_DUEL_MATCH_RACE (DUEL_RACE_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_RACE ADD CONSTRAINT REL_DSC_DUEL_MATCH_RACE_2 FOREIGN KEY (DUEL_RACE_ID) REFERENCES DSC_DUEL_RACE (DUEL_RACE_ID)
/
CREATE INDEX IDX_DSC_DUEL_RE_1 ON DSC_DUEL_RACE_EVALUATION (DUEL_SE_GROUP_ID) 
/
ALTER TABLE DSC_DUEL_RACE_EVALUATION ADD CONSTRAINT REL_DSC_DUEL_RE_1 FOREIGN KEY (DUEL_SE_GROUP_ID) REFERENCES DSC_DUEL_SE_GROUP (DUEL_SE_GROUP_ID)
/
CREATE INDEX IDX_DSC_DUEL_RE_2 ON DSC_DUEL_RACE_EVALUATION (DUEL_RACE_ID) 
/
ALTER TABLE DSC_DUEL_RACE_EVALUATION ADD CONSTRAINT REL_DSC_DUEL_RE_2 FOREIGN KEY (DUEL_RACE_ID) REFERENCES DSC_DUEL_RACE (DUEL_RACE_ID)
/
CREATE INDEX IDX_DSC_DUEL_RE_3 ON DSC_DUEL_RACE_EVALUATION (SALESMAN_ID) 
/
ALTER TABLE DSC_DUEL_RACE_EVALUATION ADD CONSTRAINT REL_DSC_DUEL_RE_3 FOREIGN KEY (SALESMAN_ID) REFERENCES DSY_SALESMAN (SALESMAN_ID)
/
CREATE INDEX IDX_DSC_DUEL_MATCH_BONUS_1 ON DSC_DUEL_MATCH_BONUS (DUEL_MATCH_PARTICIPANT_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_BONUS ADD CONSTRAINT REL_DSC_DUEL_MATCH_BONUS_1 FOREIGN KEY (DUEL_MATCH_PARTICIPANT_ID) REFERENCES DSC_DUEL_MATCH_PARTICIPANT (DUEL_MATCH_PARTICIPANT_ID)
/
CREATE INDEX IDX_DSC_DUEL_MBI_1 ON DSC_DUEL_MATCH_BONUS_ITEM (DUEL_MATCH_BONUS_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_BONUS_ITEM ADD CONSTRAINT REL_DSC_DUEL_MBI_1 FOREIGN KEY (DUEL_MATCH_BONUS_ID) REFERENCES DSC_DUEL_MATCH_BONUS (DUEL_MATCH_BONUS_ID)
/
CREATE INDEX IDX_DSC_DUEL_MBI_2 ON DSC_DUEL_MATCH_BONUS_ITEM (QUESTION_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_BONUS_ITEM ADD CONSTRAINT REL_DSC_DUEL_MBI_2 FOREIGN KEY (QUESTION_ID) REFERENCES DKB_QUESTION (QUESTION_ID)
/
CREATE INDEX IDX_DSC_DUEL_MBI_3 ON DSC_DUEL_MATCH_BONUS_ITEM (ANSWER_ID) 
/
ALTER TABLE DSC_DUEL_MATCH_BONUS_ITEM ADD CONSTRAINT REL_DSC_DUEL_MBI_3 FOREIGN KEY (ANSWER_ID) REFERENCES DKB_ANSWER (ANSWER_ID)
/
CREATE INDEX IDX_DCH_CHAT_MESSAGE_1 ON DCH_CHAT_MESSAGE (CHAT_ID) 
/
ALTER TABLE DCH_CHAT_MESSAGE ADD CONSTRAINT REL_DCH_CHAT_MESSAGE_1 FOREIGN KEY (CHAT_ID) REFERENCES DCH_CHAT (CHAT_ID)
/
CREATE INDEX IDX_DCH_CHAT_MESSAGE_2 ON DCH_CHAT_MESSAGE (USER_ID) 
/
ALTER TABLE DCH_CHAT_MESSAGE ADD CONSTRAINT REL_DCH_CHAT_MESSAGE_2 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
CREATE INDEX IDX_DCS_DUEL_MATCH_2 ON DSC_DUEL_MATCH (CHAT_ID) 
/
ALTER TABLE DSC_DUEL_MATCH ADD CONSTRAINT REL_DCS_DUEL_MATCH_2 FOREIGN KEY (CHAT_ID) REFERENCES DCH_CHAT (CHAT_ID)
/