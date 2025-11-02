/*
  Alter objects

  (c) 2018 Baader Computer, Roman Kunovsky
*/


ALTER TABLE LCU_CC_STRUCTURE_ITEM ADD (IS_PUBLISHED Number(1,0))
/

update LCU_CC_STRUCTURE_ITEM
set IS_PUBLISHED = ACTIVE;

commit;

ALTER TABLE LCU_CC_STRUCTURE_ITEM MODIFY IS_PUBLISHED Number(1,0) NOT NULL
/

ALTER TABLE LCU_CC_STRUCTURE_ITEM ADD CONSTRAINT CHECK_LCU_CC_STRUCTURE_ITEM_1 CHECK ((ACTIVE = 1 and IS_PUBLISHED = 1) or (ACTIVE = 0))
/



CREATE TABLE QRZ_JOB_DETAILS(
  SCHED_NAME Varchar2(120 ) NOT NULL,
  JOB_NAME Varchar2(200 ) NOT NULL,
  JOB_GROUP Varchar2(200 ) NOT NULL,
  DESCRIPTION Varchar2(250 ),
  JOB_CLASS_NAME Varchar2(250 ) NOT NULL,
  IS_DURABLE Varchar2(1 ) NOT NULL,
  IS_NONCONCURRENT Varchar2(1 ) NOT NULL,
  IS_UPDATE_DATA Varchar2(1 ) NOT NULL,
  REQUESTS_RECOVERY Varchar2(1 ) NOT NULL,
  JOB_DATA Blob,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_JOB_DETAILS_1 ON QRZ_JOB_DETAILS (SCHED_NAME,JOB_NAME,JOB_GROUP)
/

CREATE INDEX IDX_QRZ_JOB_DETAILS_1 ON QRZ_JOB_DETAILS (SCHED_NAME,REQUESTS_RECOVERY)
/

CREATE INDEX IDX_QRZ_JOB_DETAILS_2 ON QRZ_JOB_DETAILS (SCHED_NAME,JOB_GROUP)
/

ALTER TABLE QRZ_JOB_DETAILS ADD CONSTRAINT PK_QRZ_JOB_DETAILS PRIMARY KEY (SCHED_NAME,JOB_NAME,JOB_GROUP)
   USING INDEX UIDX_QRZ_JOB_DETAILS_1
/

CREATE TRIGGER TI_QRZ_JOB_DETAILS
  BEFORE INSERT
  ON QRZ_JOB_DETAILS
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

CREATE TRIGGER TU_QRZ_JOB_DETAILS
  BEFORE UPDATE
  ON QRZ_JOB_DETAILS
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



CREATE TABLE QRZ_TRIGGERS(
  SCHED_NAME Varchar2(120 ) NOT NULL,
  TRIGGER_NAME Varchar2(200 ) NOT NULL,
  TRIGGER_GROUP Varchar2(200 ) NOT NULL,
  JOB_NAME Varchar2(200 ) NOT NULL,
  JOB_GROUP Varchar2(200 ) NOT NULL,
  DESCRIPTION Varchar2(250 ),
  NEXT_FIRE_TIME Number(13,0),
  PREV_FIRE_TIME Number(13,0),
  PRIORITY Number(13,0),
  TRIGGER_STATE Varchar2(16 ),
  TRIGGER_TYPE Varchar2(8 ),
  START_TIME Number(13,0),
  END_TIME Number(13,0),
  CALENDAR_NAME Varchar2(200 ),
  MISFIRE_INSTR Number(2,0),
  JOB_DATA Blob,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_TRIGGERS_1 ON QRZ_TRIGGERS (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
/

CREATE INDEX IDX_QRZ_TRIGGERS_1 ON QRZ_TRIGGERS (SCHED_NAME,JOB_NAME,JOB_GROUP)
/

CREATE INDEX IDX_QRZ_TRIGGERS_2 ON QRZ_TRIGGERS (SCHED_NAME,JOB_GROUP)
/

CREATE INDEX IDX_QRZ_TRIGGERS_3 ON QRZ_TRIGGERS (SCHED_NAME,CALENDAR_NAME)
/

CREATE INDEX IDX_QRZ_TRIGGERS_4 ON QRZ_TRIGGERS (SCHED_NAME,TRIGGER_GROUP)
/

CREATE INDEX IDX_QRZ_TRIGGERS_5 ON QRZ_TRIGGERS (SCHED_NAME,TRIGGER_STATE)
/

CREATE INDEX IDX_QRZ_TRIGGERS_6 ON QRZ_TRIGGERS (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP,TRIGGER_STATE)
/

CREATE INDEX IDX_QRZ_TRIGGERS_7 ON QRZ_TRIGGERS (SCHED_NAME,TRIGGER_GROUP,TRIGGER_STATE)
/

CREATE INDEX IDX_QRZ_TRIGGERS_8 ON QRZ_TRIGGERS (SCHED_NAME,NEXT_FIRE_TIME)
/

CREATE INDEX IDX_QRZ_TRIGGERS_9 ON QRZ_TRIGGERS (SCHED_NAME,TRIGGER_STATE,NEXT_FIRE_TIME)
/

CREATE INDEX IDX_QRZ_TRIGGERS_10 ON QRZ_TRIGGERS (SCHED_NAME,MISFIRE_INSTR,NEXT_FIRE_TIME)
/

CREATE INDEX IDX_QRZ_TRIGGERS_11 ON QRZ_TRIGGERS (SCHED_NAME,MISFIRE_INSTR,NEXT_FIRE_TIME,TRIGGER_STATE)
/

CREATE INDEX IDX_QRZ_TRIGGERS_12 ON QRZ_TRIGGERS (SCHED_NAME,MISFIRE_INSTR,NEXT_FIRE_TIME,TRIGGER_GROUP,TRIGGER_STATE)
/

ALTER TABLE QRZ_TRIGGERS ADD CONSTRAINT PK_QRZ_TRIGGERS PRIMARY KEY (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
   USING INDEX UIDX_QRZ_TRIGGERS_1
/

CREATE TRIGGER TI_QRZ_TRIGGERS
  BEFORE INSERT
  ON QRZ_TRIGGERS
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

CREATE TRIGGER TU_QRZ_TRIGGERS
  BEFORE UPDATE
  ON QRZ_TRIGGERS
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



CREATE TABLE QRZ_SIMPLE_TRIGGERS(
  SCHED_NAME Varchar2(120 ) NOT NULL,
  TRIGGER_NAME Varchar2(200 ) NOT NULL,
  TRIGGER_GROUP Varchar2(200 ) NOT NULL,
  REPEAT_COUNT Number(7,0) NOT NULL,
  REPEAT_INTERVAL Number(12,0) NOT NULL,
  TIMES_TRIGGERED Number(10,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_SIMPLE_TRIGGERS_1 ON QRZ_SIMPLE_TRIGGERS (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
/

ALTER TABLE QRZ_SIMPLE_TRIGGERS ADD CONSTRAINT PK_QRZ_SIMPLE_TRIGGERS PRIMARY KEY (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
   USING INDEX UIDX_QRZ_SIMPLE_TRIGGERS_1
/

CREATE TRIGGER TI_QRZ_SIMPLE_TRIGGERS
  BEFORE INSERT
  ON QRZ_SIMPLE_TRIGGERS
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

CREATE TRIGGER TU_QRZ_SIMPLE_TRIGGERS
  BEFORE UPDATE
  ON QRZ_SIMPLE_TRIGGERS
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



CREATE TABLE QRZ_CRON_TRIGGERS(
  SCHED_NAME Varchar2(120 ) NOT NULL,
  TRIGGER_NAME Varchar2(200 ) NOT NULL,
  TRIGGER_GROUP Varchar2(200 ) NOT NULL,
  CRON_EXPRESSION Varchar2(120 ) NOT NULL,
  TIME_ZONE_ID Varchar2(80 ),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_CRON_TRIGGERS_1 ON QRZ_CRON_TRIGGERS (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
/

ALTER TABLE QRZ_CRON_TRIGGERS ADD CONSTRAINT PK_QRZ_CRON_TRIGGERS PRIMARY KEY (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
   USING INDEX UIDX_QRZ_CRON_TRIGGERS_1
/

CREATE TRIGGER TI_QRZ_CRON_TRIGGERS
  BEFORE INSERT
  ON QRZ_CRON_TRIGGERS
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

CREATE TRIGGER TU_QRZ_CRON_TRIGGERS
  BEFORE UPDATE
  ON QRZ_CRON_TRIGGERS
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



CREATE TABLE QRZ_CALENDARS(
  SCHED_NAME Varchar2(120 ) NOT NULL,
  CALENDAR_NAME Varchar2(200 ) NOT NULL,
  CALENDAR Blob,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_CALENDARS_1 ON QRZ_CALENDARS (SCHED_NAME,CALENDAR_NAME)
/

ALTER TABLE QRZ_CALENDARS ADD CONSTRAINT PK_QRZ_CALENDARS PRIMARY KEY (SCHED_NAME,CALENDAR_NAME)
   USING INDEX UIDX_QRZ_CALENDARS_1
/

CREATE TRIGGER TI_QRZ_CALENDARS
  BEFORE INSERT
  ON QRZ_CALENDARS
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

CREATE TRIGGER TU_QRZ_CALENDARS
  BEFORE UPDATE
  ON QRZ_CALENDARS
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



CREATE TABLE QRZ_PAUSED_TRIGGER_GRPS(
  SCHED_NAME Varchar2(120 ) NOT NULL,
  TRIGGER_GROUP Varchar2(200 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_PAUSED_TRIGGER_GRPS_1 ON QRZ_PAUSED_TRIGGER_GRPS (SCHED_NAME,TRIGGER_GROUP)
/

ALTER TABLE QRZ_PAUSED_TRIGGER_GRPS ADD CONSTRAINT PK_QRZ_PAUSED_TRIGGER_GRPS PRIMARY KEY (SCHED_NAME,TRIGGER_GROUP)
   USING INDEX UIDX_QRZ_PAUSED_TRIGGER_GRPS_1
/

CREATE TRIGGER TI_QRZ_PAUSED_TRIGGER_GRPS
  BEFORE INSERT
  ON QRZ_PAUSED_TRIGGER_GRPS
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

CREATE TRIGGER TU_QRZ_PAUSED_TRIGGER_GRPS
  BEFORE UPDATE
  ON QRZ_PAUSED_TRIGGER_GRPS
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



CREATE TABLE QRZ_SIMPROP_TRIGGERS(
  SCHED_NAME Varchar2(120 ) NOT NULL,
  TRIGGER_NAME Varchar2(200 ) NOT NULL,
  TRIGGER_GROUP Varchar2(200 ) NOT NULL,
  STR_PROP_1 Varchar2(512 ),
  STR_PROP_2 Varchar2(512 ),
  STR_PROP_3 Varchar2(512 ),
  INT_PROP_1 Number(10,0),
  INT_PROP_2 Number(10,0),
  LONG_PROP_1 Number(13,0),
  LONG_PROP_2 Number(13,0),
  DEC_PROP_1 Number(13,4),
  DEC_PROP_2 Number(13,4),
  BOOL_PROP_1 Varchar2(1 ),
  BOOL_PROP_2 Varchar2(1 ),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_SIMPROP_TRIGGERS_1 ON QRZ_SIMPROP_TRIGGERS (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
/

ALTER TABLE QRZ_SIMPROP_TRIGGERS ADD CONSTRAINT PK_QRZ_SIMPROP_TRIGGERS PRIMARY KEY (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
   USING INDEX UIDX_QRZ_SIMPROP_TRIGGERS_1
/

CREATE TRIGGER TI_QRZ_SIMPROP_TRIGGERS
  BEFORE INSERT
  ON QRZ_SIMPROP_TRIGGERS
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

CREATE TRIGGER TU_QRZ_SIMPROP_TRIGGERS
  BEFORE UPDATE
  ON QRZ_SIMPROP_TRIGGERS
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



CREATE TABLE QRZ_BLOB_TRIGGERS(
  SCHED_NAME Varchar2(120 ) NOT NULL,
  TRIGGER_NAME Varchar2(200 ) NOT NULL,
  TRIGGER_GROUP Varchar2(200 ) NOT NULL,
  BLOB_DATA Blob,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_BLOB_TRIGGERS_1 ON QRZ_BLOB_TRIGGERS (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
/

ALTER TABLE QRZ_BLOB_TRIGGERS ADD CONSTRAINT PK_QRZ_BLOB_TRIGGERS PRIMARY KEY (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
   USING INDEX UIDX_QRZ_BLOB_TRIGGERS_1
/

CREATE TRIGGER TI_QRZ_BLOB_TRIGGERS
  BEFORE INSERT
  ON QRZ_BLOB_TRIGGERS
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

CREATE TRIGGER TU_QRZ_BLOB_TRIGGERS
  BEFORE UPDATE
  ON QRZ_BLOB_TRIGGERS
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



CREATE TABLE QRZ_FIRED_TRIGGERS(
  SCHED_NAME Varchar2(512 ) NOT NULL,
  ENTRY_ID Varchar2(95 ) NOT NULL,
  TRIGGER_NAME Varchar2(200 ) NOT NULL,
  TRIGGER_GROUP Varchar2(200 ) NOT NULL,
  INSTANCE_NAME Varchar2(200 ) NOT NULL,
  FIRED_TIME Number(13,0) NOT NULL,
  SCHED_TIME Number(13,0) NOT NULL,
  PRIORITY Number(13,0) NOT NULL,
  STATE Varchar2(16 ) NOT NULL,
  JOB_NAME Varchar2(200 ),
  JOB_GROUP Varchar2(200 ),
  IS_NONCONCURRENT Varchar2(1 ),
  REQUESTS_RECOVERY Varchar2(1 ),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_FIRED_TRIGGERS_1 ON QRZ_FIRED_TRIGGERS (SCHED_NAME,ENTRY_ID)
/

CREATE INDEX IDX_QRZ_FIRED_TRIGGERS_1 ON QRZ_FIRED_TRIGGERS (SCHED_NAME,INSTANCE_NAME)
/

CREATE INDEX IDX_QRZ_FIRED_TRIGGERS_2 ON QRZ_FIRED_TRIGGERS (SCHED_NAME,INSTANCE_NAME,REQUESTS_RECOVERY)
/

CREATE INDEX IDX_QRZ_FIRED_TRIGGERS_3 ON QRZ_FIRED_TRIGGERS (SCHED_NAME,JOB_NAME,JOB_GROUP)
/

CREATE INDEX IDX_QRZ_FIRED_TRIGGERS_4 ON QRZ_FIRED_TRIGGERS (SCHED_NAME,JOB_GROUP)
/

CREATE INDEX IDX_QRZ_FIRED_TRIGGERS_5 ON QRZ_FIRED_TRIGGERS (SCHED_NAME,TRIGGER_NAME,TRIGGER_GROUP)
/

CREATE INDEX IDX_QRZ_FIRED_TRIGGERS_6 ON QRZ_FIRED_TRIGGERS (SCHED_NAME,TRIGGER_GROUP)
/

ALTER TABLE QRZ_FIRED_TRIGGERS ADD CONSTRAINT PK_QRZ_FIRED_TRIGGERS PRIMARY KEY (SCHED_NAME,ENTRY_ID)
   USING INDEX UIDX_QRZ_FIRED_TRIGGERS_1
/

CREATE TRIGGER TI_QRZ_FIRED_TRIGGERS
  BEFORE INSERT
  ON QRZ_FIRED_TRIGGERS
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

CREATE TRIGGER TU_QRZ_FIRED_TRIGGERS
  BEFORE UPDATE
  ON QRZ_FIRED_TRIGGERS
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



CREATE TABLE QRZ_SCHEDULER_STATE(
  SCHED_NAME Varchar2(120 ) NOT NULL,
  INSTANCE_NAME Varchar2(200 ) NOT NULL,
  LAST_CHECKIN_TIME Number(13,0) NOT NULL,
  CHECKIN_INTERVAL Number(13,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_SCHEDULER_STATE_1 ON QRZ_SCHEDULER_STATE (SCHED_NAME,INSTANCE_NAME)
/

ALTER TABLE QRZ_SCHEDULER_STATE ADD CONSTRAINT PK_QRZ_SCHEDULER_STATE PRIMARY KEY (SCHED_NAME,INSTANCE_NAME)
   USING INDEX UIDX_QRZ_SCHEDULER_STATE_1
/

CREATE TRIGGER TI_QRZ_SCHEDULER_STATE
  BEFORE INSERT
  ON QRZ_SCHEDULER_STATE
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

CREATE TRIGGER TU_QRZ_SCHEDULER_STATE
  BEFORE UPDATE
  ON QRZ_SCHEDULER_STATE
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



CREATE TABLE QRZ_LOCKS(
  SCHED_NAME Varchar2(120 ) NOT NULL,
  LOCK_NAME Varchar2(200 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_QRZ_LOCKS_1 ON QRZ_LOCKS (SCHED_NAME,LOCK_NAME)
/

ALTER TABLE QRZ_LOCKS ADD CONSTRAINT PK_QRZ_LOCKS PRIMARY KEY (SCHED_NAME,LOCK_NAME)
   USING INDEX UIDX_QRZ_LOCKS_1
/

CREATE TRIGGER TI_QRZ_LOCKS
  BEFORE INSERT
  ON QRZ_LOCKS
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

CREATE TRIGGER TU_QRZ_LOCKS
  BEFORE UPDATE
  ON QRZ_LOCKS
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

CREATE OR REPLACE VIEW V_CUSTOMER_CATEGORY_STRUCTURE
  (CC_STRUCTURE_ID,
IS_ACTIVE,
CREATE_DATE,
CUSTOMER_CATEGORY_ID,
PARENT_CUSTOMER_CATEGORY_ID,
CUSTOMER_CATEGORY_NAME,
CUSTOMER_CATEGORY_CODE,
SORT_ORDER)


 AS
  select
  ccs.CC_STRUCTURE_ID,
  ccs.ACTIVE as IS_ACTIVE,
  ccs.CREATE_DATE,
  cc.CUSTOMER_CATEGORY_ID,
  ccsi.PARENT_CUSTOMER_CATEGORY_ID,
  coalesce(ccsi.CUSTOMER_CATEGORY_NAME, cc.CUSTOMER_CATEGORY_NAME) AS CUSTOMER_CATEGORY_NAME,
  coalesce(ccsi.CUSTOMER_CATEGORY_CODE, cc.CUSTOMER_CATEGORY_CODE) AS CUSTOMER_CATEGORY_CODE,
  ccsi.SORT_ORDER
from LCU_CC_STRUCTURE ccs
     join LCU_CC_STRUCTURE_ITEM ccsi on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
     join LCU_CUSTOMER_CATEGORY cc on (ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID)
where (ccsi.IS_PUBLISHED = 1)
order by ccs.CC_STRUCTURE_ID, ccsi.SORT_ORDER;

/

CREATE OR REPLACE VIEW V_GS_CC_STRUCTURE
  (CC_STRUCTURE_ID,
IS_ACTIVE,
CREATE_DATE,
CUSTOMER_CATEGORY_ID,
PARENT_CUSTOMER_CATEGORY_ID,
CUSTOMER_CATEGORY_NAME,
CUSTOMER_CATEGORY_CODE,
SORT_ORDER)
 AS
  select 
  vccs.CC_STRUCTURE_ID,
  vccs.IS_ACTIVE,
  vccs.CREATE_DATE,
  vccs.CUSTOMER_CATEGORY_ID,
  vccs.PARENT_CUSTOMER_CATEGORY_ID,
  vccs.CUSTOMER_CATEGORY_NAME,
  vccs.CUSTOMER_CATEGORY_CODE,
  vccs.SORT_ORDER
from V_CUSTOMER_CATEGORY_STRUCTURE vccs
     join LCU_CC_STRUCTURE ccs on (ccs.CC_STRUCTURE_ID = vccs.CC_STRUCTURE_ID)
where ccs.ACTIVE = 1;
/


CREATE OR REPLACE VIEW V_CUSTOMER_CATEGORY_LEAF
  (CC_STRUCTURE_ID, 
VALID_SINCE,
VALID_UNTIL, 
CUSTOMER_CATEGORY_ID,
CUSTOMER_CATEGORY_2_LEVEL_ID,
CUSTOMER_CATEGORY_NAME,
CUSTOMER_CATEGORY_CODE,
SORT_ORDER)

 AS
  select
  ccs.CC_STRUCTURE_ID as CC_STRUCTURE_ID, 
  ccs.VALID_SINCE as VALID_SINCE,
  ccs.VALID_UNTIL as VALID_UNTIL, 
  cc.CUSTOMER_CATEGORY_ID as CUSTOMER_CATEGORY_ID,
  resolveCustomerCategory2Level(ccsi.CC_STRUCTURE_ID, ccsi.CUSTOMER_CATEGORY_ID) as CUSTOMER_CATEGORY_2_LEVEL_ID,
  coalesce(ccsi.CUSTOMER_CATEGORY_NAME, cc.CUSTOMER_CATEGORY_NAME) AS CUSTOMER_CATEGORY_NAME,
  coalesce(ccsi.CUSTOMER_CATEGORY_CODE, cc.CUSTOMER_CATEGORY_CODE) AS CUSTOMER_CATEGORY_CODE,
  ccsi.SORT_ORDER as SORT_ORDER
from LCU_CC_STRUCTURE ccs
     join LCU_CC_STRUCTURE_ITEM ccsi on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
     join LCU_CUSTOMER_CATEGORY cc on (ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID)
where (ccsi.IS_PUBLISHED = 1) and not exists (select 1 from LCU_CC_STRUCTURE_ITEM pccsi where pccsi.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID and pccsi.PARENT_CUSTOMER_CATEGORY_ID = ccsi.CUSTOMER_CATEGORY_ID)
order by ccs.CC_STRUCTURE_ID, ccsi.SORT_ORDER
/



CREATE OR REPLACE VIEW V_CUSTOMER_CATEGORY_2ND_LEVEL
  (CC_STRUCTURE_ID,
VALID_SINCE,
VALID_UNTIL,  
CUSTOMER_CATEGORY_ID,
CUSTOMER_CATEGORY_NAME,
CUSTOMER_CATEGORY_CODE,
SORT_ORDER)

 AS
  select
  ccs.CC_STRUCTURE_ID as CC_STRUCTURE_ID,
  ccs.VALID_SINCE as VALID_SINCE,
  ccs.VALID_UNTIL as VALID_UNTIL,  
  cc.CUSTOMER_CATEGORY_ID as CUSTOMER_CATEGORY_ID,
  coalesce(ccsi.CUSTOMER_CATEGORY_NAME, cc.CUSTOMER_CATEGORY_NAME) AS CUSTOMER_CATEGORY_NAME,
  coalesce(ccsi.CUSTOMER_CATEGORY_CODE, cc.CUSTOMER_CATEGORY_CODE) AS CUSTOMER_CATEGORY_CODE,
  ccsi.SORT_ORDER as SORT_ORDER
from LCU_CC_STRUCTURE ccs
     join LCU_CC_STRUCTURE_ITEM ccsi on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
     join LCU_CUSTOMER_CATEGORY cc on (ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID)
where (ccsi.IS_PUBLISHED = 1) and exists (select 1 from LCU_CC_STRUCTURE_ITEM pccsi where pccsi.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID and pccsi.CUSTOMER_CATEGORY_ID = ccsi.PARENT_CUSTOMER_CATEGORY_ID and pccsi.PARENT_CUSTOMER_CATEGORY_ID is null)
order by ccs.CC_STRUCTURE_ID, ccsi.SORT_ORDER

/


ALTER TABLE QRZ_TRIGGERS ADD CONSTRAINT REL_QRZ_TRIGGERS_1 FOREIGN KEY (SCHED_NAME, JOB_NAME, JOB_GROUP) REFERENCES QRZ_JOB_DETAILS (SCHED_NAME, JOB_NAME, JOB_GROUP)
/
ALTER TABLE QRZ_SIMPLE_TRIGGERS ADD CONSTRAINT REL_QRZ_SIMPLE_TRIGGERS_1 FOREIGN KEY (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP) REFERENCES QRZ_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP)
/
ALTER TABLE QRZ_CRON_TRIGGERS ADD CONSTRAINT REL_QRZ_CRON_TRIGGERS_1 FOREIGN KEY (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP) REFERENCES QRZ_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP)
/
ALTER TABLE QRZ_SIMPROP_TRIGGERS ADD CONSTRAINT REL_QRZ_SIMPROP_TRIGGERS_1 FOREIGN KEY (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP) REFERENCES QRZ_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP)
/
ALTER TABLE QRZ_BLOB_TRIGGERS ADD CONSTRAINT REL_QRZ_BLOB_TRIGGERS_1 FOREIGN KEY (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP) REFERENCES QRZ_TRIGGERS (SCHED_NAME, TRIGGER_NAME, TRIGGER_GROUP)
/

