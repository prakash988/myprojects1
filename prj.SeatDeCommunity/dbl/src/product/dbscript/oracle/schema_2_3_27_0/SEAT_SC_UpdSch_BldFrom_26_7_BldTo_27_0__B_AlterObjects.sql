/*
  Alter objects

  (c) 2014 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DSC_COMPETITION ADD COMPETITION_TYPE_2 Char(1) NULL;

UPDATE DSC_COMPETITION SET COMPETITION_TYPE_2 = COMPETITION_TYPE;
COMMIT;

ALTER TABLE DSC_COMPETITION DROP (COMPETITION_TYPE);
ALTER TABLE DSC_COMPETITION RENAME COLUMN COMPETITION_TYPE_2 TO COMPETITION_TYPE;
ALTER TABLE DSC_COMPETITION ADD CONSTRAINT COMPETITION_TYPE_CHECK CHECK (COMPETITION_TYPE in ('C', 'S', 'T', 'A', 'D')); 
ALTER TABLE DSC_COMPETITION MODIFY COMPETITION_TYPE NOT NULL;



CREATE SEQUENCE S_DTC_TIP_EVALUATION_GROUP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DTC_TIP_GAME
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DTC_PLAYER
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DTC_MATCH_GROUP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DTC_MATCH
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DTC_WINNER
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DTC_WINNER_TIP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DTC_MATCH_TIP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DTC_TIP_EVALUATION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DTC_USER_GROUP_DEF
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DTC_USER_GROUP
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DTC_TIP_COMPETITION(
  COMPETITION_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DTC_TIP_COMPETITION_1 ON DTC_TIP_COMPETITION (COMPETITION_ID)
/

ALTER TABLE DTC_TIP_COMPETITION ADD CONSTRAINT PK_DTC_TIP_COMPETITION PRIMARY KEY (COMPETITION_ID)
   USING INDEX UIDX_DTC_TIP_COMPETITION_1
/

CREATE TRIGGER TI_DTC_TIP_COMPETITION
  BEFORE INSERT
  ON DTC_TIP_COMPETITION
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

CREATE TRIGGER TU_DTC_TIP_COMPETITION
  BEFORE UPDATE
  ON DTC_TIP_COMPETITION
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



CREATE TABLE DTC_TIP_EVALUATION_GROUP(
  TIP_EVALUATION_GROUP_ID Number(38,0) NOT NULL,
  COMPETITION_ID Number(38,0) NOT NULL,
  TIP_GAME_ID Number(38,0) NOT NULL,
  TIP_EVALUATION_CODE Varchar2(30 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DTC_TE_GROUP_1 ON DTC_TIP_EVALUATION_GROUP (TIP_EVALUATION_GROUP_ID)
/

ALTER TABLE DTC_TIP_EVALUATION_GROUP ADD CONSTRAINT PK_DTC_TIP_EVALUATION_GROUP PRIMARY KEY (TIP_EVALUATION_GROUP_ID)
   USING INDEX UIDX_DTC_TE_GROUP_1
/

ALTER TABLE DTC_TIP_EVALUATION_GROUP ADD CONSTRAINT AK_DTC_TIP_EVALUATION_GROUP_1 UNIQUE (TIP_EVALUATION_CODE)
/

CREATE TRIGGER TI_DTC_TIP_EVALUATION_GROUP
  BEFORE INSERT
  ON DTC_TIP_EVALUATION_GROUP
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

CREATE TRIGGER TU_DTC_TIP_EVALUATION_GROUP
  BEFORE UPDATE
  ON DTC_TIP_EVALUATION_GROUP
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



CREATE TABLE DTC_TIP_GAME(
  TIP_GAME_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DTC_TIP_GAME_1 ON DTC_TIP_GAME (TIP_GAME_ID)
/

ALTER TABLE DTC_TIP_GAME ADD CONSTRAINT PK_DTC_TIP_GAME PRIMARY KEY (TIP_GAME_ID)
   USING INDEX UIDX_DTC_TIP_GAME_1
/

CREATE TRIGGER TI_DTC_TIP_GAME
  BEFORE INSERT
  ON DTC_TIP_GAME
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

CREATE TRIGGER TU_DTC_TIP_GAME
  BEFORE UPDATE
  ON DTC_TIP_GAME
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



CREATE TABLE DTC_PLAYER(
  PLAYER_ID Number(38,0) NOT NULL,
  TIP_GAME_ID Number(38,0) NOT NULL,
  PLAYER_CODE Varchar2(30 ) NOT NULL,
  PLAYER_NAME NVarchar2(50) NOT NULL,
  ACTIVE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DTC_PLAYER_1 ON DTC_PLAYER (PLAYER_ID)
/

ALTER TABLE DTC_PLAYER ADD CONSTRAINT PK_DTC_PLAYER PRIMARY KEY (PLAYER_ID)
   USING INDEX UIDX_DTC_PLAYER_1
/

ALTER TABLE DTC_PLAYER ADD CONSTRAINT AK_DTC_PLAYER_1 UNIQUE (TIP_GAME_ID,PLAYER_CODE)
/

CREATE TRIGGER TI_DTC_PLAYER
  BEFORE INSERT
  ON DTC_PLAYER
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

CREATE TRIGGER TU_DTC_PLAYER
  BEFORE UPDATE
  ON DTC_PLAYER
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



CREATE TABLE DTC_MATCH_GROUP(
  MATCH_GROUP_ID Number(38,0) NOT NULL,
  TIP_GAME_ID Number(38,0) NOT NULL,
  MATCH_GROUP_CODE Varchar2(30 ) NOT NULL,
  MATCH_GROUP_NAME NVarchar2(50) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DTC_MATCH_GROUP_1 ON DTC_MATCH_GROUP (MATCH_GROUP_ID)
/

ALTER TABLE DTC_MATCH_GROUP ADD CONSTRAINT PK_DTC_MATCH_GROUP PRIMARY KEY (MATCH_GROUP_ID)
   USING INDEX UIDX_DTC_MATCH_GROUP_1
/

ALTER TABLE DTC_MATCH_GROUP ADD CONSTRAINT AK_DTC_MATCH_GROUP_1 UNIQUE (TIP_GAME_ID,MATCH_GROUP_CODE)
/

ALTER TABLE DTC_MATCH_GROUP ADD CONSTRAINT AK_DTC_MATCH_GROUP_2 UNIQUE (TIP_GAME_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DTC_MATCH_GROUP
  BEFORE INSERT
  ON DTC_MATCH_GROUP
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

CREATE TRIGGER TU_DTC_MATCH_GROUP
  BEFORE UPDATE
  ON DTC_MATCH_GROUP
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



CREATE TABLE DTC_MATCH(
  MATCH_ID Number(38,0) NOT NULL,
  TIP_GAME_ID Number(38,0) NOT NULL,
  MATCH_GROUP_ID Number(38,0),
  MATCH_DATE Date NOT NULL,
  PLAYER_1_ID Number(38,0) NOT NULL,
  PLAYER_2_ID Number(38,0) NOT NULL,
  TIP_START_DATE Date NOT NULL,
  TIP_END_DATE Date NOT NULL,
  PLAYER_1_RESULT Integer,
  PLAYER_2_RESULT Integer,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0),
  CONSTRAINT CHECK_DTC_MATCH_1 CHECK ((PLAYER_1_RESULT is null and PLAYER_2_RESULT is null) or
(PLAYER_1_RESULT is not null and PLAYER_2_RESULT is not null) )
)
/

CREATE UNIQUE INDEX UIDX_DTC_MATCH_1 ON DTC_MATCH (MATCH_ID)
/

ALTER TABLE DTC_MATCH ADD CONSTRAINT PK_DTC_MATCH PRIMARY KEY (MATCH_ID)
   USING INDEX UIDX_DTC_MATCH_1
/

ALTER TABLE DTC_MATCH ADD CONSTRAINT AK_DTC_MATCH_1 UNIQUE (TIP_GAME_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DTC_MATCH
  BEFORE INSERT
  ON DTC_MATCH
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

CREATE TRIGGER TU_DTC_MATCH
  BEFORE UPDATE
  ON DTC_MATCH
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



CREATE TABLE DTC_WINNER(
  WINNER_ID Number(38,0) NOT NULL,
  TIP_GAME_ID Number(38,0) NOT NULL,
  PLAYER_ID Number(38,0),
  TIP_START_DATE Date NOT NULL,
  TIP_END_DATE Date NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DTC_WINNER_1 ON DTC_WINNER (WINNER_ID)
/

ALTER TABLE DTC_WINNER ADD CONSTRAINT PK_DTC_WINNER PRIMARY KEY (WINNER_ID)
   USING INDEX UIDX_DTC_WINNER_1
/

CREATE TRIGGER TI_DTC_WINNER
  BEFORE INSERT
  ON DTC_WINNER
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

CREATE TRIGGER TU_DTC_WINNER
  BEFORE UPDATE
  ON DTC_WINNER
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



CREATE TABLE DTC_WINNER_TIP(
  WINNER_TIP_ID Number(38,0) NOT NULL,
  WINNER_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  TIP_DATE Date NOT NULL,
  PLAYER_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DTC_WINNER_TIP_1 ON DTC_WINNER_TIP (WINNER_TIP_ID)
/

ALTER TABLE DTC_WINNER_TIP ADD CONSTRAINT PK_DTC_WINNER_TIP PRIMARY KEY (WINNER_TIP_ID)
   USING INDEX UIDX_DTC_WINNER_TIP_1
/

ALTER TABLE DTC_WINNER_TIP ADD CONSTRAINT AK_DTC_WINNER_TIP_1 UNIQUE (WINNER_ID,USER_ID)
/

CREATE TRIGGER TI_DTC_WINNER_TIP
  BEFORE INSERT
  ON DTC_WINNER_TIP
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

CREATE TRIGGER TU_DTC_WINNER_TIP
  BEFORE UPDATE
  ON DTC_WINNER_TIP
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



CREATE TABLE DTC_MATCH_TIP(
  MATCH_TIP_ID Number(38,0) NOT NULL,
  MATCH_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  TIP_DATE Date NOT NULL,
  PLAYER_1_RESULT Integer NOT NULL,
  PLAYER_2_RESULT Integer NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DTC_MATCH_TIP_1 ON DTC_MATCH_TIP (MATCH_TIP_ID)
/

ALTER TABLE DTC_MATCH_TIP ADD CONSTRAINT PK_DTC_MATCH_TIP PRIMARY KEY (MATCH_TIP_ID)
   USING INDEX UIDX_DTC_MATCH_TIP_1
/

CREATE TRIGGER TI_DTC_MATCH_TIP
  BEFORE INSERT
  ON DTC_MATCH_TIP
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

CREATE TRIGGER TU_DTC_MATCH_TIP
  BEFORE UPDATE
  ON DTC_MATCH_TIP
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



CREATE TABLE DTC_TIP_EVALUATION(
  TIP_EVALUATION_ID Number(38,0) NOT NULL,
  TIP_EVALUATION_GROUP_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  WINNER_ID Number(38,0),
  MATCH_ID Number(38,0),
  MATCH_TIP_RESULT_TYPE Char(1 )
        CONSTRAINT MATCH_TIP_RESULT_TYPE_CHECK CHECK (MATCH_TIP_RESULT_TYPE in ('E', 'D', 'O', 'W')),
  POINTS Number(10,0) NOT NULL,
  SECONDARY_POINTS Number(10,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0),
  CONSTRAINT CHECK_DTC_TIP_EVALUATION_1 CHECK ((WINNER_ID is not null and MATCH_ID is null and MATCH_TIP_RESULT_TYPE is null) or
(WINNER_ID is null and MATCH_ID is not null and MATCH_TIP_RESULT_TYPE is not null))
)
/

CREATE UNIQUE INDEX UIDX_DTC_TIP_EVALUATION_1 ON DTC_TIP_EVALUATION (TIP_EVALUATION_ID)
/

CREATE UNIQUE INDEX UIDX_DTC_TIP_EVALUATION_2 ON DTC_TIP_EVALUATION (TIP_EVALUATION_GROUP_ID,USER_ID,WINNER_ID,MATCH_ID)
/

ALTER TABLE DTC_TIP_EVALUATION ADD CONSTRAINT PK_DTC_TIP_EVALUATION PRIMARY KEY (TIP_EVALUATION_ID)
   USING INDEX UIDX_DTC_TIP_EVALUATION_1
/

CREATE TRIGGER TI_DTC_TIP_EVALUATION
  BEFORE INSERT
  ON DTC_TIP_EVALUATION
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

CREATE TRIGGER TU_DTC_TIP_EVALUATION
  BEFORE UPDATE
  ON DTC_TIP_EVALUATION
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



CREATE TABLE DTC_USER_GROUP_DEF(
  USER_GROUP_DEF_ID Number(38,0) NOT NULL,
  TIP_EVALUATION_GROUP_ID Number(38,0) NOT NULL,
  USER_GROUP_CODE Varchar2(30 ) NOT NULL,
  USER_GROUP_NAME NVarchar2(50) NOT NULL,
  TOP_USERS_COUNT Number(2,0) NOT NULL,
  TOP_USERS_MIN_POINTS Number(10,2) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DTC_USER_GROUP_DEF_1 ON DTC_USER_GROUP_DEF (USER_GROUP_DEF_ID)
/

ALTER TABLE DTC_USER_GROUP_DEF ADD CONSTRAINT PK_DTC_USER_GROUP_DEF PRIMARY KEY (USER_GROUP_DEF_ID)
   USING INDEX UIDX_DTC_USER_GROUP_DEF_1
/

ALTER TABLE DTC_USER_GROUP_DEF ADD CONSTRAINT AK_DTC_USER_GROUP_DEF_1 UNIQUE (TIP_EVALUATION_GROUP_ID,USER_GROUP_CODE)
/

CREATE TRIGGER TI_DTC_USER_GROUP_DEF
  BEFORE INSERT
  ON DTC_USER_GROUP_DEF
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

CREATE TRIGGER TU_DTC_USER_GROUP_DEF
  BEFORE UPDATE
  ON DTC_USER_GROUP_DEF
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



CREATE TABLE DTC_USER_GROUP(
  USER_GROUP_ID Number(38,0) NOT NULL,
  USER_GROUP_DEF_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DTC_USER_GROUP_1 ON DTC_USER_GROUP (USER_GROUP_ID)
/

ALTER TABLE DTC_USER_GROUP ADD CONSTRAINT PK_DTC_USER_GROUP PRIMARY KEY (USER_GROUP_ID)
   USING INDEX UIDX_DTC_USER_GROUP_1
/

ALTER TABLE DTC_USER_GROUP ADD CONSTRAINT AK_DTC_USER_GROUP_1 UNIQUE (USER_GROUP_DEF_ID,USER_ID)
/

CREATE TRIGGER TI_DTC_USER_GROUP
  BEFORE INSERT
  ON DTC_USER_GROUP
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

CREATE TRIGGER TU_DTC_USER_GROUP
  BEFORE UPDATE
  ON DTC_USER_GROUP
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

ALTER TABLE DTC_TIP_COMPETITION ADD CONSTRAINT REL_DTC_TIP_COMPETITION_1 FOREIGN KEY (COMPETITION_ID) REFERENCES DSC_COMPETITION (COMPETITION_ID)
/
CREATE INDEX IDX_DTC_TIP_EVALUATION_GROUP_1 ON DTC_TIP_EVALUATION_GROUP (COMPETITION_ID) 
/
ALTER TABLE DTC_TIP_EVALUATION_GROUP ADD CONSTRAINT REL_DTC_TIP_EVALUATION_GROUP_1 FOREIGN KEY (COMPETITION_ID) REFERENCES DTC_TIP_COMPETITION (COMPETITION_ID)
/
CREATE INDEX IDX_DTC_TIP_EVALUATION_GROUP_2 ON DTC_TIP_EVALUATION_GROUP (TIP_GAME_ID) 
/
ALTER TABLE DTC_TIP_EVALUATION_GROUP ADD CONSTRAINT REL_DTC_TIP_EVALUATION_GROUP_2 FOREIGN KEY (TIP_GAME_ID) REFERENCES DTC_TIP_GAME (TIP_GAME_ID)
/
CREATE INDEX IDX_DTC_PLAYER_1 ON DTC_PLAYER (TIP_GAME_ID) 
/
ALTER TABLE DTC_PLAYER ADD CONSTRAINT REL_DTC_PLAYER_1 FOREIGN KEY (TIP_GAME_ID) REFERENCES DTC_TIP_GAME (TIP_GAME_ID)
/
CREATE INDEX IDX_DTC_MATCH_GROUP_1 ON DTC_MATCH_GROUP (TIP_GAME_ID) 
/
ALTER TABLE DTC_MATCH_GROUP ADD CONSTRAINT REL_DTC_MATCH_GROUP_1 FOREIGN KEY (TIP_GAME_ID) REFERENCES DTC_TIP_GAME (TIP_GAME_ID)
/
CREATE INDEX IDX_DTC_MATCH_1 ON DTC_MATCH (TIP_GAME_ID) 
/
ALTER TABLE DTC_MATCH ADD CONSTRAINT REL_DTC_MATCH_1 FOREIGN KEY (TIP_GAME_ID) REFERENCES DTC_TIP_GAME (TIP_GAME_ID)
/
CREATE INDEX IDX_DTC_MATCH_2 ON DTC_MATCH (MATCH_GROUP_ID) 
/
ALTER TABLE DTC_MATCH ADD CONSTRAINT REL_DTC_MATCH_2 FOREIGN KEY (MATCH_GROUP_ID) REFERENCES DTC_MATCH_GROUP (MATCH_GROUP_ID)
/
CREATE INDEX IDX_DTC_MATCH_3 ON DTC_MATCH (PLAYER_1_ID) 
/
ALTER TABLE DTC_MATCH ADD CONSTRAINT REL_DTC_MATCH_3 FOREIGN KEY (PLAYER_1_ID) REFERENCES DTC_PLAYER (PLAYER_ID)
/
CREATE INDEX IDX_DTC_MATCH_4 ON DTC_MATCH (PLAYER_2_ID) 
/
ALTER TABLE DTC_MATCH ADD CONSTRAINT REL_DTC_MATCH_4 FOREIGN KEY (PLAYER_2_ID) REFERENCES DTC_PLAYER (PLAYER_ID)
/
CREATE INDEX IDX_DTC_WINNER_1 ON DTC_WINNER (TIP_GAME_ID) 
/
ALTER TABLE DTC_WINNER ADD CONSTRAINT REL_DTC_WINNER_1 FOREIGN KEY (TIP_GAME_ID) REFERENCES DTC_TIP_GAME (TIP_GAME_ID)
/
CREATE INDEX IDX_DTC_WINNER_2 ON DTC_WINNER (PLAYER_ID) 
/
ALTER TABLE DTC_WINNER ADD CONSTRAINT REL_DTC_WINNER_2 FOREIGN KEY (PLAYER_ID) REFERENCES DTC_PLAYER (PLAYER_ID)
/
CREATE INDEX IDX_DTC_WINNER_TIP_1 ON DTC_WINNER_TIP (WINNER_ID) 
/
ALTER TABLE DTC_WINNER_TIP ADD CONSTRAINT REL_DTC_WINNER_TIP_1 FOREIGN KEY (WINNER_ID) REFERENCES DTC_WINNER (WINNER_ID)
/
CREATE INDEX IDX_DTC_WINNER_TIP_3 ON DTC_WINNER_TIP (PLAYER_ID) 
/
ALTER TABLE DTC_WINNER_TIP ADD CONSTRAINT REL_DTC_WINNER_TIP_3 FOREIGN KEY (PLAYER_ID) REFERENCES DTC_PLAYER (PLAYER_ID)
/
CREATE INDEX IDX_DTC_WINNER_MATCH_2 ON DTC_WINNER_TIP (USER_ID) 
/
ALTER TABLE DTC_WINNER_TIP ADD CONSTRAINT REL_DTC_WINNER_MATCH_2 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
CREATE INDEX IDX_DTC_MATCH_TIP_1 ON DTC_MATCH_TIP (MATCH_ID) 
/
ALTER TABLE DTC_MATCH_TIP ADD CONSTRAINT REL_DTC_MATCH_TIP_1 FOREIGN KEY (MATCH_ID) REFERENCES DTC_MATCH (MATCH_ID)
/
CREATE INDEX IDX_DTC_MATCH_TIP_2 ON DTC_MATCH_TIP (USER_ID) 
/
ALTER TABLE DTC_MATCH_TIP ADD CONSTRAINT REL_DTC_MATCH_TIP_2 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
CREATE INDEX IDX_DTC_TIP_EVALUATION_1 ON DTC_TIP_EVALUATION (TIP_EVALUATION_GROUP_ID) 
/
ALTER TABLE DTC_TIP_EVALUATION ADD CONSTRAINT REL_DTC_TIP_EVALUATION_1 FOREIGN KEY (TIP_EVALUATION_GROUP_ID) REFERENCES DTC_TIP_EVALUATION_GROUP (TIP_EVALUATION_GROUP_ID)
/
CREATE INDEX IDX_DTC_TIP_EVALUATION_2 ON DTC_TIP_EVALUATION (USER_ID) 
/
ALTER TABLE DTC_TIP_EVALUATION ADD CONSTRAINT REL_DTC_TIP_EVALUATION_2 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
CREATE INDEX IDX_DTC_TIP_EVALUATION_3 ON DTC_TIP_EVALUATION (WINNER_ID) 
/
ALTER TABLE DTC_TIP_EVALUATION ADD CONSTRAINT REL_DTC_TIP_EVALUATION_3 FOREIGN KEY (WINNER_ID) REFERENCES DTC_WINNER (WINNER_ID)
/
CREATE INDEX IDX_DTC_TIP_EVALUATION_4 ON DTC_TIP_EVALUATION (MATCH_ID) 
/
ALTER TABLE DTC_TIP_EVALUATION ADD CONSTRAINT REL_DTC_TIP_EVALUATION_4 FOREIGN KEY (MATCH_ID) REFERENCES DTC_MATCH (MATCH_ID)
/
CREATE INDEX IDX_DTC_USER_GROUP_DEF_1 ON DTC_USER_GROUP_DEF (TIP_EVALUATION_GROUP_ID) 
/
ALTER TABLE DTC_USER_GROUP_DEF ADD CONSTRAINT REL_DTC_USER_GROUP_DEF_1 FOREIGN KEY (TIP_EVALUATION_GROUP_ID) REFERENCES DTC_TIP_EVALUATION_GROUP (TIP_EVALUATION_GROUP_ID)
/
CREATE INDEX IDX_DTC_USER_GROUP_1 ON DTC_USER_GROUP (USER_GROUP_DEF_ID) 
/
ALTER TABLE DTC_USER_GROUP ADD CONSTRAINT REL_DTC_USER_GROUP_1 FOREIGN KEY (USER_GROUP_DEF_ID) REFERENCES DTC_USER_GROUP_DEF (USER_GROUP_DEF_ID)
/
CREATE INDEX IDX_DTC_USER_GROUP_2 ON DTC_USER_GROUP (USER_ID) 
/
ALTER TABLE DTC_USER_GROUP ADD CONSTRAINT REL_DTC_USER_GROUP_2 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
