/*
  Alter objects

  (c) 2017 Baader Computer, Roman Kunovsky
*/


DROP SEQUENCE S_DSC_LOTTERY_PRIZE_KIND
/

ALTER TABLE DSC_LOTTERY_DRAW DROP CONSTRAINT REL_DSC_LOTTERY_DRAW_5
/

ALTER TABLE DSC_LOTTERY_PRIZE_KIND DROP CONSTRAINT REL_DSC_LOTTERY_PRIZE_KIND_1
/

DROP TRIGGER TU_DSC_LOTTERY_PRIZE_KIND
/

DROP TRIGGER TI_DSC_LOTTERY_PRIZE_KIND
/

DROP INDEX IDX_DSC_LOTTERY_PRIZE_KIND_1
/

ALTER TABLE DSC_LOTTERY_PRIZE_KIND DROP CONSTRAINT PK_DSC_LOTTERY_PRIZE_KIND
/

DROP INDEX UIDX_DSC_LOTTERY_PRIZE_KIND_1
/

ALTER TABLE DSC_LOTTERY_PRIZE_KIND DROP CONSTRAINT AK_DSC_LOTTERY_PRIZE_KIND_2
/

ALTER TABLE DSC_LOTTERY_PRIZE_KIND DROP CONSTRAINT AK_DSC_LOTTERY_PRIZE_KIND_1
/

DROP TABLE DSC_LOTTERY_PRIZE_KIND
/



DROP INDEX IDX_DSC_LOTTERY_DRAW_5
/

ALTER TABLE DSC_LOTTERY_DRAW DROP
(
  LOTTERY_PRIZE_KIND_ID
)
/

ALTER TABLE DSC_LOTTERY_PRIZE DROP
(
  PRIZE_KIND_DESCRIPTION,
  PRIZE_TYPE
)
/




ALTER TABLE DSC_SLOT_MACHINE_PERIOD ADD (
  SLOT_MACHINE_PERIOD_STATE Char(1 ) 
        CONSTRAINT SM_PERIOD_STATE_CHECK CHECK (SLOT_MACHINE_PERIOD_STATE in ('I', 'R', 'P'))
)
/

update DSC_SLOT_MACHINE_PERIOD
set SLOT_MACHINE_PERIOD_STATE = (case 
  when exists (select 1 from DSC_LOTTERY_PERIOD lp where lp.LOTTERY_PERIOD_ID = DSC_SLOT_MACHINE_PERIOD.LOTTERY_PERIOD_ID and lp.ACTIVE = 1) then 'P'
  else 'I'
end);


commit;

ALTER TABLE DSC_SLOT_MACHINE_PERIOD MODIFY SLOT_MACHINE_PERIOD_STATE NOT NULL
/


ALTER TABLE DSC_LOTTERY_PERIOD DROP
(
  ACTIVE
)
/

ALTER TABLE DSY_CUSTOM_WIDGET DROP CONSTRAINT CUSTOM_WIDGET_LINK_TYPE_CHECK
/

ALTER TABLE DSY_CUSTOM_WIDGET ADD CONSTRAINT CUSTOM_WIDGET_LINK_TYPE_CHECK CHECK (LINK_TYPE in ('P', 'C', 'S'))
/

ALTER TABLE DSY_CUSTOM_WIDGET ADD COMPETITION_ID Number(38,0)
/

ALTER TABLE DSY_CUSTOM_WIDGET ADD CONSTRAINT CHECK_DSY_CUSTOM_WIDGET_1 CHECK ((IS_LINK = 0 and LINK_TYPE is null and LINK_URL is null and COMPETITION_ID is null) or
(IS_LINK = 1 and (
  (LINK_TYPE = 'S' and LINK_URL is null and COMPETITION_ID is not null) or
  (LINK_TYPE in ('P', 'C') and LINK_URL is not null and COMPETITION_ID is null)
)))
/

CREATE INDEX IDX_DSY_CUSTOM_WIDGET_2 ON DSY_CUSTOM_WIDGET (COMPETITION_ID)
/


ALTER TABLE DSC_SLOT_MACHINE_IMAGE ADD TITLE Varchar2(100 )
/


