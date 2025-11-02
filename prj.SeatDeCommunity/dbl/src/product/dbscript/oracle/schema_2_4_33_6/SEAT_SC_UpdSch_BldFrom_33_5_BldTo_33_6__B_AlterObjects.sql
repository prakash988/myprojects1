/*
  Alter objects

  (c) 2017 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DSC_DUEL_CHALLENGE RENAME COLUMN INIVITATION_DATE TO INVITATION_DATE
/


CREATE SEQUENCE S_DSC_SLOT_MACHINE_PREVIEW
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_SM_PREVIEW_DRAW
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_LOTTERY_RESTRICTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_SLOT_MACHINE_PREVIEW(
  SLOT_MACHINE_PREVIEW_ID Number(38,0) NOT NULL,
  LOTTERY_PERIOD_ID Number(38,0) NOT NULL,
  USER_ID Number(38,0) NOT NULL,
  NEXT_SLOT_MACHINE_IMAGE_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SM_PREVIEW_1 ON DSC_SLOT_MACHINE_PREVIEW (SLOT_MACHINE_PREVIEW_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PREVIEW_1 ON DSC_SLOT_MACHINE_PREVIEW (LOTTERY_PERIOD_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PREVIEW_2 ON DSC_SLOT_MACHINE_PREVIEW (USER_ID)
/

CREATE INDEX IDX_DSC_SM_PREVIEW_3 ON DSC_SLOT_MACHINE_PREVIEW (NEXT_SLOT_MACHINE_IMAGE_ID)
/

ALTER TABLE DSC_SLOT_MACHINE_PREVIEW ADD CONSTRAINT PK_DSC_SLOT_MACHINE_PREVIEW PRIMARY KEY (SLOT_MACHINE_PREVIEW_ID)
   USING INDEX UIDX_DSC_SM_PREVIEW_1
/

ALTER TABLE DSC_SLOT_MACHINE_PREVIEW ADD CONSTRAINT AK_DSC_SLOT_MACHINE_PREVIEW_1 UNIQUE (LOTTERY_PERIOD_ID,USER_ID)
/

CREATE TRIGGER TI_DSC_SLOT_MACHINE_PREVIEW
  BEFORE INSERT
  ON DSC_SLOT_MACHINE_PREVIEW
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

CREATE TRIGGER TU_DSC_SLOT_MACHINE_PREVIEW
  BEFORE UPDATE
  ON DSC_SLOT_MACHINE_PREVIEW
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



CREATE TABLE DSC_SM_PREVIEW_DRAW(
  SLOT_MACHINE_PREVIEW_DRAW_ID Number(38,0) NOT NULL,
  SLOT_MACHINE_PREVIEW_ID Number(38,0) NOT NULL,
  LOTTERY_PRIZE_CATEGORY_ID Number(38,0),
  LOTTERY_PRIZE_ID Number(38,0),
  NO_PRIZE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0),
  CONSTRAINT CHECK_DSC_SM_PREVIEW_DRAW_1 CHECK ((NO_PRIZE = 1 and LOTTERY_PRIZE_CATEGORY_ID is null and LOTTERY_PRIZE_ID is null) or
(NO_PRIZE = 0 and (LOTTERY_PRIZE_CATEGORY_ID is not null or LOTTERY_PRIZE_ID is not null)) )
)
/

CREATE UNIQUE INDEX UIDX_DSC_SM_PREVIEW_DRAW_1 ON DSC_SM_PREVIEW_DRAW (SLOT_MACHINE_PREVIEW_DRAW_ID)
/

CREATE INDEX IDX_DSC_SM_PREVIEW_DRAW_1 ON DSC_SM_PREVIEW_DRAW (SLOT_MACHINE_PREVIEW_ID)
/

CREATE INDEX IDX_DSC_SM_PREVIEW_DRAW_2 ON DSC_SM_PREVIEW_DRAW (LOTTERY_PRIZE_CATEGORY_ID)
/

CREATE INDEX IDX_DSC_SM_PREVIEW_DRAW_3 ON DSC_SM_PREVIEW_DRAW (LOTTERY_PRIZE_ID)
/

ALTER TABLE DSC_SM_PREVIEW_DRAW ADD CONSTRAINT PK_DSC_SM_PREVIEW_DRAW PRIMARY KEY (SLOT_MACHINE_PREVIEW_DRAW_ID)
   USING INDEX UIDX_DSC_SM_PREVIEW_DRAW_1
/

CREATE TRIGGER TI_DSC_SM_PREVIEW_DRAW
  BEFORE INSERT
  ON DSC_SM_PREVIEW_DRAW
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

CREATE TRIGGER TU_DSC_SM_PREVIEW_DRAW
  BEFORE UPDATE
  ON DSC_SM_PREVIEW_DRAW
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



CREATE TABLE DSC_LOTTERY_RESTRICTION(
  LOTTERY_RESTRICTION_ID Number(38,0) NOT NULL,
  LOTTERY_ID Number(38,0) NOT NULL,
  SALESMAN_ID Number(38,0) NOT NULL,
  RESTRICTION_TYPE Char(1 ) NOT NULL
        CONSTRAINT CHECK_LOTTERY_RESTRICTION_TYPE CHECK (RESTRICTION_TYPE in ('L', 'P', 'C')),
  LOTTERY_PERIOD_ID Number(38,0),
  LOTTERY_PRIZE_CATEGORY_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0),
  CONSTRAINT CHECK_DSC_LOTTERY_RESTRICT_1 CHECK ((RESTRICTION_TYPE = 'L' and LOTTERY_PERIOD_ID is null and LOTTERY_PRIZE_CATEGORY_ID is null) or
(RESTRICTION_TYPE = 'P' and LOTTERY_PERIOD_ID is not null and LOTTERY_PRIZE_CATEGORY_ID is null) or
(RESTRICTION_TYPE = 'C' and LOTTERY_PERIOD_ID is not null and LOTTERY_PRIZE_CATEGORY_ID is not null))
)
/

CREATE UNIQUE INDEX UIDX_DSC_LOTTERY_RESTRICTION_1 ON DSC_LOTTERY_RESTRICTION (LOTTERY_RESTRICTION_ID)
/

CREATE INDEX IDX_DSC_LOTTERY_RESTRICTION_1 ON DSC_LOTTERY_RESTRICTION (LOTTERY_ID)
/

CREATE INDEX IDX_DSC_LOTTERY_RESTRICTION_2 ON DSC_LOTTERY_RESTRICTION (SALESMAN_ID)
/

CREATE INDEX IDX_DSC_LOTTERY_RESTRICTION_3 ON DSC_LOTTERY_RESTRICTION (LOTTERY_PERIOD_ID)
/

CREATE INDEX IDX_DSC_LOTTERY_RESTRICTION_4 ON DSC_LOTTERY_RESTRICTION (LOTTERY_PRIZE_CATEGORY_ID)
/

CREATE UNIQUE INDEX UIDX_DSC_LOTTERY_RESTRICTION_2 ON DSC_LOTTERY_RESTRICTION (LOTTERY_ID,SALESMAN_ID,LOTTERY_PERIOD_ID,LOTTERY_PRIZE_CATEGORY_ID)
/

ALTER TABLE DSC_LOTTERY_RESTRICTION ADD CONSTRAINT PK_DSC_LOTTERY_RESTRICTION PRIMARY KEY (LOTTERY_RESTRICTION_ID)
   USING INDEX UIDX_DSC_LOTTERY_RESTRICTION_1
/

CREATE TRIGGER TI_DSC_LOTTERY_RESTRICTION
  BEFORE INSERT
  ON DSC_LOTTERY_RESTRICTION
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

CREATE TRIGGER TU_DSC_LOTTERY_RESTRICTION
  BEFORE UPDATE
  ON DSC_LOTTERY_RESTRICTION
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


ALTER TABLE DSC_SLOT_MACHINE_PREVIEW ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PREVIEW_1 FOREIGN KEY (LOTTERY_PERIOD_ID) REFERENCES DSC_SLOT_MACHINE_PERIOD (LOTTERY_PERIOD_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PREVIEW ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PREVIEW_2 FOREIGN KEY (USER_ID) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DSC_SM_PREVIEW_DRAW ADD CONSTRAINT REL_DSC_SM_PREVIEW_DRAW_1 FOREIGN KEY (SLOT_MACHINE_PREVIEW_ID) REFERENCES DSC_SLOT_MACHINE_PREVIEW (SLOT_MACHINE_PREVIEW_ID)
/
ALTER TABLE DSC_SM_PREVIEW_DRAW ADD CONSTRAINT REL_DSC_SM_PREVIEW_DRAW_2 FOREIGN KEY (LOTTERY_PRIZE_CATEGORY_ID) REFERENCES DSC_LOTTERY_PRIZE_CATEGORY (LOTTERY_PRIZE_CATEGORY_ID)
/
ALTER TABLE DSC_SM_PREVIEW_DRAW ADD CONSTRAINT REL_DSC_SM_PREVIEW_DRAW_3 FOREIGN KEY (LOTTERY_PRIZE_ID) REFERENCES DSC_LOTTERY_PRIZE (LOTTERY_PRIZE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PREVIEW ADD CONSTRAINT REL_DSC_SM_PREVIEW_3 FOREIGN KEY (NEXT_SLOT_MACHINE_IMAGE_ID) REFERENCES DSC_SLOT_MACHINE_IMAGE (SLOT_MACHINE_IMAGE_ID)
/
ALTER TABLE DSC_LOTTERY_RESTRICTION ADD CONSTRAINT REL_DSC_LOTTERY_RESTRICTION_1 FOREIGN KEY (LOTTERY_ID) REFERENCES DSC_LOTTERY (LOTTERY_ID)
/
ALTER TABLE DSC_LOTTERY_RESTRICTION ADD CONSTRAINT REL_DSC_LOTTERY_RESTRICTION_2 FOREIGN KEY (SALESMAN_ID) REFERENCES DSY_SALESMAN (SALESMAN_ID)
/
ALTER TABLE DSC_LOTTERY_RESTRICTION ADD CONSTRAINT REL_DSC_LOTTERY_RESTRICTION_3 FOREIGN KEY (LOTTERY_PERIOD_ID) REFERENCES DSC_LOTTERY_PERIOD (LOTTERY_PERIOD_ID)
/
ALTER TABLE DSC_LOTTERY_RESTRICTION ADD CONSTRAINT REL_DSC_LOTTERY_RESTRICTION_4 FOREIGN KEY (LOTTERY_PRIZE_CATEGORY_ID) REFERENCES DSC_LOTTERY_PRIZE_CATEGORY (LOTTERY_PRIZE_CATEGORY_ID)
/

