/*
  Alter objects

  (c) 2017 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_TSY_DEALER_GROUP_ITEM
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE TSY_DEALER_GROUP_ITEM(
  DEALER_GROUP_ITEM_ID Number(38,0) NOT NULL,
  DEALER_GROUP_ID Number(38,0) NOT NULL,
  DEALER_ID Number(38,0) NOT NULL,
  YEAR Number(4,0) NOT NULL
        CONSTRAINT YEAR_CHECK_2 CHECK (YEAR >= 2000 and YEAR < 2100),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_TSY_DEALER_GROUP_ITEM_1 ON TSY_DEALER_GROUP_ITEM (DEALER_GROUP_ITEM_ID)
/

CREATE INDEX IDX_TSY_DEALER_GROUP_ITEM_1 ON TSY_DEALER_GROUP_ITEM (DEALER_ID)
/

ALTER TABLE TSY_DEALER_GROUP_ITEM ADD CONSTRAINT PK_TSY_DEALER_GROUP_ITEM PRIMARY KEY (DEALER_GROUP_ITEM_ID)
   USING INDEX UIDX_TSY_DEALER_GROUP_ITEM_1
/

ALTER TABLE TSY_DEALER_GROUP_ITEM ADD CONSTRAINT AK_TSY_DEALER_GROUP_ITEM_1 UNIQUE (DEALER_GROUP_ID,DEALER_ID,YEAR)
/

CREATE TRIGGER TI_TSY_DEALER_GROUP_ITEM
  BEFORE INSERT
  ON TSY_DEALER_GROUP_ITEM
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

CREATE TRIGGER TU_TSY_DEALER_GROUP_ITEM
  BEFORE UPDATE
  ON TSY_DEALER_GROUP_ITEM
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

insert into TSY_DEALER_GROUP_ITEM (
  DEALER_GROUP_ITEM_ID,
  DEALER_GROUP_ID,
  DEALER_ID,
  YEAR)
select 
  S_TSY_DEALER_GROUP_ITEM.nextval,
  DEALER_GROUP_ID,
  DEALER_ID,
  2017
from TSY_DEALER
where DEALER_GROUP_ID is not null;

commit;


ALTER TABLE TSY_DEALER DROP
(
  DEALER_GROUP_ID
)
/

ALTER TABLE TSY_DEALER_SALES_TARGET DROP CONSTRAINT PK_TSY_DEALER_SALES_TARGET
/

DROP INDEX UIDX_TSY_DEALER_SALES_TARGET_1
/



ALTER TABLE TSY_DEALER_SALES_TARGET ADD (DEALER_SALES_TARGET_ID_2 Number(38,0))
/

update TSY_DEALER_SALES_TARGET
set DEALER_SALES_TARGET_ID_2 = DEALER_SALES_TARGET_ID;

commit;

ALTER TABLE TSY_DEALER_SALES_TARGET DROP COLUMN DEALER_SALES_TARGET_ID
/

ALTER TABLE TSY_DEALER_SALES_TARGET RENAME COLUMN DEALER_SALES_TARGET_ID_2 TO DEALER_SALES_TARGET_ID
/

ALTER TABLE TSY_DEALER_SALES_TARGET MODIFY DEALER_SALES_TARGET_ID NOT NULL
/

CREATE UNIQUE INDEX UIDX_TSY_DEALER_SALES_TARGET_1 ON TSY_DEALER_SALES_TARGET (DEALER_SALES_TARGET_ID)
/

ALTER TABLE TSY_DEALER_SALES_TARGET ADD CONSTRAINT PK_TSY_DEALER_SALES_TARGET PRIMARY KEY (DEALER_SALES_TARGET_ID)
   USING INDEX UIDX_TSY_DEALER_SALES_TARGET_1
/



CREATE OR REPLACE VIEW V_ESR_GS_DEALER
  (DEALER_ID,   
DEALER_NUMBER,   
DEALER_NAME,   
DEALER_SHORT_NAME,   
PARENT_DEALER_ID,   
STREET,
CITY,
ZIP,
REGION_ID,   
REGION_CODE,   
REGION_NAME,   
DISTRICT_ID,   
DISTRICT_CODE,   
DISTRICT_NAME,
IS_A_DEALER,
IS_SERVICE_DEALER)  
 AS
  select
  DEALER_ID,   
  DEALER_NUMBER,   
  DEALER_NAME,   
  DEALER_SHORT_NAME,   
  PARENT_DEALER_ID,
  STREET,
  CITY,
  ZIP,   
  REGION_ID,   
  REGION_CODE,   
  REGION_NAME,   
  DISTRICT_ID,   
  DISTRICT_CODE,   
  DISTRICT_NAME,
  IS_A_DEALER,
  IS_SERVICE_DEALER
from TSY_DEALER
/

CREATE VIEW V_ESR_GS_DEALER_GROUP
  (DEALER_GROUP_ID,
DEALER_ID,
YEAR)
 AS
  select
  DEALER_GROUP_ID,
  DEALER_ID,
  YEAR
from TSY_DEALER_GROUP_ITEM
/



