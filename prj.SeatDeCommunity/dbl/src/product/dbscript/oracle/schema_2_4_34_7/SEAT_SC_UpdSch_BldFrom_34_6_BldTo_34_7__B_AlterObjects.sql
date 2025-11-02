/*
  Alter objects

  (c) 2018 Baader Computer, Roman Kunovsky
*/


CREATE SEQUENCE S_DSC_CLUB_PRIZE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_CLUB_PRIZE_WINNER
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_CLUB_PRIZE(
  CLUB_PRIZE_ID Number(38,0) NOT NULL,
  YEAR Number(4,0) NOT NULL
        CONSTRAINT YEAR_CHECK_4 CHECK (YEAR >= 2000 and YEAR < 2100),
  PRIZE_CATEGORY_CODE Varchar2(30 ) NOT NULL,
  PRIZE_CATEGORY_NAME Varchar2(100 ) NOT NULL,
  PRIZE_CODE Varchar2(30 ) NOT NULL,
  PRIZE_NAME Varchar2(100 ) NOT NULL,
  NETTO_PRICE Number(10,2) NOT NULL,
  BRUTTO_PRICE Number(10,2) NOT NULL,
  IS_CALCULATED Number(1,0) NOT NULL,
  LOTTERY_PRIZE_ID Number(38,0),
  TROPHY_SE_GROUP_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0),
  CONSTRAINT CHECK_DSC_CLUB_PRIZE_1 CHECK ((IS_CALCULATED = 0 and LOTTERY_PRIZE_ID is null and TROPHY_SE_GROUP_ID is null) or
(IS_CALCULATED = 1 and LOTTERY_PRIZE_ID is not null and TROPHY_SE_GROUP_ID is null) or
(IS_CALCULATED = 1 and LOTTERY_PRIZE_ID is null and TROPHY_SE_GROUP_ID is not null))
)
/

CREATE UNIQUE INDEX UIDX_DSC_CLUB_PRIZE_1 ON DSC_CLUB_PRIZE (CLUB_PRIZE_ID)
/

CREATE INDEX IDX_DSC_CLUB_PRIZE_1 ON DSC_CLUB_PRIZE (LOTTERY_PRIZE_ID)
/

CREATE INDEX IDX_DSC_CLUB_PRIZE_2 ON DSC_CLUB_PRIZE (TROPHY_SE_GROUP_ID)
/

ALTER TABLE DSC_CLUB_PRIZE ADD CONSTRAINT PK_DSC_CLUB_PRIZE PRIMARY KEY (CLUB_PRIZE_ID)
   USING INDEX UIDX_DSC_CLUB_PRIZE_1
/

ALTER TABLE DSC_CLUB_PRIZE ADD CONSTRAINT AK_DSC_CLUB_PRIZE_1 UNIQUE (YEAR,PRIZE_CATEGORY_CODE,PRIZE_CODE)
/

CREATE TRIGGER TI_DSC_CLUB_PRIZE
  BEFORE INSERT
  ON DSC_CLUB_PRIZE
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

CREATE TRIGGER TU_DSC_CLUB_PRIZE
  BEFORE UPDATE
  ON DSC_CLUB_PRIZE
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



CREATE TABLE DSC_CLUB_PRIZE_WINNER(
  CLUB_PRIZE_WINNER_ID Number(38,0) NOT NULL,
  CLUB_PRIZE_ID Number(38,0) NOT NULL,
  SALESMAN_ID Number(38,0) NOT NULL,
  PRIZE_COUNT Number(10,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_CLUB_PRIZE_WINNER_1 ON DSC_CLUB_PRIZE_WINNER (CLUB_PRIZE_WINNER_ID)
/

CREATE INDEX IDX_DSC_CLUB_PRIZE_WINNER_1 ON DSC_CLUB_PRIZE_WINNER (CLUB_PRIZE_ID)
/

CREATE INDEX IDX_DSC_CLUB_PRIZE_WINNER_2 ON DSC_CLUB_PRIZE_WINNER (SALESMAN_ID)
/

ALTER TABLE DSC_CLUB_PRIZE_WINNER ADD CONSTRAINT PK_DSC_CLUB_PRIZE_WINNER PRIMARY KEY (CLUB_PRIZE_WINNER_ID)
   USING INDEX UIDX_DSC_CLUB_PRIZE_WINNER_1
/

ALTER TABLE DSC_CLUB_PRIZE_WINNER ADD CONSTRAINT AK_DSC_CLUB_PRIZE_WINNER_1 UNIQUE (CLUB_PRIZE_ID,SALESMAN_ID)
/

CREATE TRIGGER TI_DSC_CLUB_PRIZE_WINNER
  BEFORE INSERT
  ON DSC_CLUB_PRIZE_WINNER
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

CREATE TRIGGER TU_DSC_CLUB_PRIZE_WINNER
  BEFORE UPDATE
  ON DSC_CLUB_PRIZE_WINNER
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


ALTER TABLE DSC_CLUB_PRIZE ADD CONSTRAINT REL_DSC_CLUB_PRIZE_1 FOREIGN KEY (LOTTERY_PRIZE_ID) REFERENCES DSC_LOTTERY_PRIZE (LOTTERY_PRIZE_ID)
/
ALTER TABLE DSC_CLUB_PRIZE_WINNER ADD CONSTRAINT REL_DSC_CLUB_PRIZE_WINNER_1 FOREIGN KEY (CLUB_PRIZE_ID) REFERENCES DSC_CLUB_PRIZE (CLUB_PRIZE_ID)
/
ALTER TABLE DSC_CLUB_PRIZE_WINNER ADD CONSTRAINT REL_DSC_CLUB_PRIZE_WINNER_2 FOREIGN KEY (SALESMAN_ID) REFERENCES DSY_SALESMAN (SALESMAN_ID)
/
ALTER TABLE DSC_CLUB_PRIZE ADD CONSTRAINT REL_DSC_CLUB_PRIZE_2 FOREIGN KEY (TROPHY_SE_GROUP_ID) REFERENCES DSC_TROPHY_SE_GROUP (TROPHY_SE_GROUP_ID)
/