CREATE SEQUENCE S_DSC_LOTTERY_PRIZE_PARAM_DEF
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_LP_PARAM_DEF_OPTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSC_LP_PARAM_VALUE
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_LOTTERY_PRIZE_PARAM_DEF(
  LOTTERY_PRIZE_PARAM_DEF_ID Number(38,0) NOT NULL,
  LOTTERY_PRIZE_ID Number(38,0) NOT NULL,
  PARAMETER_NAME Varchar2(200 ) NOT NULL,
  PARAMETER_TYPE Char(1 ) NOT NULL
        CONSTRAINT LP_PARAMETER_TYPE_CHECK CHECK (PARAMETER_TYPE in ('E', 'O')),
  IS_MANDATORY Number(1,0) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_LP_PARAM_DEF_1 ON DSC_LOTTERY_PRIZE_PARAM_DEF (LOTTERY_PRIZE_PARAM_DEF_ID)
/

CREATE INDEX IDX_DSC_LP_PARAM_DEF_1 ON DSC_LOTTERY_PRIZE_PARAM_DEF (LOTTERY_PRIZE_ID)
/

ALTER TABLE DSC_LOTTERY_PRIZE_PARAM_DEF ADD CONSTRAINT PK_DSC_LOTTERY_PRIZE_PARAM_DEF PRIMARY KEY (LOTTERY_PRIZE_PARAM_DEF_ID)
   USING INDEX UIDX_DSC_LP_PARAM_DEF_1
/

ALTER TABLE DSC_LOTTERY_PRIZE_PARAM_DEF ADD CONSTRAINT AK_DSC_LP_PARAM_DEF_1 UNIQUE (LOTTERY_PRIZE_ID,PARAMETER_NAME)
/

ALTER TABLE DSC_LOTTERY_PRIZE_PARAM_DEF ADD CONSTRAINT AK_DSC_LP_PARAM_DEF_2 UNIQUE (LOTTERY_PRIZE_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DSC_LOTTERY_PRIZE_PARAM_DEF
  BEFORE INSERT
  ON DSC_LOTTERY_PRIZE_PARAM_DEF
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

CREATE TRIGGER TU_DSC_LOTTERY_PRIZE_PARAM_DEF
  BEFORE UPDATE
  ON DSC_LOTTERY_PRIZE_PARAM_DEF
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



CREATE TABLE DSC_LP_PARAM_DEF_OPTION(
  LP_PARAM_DEF_OPTION_ID Number(38,0) NOT NULL,
  LOTTERY_PRIZE_PARAM_DEF_ID Number(38,0) NOT NULL,
  VALUE Varchar2(200 ) NOT NULL,
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_LP_PARAM_DEF_OPTION_1 ON DSC_LP_PARAM_DEF_OPTION (LP_PARAM_DEF_OPTION_ID)
/

CREATE INDEX IDX_DSC_LP_PARAM_DEF_OPTION_1 ON DSC_LP_PARAM_DEF_OPTION (LOTTERY_PRIZE_PARAM_DEF_ID)
/

ALTER TABLE DSC_LP_PARAM_DEF_OPTION ADD CONSTRAINT PK_DSC_LP_PARAM_DEF_OPTION PRIMARY KEY (LP_PARAM_DEF_OPTION_ID)
   USING INDEX UIDX_DSC_LP_PARAM_DEF_OPTION_1
/

ALTER TABLE DSC_LP_PARAM_DEF_OPTION ADD CONSTRAINT AK_DSC_LP_PARAM_DEF_OPTION_1 UNIQUE (LOTTERY_PRIZE_PARAM_DEF_ID,VALUE)
/

ALTER TABLE DSC_LP_PARAM_DEF_OPTION ADD CONSTRAINT AK_DSC_LP_PARAM_DEF_OPTION_2 UNIQUE (LOTTERY_PRIZE_PARAM_DEF_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DSC_LP_PARAM_DEF_OPTION
  BEFORE INSERT
  ON DSC_LP_PARAM_DEF_OPTION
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

CREATE TRIGGER TU_DSC_LP_PARAM_DEF_OPTION
  BEFORE UPDATE
  ON DSC_LP_PARAM_DEF_OPTION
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



CREATE TABLE DSC_LP_PARAM_VALUE(
  LOTTERY_PRIZE_PARAM_VALUE_ID Number(38,0) NOT NULL,
  LOTTERY_PRIZE_ID Number(38,0) NOT NULL,
  LOTTERY_DRAW_ID Number(38,0) NOT NULL,
  VALUE Varchar2(200 ),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_LP_PARAM_VALUE_1 ON DSC_LP_PARAM_VALUE (LOTTERY_PRIZE_PARAM_VALUE_ID)
/

CREATE INDEX IDX_DSC_LP_PARAM_VALUE_1 ON DSC_LP_PARAM_VALUE (LOTTERY_PRIZE_ID)
/

CREATE INDEX IDX_DSC_LP_PARAM_VALUE_2 ON DSC_LP_PARAM_VALUE (LOTTERY_DRAW_ID)
/

ALTER TABLE DSC_LP_PARAM_VALUE ADD CONSTRAINT PK_DSC_LP_PARAM_VALUE PRIMARY KEY (LOTTERY_PRIZE_PARAM_VALUE_ID)
   USING INDEX UIDX_DSC_LP_PARAM_VALUE_1
/

ALTER TABLE DSC_LP_PARAM_VALUE ADD CONSTRAINT AK_DSC_LP_PARAM_VALUE_1 UNIQUE (LOTTERY_PRIZE_ID,LOTTERY_DRAW_ID)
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


ALTER TABLE DSC_LOTTERY_PRIZE_PARAM_DEF ADD CONSTRAINT REL_DSC_LP_PARAM_DEF_1 FOREIGN KEY (LOTTERY_PRIZE_ID) REFERENCES DSC_LOTTERY_PRIZE (LOTTERY_PRIZE_ID)
/
ALTER TABLE DSC_LP_PARAM_DEF_OPTION ADD CONSTRAINT REL_DSC_LP_PARAM_DEF_OPTION_1 FOREIGN KEY (LOTTERY_PRIZE_PARAM_DEF_ID) REFERENCES DSC_LOTTERY_PRIZE_PARAM_DEF (LOTTERY_PRIZE_PARAM_DEF_ID)
/
ALTER TABLE DSC_LP_PARAM_VALUE ADD CONSTRAINT REL_DSC_LP_PARAM_VALUE_1 FOREIGN KEY (LOTTERY_PRIZE_ID) REFERENCES DSC_LOTTERY_PRIZE (LOTTERY_PRIZE_ID)
/
ALTER TABLE DSC_LP_PARAM_VALUE ADD CONSTRAINT REL_DSC_LP_PARAM_VALUE_2 FOREIGN KEY (LOTTERY_DRAW_ID) REFERENCES DSC_LOTTERY_DRAW (LOTTERY_DRAW_ID)
/
ALTER TABLE DSY_CUSTOM_WIDGET ADD CONSTRAINT REL_DSY_CUSTOM_WIDGET_2 FOREIGN KEY (COMPETITION_ID) REFERENCES DSC_COMPETITION (COMPETITION_ID)
/
