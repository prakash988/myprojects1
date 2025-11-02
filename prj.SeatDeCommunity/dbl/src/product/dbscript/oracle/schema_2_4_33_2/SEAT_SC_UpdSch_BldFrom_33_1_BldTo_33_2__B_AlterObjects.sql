/*
  Alter objects

  (c) 2017 Baader Computer, Roman Kunovsky
*/



ALTER TABLE DSC_LOTTERY_PRIZE_CATEGORY ADD (
  PRIZE_CATEGORY_IMAGE_ID Number(38,0),
  WON_PRIZE_CATEGORY_IMAGE_ID Number(38,0),
  PRIZE_WINNER_DESCRIPTION Varchar2(500 )
)
/


ALTER TABLE DSC_LOTTERY_PRIZE ADD (
  PRIZE_IMAGE_ID Number(38,0),
  WON_PRIZE_IMAGE_ID Number(38,0))
/



CREATE TABLE DSC_SLOT_MACHINE_PERIOD(
  LOTTERY_PERIOD_ID Number(38,0) NOT NULL,
  SLOT_MACHINE_INFO_ID Number(38,0) NOT NULL,
  SLOT_MACHINE_PANEL_ID Number(38,0) NOT NULL,
  SLOT_MACHINE_OVERVIEW_ID Number(38,0) NOT NULL,
  CURRENT_PRIZE_OVERVIEW_ID Number(38,0),
  WON_PRIZE_OVERVIEW_ID Number(38,0),
  COINS_PER_ATTEMPT Integer NOT NULL,
  EXTRA_COINS_PER_EXTRA_ATTEMPT Integer NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SLOT_MACHINE_PERIOD_1 ON DSC_SLOT_MACHINE_PERIOD (LOTTERY_PERIOD_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PERIOD_2 ON DSC_SLOT_MACHINE_PERIOD (SLOT_MACHINE_INFO_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PERIOD_3 ON DSC_SLOT_MACHINE_PERIOD (SLOT_MACHINE_PANEL_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PERIOD_4 ON DSC_SLOT_MACHINE_PERIOD (SLOT_MACHINE_OVERVIEW_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PERIOD_5 ON DSC_SLOT_MACHINE_PERIOD (CURRENT_PRIZE_OVERVIEW_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PERIOD_6 ON DSC_SLOT_MACHINE_PERIOD (WON_PRIZE_OVERVIEW_ID)
/

ALTER TABLE DSC_SLOT_MACHINE_PERIOD ADD CONSTRAINT PK_DSC_SLOT_MACHINE_PERIOD PRIMARY KEY (LOTTERY_PERIOD_ID)
/

CREATE TRIGGER TI_DSC_SLOT_MACHINE_PERIOD
  BEFORE INSERT
  ON DSC_SLOT_MACHINE_PERIOD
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

CREATE TRIGGER TU_DSC_SLOT_MACHINE_PERIOD
  BEFORE UPDATE
  ON DSC_SLOT_MACHINE_PERIOD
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

CREATE SEQUENCE S_DSC_SLOT_MACHINE_BUTTON
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_SLOT_MACHINE_BOX
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_SLOT_MACHINE_IMAGE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_SLOT_MACHINE_PANEL
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_SLOT_MACHINE_INFO
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_SLOT_MACHINE_OVERVIEW
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_SLOT_MACHINE_PUZZLE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_SM_PRIZE_OVERVIEW
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_SLOT_MACHINE_BUTTON(
  SLOT_MACHINE_BUTTON_ID Number(38,0) NOT NULL,
  X Integer NOT NULL,
  Y Integer NOT NULL,
  ENABLED_BUTTON_IMAGE_ID Number(38,0) NOT NULL,
  DISABLED_BUTTON_IMAGE_ID Number(38,0) NOT NULL,
  PRESSED_BUTTON_IMAGE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SLOT_MACHINE_BUTTON_1 ON DSC_SLOT_MACHINE_BUTTON (SLOT_MACHINE_BUTTON_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_BUTTON_2 ON DSC_SLOT_MACHINE_BUTTON (ENABLED_BUTTON_IMAGE_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_BUTTON_3 ON DSC_SLOT_MACHINE_BUTTON (DISABLED_BUTTON_IMAGE_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_BUTTON_4 ON DSC_SLOT_MACHINE_BUTTON (PRESSED_BUTTON_IMAGE_ID)
/

ALTER TABLE DSC_SLOT_MACHINE_BUTTON ADD CONSTRAINT PK_DSC_SLOT_MACHINE_BUTTON PRIMARY KEY (SLOT_MACHINE_BUTTON_ID)
   USING INDEX UIDX_DSC_SLOT_MACHINE_BUTTON_1
/

CREATE TRIGGER TI_DSC_SLOT_MACHINE_BUTTON
  BEFORE INSERT
  ON DSC_SLOT_MACHINE_BUTTON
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

CREATE TRIGGER TU_DSC_SLOT_MACHINE_BUTTON
  BEFORE UPDATE
  ON DSC_SLOT_MACHINE_BUTTON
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



CREATE TABLE DSC_SLOT_MACHINE_BOX(
  SLOT_MACHINE_BOX_ID Number(38,0) NOT NULL,
  X Integer NOT NULL,
  Y Integer NOT NULL,
  BACKGROUND_IMAGE_ID Number(38,0) NOT NULL,
  START_DELAY Integer NOT NULL,
  LEVER_X Integer,
  LEVER_Y Integer,
  LEVER_IMAGE_ID Number(38,0),
  LEVER_ANIMATION_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SLOT_MACHINE_BOX_1 ON DSC_SLOT_MACHINE_BOX (SLOT_MACHINE_BOX_ID)
/

CREATE UNIQUE INDEX IDX_DSC_SLOT_MACHINE_BOX_1 ON DSC_SLOT_MACHINE_BOX (BACKGROUND_IMAGE_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_BOX_2 ON DSC_SLOT_MACHINE_BOX (LEVER_IMAGE_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_BOX_3 ON DSC_SLOT_MACHINE_BOX (LEVER_ANIMATION_ID)
/

ALTER TABLE DSC_SLOT_MACHINE_BOX ADD CONSTRAINT PK_DSC_SLOT_MACHINE_BOX PRIMARY KEY (SLOT_MACHINE_BOX_ID)
   USING INDEX UIDX_DSC_SLOT_MACHINE_BOX_1
/

CREATE TRIGGER TI_DSC_SLOT_MACHINE_BOX
  BEFORE INSERT
  ON DSC_SLOT_MACHINE_BOX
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

CREATE TRIGGER TU_DSC_SLOT_MACHINE_BOX
  BEFORE UPDATE
  ON DSC_SLOT_MACHINE_BOX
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



CREATE TABLE DSC_SLOT_MACHINE_IMAGE(
  SLOT_MACHINE_IMAGE_ID Number(38,0) NOT NULL,
  SLOT_MACHINE_BOX_ID Number(38,0) NOT NULL,
  IMAGE_ID Number(38,0) NOT NULL,
  LOTTERY_PRIZE_CATEGORY_ID Number(38,0),
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SLOT_MACHINE_IMAGE_1 ON DSC_SLOT_MACHINE_IMAGE (SLOT_MACHINE_IMAGE_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_IMAGE_1 ON DSC_SLOT_MACHINE_IMAGE (SLOT_MACHINE_BOX_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_IMAGE_2 ON DSC_SLOT_MACHINE_IMAGE (IMAGE_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_IMAGE_3 ON DSC_SLOT_MACHINE_IMAGE (LOTTERY_PRIZE_CATEGORY_ID)
/

ALTER TABLE DSC_SLOT_MACHINE_IMAGE ADD CONSTRAINT PK_DSC_SLOT_MACHINE_IMAGE PRIMARY KEY (SLOT_MACHINE_IMAGE_ID)
   USING INDEX UIDX_DSC_SLOT_MACHINE_IMAGE_1
/

ALTER TABLE DSC_SLOT_MACHINE_IMAGE ADD CONSTRAINT AK_DSC_SLOT_MACHINE_IMAGE_1 UNIQUE (SLOT_MACHINE_BOX_ID,IMAGE_ID)
/

ALTER TABLE DSC_SLOT_MACHINE_IMAGE ADD CONSTRAINT AK_DSC_SLOT_MACHINE_IMAGE_2 UNIQUE (SLOT_MACHINE_BOX_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DSC_SLOT_MACHINE_IMAGE
  BEFORE INSERT
  ON DSC_SLOT_MACHINE_IMAGE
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

CREATE TRIGGER TU_DSC_SLOT_MACHINE_IMAGE
  BEFORE UPDATE
  ON DSC_SLOT_MACHINE_IMAGE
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



CREATE TABLE DSC_SLOT_MACHINE_PANEL(
  SLOT_MACHINE_PANEL_ID Number(38,0) NOT NULL,
  SLOT_MACHINE_BOX_ID Number(38,0) NOT NULL,
  BACKGROUND_IMAGE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SLOT_MACHINE_PANEL_1 ON DSC_SLOT_MACHINE_PANEL (SLOT_MACHINE_PANEL_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PANEL_1 ON DSC_SLOT_MACHINE_PANEL (SLOT_MACHINE_BOX_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PANEL_2 ON DSC_SLOT_MACHINE_PANEL (BACKGROUND_IMAGE_ID)
/

ALTER TABLE DSC_SLOT_MACHINE_PANEL ADD CONSTRAINT PK_DSC_SLOT_MACHINE_PANEL PRIMARY KEY (SLOT_MACHINE_PANEL_ID)
   USING INDEX UIDX_DSC_SLOT_MACHINE_PANEL_1
/

CREATE TRIGGER TI_DSC_SLOT_MACHINE_PANEL
  BEFORE INSERT
  ON DSC_SLOT_MACHINE_PANEL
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

CREATE TRIGGER TU_DSC_SLOT_MACHINE_PANEL
  BEFORE UPDATE
  ON DSC_SLOT_MACHINE_PANEL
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



CREATE TABLE DSC_SLOT_MACHINE_INFO(
  SLOT_MACHINE_INFO_ID Number(38,0) NOT NULL,
  TOP_LINE Varchar2(100 ),
  TITLE Varchar2(100 ),
  DESCRIPTION NVarchar2(2000),
  CURRENT_PRIZE_LABEL Varchar2(100 ),
  CURRENT_PRIZE_TEXT Varchar2(100 ),
  WINNING_SM_IMAGE_LABEL Varchar2(100 ),
  WINNING_SM_IMAGE_ID Number(38,0),
  COINS_PER_ATTEMPT_LABEL Varchar2(100 ),
  AVAILABLE_COINS_LABEL Varchar2(100 ),
  AVAILABLE_EXTRA_COINS_LABEL Varchar2(100 ),
  START_BUTTON_ID Number(38,0),
  EXTRA_START_BUTTON_ID Number(38,0),
  STOP_BUTTON_ID Number(38,0),
  BACKGROUND_COLOR_CODE Varchar2(20 ),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SLOT_MACHINE_INFO_1 ON DSC_SLOT_MACHINE_INFO (SLOT_MACHINE_INFO_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_INFO_1 ON DSC_SLOT_MACHINE_INFO (WINNING_SM_IMAGE_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_INFO_2 ON DSC_SLOT_MACHINE_INFO (START_BUTTON_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_INFO_3 ON DSC_SLOT_MACHINE_INFO (EXTRA_START_BUTTON_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_INFO_4 ON DSC_SLOT_MACHINE_INFO (STOP_BUTTON_ID)
/

ALTER TABLE DSC_SLOT_MACHINE_INFO ADD CONSTRAINT PK_DSC_SLOT_MACHINE_INFO PRIMARY KEY (SLOT_MACHINE_INFO_ID)
   USING INDEX UIDX_DSC_SLOT_MACHINE_INFO_1
/

CREATE TRIGGER TI_DSC_SLOT_MACHINE_INFO
  BEFORE INSERT
  ON DSC_SLOT_MACHINE_INFO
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

CREATE TRIGGER TU_DSC_SLOT_MACHINE_INFO
  BEFORE UPDATE
  ON DSC_SLOT_MACHINE_INFO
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



CREATE TABLE DSC_SLOT_MACHINE_OVERVIEW(
  SLOT_MACHINE_OVERVIEW_ID Number(38,0) NOT NULL,
  TITLE Varchar2(100 ),
  BACKGROUND_IMAGE_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SM_OVERVIEW_1 ON DSC_SLOT_MACHINE_OVERVIEW (SLOT_MACHINE_OVERVIEW_ID)
/

CREATE INDEX IDX_DSC_SM_OVERVIEW_1 ON DSC_SLOT_MACHINE_OVERVIEW (BACKGROUND_IMAGE_ID)
/

ALTER TABLE DSC_SLOT_MACHINE_OVERVIEW ADD CONSTRAINT PK_DSC_SLOT_MACHINE_OVERVIEW PRIMARY KEY (SLOT_MACHINE_OVERVIEW_ID)
   USING INDEX UIDX_DSC_SM_OVERVIEW_1
/

CREATE TRIGGER TI_DSC_SLOT_MACHINE_OVERVIEW
  BEFORE INSERT
  ON DSC_SLOT_MACHINE_OVERVIEW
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

CREATE TRIGGER TU_DSC_SLOT_MACHINE_OVERVIEW
  BEFORE UPDATE
  ON DSC_SLOT_MACHINE_OVERVIEW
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



CREATE TABLE DSC_SLOT_MACHINE_PUZZLE(
  SLOT_MACHINE_PUZZLE_ID Number(38,0) NOT NULL,
  SLOT_MACHINE_OVERVIEW_ID Number(38,0) NOT NULL,
  ACTIVE_SINCE Date NOT NULL,
  ACTIVE_IMAGE_ID Number(38,0) NOT NULL,
  DEFAULT_IMAGE_ID Number(38,0),
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SLOT_MACHINE_PUZZLE_1 ON DSC_SLOT_MACHINE_PUZZLE (SLOT_MACHINE_PUZZLE_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PUZZLE_1 ON DSC_SLOT_MACHINE_PUZZLE (SLOT_MACHINE_OVERVIEW_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PUZZLE_2 ON DSC_SLOT_MACHINE_PUZZLE (DEFAULT_IMAGE_ID)
/

CREATE INDEX IDX_DSC_SLOT_MACHINE_PUZZLE_3 ON DSC_SLOT_MACHINE_PUZZLE (ACTIVE_IMAGE_ID)
/

ALTER TABLE DSC_SLOT_MACHINE_PUZZLE ADD CONSTRAINT PK_DSC_SLOT_MACHINE_PUZZLE PRIMARY KEY (SLOT_MACHINE_PUZZLE_ID)
   USING INDEX UIDX_DSC_SLOT_MACHINE_PUZZLE_1
/

ALTER TABLE DSC_SLOT_MACHINE_PUZZLE ADD CONSTRAINT AK_DSC_SLOT_MACHINE_PUZZLE_1 UNIQUE (SLOT_MACHINE_OVERVIEW_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DSC_SLOT_MACHINE_PUZZLE
  BEFORE INSERT
  ON DSC_SLOT_MACHINE_PUZZLE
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

CREATE TRIGGER TU_DSC_SLOT_MACHINE_PUZZLE
  BEFORE UPDATE
  ON DSC_SLOT_MACHINE_PUZZLE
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



CREATE TABLE DSC_SM_PRIZE_OVERVIEW(
  SLOT_MACHINE_PRIZE_OVERVIEW_ID Number(38,0) NOT NULL,
  TITLE Varchar2(100 ),
  SUBTITLE Varchar2(100 ),
  DESCRIPTION Varchar2(500 ),
  BACKGROUND_IMAGE_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_SM_PRIZE_OVERVIEW_1 ON DSC_SM_PRIZE_OVERVIEW (SLOT_MACHINE_PRIZE_OVERVIEW_ID)
/

CREATE INDEX IDX_DSC_SM_PRIZE_OVERVIEW_1 ON DSC_SM_PRIZE_OVERVIEW (BACKGROUND_IMAGE_ID)
/

ALTER TABLE DSC_SM_PRIZE_OVERVIEW ADD CONSTRAINT PK_DSC_SM_PRIZE_OVERVIEW PRIMARY KEY (SLOT_MACHINE_PRIZE_OVERVIEW_ID)
   USING INDEX UIDX_DSC_SM_PRIZE_OVERVIEW_1
/

CREATE TRIGGER TI_DSC_SM_PRIZE_OVERVIEW
  BEFORE INSERT
  ON DSC_SM_PRIZE_OVERVIEW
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

CREATE TRIGGER TU_DSC_SM_PRIZE_OVERVIEW
  BEFORE UPDATE
  ON DSC_SM_PRIZE_OVERVIEW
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



ALTER TABLE DSC_SLOT_MACHINE_PERIOD ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PERIOD_1 FOREIGN KEY (LOTTERY_PERIOD_ID) REFERENCES DSC_LOTTERY_PERIOD (LOTTERY_PERIOD_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_BUTTON ADD CONSTRAINT REL_DSC_SLOT_MACHINE_BUTTON_2 FOREIGN KEY (ENABLED_BUTTON_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_BUTTON ADD CONSTRAINT REL_DSC_SLOT_MACHINE_BUTTON_3 FOREIGN KEY (DISABLED_BUTTON_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_BUTTON ADD CONSTRAINT REL_DSC_SLOT_MACHINE_BUTTON_4 FOREIGN KEY (PRESSED_BUTTON_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_BOX ADD CONSTRAINT REL_DSC_SLOT_MACHINE_BOX_1 FOREIGN KEY (BACKGROUND_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_BOX ADD CONSTRAINT REL_DSC_SLOT_MACHINE_BOX_2 FOREIGN KEY (LEVER_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_BOX ADD CONSTRAINT REL_DSC_SLOT_MACHINE_BOX_3 FOREIGN KEY (LEVER_ANIMATION_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_IMAGE ADD CONSTRAINT REL_DSC_SLOT_MACHINE_IMAGE_1 FOREIGN KEY (SLOT_MACHINE_BOX_ID) REFERENCES DSC_SLOT_MACHINE_BOX (SLOT_MACHINE_BOX_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_IMAGE ADD CONSTRAINT REL_DSC_SLOT_MACHINE_IMAGE_2 FOREIGN KEY (IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PANEL ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PANEL_1 FOREIGN KEY (SLOT_MACHINE_BOX_ID) REFERENCES DSC_SLOT_MACHINE_BOX (SLOT_MACHINE_BOX_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PANEL ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PANEL_2 FOREIGN KEY (BACKGROUND_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_INFO ADD CONSTRAINT REL_DSC_SLOT_MACHINE_INFO_1 FOREIGN KEY (WINNING_SM_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_INFO ADD CONSTRAINT REL_DSC_SLOT_MACHINE_INFO_2 FOREIGN KEY (START_BUTTON_ID) REFERENCES DSC_SLOT_MACHINE_BUTTON (SLOT_MACHINE_BUTTON_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_INFO ADD CONSTRAINT REL_DSC_SLOT_MACHINE_INFO_3 FOREIGN KEY (EXTRA_START_BUTTON_ID) REFERENCES DSC_SLOT_MACHINE_BUTTON (SLOT_MACHINE_BUTTON_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_INFO ADD CONSTRAINT REL_DSC_SLOT_MACHINE_INFO_4 FOREIGN KEY (STOP_BUTTON_ID) REFERENCES DSC_SLOT_MACHINE_BUTTON (SLOT_MACHINE_BUTTON_ID)
/
ALTER TABLE DSC_LOTTERY_PRIZE_CATEGORY ADD CONSTRAINT REL_DSC_LP_CATEGORY_2 FOREIGN KEY (PRIZE_CATEGORY_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_LOTTERY_PRIZE_CATEGORY ADD CONSTRAINT REL_DSC_LP_CATEGORY_3 FOREIGN KEY (WON_PRIZE_CATEGORY_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_LOTTERY_PRIZE ADD CONSTRAINT REL_DSC_LOTTERY_PRIZE_2 FOREIGN KEY (PRIZE_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_LOTTERY_PRIZE ADD CONSTRAINT REL_DSC_LOTTERY_PRIZE_3 FOREIGN KEY (WON_PRIZE_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PERIOD ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PERIOD_2 FOREIGN KEY (SLOT_MACHINE_INFO_ID) REFERENCES DSC_SLOT_MACHINE_INFO (SLOT_MACHINE_INFO_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PERIOD ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PERIOD_3 FOREIGN KEY (SLOT_MACHINE_PANEL_ID) REFERENCES DSC_SLOT_MACHINE_PANEL (SLOT_MACHINE_PANEL_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_OVERVIEW ADD CONSTRAINT REL_DSC_SM_OVERVIEW_1 FOREIGN KEY (BACKGROUND_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PUZZLE ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PUZZLE_1 FOREIGN KEY (SLOT_MACHINE_OVERVIEW_ID) REFERENCES DSC_SLOT_MACHINE_OVERVIEW (SLOT_MACHINE_OVERVIEW_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PUZZLE ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PUZZLE_2 FOREIGN KEY (DEFAULT_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PUZZLE ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PUZZLE_3 FOREIGN KEY (ACTIVE_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PERIOD ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PERIOD_4 FOREIGN KEY (SLOT_MACHINE_OVERVIEW_ID) REFERENCES DSC_SLOT_MACHINE_OVERVIEW (SLOT_MACHINE_OVERVIEW_ID)
/
ALTER TABLE DSC_SM_PRIZE_OVERVIEW ADD CONSTRAINT REL_DSC_SM_PRIZE_OVERVIEW_1 FOREIGN KEY (BACKGROUND_IMAGE_ID) REFERENCES DRE_IMAGE (IMAGE_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PERIOD ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PERIOD_5 FOREIGN KEY (CURRENT_PRIZE_OVERVIEW_ID) REFERENCES DSC_SM_PRIZE_OVERVIEW (SLOT_MACHINE_PRIZE_OVERVIEW_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_PERIOD ADD CONSTRAINT REL_DSC_SLOT_MACHINE_PERIOD_6 FOREIGN KEY (WON_PRIZE_OVERVIEW_ID) REFERENCES DSC_SM_PRIZE_OVERVIEW (SLOT_MACHINE_PRIZE_OVERVIEW_ID)
/
ALTER TABLE DSC_SLOT_MACHINE_IMAGE ADD CONSTRAINT REL_DSC_SLOT_MACHINE_IMAGE_3 FOREIGN KEY (LOTTERY_PRIZE_CATEGORY_ID) REFERENCES DSC_LOTTERY_PRIZE_CATEGORY (LOTTERY_PRIZE_CATEGORY_ID)
/


