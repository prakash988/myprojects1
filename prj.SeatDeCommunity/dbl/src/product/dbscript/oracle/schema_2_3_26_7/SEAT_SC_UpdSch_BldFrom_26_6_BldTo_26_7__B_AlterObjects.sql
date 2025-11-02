/*
  Alter objects

  (c) 2014 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DSC_TROPHY_SE_GROUP ADD (ONLY_WON_TROPHY_VISIBLE Number(1,0));

update DSC_TROPHY_SE_GROUP 
set ONLY_WON_TROPHY_VISIBLE = 0;

commit;

ALTER TABLE DSC_TROPHY_SE_GROUP MODIFY (ONLY_WON_TROPHY_VISIBLE Number(1,0) NOT NULL);
/

ALTER TABLE DSC_LOTTERY_PRIZE ADD (PRIZE_KIND_DESCRIPTION NClob);
/

ALTER TABLE DSC_LOTTERY_DRAW ADD (LOTTERY_PRIZE_KIND_ID Number(38,0));
/

CREATE SEQUENCE S_DSC_LOTTERY_PRIZE_KIND
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_LOTTERY_PRIZE_KIND(
  LOTTERY_PRIZE_KIND_ID Number(38,0) NOT NULL,
  LOTTERY_PRIZE_ID Number(38,0) NOT NULL,
  PRIZE_KIND_NAME NVarchar2(50) NOT NULL,
  PRIZE_KIND_CODE Varchar2(30 ) NOT NULL,
  PRIZE_KIND_DESCRIPTION NClob,
  PRIZE_COUNT Number(10,0),
  SORT_ORDER Number(20,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_LOTTERY_PRIZE_KIND_1 ON DSC_LOTTERY_PRIZE_KIND (LOTTERY_PRIZE_KIND_ID)
/

ALTER TABLE DSC_LOTTERY_PRIZE_KIND ADD CONSTRAINT PK_DSC_LOTTERY_PRIZE_KIND PRIMARY KEY (LOTTERY_PRIZE_KIND_ID)
   USING INDEX UIDX_DSC_LOTTERY_PRIZE_KIND_1
/

ALTER TABLE DSC_LOTTERY_PRIZE_KIND ADD CONSTRAINT AK_DSC_LOTTERY_PRIZE_KIND_1 UNIQUE (LOTTERY_PRIZE_ID,PRIZE_KIND_CODE)
/

ALTER TABLE DSC_LOTTERY_PRIZE_KIND ADD CONSTRAINT AK_DSC_LOTTERY_PRIZE_KIND_2 UNIQUE (LOTTERY_PRIZE_ID,SORT_ORDER)
/

CREATE TRIGGER TI_DSC_LOTTERY_PRIZE_KIND
  BEFORE INSERT
  ON DSC_LOTTERY_PRIZE_KIND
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

CREATE TRIGGER TU_DSC_LOTTERY_PRIZE_KIND
  BEFORE UPDATE
  ON DSC_LOTTERY_PRIZE_KIND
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



CREATE INDEX IDX_DSC_LOTTERY_PRIZE_KIND_1 ON DSC_LOTTERY_PRIZE_KIND (LOTTERY_PRIZE_ID) 
/
ALTER TABLE DSC_LOTTERY_PRIZE_KIND ADD CONSTRAINT REL_DSC_LOTTERY_PRIZE_KIND_1 FOREIGN KEY (LOTTERY_PRIZE_ID) REFERENCES DSC_LOTTERY_PRIZE (LOTTERY_PRIZE_ID)
/
CREATE INDEX IDX_DSC_LOTTERY_DRAW_5 ON DSC_LOTTERY_DRAW (LOTTERY_PRIZE_KIND_ID) 
/
ALTER TABLE DSC_LOTTERY_DRAW ADD CONSTRAINT REL_DSC_LOTTERY_DRAW_5 FOREIGN KEY (LOTTERY_PRIZE_KIND_ID) REFERENCES DSC_LOTTERY_PRIZE_KIND (LOTTERY_PRIZE_KIND_ID)
/

