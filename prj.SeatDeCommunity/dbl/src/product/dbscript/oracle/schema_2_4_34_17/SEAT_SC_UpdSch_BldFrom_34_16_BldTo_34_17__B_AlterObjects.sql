/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DSC_PRIZE DROP CONSTRAINT REL_DSC_PRIZE_6
/

DROP INDEX IDX_DSC_PRIZE_6
/

ALTER TABLE DSC_PRIZE DROP COLUMN DOCUMENT_ID
/



ALTER TABLE DSC_PRIZE ADD (
  PRIZE_STATE Char(1 )
        CONSTRAINT PRIZE_STATE_CHECK CHECK (PRIZE_STATE in ('F', 'N', 'A', 'R')),
  LOTTERY_DRAW_ID Number(38,0),
  TROPHY_EVALUATION_ID Number(38,0)
)
/


update DSC_PRIZE
set PRIZE_STATE =  
  (case
     when SALESMAN_ID is null then 'F'
     when SALESMAN_ID is not null and ACCEPTED_BY is null and REFUSED_BY is null then 'N'
     when SALESMAN_ID is not null and ACCEPTED_BY is not null and REFUSED_BY is null then 'A'
     when REFUSED_BY is not null then 'R'
  end);

commit;  


ALTER TABLE DSC_PRIZE ADD CONSTRAINT CHECK_DSC_PRIZE_1 CHECK ((PRIZE_STATE = 'F' and SALESMAN_ID is null and WON_AT is null and ACCEPTED_BY is null and ACCEPTED_AT is null and REFUSED_BY is null and REFUSED_AT is null) or
(PRIZE_STATE = 'N' and SALESMAN_ID is not null and WON_AT is not null and ACCEPTED_BY is null and ACCEPTED_AT is null and REFUSED_BY is null and REFUSED_AT is null) or
(PRIZE_STATE = 'A' and SALESMAN_ID is not null and WON_AT is not null and ACCEPTED_BY is not null and ACCEPTED_AT is not null and REFUSED_BY is null and REFUSED_AT is null) or
(PRIZE_STATE = 'R' and SALESMAN_ID is not null and WON_AT is not null and REFUSED_BY is not null and REFUSED_AT is not null))
/

ALTER TABLE DSC_PRIZE MODIFY PRIZE_STATE Char(1) NOT NULL
/

CREATE INDEX IDX_DSC_PRIZE_6 ON DSC_PRIZE (LOTTERY_DRAW_ID)
/

CREATE INDEX IDX_DSC_PRIZE_7 ON DSC_PRIZE (TROPHY_EVALUATION_ID)
/


