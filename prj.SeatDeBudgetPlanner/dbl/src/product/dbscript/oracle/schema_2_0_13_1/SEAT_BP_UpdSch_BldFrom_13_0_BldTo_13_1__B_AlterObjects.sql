/*
  Alter objects

  (c) 2021 Baader Computer, Roman Kunovsky
*/

CREATE SEQUENCE S_DSY_DEALER
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DCA_CAR
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DCA_CAR_SELECTION_TRN
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DCA_CAR_VALUE_HISTORY
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DSY_EXTERNAL_SYSTEM_LOG
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_ECA_EXTERNAL_CAR_LOG
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_ECA_EXTERNAL_CAR
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DCA_CAR_EQUIPMENT
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/
CREATE SEQUENCE S_DCA_CAR_NADIN_ACTION
 INCREMENT BY 1
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/


CREATE TABLE DSY_DEALER(
  DEALER_ID Number(38,0) NOT NULL,
  DEALER_NUMBER Varchar2(10 ) NOT NULL,
  DEALER_NAME Varchar2(100 ) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_DEALER_1 ON DSY_DEALER (DEALER_ID)
/

ALTER TABLE DSY_DEALER ADD CONSTRAINT PK_DSY_DEALER PRIMARY KEY (DEALER_ID)
   USING INDEX UIDX_DSY_DEALER_1
/

ALTER TABLE DSY_DEALER ADD CONSTRAINT AK_DSY_DEALER_1 UNIQUE (DEALER_NUMBER)
/

CREATE TRIGGER TI_DSY_DEALER
  BEFORE INSERT
  ON DSY_DEALER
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

CREATE TRIGGER TU_DSY_DEALER
  BEFORE UPDATE
  ON DSY_DEALER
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


CREATE TABLE DCA_CAR(
  CAR_ID Number(38,0) NOT NULL,
  COMMISSION_NUMBER Varchar2(6 ) NOT NULL,
  COMMISSION_YEAR Number(4,0) NOT NULL
        CONSTRAINT YEAR_CHECK_25 CHECK (COMMISSION_YEAR >= 1980 and COMMISSION_YEAR < 2050),
  VIN Varchar2(17 ),
  CAR_BRAND Char(1 ) NOT NULL
        CONSTRAINT CAR_BRAND_CHECK_9 CHECK (CAR_BRAND in ('S', 'C')),
  CAR_LINE_CODE Varchar2(30 CHAR),
  CAR_LINE_NAME Varchar2(50 CHAR),
  CAR_LINE_GROUP_NAME Varchar2(50 CHAR),
  CAR_MODEL_CODE Varchar2(30 CHAR),
  CAR_MODEL_NAME Varchar2(50 CHAR),
  SPECIAL_CAR_MODEL_NAME Varchar2(50 CHAR),
  CAR_MODEL_YEAR Varchar2(50 CHAR),
  CAR_EQUIPMENT_LINE_CODE Varchar2(30 CHAR),
  CAR_EQUIPMENT_LINE_NAME Varchar2(50 CHAR),
  CAR_COLOR_CODE Varchar2(30 CHAR),
  CAR_COLOR_NAME Varchar2(50 CHAR),
  CAR_MOTOR_CODE Varchar2(30 CHAR),
  CAR_MOTOR_NAME Varchar2(50 CHAR),
  CAR_FUEL_TYPE Char(1 )
        CONSTRAINT CAR_FUEL_TYPE_CHECK CHECK (CAR_FUEL_TYPE in ('B', 'D', 'G', 'E')),
  CAR_STATUS_NAME Varchar2(100 CHAR),
  SELLING_CONTRACT_DATE Date,
  SELLING_CONTRACT_REPORT_DATE Date,
  CUSTOMER_NUMBER Varchar2(30 CHAR),
  CUSTOMER_NAME Varchar2(100 CHAR),
  CUSTOMER_CATEGORY_CODE Varchar2(30 CHAR),
  NADIN_ORDER_DEALER_ID Number(38,0),
  NADIN_ORDER_DATE Date,
  ORDER_DEALER_ID Number(38,0),
  ORDER_DATE Date,
  ORDER_CANCELLATION_DATE Date,
  IMPORTER_INVOICE_DATE Date,
  PRODUCTION_DATE Date,
  PRODUCTION_WEEK Integer,
  ARRIVED_TO_IMPORTER_DATE Date,
  SHIPPED_FROM_IMPORTER_DATE Date,
  DESIRED_WEEK_DATE Date,
  SCHEDULED_WEEK_DATE Date,
  SELLING_DEALER_ID Number(38,0),
  DELIVERY_DEALER_ID Number(38,0),
  IS_RESERVED_BY_SEAT Number(1,0) NOT NULL,
  TRANSSHIP_POINT_ID Number(38,0),
  PLANNED_TP_ARRIVAL_DATE Date,
  PLANNED_TP_ARRIVAL_DATE_VH_ID Number(38,0),
  CALCULATED_TP_ARRIVAL_DATE Date,
  ACTUAL_TP_ARRIVAL_DATE Date,
  CORR_ACTUAL_TP_ARRIVAL_DATE Date,
  CORR_ACT_TP_ARRIVAL_DATE_VH_ID Number(38,0),
  CURRENT_TP_ARRIVAL_DATE Date,
  PLANNED_TP_DEPARTURE_DATE Date,
  PLANNED_TP_DEPARTURE_VH_ID Number(38,0),
  CALCULATED_TP_DEPARTURE_DATE Date,
  ACTUAL_TP_DEPARTURE_DATE Date,
  CORR_ACTUAL_TP_DEPARTURE_DATE Date,
  CORR_ACT_TP_DEPART_DATE_VH_ID Number(38,0),
  CURRENT_TP_DEPARTURE_DATE Date,
  PLANNED_STOCK_ARRIVAL_DATE Date,
  PLANNED_STOCK_ARRIVAL_VH_ID Number(38,0),
  CALCULATED_STOCK_ARRIVAL_DATE Date,
  ACTUAL_STOCK_ARRIVAL_DATE Date,
  CORR_ACTUAL_STOCK_ARRIVAL_DATE Date,
  CORR_ACT_STOCK_ARRI_DATE_VH_ID Number(38,0),
  CURRENT_STOCK_ARRIVAL_DATE Date,
  PLANNED_CUST_DELIVERY_DATE Date,
  PLANNED_CUST_DEL_DATE_VH_ID Number(38,0),
  CALCULATED_CUST_DELIVERY_DATE Date,
  EXPECTED_CUST_DELIVERY_DATE Date,
  REPORTED_CUST_DELIVERY_DATE Date,
  ACTUAL_CUST_DELIVERY_DATE Date,
  CURRENT_CUST_DELIVERY_DATE Date,
  CURRENT_DEALER_ID Number(38,0),
  INCONSISTENCY_COUNT Integer,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCA_CAR_1 ON DCA_CAR (CAR_ID)
/

CREATE INDEX IDX_DCA_CAR_1 ON DCA_CAR (NADIN_ORDER_DEALER_ID)
/

CREATE INDEX IDX_DCA_CAR_2 ON DCA_CAR (ORDER_DEALER_ID)
/

CREATE INDEX IDX_DCA_CAR_3 ON DCA_CAR (SELLING_DEALER_ID)
/

CREATE INDEX IDX_DCA_CAR_4 ON DCA_CAR (DELIVERY_DEALER_ID)
/

CREATE INDEX IDX_DCA_CAR_5 ON DCA_CAR (TRANSSHIP_POINT_ID)
/

CREATE INDEX IDX_DCA_CAR_6 ON DCA_CAR (PLANNED_TP_ARRIVAL_DATE_VH_ID)
/

CREATE INDEX IDX_DCA_CAR_7 ON DCA_CAR (PLANNED_TP_DEPARTURE_VH_ID)
/

CREATE INDEX IDX_DCA_CAR_8 ON DCA_CAR (PLANNED_STOCK_ARRIVAL_VH_ID)
/

CREATE INDEX IDX_DCA_CAR_9 ON DCA_CAR (PLANNED_CUST_DEL_DATE_VH_ID)
/

CREATE INDEX IDX_DCA_CAR_10 ON DCA_CAR (CURRENT_DEALER_ID)
/

CREATE INDEX IDX_DCA_CAR_11 ON DCA_CAR (CORR_ACT_TP_ARRIVAL_DATE_VH_ID)
/

CREATE INDEX IDX_DCA_CAR_12 ON DCA_CAR (CORR_ACT_TP_DEPART_DATE_VH_ID)
/

CREATE INDEX IDX_DCA_CAR_13 ON DCA_CAR (CORR_ACT_STOCK_ARRI_DATE_VH_ID)
/

CREATE INDEX IDX_DCA_CAR_14 ON DCA_CAR (VIN)
/

ALTER TABLE DCA_CAR ADD CONSTRAINT PK_DCA_CAR PRIMARY KEY (CAR_ID)
   USING INDEX UIDX_DCA_CAR_1
/

ALTER TABLE DCA_CAR ADD CONSTRAINT AK_DCA_CAR_1 UNIQUE (COMMISSION_NUMBER,COMMISSION_YEAR)
/

CREATE TRIGGER TI_DCA_CAR
  BEFORE INSERT
  ON DCA_CAR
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

CREATE TRIGGER TU_DCA_CAR
  BEFORE UPDATE
  ON DCA_CAR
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



CREATE TABLE DCA_CAR_SELECTION_TRN(
  CAR_SELECTION_TRN_ID Number(38,0) NOT NULL,
  CAR_ID Number(38,0) NOT NULL,
  TRANSACTION_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCA_CAR_SELECTION_TRN_1 ON DCA_CAR_SELECTION_TRN (CAR_SELECTION_TRN_ID)
/

CREATE INDEX IDX_DCA_CAR_SELECTION_TRN_1 ON DCA_CAR_SELECTION_TRN (CAR_ID)
/

CREATE INDEX IDX_DCA_CAR_SELECTION_TRN_2 ON DCA_CAR_SELECTION_TRN (TRANSACTION_ID)
/

ALTER TABLE DCA_CAR_SELECTION_TRN ADD CONSTRAINT PK_DCA_CAR_SELECTION_TRN PRIMARY KEY (CAR_SELECTION_TRN_ID)
   USING INDEX UIDX_DCA_CAR_SELECTION_TRN_1
/

ALTER TABLE DCA_CAR_SELECTION_TRN ADD CONSTRAINT AK_DCA_CAR_SELECTION_TRN_1 UNIQUE (CAR_ID,TRANSACTION_ID)
/

CREATE TRIGGER TI_DCA_CAR_SELECTION_TRN
  BEFORE INSERT
  ON DCA_CAR_SELECTION_TRN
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

CREATE TRIGGER TU_DCA_CAR_SELECTION_TRN
  BEFORE UPDATE
  ON DCA_CAR_SELECTION_TRN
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



CREATE TABLE DCA_CAR_VALUE_HISTORY(
  CAR_VALUE_HISTORY_ID Number(38,0) NOT NULL,
  CAR_ID Number(38,0) NOT NULL,
  CAR_VALUE_TYPE Varchar2(5 ) NOT NULL
        CONSTRAINT CAR_VALUE_TYPE_CHECK CHECK (CAR_VALUE_TYPE in ('TAD', 'CTAD', 'CATAD',
                   'TDD', 'CTDD', 'CATDD',
                   'SAD', 'CSAD', 'CASAD', 
                   'CDD', 'CCDD') 
	),
  STRING_VALUE Varchar2(100 CHAR),
  LOGICAL_VALUE Number(1,0),
  DATE_VALUE Date,
  INTEGER_VALUE Integer,
  VALUE_CHANGE_TYPE Char(1 ) NOT NULL
        CONSTRAINT VALUE_CHANGE_TYPE_CHECK CHECK (VALUE_CHANGE_TYPE in ('I', 'M')),
  CHANGED_BY Number(38,0) NOT NULL,
  CHANGED_AT Date NOT NULL,
  DESCRIPTION Varchar2(2000 CHAR),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCA_CAR_VALUE_HISTORY_1 ON DCA_CAR_VALUE_HISTORY (CAR_VALUE_HISTORY_ID)
/

CREATE INDEX IDX_DCA_CAR_VALUE_HISTORY_1 ON DCA_CAR_VALUE_HISTORY (CAR_ID)
/

CREATE INDEX IDX_DCA_CAR_VALUE_HISTORY_2 ON DCA_CAR_VALUE_HISTORY (CHANGED_BY)
/

ALTER TABLE DCA_CAR_VALUE_HISTORY ADD CONSTRAINT PK_DCA_CAR_VALUE_HISTORY PRIMARY KEY (CAR_VALUE_HISTORY_ID)
   USING INDEX UIDX_DCA_CAR_VALUE_HISTORY_1
/

CREATE TRIGGER TI_DCA_CAR_VALUE_HISTORY
  BEFORE INSERT
  ON DCA_CAR_VALUE_HISTORY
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

CREATE TRIGGER TU_DCA_CAR_VALUE_HISTORY
  BEFORE UPDATE
  ON DCA_CAR_VALUE_HISTORY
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



CREATE TABLE DSY_EXTERNAL_SYSTEM_LOG(
  EXTERNAL_SYSTEM_LOG_ID Number(38,0) NOT NULL,
  EXTERNAL_SYSTEM_ID Number(38,0) NOT NULL,
  OPERATION_TYPE Char(1 ) NOT NULL
        CONSTRAINT EXT_SYS_OPERATION_TYPE_CHECK CHECK (OPERATION_TYPE in ('I', 'E')),
  OPERATION_RESULT Clob,
  OPERATION_USER_FRIENDLY_RESULT Clob,
  PERFORMED_BY Number(38,0) NOT NULL,
  PERFORMED_AT Date NOT NULL,
  DOCUMENT_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DSY_EXTERNAL_SYSTEM_LOG_1 ON DSY_EXTERNAL_SYSTEM_LOG (EXTERNAL_SYSTEM_LOG_ID)
/

CREATE INDEX IDX_DSY_EXTERNAL_SYSTEM_LOG_1 ON DSY_EXTERNAL_SYSTEM_LOG (EXTERNAL_SYSTEM_ID)
/

CREATE INDEX IDX_DSY_EXTERNAL_SYSTEM_LOG_2 ON DSY_EXTERNAL_SYSTEM_LOG (PERFORMED_BY)
/

CREATE INDEX IDX_DSY_EXTERNAL_SYSTEM_LOG_3 ON DSY_EXTERNAL_SYSTEM_LOG (DOCUMENT_ID)
/

ALTER TABLE DSY_EXTERNAL_SYSTEM_LOG ADD CONSTRAINT PK_DSY_EXTERNAL_SYSTEM_LOG PRIMARY KEY (EXTERNAL_SYSTEM_LOG_ID)
   USING INDEX UIDX_DSY_EXTERNAL_SYSTEM_LOG_1
/

CREATE TRIGGER TI_DSY_EXTERNAL_SYSTEM_LOG
  BEFORE INSERT
  ON DSY_EXTERNAL_SYSTEM_LOG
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

CREATE TRIGGER TU_DSY_EXTERNAL_SYSTEM_LOG
  BEFORE UPDATE
  ON DSY_EXTERNAL_SYSTEM_LOG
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



CREATE TABLE ECA_EXTERNAL_CAR_LOG(
  EXTERNAL_CAR_LOG_ID Number(38,0) NOT NULL,
  EXTERNAL_SYSTEM_LOG_ID Number(38,0) NOT NULL,
  EXTERNAL_CAR_ID Number(38,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_ECA_EXTERNAL_CAR_LOG_1 ON ECA_EXTERNAL_CAR_LOG (EXTERNAL_CAR_LOG_ID)
/

CREATE INDEX IDX_ECA_EXTERNAL_CAR_LOG_1 ON ECA_EXTERNAL_CAR_LOG (EXTERNAL_SYSTEM_LOG_ID)
/

CREATE INDEX IDX_ECA_EXTERNAL_CAR_LOG_2 ON ECA_EXTERNAL_CAR_LOG (EXTERNAL_CAR_ID)
/

ALTER TABLE ECA_EXTERNAL_CAR_LOG ADD CONSTRAINT PK_ECA_EXTERNAL_CAR_LOG PRIMARY KEY (EXTERNAL_CAR_LOG_ID)
   USING INDEX UIDX_ECA_EXTERNAL_CAR_LOG_1
/

ALTER TABLE ECA_EXTERNAL_CAR_LOG ADD CONSTRAINT AK_ECA_EXTERNAL_CAR_LOG_1 UNIQUE (EXTERNAL_SYSTEM_LOG_ID,EXTERNAL_CAR_ID)
/

CREATE TRIGGER TI_ECA_EXTERNAL_CAR_LOG
  BEFORE INSERT
  ON ECA_EXTERNAL_CAR_LOG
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

CREATE TRIGGER TU_ECA_EXTERNAL_CAR_LOG
  BEFORE UPDATE
  ON ECA_EXTERNAL_CAR_LOG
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



CREATE TABLE ECA_EXTERNAL_CAR(
  EXTERNAL_CAR_ID Number(38,0) NOT NULL,
  EXTERNAL_SYSTEM_ID Number(38,0) NOT NULL,
  CAR_ID Number(38,0) NOT NULL,
  EXTERNAL_CAR_CHANGED_AT Date,
  LAST_EXTERNAL_CAR_IMPORT_ID Number(38,0),
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_ECA_EXTERNAL_CAR_1 ON ECA_EXTERNAL_CAR (EXTERNAL_CAR_ID)
/

CREATE INDEX IDX_ECA_EXTERNAL_CAR_1 ON ECA_EXTERNAL_CAR (EXTERNAL_SYSTEM_ID)
/

CREATE INDEX IDX_ECA_EXTERNAL_CAR_2 ON ECA_EXTERNAL_CAR (CAR_ID)
/

CREATE INDEX IDX_ECA_EXTERNAL_CAR_3 ON ECA_EXTERNAL_CAR (LAST_EXTERNAL_CAR_IMPORT_ID)
/

ALTER TABLE ECA_EXTERNAL_CAR ADD CONSTRAINT PK_ECA_EXTERNAL_CAR PRIMARY KEY (EXTERNAL_CAR_ID)
   USING INDEX UIDX_ECA_EXTERNAL_CAR_1
/

ALTER TABLE ECA_EXTERNAL_CAR ADD CONSTRAINT AK_ECA_EXTERNAL_CAR_1 UNIQUE (EXTERNAL_SYSTEM_ID,CAR_ID)
/

CREATE TRIGGER TI_ECA_EXTERNAL_CAR
  BEFORE INSERT
  ON ECA_EXTERNAL_CAR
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

CREATE TRIGGER TU_ECA_EXTERNAL_CAR
  BEFORE UPDATE
  ON ECA_EXTERNAL_CAR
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



CREATE TABLE DCA_CAR_EQUIPMENT(
  CAR_EQUIPMENT_ID Number(38,0) NOT NULL,
  CAR_ID Number(38,0) NOT NULL,
  CAR_PR_CODE Varchar2(30 CHAR) NOT NULL,
  CAR_EQUIPMENT_NAME Varchar2(100 CHAR) NOT NULL,
  PRICE Number(20,2),
  IS_FROM_ORDER Number(1,0) NOT NULL,
  IS_FROM_INVOICE Number(1,0) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCA_CAR_EQUIPMENT_1 ON DCA_CAR_EQUIPMENT (CAR_EQUIPMENT_ID)
/

CREATE INDEX IDX_DCA_CAR_EQUIPMENT_1 ON DCA_CAR_EQUIPMENT (CAR_ID)
/

ALTER TABLE DCA_CAR_EQUIPMENT ADD CONSTRAINT PK_DCA_CAR_EQUIPMENT PRIMARY KEY (CAR_EQUIPMENT_ID)
   USING INDEX UIDX_DCA_CAR_EQUIPMENT_1
/

ALTER TABLE DCA_CAR_EQUIPMENT ADD CONSTRAINT AK_DCA_CAR_EQUIPMENT_1 UNIQUE (CAR_ID,CAR_PR_CODE)
/

CREATE TRIGGER TI_DCA_CAR_EQUIPMENT
  BEFORE INSERT
  ON DCA_CAR_EQUIPMENT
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

CREATE TRIGGER TU_DCA_CAR_EQUIPMENT
  BEFORE UPDATE
  ON DCA_CAR_EQUIPMENT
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



CREATE TABLE DCA_CAR_NADIN_ACTION(
  CAR_NADIN_ACTION_ID Number(38,0) NOT NULL,
  CAR_ID Number(38,0) NOT NULL,
  NADIN_ACTION_CODE Varchar2(100 CHAR) NOT NULL,
  CREATE_DATE Timestamp(3),
  CREATE_USER_ID Number(38,0),
  CHANGE_DATE Timestamp(3),
  CHANGE_USER_ID Number(38,0)
)
/

CREATE UNIQUE INDEX UIDX_DCA_CAR_NADIN_ACTION_1 ON DCA_CAR_NADIN_ACTION (CAR_NADIN_ACTION_ID)
/

CREATE INDEX IDX_DCA_CAR_NADIN_ACTION_1 ON DCA_CAR_NADIN_ACTION (CAR_ID)
/

ALTER TABLE DCA_CAR_NADIN_ACTION ADD CONSTRAINT PK_DCA_CAR_NADIN_ACTION PRIMARY KEY (CAR_NADIN_ACTION_ID)
   USING INDEX UIDX_DCA_CAR_NADIN_ACTION_1
/

ALTER TABLE DCA_CAR_NADIN_ACTION ADD CONSTRAINT AK_DCA_CAR_NADIN_ACTION_1 UNIQUE (CAR_ID,NADIN_ACTION_CODE)
/

CREATE TRIGGER TI_DCA_CAR_NADIN_ACTION
  BEFORE INSERT
  ON DCA_CAR_NADIN_ACTION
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

CREATE TRIGGER TU_DCA_CAR_NADIN_ACTION
  BEFORE UPDATE
  ON DCA_CAR_NADIN_ACTION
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

ALTER TABLE ECA_EXTERNAL_CAR ADD CONSTRAINT REL_ECA_EXTERNAL_CAR_3 FOREIGN KEY (LAST_EXTERNAL_CAR_IMPORT_ID) REFERENCES ECA_EXTERNAL_CAR_LOG (EXTERNAL_CAR_LOG_ID)
/
ALTER TABLE ECA_EXTERNAL_CAR_LOG ADD CONSTRAINT REL_ECA_EXTERNAL_CAR_LOG_2 FOREIGN KEY (EXTERNAL_CAR_ID) REFERENCES ECA_EXTERNAL_CAR (EXTERNAL_CAR_ID)
/
ALTER TABLE DSY_EXTERNAL_SYSTEM_LOG ADD CONSTRAINT REL_DSY_EXTERNAL_SYSTEM_LOG_1 FOREIGN KEY (EXTERNAL_SYSTEM_ID) REFERENCES LSY_EXTERNAL_SYSTEM (EXTERNAL_SYSTEM_ID)
/
ALTER TABLE DSY_EXTERNAL_SYSTEM_LOG ADD CONSTRAINT REL_DSY_EXTERNAL_SYSTEM_LOG_2 FOREIGN KEY (PERFORMED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DSY_EXTERNAL_SYSTEM_LOG ADD CONSTRAINT REL_DSY_EXTERNAL_SYSTEM_LOG_3 FOREIGN KEY (DOCUMENT_ID) REFERENCES DRE_DOCUMENT (DOCUMENT_ID)
/
ALTER TABLE DCA_CAR_SELECTION_TRN ADD CONSTRAINT REL_DCA_CAR_SELECTION_TRN_1 FOREIGN KEY (CAR_ID) REFERENCES DCA_CAR (CAR_ID)
/
ALTER TABLE DCA_CAR_SELECTION_TRN ADD CONSTRAINT REL_DCA_CAR_SELECTION_TRN_2 FOREIGN KEY (TRANSACTION_ID) REFERENCES DSY_TRANSACTION (TRANSACTION_ID)
/
ALTER TABLE DCA_CAR_VALUE_HISTORY ADD CONSTRAINT REL_DCA_CAR_VALUE_HISTORY_1 FOREIGN KEY (CAR_ID) REFERENCES DCA_CAR (CAR_ID)
/
ALTER TABLE DCA_CAR_VALUE_HISTORY ADD CONSTRAINT REL_DCA_CAR_VALUE_HISTORY_2 FOREIGN KEY (CHANGED_BY) REFERENCES DSY_USER (USER_ID)
/
ALTER TABLE DCA_CAR_EQUIPMENT ADD CONSTRAINT REL_DCA_CAR_EQUIPMENT_1 FOREIGN KEY (CAR_ID) REFERENCES DCA_CAR (CAR_ID)
/
ALTER TABLE ECA_EXTERNAL_CAR ADD CONSTRAINT REL_ECA_EXTERNAL_CAR_1 FOREIGN KEY (EXTERNAL_SYSTEM_ID) REFERENCES LSY_EXTERNAL_SYSTEM (EXTERNAL_SYSTEM_ID)
/
ALTER TABLE ECA_EXTERNAL_CAR ADD CONSTRAINT REL_ECA_EXTERNAL_CAR_2 FOREIGN KEY (CAR_ID) REFERENCES DCA_CAR (CAR_ID)
/
ALTER TABLE ECA_EXTERNAL_CAR_LOG ADD CONSTRAINT REL_ECA_EXTERNAL_CAR_LOG_1 FOREIGN KEY (EXTERNAL_SYSTEM_LOG_ID) REFERENCES DSY_EXTERNAL_SYSTEM_LOG (EXTERNAL_SYSTEM_LOG_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_1 FOREIGN KEY (NADIN_ORDER_DEALER_ID) REFERENCES DSY_DEALER (DEALER_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_2 FOREIGN KEY (ORDER_DEALER_ID) REFERENCES DSY_DEALER (DEALER_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_3 FOREIGN KEY (SELLING_DEALER_ID) REFERENCES DSY_DEALER (DEALER_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_4 FOREIGN KEY (DELIVERY_DEALER_ID) REFERENCES DSY_DEALER (DEALER_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_5 FOREIGN KEY (TRANSSHIP_POINT_ID) REFERENCES LSY_TRANSSHIP_POINT (TRANSSHIP_POINT_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_6 FOREIGN KEY (PLANNED_TP_ARRIVAL_DATE_VH_ID) REFERENCES DCA_CAR_VALUE_HISTORY (CAR_VALUE_HISTORY_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_7 FOREIGN KEY (PLANNED_TP_DEPARTURE_VH_ID) REFERENCES DCA_CAR_VALUE_HISTORY (CAR_VALUE_HISTORY_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_8 FOREIGN KEY (PLANNED_STOCK_ARRIVAL_VH_ID) REFERENCES DCA_CAR_VALUE_HISTORY (CAR_VALUE_HISTORY_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_9 FOREIGN KEY (PLANNED_CUST_DEL_DATE_VH_ID) REFERENCES DCA_CAR_VALUE_HISTORY (CAR_VALUE_HISTORY_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_10 FOREIGN KEY (CURRENT_DEALER_ID) REFERENCES DSY_DEALER (DEALER_ID)
/
ALTER TABLE DCA_CAR_NADIN_ACTION ADD CONSTRAINT REL_DCA_CAR_NADIN_ACTION_1 FOREIGN KEY (CAR_ID) REFERENCES DCA_CAR (CAR_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_11 FOREIGN KEY (CORR_ACT_TP_ARRIVAL_DATE_VH_ID) REFERENCES DCA_CAR_VALUE_HISTORY (CAR_VALUE_HISTORY_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_12 FOREIGN KEY (CORR_ACT_TP_DEPART_DATE_VH_ID) REFERENCES DCA_CAR_VALUE_HISTORY (CAR_VALUE_HISTORY_ID)
/
ALTER TABLE DCA_CAR ADD CONSTRAINT REL_DCA_CAR_13 FOREIGN KEY (CORR_ACT_STOCK_ARRI_DATE_VH_ID) REFERENCES DCA_CAR_VALUE_HISTORY (CAR_VALUE_HISTORY_ID)
/