CREATE SEQUENCE S_DSC_PRIZE_DOCUMENT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSC_PRIZE_DOCUMENT(
  PRIZE_DOCUMENT_ID Number(38,0) NOT NULL,
  PRIZE_ID Number(38,0) NOT NULL,
  DOCUMENT_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSC_PRIZE_DOCUMENT_1 ON DSC_PRIZE_DOCUMENT (PRIZE_DOCUMENT_ID)
/

CREATE INDEX IDX_DSC_PRIZE_DOCUMENT_1 ON DSC_PRIZE_DOCUMENT (PRIZE_ID)
/

CREATE INDEX IDX_DSC_PRIZE_DOCUMENT_2 ON DSC_PRIZE_DOCUMENT (DOCUMENT_ID)
/

ALTER TABLE DSC_PRIZE_DOCUMENT ADD CONSTRAINT PK_DSC_PRIZE_DOCUMENT PRIMARY KEY (PRIZE_DOCUMENT_ID)
   USING INDEX UIDX_DSC_PRIZE_DOCUMENT_1
/

ALTER TABLE DSC_PRIZE_DOCUMENT ADD CONSTRAINT AK_DSC_PRIZE_DOCUMENT_1 UNIQUE (PRIZE_ID,DOCUMENT_ID)
/

CREATE TRIGGER TI_DSC_PRIZE_DOCUMENT
  BEFORE INSERT
  ON DSC_PRIZE_DOCUMENT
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

CREATE TRIGGER TU_DSC_PRIZE_DOCUMENT
  BEFORE UPDATE
  ON DSC_PRIZE_DOCUMENT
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



CREATE OR REPLACE VIEW V_NEW_PRIZE_FOR_GRID
  (PRIZE_ID,
YEAR,
PRIZE_NAME,
PRIZE_AVAILABLE_AT,
PRICE,
PRIZE_COUNT,      
TOTAL_PRICE,
SALESMAN_ID,
WON_AT,
REFUSAL_DEADLINE)
 AS
  select
  p.PRIZE_ID as PRIZE_ID,
  pd.YEAR as YEAR,
  pd.PRIZE_NAME as PRIZE_NAME,
  p.PRIZE_AVAILABLE_AT as PRIZE_AVAILABLE_AT,
  pd.PRICE as PRICE,
  p.PRIZE_COUNT as PRIZE_COUNT,      
  (pd.PRICE*p.PRIZE_COUNT) as TOTAL_PRICE,  
  p.SALESMAN_ID as SALESMAN_ID, 
  p.WON_AT as WON_AT,
  p.REFUSAL_DEADLINE as REFUSAL_DEADLINE 

from DSC_PRIZE p
     join DSC_PRIZE_DEFINITION pd on (pd.PRIZE_DEFINITION_ID = p.PRIZE_DEFINITION_ID)
where p.PRIZE_STATE = 'N'

/



CREATE OR REPLACE VIEW V_ACCEPTED_PRIZE_FOR_GRID
  (PRIZE_ID,
YEAR,
PRIZE_NAME,
PRIZE_AVAILABLE_AT,
PRICE,
PRIZE_COUNT,      
TOTAL_PRICE,
SALESMAN_ID,
WON_AT,
ACCEPTED_BY_USER_NAME,
ACCEPTED_AT,
IS_TAX_PAID_BY_SEAT)
 AS
  select
  p.PRIZE_ID as PRIZE_ID,
  pd.YEAR as YEAR,
  pd.PRIZE_NAME as PRIZE_NAME,
  p.PRIZE_AVAILABLE_AT as PRIZE_AVAILABLE_AT,
  pd.PRICE as PRICE,
  p.PRIZE_COUNT as PRIZE_COUNT,      
  (pd.PRICE*p.PRIZE_COUNT) as TOTAL_PRICE,    
  p.SALESMAN_ID as SALESMAN_ID,
  p.WON_AT as WON_AT,
  resolveDisplayName(au.FIRST_NAME, au.LAST_NAME) as ACCEPTED_BY_USER_NAME,
  p.ACCEPTED_AT,
  p.IS_TAX_PAID_BY_SEAT 

from DSC_PRIZE p
     join DSC_PRIZE_DEFINITION pd on (pd.PRIZE_DEFINITION_ID = p.PRIZE_DEFINITION_ID)
     join DSY_USER au on (au.USER_ID = p.ACCEPTED_BY)
where p.PRIZE_STATE = 'A'     


/



CREATE OR REPLACE VIEW V_REFUSED_PRIZE_FOR_GRID
  (PRIZE_ID,
YEAR,
PRIZE_NAME,
PRIZE_AVAILABLE_AT,
PRICE,
PRIZE_COUNT,      
TOTAL_PRICE,
SALESMAN_ID,
WON_AT,
REFUSED_BY_USER_NAME,
REFUSED_AT)
 AS
  select
  p.PRIZE_ID as PRIZE_ID,
  pd.YEAR as YEAR,
  pd.PRIZE_NAME as PRIZE_NAME,
  p.PRIZE_AVAILABLE_AT as PRIZE_AVAILABLE_AT,
  pd.PRICE as PRICE,
  p.PRIZE_COUNT as PRIZE_COUNT,      
  (pd.PRICE*p.PRIZE_COUNT) as TOTAL_PRICE,    
  p.SALESMAN_ID as SALESMAN_ID,
  p.WON_AT as WON_AT,
  resolveDisplayName(ru.FIRST_NAME, ru.LAST_NAME) as REFUSED_BY_USER_NAME,
  p.REFUSED_AT

from DSC_PRIZE p
     join DSC_PRIZE_DEFINITION pd on (pd.PRIZE_DEFINITION_ID = p.PRIZE_DEFINITION_ID)
     join DSY_USER ru on (ru.USER_ID = p.REFUSED_BY)  
where p.PRIZE_STATE = 'R'     


/


CREATE OR REPLACE VIEW V_PRIZE_FOR_GRID
  (PRIZE_ID,
YEAR,
PRIZE_NAME,
PRIZE_AVAILABLE_AT,
PRICE,
PRIZE_COUNT,      
TOTAL_PRICE, 
ACTIVE,                            
REFUSAL_DEADLINE,                            
SALESMAN_ID, 
MEMBER_ID,
WON_BY_USER_NAME,
WON_AT,
ACCEPTED_BY_USER_NAME,
ACCEPTED_AT,       
REFUSED_BY_USER_NAME,
REFUSED_AT,
DESCRIPTION,
IS_DOCUMENT_ATTACHED)
 AS
  select
  p.PRIZE_ID as PRIZE_ID,
  pd.YEAR as YEAR,
  pd.PRIZE_NAME as PRIZE_NAME,
  p.PRIZE_AVAILABLE_AT as PRIZE_AVAILABLE_AT,
  pd.PRICE as PRICE,
  p.PRIZE_COUNT as PRIZE_COUNT,      
  (pd.PRICE*p.PRIZE_COUNT) as TOTAL_PRICE, 
  p.ACTIVE as ACTIVE,                            
  p.REFUSAL_DEADLINE as REFUSAL_DEADLINE,                            
  p.SALESMAN_ID as SALESMAN_ID,  
  m.MEMBER_ID as MEMBER_ID, 
  resolveDisplayName(su.FIRST_NAME, su.LAST_NAME) as WON_BY_USER_NAME,
  p.WON_AT as WON_AT,
  resolveDisplayName(au.FIRST_NAME, au.LAST_NAME) as ACCEPTED_BY_USER_NAME,
  p.ACCEPTED_AT as ACCEPTED_AT,       
  coalesce(resolveDisplayName(ru.FIRST_NAME, ru.LAST_NAME), resolveDisplayName(oru.FIRST_NAME, oru.LAST_NAME)) as REFUSED_BY_USER_NAME,
  coalesce(p.REFUSED_AT, op.REFUSED_AT) as REFUSED_AT,
  p.DESCRIPTION as DESCRIPTION,
  case when exists(select 1 from DSC_PRIZE_DOCUMENT pd where pd.PRIZE_ID = p.PRIZE_ID) then 1 else 0 end as IS_DOCUMENT_ATTACHED      

from DSC_PRIZE p
     join DSC_PRIZE_DEFINITION pd on (pd.PRIZE_DEFINITION_ID = p.PRIZE_DEFINITION_ID)  
     left outer join DSY_USER su on (su.USER_ID = p.SALESMAN_ID)    
     left outer join DCM_MEMBER m on (m.USER_ID = su.USER_ID)
     left outer join DSY_USER au on (au.USER_ID = p.ACCEPTED_BY)
     left outer join DSY_USER ru on (ru.USER_ID = p.REFUSED_BY)  
     left outer join DSC_PRIZE op on (op.PRIZE_ID = p.ORIGINAL_PRIZE_ID and op.REFUSED_BY is not null)
     left outer join DSY_USER oru on (oru.USER_ID = op.REFUSED_BY)  
/


ALTER TABLE DSC_PRIZE_DOCUMENT ADD CONSTRAINT REL_DSC_PRIZE_DOCUMENT_1 FOREIGN KEY (PRIZE_ID) REFERENCES DSC_PRIZE (PRIZE_ID)
/
ALTER TABLE DSC_PRIZE_DOCUMENT ADD CONSTRAINT REL_DSC_PRIZE_DOCUMENT_2 FOREIGN KEY (DOCUMENT_ID) REFERENCES DRE_DOCUMENT (DOCUMENT_ID)
/
ALTER TABLE DSC_PRIZE ADD CONSTRAINT REL_DSC_PRIZE_6 FOREIGN KEY (LOTTERY_DRAW_ID) REFERENCES DSC_LOTTERY_DRAW (LOTTERY_DRAW_ID)
/
ALTER TABLE DSC_PRIZE ADD CONSTRAINT REL_DSC_PRIZE_7 FOREIGN KEY (TROPHY_EVALUATION_ID) REFERENCES DSC_TROPHY_EVALUATION (TROPHY_EVALUATION_ID)
/

