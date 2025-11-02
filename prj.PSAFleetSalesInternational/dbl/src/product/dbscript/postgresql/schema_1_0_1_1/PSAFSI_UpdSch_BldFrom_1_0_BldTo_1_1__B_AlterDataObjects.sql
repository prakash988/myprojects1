                                                                                                                          /*
Created: 15.06.2020
Modified: 16.06.2020
Model: PSA Fleet Sales International (1.0.1.1)
Database: PostgreSQL 10
*/

-- Create functions section -------------------------------------------------

CREATE FUNCTION check_before_insert()
 RETURNS trigger 
 LANGUAGE plpgsql
 VOLATILE
AS
$$
declare 
  loc_current_timestamp TIMESTAMP(3); 
begin 
  loc_current_timestamp := current_timestamp; 
  if ( (new.create_date is null) or (new.create_date > loc_current_timestamp) ) then 
    new.create_date := loc_current_timestamp; 
  end if; 
 
  new.change_date := new.create_date; 
  new.change_user_id := new.create_user_id; 
  
  return new;
end;
$$
;

CREATE FUNCTION check_before_update()
 RETURNS trigger 
 LANGUAGE plpgsql
 VOLATILE
AS
$$
declare  
  loc_current_timestamp TIMESTAMP(3);  
  locCount int;  
begin 
  loc_current_timestamp := current_timestamp;  
  new.change_date := loc_current_timestamp;  
  
  new.create_date := old.create_date;  
  
  if ( (  
        ( (old.create_user_id is not null) and (new.create_user_id = old.create_user_id) )  
        or ( (old.create_user_id is null) and (new.create_user_id is null) )  
      ) ) then  
    new.create_user_id := old.create_user_id;  
  else  
    if ((old.create_user_id is not null) and ((new.create_user_id is null) or (new.create_user_id <> old.create_user_id))) then  
      begin 
        select 1  
        into locCount  
        where exists (select * from dsy_user where user_id = old.create_user_id);  
      exception 
        when NO_DATA_FOUND then locCount := 0; 
      end; 
  
      if (locCount > 0) then  
        raise exception 'Unable change value of field CREATE_USER_ID from % to %', old.CREATE_USER_ID, new.CREATE_USER_ID; 
      end if;  
  
    else  
      raise exception 'Unable change value of field CREATE_USER_ID from % to %', old.CREATE_USER_ID, new.CREATE_USER_ID; 
    end if;  
  end if;  

  return new;  
end;
$$
;

-- Create sequences section -------------------------------------------------

CREATE SEQUENCE s_dsy_user
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_user_role_def
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_mandant
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_user_role
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_dealer
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_sales_area
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_user_sales_area
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_dealer_person
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dre_resource_data
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dre_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dco_contact
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dco_contact_participant
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_news
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_news_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_news_user_role
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_system_configuration
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dco_contact_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dco_contact_protocol
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_email
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_dealer_status
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_salutation
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_used_car_dealer_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_job
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_person
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_dealer_mandant_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_customer_origin
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_customer_origin_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_customer_interest_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_customer_interest
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_person_interest
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_consent_to_personal_data_processing
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dco_contact_category
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_dealer_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_mandant_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_customer_classification
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dco_contact_mandant_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_contract
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_contract_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_contract_type_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_contract_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_customer_branch
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_customer_branch_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_financing_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_financing_provider
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lca_vehicle_segment
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_vehicle_segment
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dco_contact_person
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_esy_sso_user
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lca_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_contract_condition
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_contract_condition_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_contract_condition_car_model_bonus
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_contract_period
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_contract_car_model_bonus
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_dealer_access
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_contract_type_user_role
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_business_number_sequence
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_region
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_region_sales_target
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_external_system
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_ecu_external_customer_person
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_ecu_external_customer
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_esy_external_dealer_person
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dca_car_bonus_application
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dca_car_bonus_application_payment
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_external_system_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dca_car_bonus_application_number_sequence
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_opt_in_email
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_person_opt_in_email
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_system_message
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_user_system_message
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_user_session
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_customer_interest
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_selection
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_selection_member
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_person_responsible_person
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_contract_advertising_subsidy
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_contract_car_model_bonus_advertising_subsidy
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dca_car_bonus_application_advertising_subsidy_export
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_contract_condition_volume_bonus
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_user
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_contract_employee_certificate
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dsy_system_contact_person
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dca_car_bonus_application_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_system_message_user_role
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_contract_condition_special_bonus
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dca_car_bonus_application_special_bonus
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_contract_special_bonus
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lsy_zip_sales_area
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dcu_customer_sales_target
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lca_car_model_attribute
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lca_car_model_set
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lca_car_model_set_item
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dca_car_model_number_sequence
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_contract_type_report
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_lcu_contract_type_workflow
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_model_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_line
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_body
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_design
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_engine
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_gear_box
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_country
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_customer_segment
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_fuel
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_tax
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_utilization
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_property
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_property_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_model_property_value
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dca_car_bonus_application_fault
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_esy_external_bank_product
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dca_car_bonus_application_bank_product
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_eca_external_car_lcdv_code
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

-- Create tables section -------------------------------------------------

-- Table dsy_user

CREATE TABLE dsy_user(
 user_id Integer NOT NULL,
 login_name Character varying(50) NOT NULL,
 password Character varying(100) NOT NULL,
 password_encryption_type Character(1) NOT NULL
        CONSTRAINT password_encryption_type_check CHECK (password_encryption_type in ('L', 'J')),
 first_name Character varying(30) NOT NULL,
 last_name Character varying(50) NOT NULL,
 email Character varying(100),
 phone Character varying(20),
 visible Boolean NOT NULL,
 active Boolean NOT NULL,
 contact_documentation_max_days Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Add keys for table dsy_user

ALTER TABLE dsy_user ADD CONSTRAINT pk_dsy_user PRIMARY KEY (user_id)
;

ALTER TABLE dsy_user ADD CONSTRAINT ak_dsy_user_1 UNIQUE (login_name)
;

-- Create triggers for table dsy_user

CREATE TRIGGER ti_dsy_user
  BEFORE INSERT
  ON dsy_user
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_user
  BEFORE UPDATE
  ON dsy_user
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_user_role_def

CREATE TABLE lsy_user_role_def(
 user_role_def_id Integer NOT NULL,
 user_role_code Character varying(30) NOT NULL,
 user_role_name Character varying(50) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Add keys for table lsy_user_role_def

ALTER TABLE lsy_user_role_def ADD CONSTRAINT pk_lsy_user_role_def PRIMARY KEY (user_role_def_id)
;

ALTER TABLE lsy_user_role_def ADD CONSTRAINT ak_lsy_user_role_def_1 UNIQUE (user_role_code)
;

-- Table lsy_mandant

CREATE TABLE lsy_mandant(
 mandant_id Integer NOT NULL,
 mandant_code Character varying(30) NOT NULL,
 mandant_name Character varying(50) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Add keys for table lsy_mandant

ALTER TABLE lsy_mandant ADD CONSTRAINT pk_lsy_mandant PRIMARY KEY (mandant_id)
;

ALTER TABLE lsy_mandant ADD CONSTRAINT ak_lsy_mandant_1 UNIQUE (mandant_code)
;

-- Table dsy_user_role

CREATE TABLE dsy_user_role(
 user_role_id Integer NOT NULL,
 user_id Integer NOT NULL,
 user_role_def_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_user_role

CREATE INDEX idx_dsy_user_role_1 ON dsy_user_role (user_id)
;

CREATE INDEX idx_dsy_user_role_2 ON dsy_user_role (user_role_def_id)
;

CREATE INDEX idx_dsy_user_role_3 ON dsy_user_role (mandant_id)
;

-- Add keys for table dsy_user_role

ALTER TABLE dsy_user_role ADD CONSTRAINT pk_dsy_user_role PRIMARY KEY (user_role_id)
;

ALTER TABLE dsy_user_role ADD CONSTRAINT ak_dsy_user_role_1 UNIQUE (user_id,mandant_id)
;

-- Table dsy_dealer

CREATE TABLE dsy_dealer(
 dealer_id Integer NOT NULL,
 dealer_number Character varying(10) NOT NULL,
 rrdi_number Character varying(10) NOT NULL,
 mandant_id Integer NOT NULL,
 dealer_name Character varying(100),
 street Character varying(50),
 street_number Character varying(20),
 city Character varying(50),
 zip Character varying(10),
 phone Character varying(20),
 fax Character varying(20),
 mobile Character varying(20),
 email Character varying(100),
 www Character varying(200),
 dealer_status_id Integer NOT NULL,
 sales_area_id Integer,
 preferred_sales_area_id Integer,
 kam_sales_area_id Integer,
 preferred_kam_sales_area_id Integer,
 used_car_dealer_type_id Integer,
 main_dealer_id Integer,
 broker_for_dealer_id Integer,
 is_mandant_dealer Boolean NOT NULL,
 is_owned_by_mandant Boolean NOT NULL,
 sales_contract Boolean NOT NULL,
 service_contract Boolean NOT NULL,
 spare_parts_sales_contract Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_dealer

CREATE INDEX idx_dsy_dealer_1 ON dsy_dealer (sales_area_id)
;

CREATE INDEX idx_dsy_dealer_2 ON dsy_dealer (mandant_id)
;

CREATE INDEX idx_dsy_dealer_3 ON dsy_dealer (dealer_status_id)
;

CREATE INDEX idx_dsy_dealer_4 ON dsy_dealer (used_car_dealer_type_id)
;

CREATE INDEX idx_dsy_dealer_5 ON dsy_dealer (main_dealer_id)
;

CREATE INDEX idx_dsy_dealer_6 ON dsy_dealer (broker_for_dealer_id)
;

CREATE INDEX idx_dsy_dealer_7 ON dsy_dealer (kam_sales_area_id)
;

CREATE INDEX idx_dsy_dealer_8 ON dsy_dealer (preferred_kam_sales_area_id)
;

CREATE INDEX idx_dsy_dealer_9 ON dsy_dealer (preferred_sales_area_id)
;

-- Add keys for table dsy_dealer

ALTER TABLE dsy_dealer ADD CONSTRAINT pk_dsy_dealer PRIMARY KEY (dealer_id)
;

ALTER TABLE dsy_dealer ADD CONSTRAINT ak_dsy_dealer_1 UNIQUE (dealer_number,mandant_id)
;

ALTER TABLE dsy_dealer ADD CONSTRAINT ak_dsy_dealer_2 UNIQUE (rrdi_number,mandant_id)
;

-- Table lsy_sales_area

CREATE TABLE lsy_sales_area(
 sales_area_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 region_id Integer NOT NULL,
 sales_area_code Character varying(30) NOT NULL,
 sales_area_name Character varying(50) NOT NULL,
 is_kam_sales_area Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lsy_sales_area

CREATE INDEX idx_lsy_sales_area_1 ON lsy_sales_area (mandant_id)
;

CREATE INDEX idx_lsy_sales_area_2 ON lsy_sales_area (region_id)
;

-- Add keys for table lsy_sales_area

ALTER TABLE lsy_sales_area ADD CONSTRAINT pk_lsy_sales_area PRIMARY KEY (sales_area_id)
;

ALTER TABLE lsy_sales_area ADD CONSTRAINT ak_lsy_sales_area_1 UNIQUE (sales_area_code,mandant_id)
;

-- Table dsy_user_sales_area

CREATE TABLE dsy_user_sales_area(
 user_sales_area_id Integer NOT NULL,
 user_id Integer NOT NULL,
 sales_area_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 responsibility_type Character(1) NOT NULL
        CONSTRAINT sales_area_responsibility_type_check CHECK (responsibility_type in ('N', 'K', 'B')),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_user_sales_area

CREATE INDEX idx_dsy_user_sales_area_1 ON dsy_user_sales_area (user_id)
;

CREATE INDEX idx_dsy_user_sales_area_2 ON dsy_user_sales_area (sales_area_id)
;

CREATE INDEX idx_dsy_user_sales_area_3 ON dsy_user_sales_area (mandant_id)
;

-- Add keys for table dsy_user_sales_area

ALTER TABLE dsy_user_sales_area ADD CONSTRAINT pk_dsy_user_sales_area PRIMARY KEY (user_sales_area_id)
;

ALTER TABLE dsy_user_sales_area ADD CONSTRAINT ak_dsy_user_sales_area_1 UNIQUE (user_id,sales_area_id,mandant_id,responsibility_type)
;

-- Table dsy_dealer_person

CREATE TABLE dsy_dealer_person(
 dealer_person_id Integer NOT NULL,
 dealer_id Integer NOT NULL,
 sso_user_id Integer,
 salutation_id Integer,
 first_name Character varying(30) NOT NULL,
 last_name Character varying(50) NOT NULL,
 email Character varying(100),
 phone Character varying(20),
 mobile Character varying(20),
 job_id Integer,
 active Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_dealer_person

CREATE INDEX idx_dsy_dealer_person_1 ON dsy_dealer_person (dealer_id)
;

CREATE INDEX idx_dsy_dealer_person_2 ON dsy_dealer_person (sso_user_id)
;

CREATE INDEX idx_dsy_dealer_person_3 ON dsy_dealer_person (salutation_id)
;

CREATE INDEX idx_dsy_dealer_person_4 ON dsy_dealer_person (job_id)
;

-- Add keys for table dsy_dealer_person

ALTER TABLE dsy_dealer_person ADD CONSTRAINT pk_dsy_dealer_person PRIMARY KEY (dealer_person_id)
;

-- Table dre_resource_data

CREATE TABLE dre_resource_data(
 resource_data_id Integer NOT NULL,
 bin_resource_data Bytea,
 text_resource_data Text,
 resource_data_format_type Character(1) NOT NULL
        CONSTRAINT resource_data_format_type_check CHECK (resource_data_format_type in ('B', 'Z')),
 data_size Integer NOT NULL,
 stored_data_size Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Add keys for table dre_resource_data

ALTER TABLE dre_resource_data ADD CONSTRAINT pk_dre_resource_data PRIMARY KEY (resource_data_id)
;

-- Table dre_document

CREATE TABLE dre_document(
 document_id Integer NOT NULL,
 name Character varying(100) NOT NULL,
 filename Character varying(255) NOT NULL,
 comment Text,
 resource_data_id Integer NOT NULL,
 temporal Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dre_document

CREATE INDEX idx_dre_document_1 ON dre_document (resource_data_id)
;

-- Add keys for table dre_document

ALTER TABLE dre_document ADD CONSTRAINT pk_dre_document PRIMARY KEY (document_id)
;



-- Table dco_contact

CREATE TABLE dco_contact(
 contact_id Integer NOT NULL,
 dealer_id Integer,
 customer_id Integer,
 contact_state Character(1) NOT NULL
        CONSTRAINT contact_state_check CHECK (contact_state in ('P', 'C')),
 contact_type Character(1) NOT NULL
        CONSTRAINT contact_type_check CHECK (contact_type in ('R', 'D', 'E', 'P', 'O')),
 contact_category_id Integer NOT NULL,
 contact_start_date Timestamp(3) NOT NULL,
 contact_end_date Timestamp(3),
 contact_created_by Integer NOT NULL,
 contact_created_at Timestamp(3) NOT NULL,
 responsible_user_id Integer NOT NULL,
 is_confidential Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dco_contact_1 CHECK (((dealer_id is null) and (customer_id is not null)) or
((dealer_id is not null) and (customer_id is null)))
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dco_contact

CREATE INDEX idx_dco_contact_1 ON dco_contact (dealer_id)
;

CREATE INDEX idx_dco_contact_2 ON dco_contact (customer_id)
;

CREATE INDEX idx_dco_contact_3 ON dco_contact (contact_created_by)
;

CREATE INDEX idx_dco_contact_4 ON dco_contact (contact_category_id)
;

CREATE INDEX idx_dco_contact_5 ON dco_contact (responsible_user_id)
;

-- Add keys for table dco_contact

ALTER TABLE dco_contact ADD CONSTRAINT pk_dco_contact PRIMARY KEY (contact_id)
;


-- Table dco_contact_participant

CREATE TABLE dco_contact_participant(
 contact_participant_id Integer NOT NULL,
 contact_id Integer NOT NULL,
 dealer_person_id Integer,
 customer_person_id Integer,
 contact_person_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dco_contact_participant_1 CHECK (((dealer_person_id is null) and (customer_person_id is not null) and (contact_person_id is null)) or
((dealer_person_id is not null) and (customer_person_id is null) and (contact_person_id is null)) or
((dealer_person_id is null) and (customer_person_id is null) and (contact_person_id is not null)))
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dco_contact_participant

CREATE INDEX idx_dco_contact_participant_1 ON dco_contact_participant (contact_id)
;

CREATE INDEX idx_dco_contact_participant_2 ON dco_contact_participant (dealer_person_id)
;

CREATE INDEX idx_dco_contact_participant_3 ON dco_contact_participant (customer_person_id)
;

CREATE INDEX idx_dco_contact_participant_4 ON dco_contact_participant (contact_person_id)
;

-- Add keys for table dco_contact_participant

ALTER TABLE dco_contact_participant ADD CONSTRAINT pk_dco_contact_participant PRIMARY KEY (contact_participant_id)
;

-- Table dsy_news

CREATE TABLE dsy_news(
 news_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 title Character varying(100) NOT NULL,
 description Text NOT NULL,
 active Boolean NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_news

CREATE INDEX idx_dsy_news_1 ON dsy_news (mandant_id)
;

-- Add keys for table dsy_news

ALTER TABLE dsy_news ADD CONSTRAINT pk_dsy_news PRIMARY KEY (news_id)
;

-- Table dsy_news_document

CREATE TABLE dsy_news_document(
 news_document_id Integer NOT NULL,
 news_id Integer NOT NULL,
 document_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_news_document

CREATE INDEX idx_dsy_news_document_1 ON dsy_news_document (news_id)
;

CREATE INDEX idx_dsy_news_document_2 ON dsy_news_document (document_id)
;

-- Add keys for table dsy_news_document

ALTER TABLE dsy_news_document ADD CONSTRAINT pk_dsy_news_document PRIMARY KEY (news_document_id)
;

-- Table dsy_news_user_role

CREATE TABLE dsy_news_user_role(
 news_user_role_id Integer NOT NULL,
 news_id Integer NOT NULL,
 user_role_def_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_news_user_role

CREATE INDEX idx_dsy_news_user_role_1 ON dsy_news_user_role (news_id)
;

CREATE INDEX idx_dsy_news_user_role_2 ON dsy_news_user_role (user_role_def_id)
;

-- Add keys for table dsy_news_user_role

ALTER TABLE dsy_news_user_role ADD CONSTRAINT pk_dsy_news_user_role PRIMARY KEY (news_user_role_id)
;


-- Table dsy_system_configuration

CREATE TABLE dsy_system_configuration(
 system_configuration_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 new_customer_contract_minimal_customer_total_vehicle_count Integer NOT NULL,
 new_customer_contract_minimal_contract_total_vehicle_count Integer NOT NULL,
 usage_of_expired_customer_contract_in_days Integer NOT NULL,
 opt_in_email_response_in_days Integer NOT NULL,
 max_diff_between_application_and_sales_contract_date_in_days Integer NOT NULL,
 max_diff_between_application_and_sales_contract_date_warning Boolean NOT NULL,
 max_diff_between_new_application_and_missing_ext_car_in_days Integer NOT NULL,
 min_diff_between_ext_car_first_reg_date_and_app_exp_in_days Integer NOT NULL,
 advertising_subsidy_export_since Timestamp(3) NOT NULL,
 profleets_contract_export_since Timestamp(3) NOT NULL,
 profleets_application_export_since Timestamp(3) NOT NULL,
 customer_contract_period_split_required_since Timestamp(3) NOT NULL,
 last_dialog_import_at Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dsy_system_configuration_1 CHECK (profleets_contract_export_since <= profleets_application_export_since)
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_system_configuration

CREATE UNIQUE INDEX uidx_dsy_system_configuration_1 ON dsy_system_configuration (mandant_id)
;

-- Add keys for table dsy_system_configuration

ALTER TABLE dsy_system_configuration ADD CONSTRAINT pk_dsy_system_configuration PRIMARY KEY (system_configuration_id)
;

-- Create triggers for table dsy_system_configuration

CREATE TRIGGER ti_dsy_system_configuration
  BEFORE INSERT
  ON dsy_system_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_system_configuration
  BEFORE UPDATE
  ON dsy_system_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dco_contact_document

CREATE TABLE dco_contact_document(
 contact_document_id Integer NOT NULL,
 contact_id Integer NOT NULL,
 document_id Integer,
 keyword Character varying(100) NOT NULL,
 description Text,
 sort_order Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dco_contact_document

CREATE INDEX idx_dco_contact_document_1 ON dco_contact_document (contact_id)
;

CREATE INDEX idx_dco_contact_document_2 ON dco_contact_document (document_id)
;

-- Add keys for table dco_contact_document

ALTER TABLE dco_contact_document ADD CONSTRAINT pk_dco_contact_document PRIMARY KEY (contact_document_id)
;

ALTER TABLE dco_contact_document ADD CONSTRAINT ak_dco_contact_document_1 UNIQUE (contact_id,sort_order)
;

-- Create triggers for table dco_contact_document

CREATE TRIGGER ti_dco_contact_document
  BEFORE INSERT
  ON dco_contact_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dco_contact_document
  BEFORE UPDATE
  ON dco_contact_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dco_contact_protocol

CREATE TABLE dco_contact_protocol(
 contact_protocol_id Integer NOT NULL,
 contact_id Integer NOT NULL,
 keyword Character varying(100) NOT NULL,
 description Text,
 decision Character varying(500),
 responsibility Character varying(500),
 deadline Character varying(500),
 sort_order Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dco_contact_protocol

CREATE INDEX idx_dco_contact_protocol_1 ON dco_contact_protocol (contact_id)
;

-- Add keys for table dco_contact_protocol

ALTER TABLE dco_contact_protocol ADD CONSTRAINT pk_dco_contact_protocol PRIMARY KEY (contact_protocol_id)
;

ALTER TABLE dco_contact_protocol ADD CONSTRAINT ak_dco_contact_protocol_1 UNIQUE (contact_id,sort_order)
;

-- Create triggers for table dco_contact_protocol

CREATE TRIGGER ti_dco_contact_protocol
  BEFORE INSERT
  ON dco_contact_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dco_contact_protocol
  BEFORE UPDATE
  ON dco_contact_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dsy_email

CREATE TABLE dsy_email(
 email_id Integer NOT NULL,
 email_from Character varying(300) NOT NULL,
 email_to Character varying(300) NOT NULL,
 email_cc Character varying(300),
 email_bcc Character varying(300),
 subject Character varying(300) NOT NULL,
 body Text NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Add keys for table dsy_email

ALTER TABLE dsy_email ADD CONSTRAINT pk_dsy_email PRIMARY KEY (email_id)
;

-- Create triggers for table dsy_email

CREATE TRIGGER ti_dsy_email
  BEFORE INSERT
  ON dsy_email
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_email
  BEFORE UPDATE
  ON dsy_email
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_dealer_status

CREATE TABLE lsy_dealer_status(
 dealer_status_id Integer NOT NULL,
 status_code Character varying(30) NOT NULL,
 status_name Character varying(50) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Add keys for table lsy_dealer_status

ALTER TABLE lsy_dealer_status ADD CONSTRAINT pk_lsy_dealer_status PRIMARY KEY (dealer_status_id)
;

ALTER TABLE lsy_dealer_status ADD CONSTRAINT ak_lsy_dealer_status_1 UNIQUE (status_code)
;

-- Create triggers for table lsy_dealer_status

CREATE TRIGGER ti_lsy_dealer_status
  BEFORE INSERT
  ON lsy_dealer_status
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_dealer_status
  BEFORE UPDATE
  ON lsy_dealer_status
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_salutation

CREATE TABLE lsy_salutation(
 salutation_id Integer NOT NULL,
 salutation_code Character varying(30) NOT NULL,
 salutation_name Character varying(50) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Add keys for table lsy_salutation

ALTER TABLE lsy_salutation ADD CONSTRAINT pk_lsy_salutation PRIMARY KEY (salutation_id)
;

ALTER TABLE lsy_salutation ADD CONSTRAINT ak_lsy_salutation_1 UNIQUE (salutation_code)
;

-- Create triggers for table lsy_salutation

CREATE TRIGGER ti_lsy_salutation
  BEFORE INSERT
  ON lsy_salutation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_salutation
  BEFORE UPDATE
  ON lsy_salutation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_used_car_dealer_type

CREATE TABLE lsy_used_car_dealer_type(
 used_car_dealer_type_id Integer NOT NULL,
 used_car_dealer_type_code Character varying(30) NOT NULL,
 used_car_dealer_type_name Character varying(50) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Add keys for table lsy_used_car_dealer_type

ALTER TABLE lsy_used_car_dealer_type ADD CONSTRAINT pk_lsy_used_car_dealer_type PRIMARY KEY (used_car_dealer_type_id)
;

ALTER TABLE lsy_used_car_dealer_type ADD CONSTRAINT ak_lsy_used_car_dealer_type_1 UNIQUE (used_car_dealer_type_code)
;

-- Create triggers for table lsy_used_car_dealer_type

CREATE TRIGGER ti_lsy_used_car_dealer_type
  BEFORE INSERT
  ON lsy_used_car_dealer_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_used_car_dealer_type
  BEFORE UPDATE
  ON lsy_used_car_dealer_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer

CREATE TABLE dcu_customer(
 customer_id Integer NOT NULL,
 dealer_id Integer NOT NULL,
 responsible_dealer_person_id Integer,
 kam_sales_area_id Integer,
 preferred_kam_sales_area_id Integer,
 business_customer_number Character varying(10),
 customer_name Character varying(100) NOT NULL,
 street Character varying(50),
 street_number Character varying(20),
 city Character varying(50),
 zip Character varying(10),
 phone Character varying(20),
 fax Character varying(20),
 email Character varying(100),
 no_email_reason Character(1)
        CONSTRAINT no_email_reason_check CHECK (no_email_reason in ('N', 'G')),
 email_support_type Character(1)
        CONSTRAINT email_support_type_check CHECK (email_support_type in ('N', 'R', 'C')),
 email_changed_by Integer,
 email_changed_at Timestamp(3),
 www Character varying(200),
 is_new_customer Boolean NOT NULL,
 customer_type Character(1) NOT NULL
        CONSTRAINT customer_type_check CHECK (customer_type in ('C', 'P', 'F', 'E')),
 customer_buy_phase_state Character(1) NOT NULL
        CONSTRAINT customer_buy_phase_state_check CHECK (customer_buy_phase_state in ('U', 'F', 'C', 'W', 'H')),
 customer_care_type Character(1) NOT NULL
        CONSTRAINT customer_care_type_check CHECK (customer_care_type in ('D', 'K')),
 customer_classification_id Integer,
 customer_origin_id Integer,
 customer_branch_id Integer,
 employee_count Integer,
 master_customer_id Integer,
 external_slave_customer_document_id Integer,
 customer_dealer_access_type Character(1)
        CONSTRAINT customer_dealer_access_type_check CHECK (customer_dealer_access_type in ('A', 'N', 'D')),
 private_vehicle_lifetime Integer,
 annual_private_vehicle_mileage Integer,
 commercial_vehicle_lifetime Integer,
 annual_commercial_vehicle_mileage Integer,
 vehicle_annual_demand Integer,
 vehicle_annual_demand_for_mandant Integer,
 financing_type_id Integer,
 financing_provider_id Integer,
 financing_provider_name Character varying(100),
 customer_address_changed_by Integer,
 customer_address_changed_at Timestamp(3),
 customer_profile_changed_by Integer,
 customer_profile_changed_at Timestamp(3),
 vehicle_profile_changed_by Integer,
 vehicle_profile_changed_at Timestamp(3),
 last_contract_id Integer,
 max_customer_users Integer,
 next_employee_certificate_number Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_1 CHECK ((customer_care_type = 'K' and customer_classification_id is not null) or
(customer_care_type <> 'K' and customer_classification_id is null)),
  CONSTRAINT check_dcu_customer_2 CHECK ((email is null and no_email_reason is not null and email_support_type is null) or
(email is not null and no_email_reason is null and email_support_type is not null))
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer

CREATE INDEX idx_dcu_customer_1 ON dcu_customer (dealer_id)
;

CREATE INDEX idx_dcu_customer_2 ON dcu_customer (responsible_dealer_person_id)
;

CREATE INDEX idx_dcu_customer_3 ON dcu_customer (preferred_kam_sales_area_id)
;

CREATE INDEX idx_dcu_customer_4 ON dcu_customer (customer_origin_id)
;

CREATE INDEX idx_dcu_customer_5 ON dcu_customer (master_customer_id)
;

CREATE INDEX idx_dcu_customer_6 ON dcu_customer (customer_classification_id)
;

CREATE INDEX idx_dcu_customer_7 ON dcu_customer (customer_branch_id)
;

CREATE INDEX idx_dcu_customer_8 ON dcu_customer (financing_type_id)
;

CREATE INDEX idx_dcu_customer_9 ON dcu_customer (financing_provider_id)
;

CREATE INDEX idx_dcu_customer_10 ON dcu_customer (customer_address_changed_by)
;

CREATE INDEX idx_dcu_customer_11 ON dcu_customer (customer_profile_changed_by)
;

CREATE INDEX idx_dcu_customer_12 ON dcu_customer (vehicle_profile_changed_by)
;

CREATE INDEX idx_dcu_customer_13 ON dcu_customer (last_contract_id)
;

CREATE INDEX idx_dcu_customer_14 ON dcu_customer (email_changed_by)
;

CREATE INDEX idx_dcu_customer_15 ON dcu_customer (external_slave_customer_document_id)
;

CREATE INDEX idx_dcu_customer_16 ON dcu_customer (kam_sales_area_id)
;

-- Add keys for table dcu_customer

ALTER TABLE dcu_customer ADD CONSTRAINT pk_dcu_customer PRIMARY KEY (customer_id)
;

-- Create triggers for table dcu_customer

CREATE TRIGGER ti_dcu_customer
  BEFORE INSERT
  ON dcu_customer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer
  BEFORE UPDATE
  ON dcu_customer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_job

CREATE TABLE lsy_job(
 job_id Integer NOT NULL,
 job_code Character varying(30) NOT NULL,
 job_name Character varying(50) NOT NULL,
 is_dealer_job Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Add keys for table lsy_job

ALTER TABLE lsy_job ADD CONSTRAINT pk_lsy_job PRIMARY KEY (job_id)
;

ALTER TABLE lsy_job ADD CONSTRAINT ak_lsy_job_1 UNIQUE (job_code)
;

-- Create triggers for table lsy_job

CREATE TRIGGER ti_lsy_job
  BEFORE INSERT
  ON lsy_job
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_job
  BEFORE UPDATE
  ON lsy_job
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_person

CREATE TABLE dcu_customer_person(
 customer_person_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 salutation_id Integer,
 job_name Character varying(100),
 title Character varying(50),
 first_name Character varying(30) NOT NULL,
 last_name Character varying(50) NOT NULL,
 street Character varying(50),
 street_number Character varying(20),
 city Character varying(50),
 zip Character varying(10),
 birthday Date,
 business_phone Character varying(20),
 private_phone Character varying(20),
 mobile Character varying(20),
 fax Character varying(20),
 email Character varying(100),
 no_email_reason Character(1)
        CONSTRAINT no_email_reason_check CHECK (no_email_reason in ('N', 'G')),
 email_support_type Character(1)
        CONSTRAINT email_support_type_check CHECK (email_support_type in ('N', 'R', 'C')),
 email_changed_by Integer,
 email_changed_at Timestamp(3),
 last_consent_to_personal_data_processing_id Integer,
 is_main Boolean NOT NULL,
 is_driver Boolean NOT NULL,
 active Boolean NOT NULL,
 comment Text,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_person_1 CHECK ((email is null and no_email_reason is not null and email_support_type is null) or
(email is not null and no_email_reason is null and email_support_type is not null))
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_person

CREATE INDEX idx_dcu_customer_person_1 ON dcu_customer_person (customer_id)
;

CREATE INDEX idx_dcu_customer_person_2 ON dcu_customer_person (salutation_id)
;

CREATE INDEX idx_dcu_customer_person_3 ON dcu_customer_person (last_consent_to_personal_data_processing_id)
;

CREATE INDEX idx_dcu_customer_person_4 ON dcu_customer_person (email_changed_by)
;

-- Add keys for table dcu_customer_person

ALTER TABLE dcu_customer_person ADD CONSTRAINT pk_dcu_customer_person PRIMARY KEY (customer_person_id)
;

-- Create triggers for table dcu_customer_person

CREATE TRIGGER ti_dcu_customer_person
  BEFORE INSERT
  ON dcu_customer_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_person
  BEFORE UPDATE
  ON dcu_customer_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dsy_dealer_mandant_group

CREATE TABLE dsy_dealer_mandant_group(
 dealer_mandant_group_id Integer NOT NULL,
 peugeot_dealer_id Integer NOT NULL,
 citroen_dealer_id Integer NOT NULL,
 ds_dealer_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_dealer_mandant_group

CREATE UNIQUE INDEX uidx_dsy_dealer_mandant_group_1 ON dsy_dealer_mandant_group (peugeot_dealer_id)
;

CREATE UNIQUE INDEX uidx_dsy_dealer_mandant_group_2 ON dsy_dealer_mandant_group (citroen_dealer_id)
;

CREATE UNIQUE INDEX uidx_dsy_dealer_mandant_group_3 ON dsy_dealer_mandant_group (ds_dealer_id)
;

-- Add keys for table dsy_dealer_mandant_group

ALTER TABLE dsy_dealer_mandant_group ADD CONSTRAINT pk_dsy_dealer_mandant_group PRIMARY KEY (dealer_mandant_group_id)
;

-- Create triggers for table dsy_dealer_mandant_group

CREATE TRIGGER ti_dsy_dealer_mandant_group
  BEFORE INSERT
  ON dsy_dealer_mandant_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_dealer_mandant_group
  BEFORE UPDATE
  ON dsy_dealer_mandant_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_customer_origin

CREATE TABLE lcu_customer_origin(
 customer_origin_id Integer NOT NULL,
 customer_origin_group_id Integer NOT NULL,
 customer_origin_code Character varying(30) NOT NULL,
 customer_origin_name Character varying(50) NOT NULL,
 active Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_customer_origin

CREATE INDEX idx_lcu_customer_origin_1 ON lcu_customer_origin (customer_origin_group_id)
;

-- Add keys for table lcu_customer_origin

ALTER TABLE lcu_customer_origin ADD CONSTRAINT pk_lcu_customer_origin PRIMARY KEY (customer_origin_id)
;

ALTER TABLE lcu_customer_origin ADD CONSTRAINT ak_lcu_customer_origin_1 UNIQUE (customer_origin_group_id,customer_origin_code)
;

-- Create triggers for table lcu_customer_origin

CREATE TRIGGER ti_lcu_customer_origin
  BEFORE INSERT
  ON lcu_customer_origin
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_origin
  BEFORE UPDATE
  ON lcu_customer_origin
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_customer_origin_group

CREATE TABLE lcu_customer_origin_group(
 customer_origin_group_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 customer_origin_group_code Character varying(30) NOT NULL,
 customer_origin_group_name Character varying(50) NOT NULL,
 is_dealer_group Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_customer_origin_group

CREATE INDEX idx_lcu_customer_origin_group_1 ON lcu_customer_origin_group (mandant_id)
;

-- Add keys for table lcu_customer_origin_group

ALTER TABLE lcu_customer_origin_group ADD CONSTRAINT pk_lcu_customer_origin_group PRIMARY KEY (customer_origin_group_id)
;

ALTER TABLE lcu_customer_origin_group ADD CONSTRAINT ak_lcu_customer_origin_group_1 UNIQUE (mandant_id,customer_origin_group_code)
;

-- Create triggers for table lcu_customer_origin_group

CREATE TRIGGER ti_lcu_customer_origin_group
  BEFORE INSERT
  ON lcu_customer_origin_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_origin_group
  BEFORE UPDATE
  ON lcu_customer_origin_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_document

CREATE TABLE dcu_customer_document(
 customer_document_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 document_id Integer,
 keyword Character varying(100) NOT NULL,
 description Text,
 is_internal Boolean NOT NULL,
 sort_order Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_document

CREATE INDEX idx_dcu_customer_document_1 ON dcu_customer_document (customer_id)
;

CREATE INDEX idx_dcu_customer_document_2 ON dcu_customer_document (document_id)
;

-- Add keys for table dcu_customer_document

ALTER TABLE dcu_customer_document ADD CONSTRAINT pk_dcu_customer_document PRIMARY KEY (customer_document_id)
;

ALTER TABLE dcu_customer_document ADD CONSTRAINT ak_dcu_customer_document_1 UNIQUE (customer_id,sort_order)
;

-- Create triggers for table dcu_customer_document

CREATE TRIGGER ti_dcu_customer_document
  BEFORE INSERT
  ON dcu_customer_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_document
  BEFORE UPDATE
  ON dcu_customer_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_customer_interest_group

CREATE TABLE lcu_customer_interest_group(
 customer_interest_group_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 customer_interest_group_code Character varying(30) NOT NULL,
 customer_interest_group_name Character varying(50) NOT NULL,
 customer_interest_type Character(1) NOT NULL
        CONSTRAINT customer_interest_type_check CHECK (customer_interest_type in ('C', 'P')),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_customer_interest_group

CREATE INDEX idx_lcu_customer_interest_group_1 ON lcu_customer_interest_group (mandant_id)
;

-- Add keys for table lcu_customer_interest_group

ALTER TABLE lcu_customer_interest_group ADD CONSTRAINT pk_lcu_customer_interest_group PRIMARY KEY (customer_interest_group_id)
;

ALTER TABLE lcu_customer_interest_group ADD CONSTRAINT ak_lcu_customer_interest_group_1 UNIQUE (mandant_id,customer_interest_group_code)
;

-- Create triggers for table lcu_customer_interest_group

CREATE TRIGGER ti_lcu_customer_interest_group
  BEFORE INSERT
  ON lcu_customer_interest_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_interest_group
  BEFORE UPDATE
  ON lcu_customer_interest_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_customer_interest

CREATE TABLE lcu_customer_interest(
 customer_interest_id Integer NOT NULL,
 customer_interest_group_id Integer NOT NULL,
 customer_interest_code Character varying(30) NOT NULL,
 customer_interest_name Character varying(50) NOT NULL,
 active Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_customer_interest

CREATE INDEX idx_lcu_customer_interest_1 ON lcu_customer_interest (customer_interest_group_id)
;

-- Add keys for table lcu_customer_interest

ALTER TABLE lcu_customer_interest ADD CONSTRAINT pk_lcu_customer_interest PRIMARY KEY (customer_interest_id)
;

ALTER TABLE lcu_customer_interest ADD CONSTRAINT ak_lcu_customer_interest_1 UNIQUE (customer_interest_group_id,customer_interest_code)
;

-- Create triggers for table lcu_customer_interest

CREATE TRIGGER ti_lcu_customer_interest
  BEFORE INSERT
  ON lcu_customer_interest
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_interest
  BEFORE UPDATE
  ON lcu_customer_interest
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_person_interest

CREATE TABLE dcu_customer_person_interest(
 customer_person_interest_id Integer NOT NULL,
 customer_person_id Integer NOT NULL,
 customer_interest_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_person_interest

CREATE INDEX idx_dcu_customer_person_interest_1 ON dcu_customer_person_interest (customer_person_id)
;

CREATE INDEX idx_dcu_customer_person_interest_2 ON dcu_customer_person_interest (customer_interest_id)
;

-- Add keys for table dcu_customer_person_interest

ALTER TABLE dcu_customer_person_interest ADD CONSTRAINT pk_dcu_customer_person_interest PRIMARY KEY (customer_person_interest_id)
;

ALTER TABLE dcu_customer_person_interest ADD CONSTRAINT ak_dcu_customer_person_interest_1 UNIQUE (customer_person_id,customer_interest_id)
;

-- Create triggers for table dcu_customer_person_interest

CREATE TRIGGER ti_dcu_customer_person_interest
  BEFORE INSERT
  ON dcu_customer_person_interest
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_person_interest
  BEFORE UPDATE
  ON dcu_customer_person_interest
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_consent_to_personal_data_processing

CREATE TABLE dcu_consent_to_personal_data_processing(
 consent_to_personal_data_processing_id Integer NOT NULL,
 customer_person_id Integer NOT NULL,
 consent_given Boolean,
 consent_changed_by Integer NOT NULL,
 consent_changed_at Timestamp(3) NOT NULL,
 phone_not_allowed Boolean NOT NULL,
 mobile_not_allowed Boolean NOT NULL,
 post_not_allowed Boolean NOT NULL,
 email_not_allowed Boolean NOT NULL,
 undeliverable_address Boolean NOT NULL,
 market_research_not_allowed Boolean NOT NULL,
 incorrect_address Boolean NOT NULL,
 customer_person_deceased Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_consent_to_personal_data_processing

CREATE INDEX idx_dcu_consent_to_personal_data_processing_1 ON dcu_consent_to_personal_data_processing (customer_person_id)
;

CREATE INDEX idx_dcu_consent_to_personal_data_processing_2 ON dcu_consent_to_personal_data_processing (consent_changed_by)
;

-- Add keys for table dcu_consent_to_personal_data_processing

ALTER TABLE dcu_consent_to_personal_data_processing ADD CONSTRAINT pk_dcu_consent_to_personal_data_processing PRIMARY KEY (consent_to_personal_data_processing_id)
;

-- Create triggers for table dcu_consent_to_personal_data_processing

CREATE TRIGGER ti_dcu_consent_to_personal_data_processing
  BEFORE INSERT
  ON dcu_consent_to_personal_data_processing
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_consent_to_personal_data_processing
  BEFORE UPDATE
  ON dcu_consent_to_personal_data_processing
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dco_contact_category

CREATE TABLE dco_contact_category(
 contact_category_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 contact_category_code Character varying(30) NOT NULL,
 contact_category_name Character varying(50) NOT NULL,
 is_dealer_category Boolean NOT NULL,
 is_customer_category Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dco_contact_category

CREATE INDEX idx_dco_contact_category_1 ON dco_contact_category (mandant_id)
;

-- Add keys for table dco_contact_category

ALTER TABLE dco_contact_category ADD CONSTRAINT pk_dco_contact_category PRIMARY KEY (contact_category_id)
;

ALTER TABLE dco_contact_category ADD CONSTRAINT ak_dco_contact_category_1 UNIQUE (mandant_id,contact_category_code)
;

-- Create triggers for table dco_contact_category

CREATE TRIGGER ti_dco_contact_category
  BEFORE INSERT
  ON dco_contact_category
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dco_contact_category
  BEFORE UPDATE
  ON dco_contact_category
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dsy_dealer_document

CREATE TABLE dsy_dealer_document(
 dealer_document_id Integer NOT NULL,
 dealer_id Integer NOT NULL,
 document_id Integer,
 keyword Character varying(100) NOT NULL,
 description Text,
 sort_order Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_dealer_document

CREATE INDEX idx_dsy_dealer_document_1 ON dsy_dealer_document (dealer_id)
;

CREATE INDEX idx_dsy_dealer_document_2 ON dsy_dealer_document (document_id)
;

-- Add keys for table dsy_dealer_document

ALTER TABLE dsy_dealer_document ADD CONSTRAINT pk_dsy_dealer_document PRIMARY KEY (dealer_document_id)
;

ALTER TABLE dsy_dealer_document ADD CONSTRAINT ak_dsy_dealer_document_1 UNIQUE (dealer_id,sort_order)
;

-- Create triggers for table dsy_dealer_document

CREATE TRIGGER ti_dsy_dealer_document
  BEFORE INSERT
  ON dsy_dealer_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_dealer_document
  BEFORE UPDATE
  ON dsy_dealer_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_mandant_group

CREATE TABLE dcu_customer_mandant_group(
 customer_mandant_group_id Integer NOT NULL,
 peugeot_customer_id Integer NOT NULL,
 citroen_customer_id Integer NOT NULL,
 ds_customer_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_mandant_group

CREATE UNIQUE INDEX uidx_dcu_customer_mandant_group_1 ON dcu_customer_mandant_group (peugeot_customer_id)
;

CREATE UNIQUE INDEX uidx_dcu_customer_mandant_group_2 ON dcu_customer_mandant_group (citroen_customer_id)
;

CREATE UNIQUE INDEX uidx_dcu_customer_mandant_group_3 ON dcu_customer_mandant_group (ds_customer_id)
;

-- Add keys for table dcu_customer_mandant_group

ALTER TABLE dcu_customer_mandant_group ADD CONSTRAINT pk_dcu_customer_mandant_group PRIMARY KEY (customer_mandant_group_id)
;

-- Create triggers for table dcu_customer_mandant_group

CREATE TRIGGER ti_dcu_customer_mandant_group
  BEFORE INSERT
  ON dcu_customer_mandant_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_mandant_group
  BEFORE UPDATE
  ON dcu_customer_mandant_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_customer_classification

CREATE TABLE lcu_customer_classification(
 customer_classification_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 customer_classification_code Character varying(30) NOT NULL,
 customer_classification_name Character varying(50) NOT NULL,
 customer_care_type Character(1) NOT NULL
        CONSTRAINT customer_care_type_check CHECK (customer_care_type in ('D', 'K')),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_customer_classification

CREATE INDEX idx_lcu_customer_classification_1 ON lcu_customer_classification (mandant_id)
;

-- Add keys for table lcu_customer_classification

ALTER TABLE lcu_customer_classification ADD CONSTRAINT pk_lcu_customer_classification PRIMARY KEY (customer_classification_id)
;

ALTER TABLE lcu_customer_classification ADD CONSTRAINT ak_lcu_customer_classification_1 UNIQUE (mandant_id,customer_classification_code)
;

-- Create triggers for table lcu_customer_classification

CREATE TRIGGER ti_lcu_customer_classification
  BEFORE INSERT
  ON lcu_customer_classification
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_classification
  BEFORE UPDATE
  ON lcu_customer_classification
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dco_contact_mandant_group

CREATE TABLE dco_contact_mandant_group(
 contact_mandant_group_id Integer NOT NULL,
 peugeot_contact_id Integer NOT NULL,
 citroen_contact_id Integer NOT NULL,
 ds_contact_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dco_contact_mandant_group

CREATE UNIQUE INDEX uidx_dco_contact_mandant_group_1 ON dco_contact_mandant_group (peugeot_contact_id)
;

CREATE UNIQUE INDEX uidx_dco_contact_mandant_group_2 ON dco_contact_mandant_group (citroen_contact_id)
;

CREATE UNIQUE INDEX uidx_dco_contact_mandant_group_3 ON dco_contact_mandant_group (ds_contact_id)
;

-- Add keys for table dco_contact_mandant_group

ALTER TABLE dco_contact_mandant_group ADD CONSTRAINT pk_dco_contact_mandant_group PRIMARY KEY (contact_mandant_group_id)
;

-- Create triggers for table dco_contact_mandant_group

CREATE TRIGGER ti_dco_contact_mandant_group
  BEFORE INSERT
  ON dco_contact_mandant_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dco_contact_mandant_group
  BEFORE UPDATE
  ON dco_contact_mandant_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_contract

CREATE TABLE dcu_contract(
 contract_id Integer NOT NULL,
 last_contract_history_id Integer,
 customer_id Integer NOT NULL,
 dealer_id Integer NOT NULL,
 follow_up_contract_id Integer,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 certificate_subsidiaries Boolean NOT NULL,
 certificate_employee Boolean NOT NULL,
 appendix_a Boolean NOT NULL,
 comment Text,
 internal_comment Text,
 advertising_subsidy Boolean NOT NULL,
 dealer_number_for_customer Character varying(10),
 advertising_subsidy_type Character(1)
        CONSTRAINT advertising_subsidy_type_check CHECK (advertising_subsidy_type in ('P', 'E')),
 global_advertising_subsidy Numeric(10,2),
 max_employee_certificates Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_contract_1 CHECK (((advertising_subsidy = true) and (dealer_number_for_customer is not null) and
(advertising_subsidy_type is not null)) or
((advertising_subsidy = false) and (dealer_number_for_customer is null) and
(advertising_subsidy_type is null) and (global_advertising_subsidy is null)))
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_contract

CREATE INDEX idx_dcu_contract_1 ON dcu_contract (customer_id)
;

CREATE INDEX idx_dcu_contract_2 ON dcu_contract (dealer_id)
;

CREATE INDEX idx_dcu_contract_3 ON dcu_contract (last_contract_history_id)
;

CREATE INDEX idx_dcu_contract_4 ON dcu_contract (follow_up_contract_id)
;

-- Add keys for table dcu_contract

ALTER TABLE dcu_contract ADD CONSTRAINT pk_dcu_contract PRIMARY KEY (contract_id)
;

-- Create triggers for table dcu_contract

CREATE TRIGGER ti_dcu_contract
  BEFORE INSERT
  ON dcu_contract
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_contract
  BEFORE UPDATE
  ON dcu_contract
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_contract_type

CREATE TABLE lcu_contract_type(
 contract_type_id Integer NOT NULL,
 contract_type_group_id Integer NOT NULL,
 contract_type_code Character varying(30) NOT NULL,
 contract_type_name Character varying(50) NOT NULL,
 contract_usage_type Character varying(10) NOT NULL,
 contract_bonus_type Character(1) NOT NULL
        CONSTRAINT contract_bonus_type_check CHECK (contract_bonus_type in ('D', 'C')),
 for_mandant_customer Boolean NOT NULL,
 for_non_mandant_customer Boolean NOT NULL,
 action_code_supported Boolean NOT NULL,
 action_bonus_supported Boolean NOT NULL,
 active Boolean NOT NULL,
 is_not_used_car_models_allowed_per_default Boolean NOT NULL,
 is_car_count_required_per_default Boolean NOT NULL,
 is_default_discount_recommended_per_default Boolean NOT NULL,
 is_same_dealer_number_for_customer_supported Boolean NOT NULL,
 is_same_contract_conditions_for_contract_supported Boolean NOT NULL,
 new_customer_contract_minimal_customer_total_vehicle_count Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_contract_type

CREATE INDEX idx_lcu_contract_type_1 ON lcu_contract_type (contract_type_group_id)
;

-- Add keys for table lcu_contract_type

ALTER TABLE lcu_contract_type ADD CONSTRAINT pk_lcu_contract_type PRIMARY KEY (contract_type_id)
;

ALTER TABLE lcu_contract_type ADD CONSTRAINT ak_lcu_contract_type_1 UNIQUE (contract_type_group_id,contract_type_code)
;

-- Create triggers for table lcu_contract_type

CREATE TRIGGER ti_lcu_contract_type
  BEFORE INSERT
  ON lcu_contract_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_contract_type
  BEFORE UPDATE
  ON lcu_contract_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_contract_type_group

CREATE TABLE lcu_contract_type_group(
 contract_type_group_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 contract_type_group_code Character varying(30) NOT NULL,
 contract_type_group_name Character varying(50) NOT NULL,
 visible Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_contract_type_group

CREATE INDEX idx_lcu_contract_type_group_1 ON lcu_contract_type_group (mandant_id)
;

-- Add keys for table lcu_contract_type_group

ALTER TABLE lcu_contract_type_group ADD CONSTRAINT pk_lcu_contract_type_group PRIMARY KEY (contract_type_group_id)
;

ALTER TABLE lcu_contract_type_group ADD CONSTRAINT ak_lcu_contract_type_group_1 UNIQUE (mandant_id,contract_type_group_code)
;

-- Create triggers for table lcu_contract_type_group

CREATE TRIGGER ti_lcu_contract_type_group
  BEFORE INSERT
  ON lcu_contract_type_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_contract_type_group
  BEFORE UPDATE
  ON lcu_contract_type_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_contract_history

CREATE TABLE dcu_contract_history(
 contract_history_id Integer NOT NULL,
 contract_id Integer NOT NULL,
 contract_type_id Integer NOT NULL,
 contract_usage_type Character varying(10) NOT NULL,
 contract_state Character(1) NOT NULL
        CONSTRAINT customer_contract_state_check CHECK (contract_state in ('P', 'R', 'B', 'K', 'U', 'L', 'A', 'E', 'F', 'C')),
 contract_state_changed_by Integer NOT NULL,
 contract_state_changed_at Timestamp(3) NOT NULL,
 responsible_user_role_def_id Integer,
 new_contract_not_required Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_contract_history

CREATE INDEX idx_dcu_contract_history_1 ON dcu_contract_history (contract_id)
;

CREATE INDEX idx_dcu_contract_history_2 ON dcu_contract_history (contract_type_id)
;

CREATE INDEX idx_dcu_contract_history_3 ON dcu_contract_history (responsible_user_role_def_id)
;

CREATE INDEX idx_dcu_contract_history_4 ON dcu_contract_history (contract_state_changed_by)
;

-- Add keys for table dcu_contract_history

ALTER TABLE dcu_contract_history ADD CONSTRAINT pk_dcu_contract_history PRIMARY KEY (contract_history_id)
;

-- Create triggers for table dcu_contract_history

CREATE TRIGGER ti_dcu_contract_history
  BEFORE INSERT
  ON dcu_contract_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_contract_history
  BEFORE UPDATE
  ON dcu_contract_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_customer_branch

CREATE TABLE lcu_customer_branch(
 customer_branch_id Integer NOT NULL,
 customer_branch_group_id Integer NOT NULL,
 customer_branch_code Character varying(30) NOT NULL,
 customer_branch_name Character varying(50) NOT NULL,
 active Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_customer_branch

CREATE INDEX idx_lcu_customer_branch_1 ON lcu_customer_branch (customer_branch_group_id)
;

-- Add keys for table lcu_customer_branch

ALTER TABLE lcu_customer_branch ADD CONSTRAINT pk_lcu_customer_branch PRIMARY KEY (customer_branch_id)
;

ALTER TABLE lcu_customer_branch ADD CONSTRAINT ak_lcu_customer_branch_1 UNIQUE (customer_branch_group_id,customer_branch_code)
;

-- Create triggers for table lcu_customer_branch

CREATE TRIGGER ti_lcu_customer_branch
  BEFORE INSERT
  ON lcu_customer_branch
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_branch
  BEFORE UPDATE
  ON lcu_customer_branch
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_customer_branch_group

CREATE TABLE lcu_customer_branch_group(
 customer_branch_group_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 customer_branch_group_code Character varying(30) NOT NULL,
 customer_branch_group_name Character varying(50) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_customer_branch_group

CREATE INDEX idx_lcu_customer_branch_group_1 ON lcu_customer_branch_group (mandant_id)
;

-- Add keys for table lcu_customer_branch_group

ALTER TABLE lcu_customer_branch_group ADD CONSTRAINT pk_lcu_customer_branch_group PRIMARY KEY (customer_branch_group_id)
;

ALTER TABLE lcu_customer_branch_group ADD CONSTRAINT ak_lcu_customer_branch_group_1 UNIQUE (mandant_id,customer_branch_group_code)
;

-- Create triggers for table lcu_customer_branch_group

CREATE TRIGGER ti_lcu_customer_branch_group
  BEFORE INSERT
  ON lcu_customer_branch_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_customer_branch_group
  BEFORE UPDATE
  ON lcu_customer_branch_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_financing_type

CREATE TABLE lsy_financing_type(
 financing_type_id Integer NOT NULL,
 financing_type_code Character varying(30) NOT NULL,
 financing_type_name Character varying(50) NOT NULL,
 is_financing_provider_necessary Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Add keys for table lsy_financing_type

ALTER TABLE lsy_financing_type ADD CONSTRAINT pk_lsy_financing_type PRIMARY KEY (financing_type_id)
;

ALTER TABLE lsy_financing_type ADD CONSTRAINT ak_lsy_financing_type_1 UNIQUE (financing_type_code)
;

-- Create triggers for table lsy_financing_type

CREATE TRIGGER ti_lsy_financing_type
  BEFORE INSERT
  ON lsy_financing_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_financing_type
  BEFORE UPDATE
  ON lsy_financing_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_financing_provider

CREATE TABLE lsy_financing_provider(
 financing_provider_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 financing_provider_name Character varying(100) NOT NULL,
 financing_provider_context Character(1) NOT NULL
        CONSTRAINT financing_provider_context_check CHECK (financing_provider_context in ('C', 'A')),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lsy_financing_provider

CREATE INDEX idx_lsy_financing_provider_1 ON lsy_financing_provider (mandant_id)
;

-- Add keys for table lsy_financing_provider

ALTER TABLE lsy_financing_provider ADD CONSTRAINT pk_lsy_financing_provider PRIMARY KEY (financing_provider_id)
;

ALTER TABLE lsy_financing_provider ADD CONSTRAINT ak_lsy_financing_provider_1 UNIQUE (mandant_id,financing_provider_context,financing_provider_name)
;

-- Create triggers for table lsy_financing_provider

CREATE TRIGGER ti_lsy_financing_provider
  BEFORE INSERT
  ON lsy_financing_provider
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_financing_provider
  BEFORE UPDATE
  ON lsy_financing_provider
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lca_vehicle_segment

CREATE TABLE lca_vehicle_segment(
 vehicle_segment_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 vehicle_segment_code Character varying(30) NOT NULL,
 vehicle_segment_name Character varying(50) NOT NULL,
 vehicle_segment_description Character varying(100),
 active Boolean NOT NULL,
 is_estimated_total Boolean NOT NULL,
 sort_order Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lca_vehicle_segment

CREATE INDEX idx_lca_vehicle_segment_1 ON lca_vehicle_segment (mandant_id)
;

-- Add keys for table lca_vehicle_segment

ALTER TABLE lca_vehicle_segment ADD CONSTRAINT pk_lca_vehicle_segment PRIMARY KEY (vehicle_segment_id)
;

ALTER TABLE lca_vehicle_segment ADD CONSTRAINT ak_lca_vehicle_segment_1 UNIQUE (mandant_id,vehicle_segment_code)
;

ALTER TABLE lca_vehicle_segment ADD CONSTRAINT ak_lca_vehicle_segment_2 UNIQUE (mandant_id,sort_order)
;

-- Create triggers for table lca_vehicle_segment

CREATE TRIGGER ti_lca_vehicle_segment
  BEFORE INSERT
  ON lca_vehicle_segment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_vehicle_segment
  BEFORE UPDATE
  ON lca_vehicle_segment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_vehicle_segment

CREATE TABLE dcu_customer_vehicle_segment(
 customer_vehicle_segment_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 vehicle_segment_id Integer NOT NULL,
 total_vehicle_count Integer,
 mandant_vehicle_count Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_vehicle_segment

CREATE INDEX idx_dcu_customer_vehicle_segment_1 ON dcu_customer_vehicle_segment (customer_id)
;

CREATE INDEX idx_dcu_customer_vehicle_segment_2 ON dcu_customer_vehicle_segment (vehicle_segment_id)
;

-- Add keys for table dcu_customer_vehicle_segment

ALTER TABLE dcu_customer_vehicle_segment ADD CONSTRAINT pk_dcu_customer_vehicle_segment PRIMARY KEY (customer_vehicle_segment_id)
;

ALTER TABLE dcu_customer_vehicle_segment ADD CONSTRAINT ak_dcu_customer_vehicle_segment_1 UNIQUE (customer_id,vehicle_segment_id)
;

-- Create triggers for table dcu_customer_vehicle_segment

CREATE TRIGGER ti_dcu_customer_vehicle_segment
  BEFORE INSERT
  ON dcu_customer_vehicle_segment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_vehicle_segment
  BEFORE UPDATE
  ON dcu_customer_vehicle_segment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dco_contact_person

CREATE TABLE dco_contact_person(
 contact_person_id Integer NOT NULL,
 salutation_id Integer,
 first_name Character varying(30) NOT NULL,
 last_name Character varying(50) NOT NULL,
 phone Character varying(20),
 email Character varying(100),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dco_contact_person

CREATE INDEX idx_dco_contact_person_1 ON dco_contact_person (salutation_id)
;

-- Add keys for table dco_contact_person

ALTER TABLE dco_contact_person ADD CONSTRAINT pk_dco_contact_person PRIMARY KEY (contact_person_id)
;

-- Create triggers for table dco_contact_person

CREATE TRIGGER ti_dco_contact_person
  BEFORE INSERT
  ON dco_contact_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dco_contact_person
  BEFORE UPDATE
  ON dco_contact_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table esy_sso_user

CREATE TABLE esy_sso_user(
 sso_user_id Integer NOT NULL,
 user_ident Character varying(30) NOT NULL,
 mandant_id Integer NOT NULL,
 user_id Integer,
 first_name Character varying(30) NOT NULL,
 last_name Character varying(50) NOT NULL,
 rrdi_number Character varying(10) NOT NULL,
 active Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table esy_sso_user

CREATE INDEX idx_esy_sso_user_1 ON esy_sso_user (mandant_id)
;

CREATE INDEX idx_esy_sso_user_2 ON esy_sso_user (user_id)
;

-- Add keys for table esy_sso_user

ALTER TABLE esy_sso_user ADD CONSTRAINT pk_esy_sso_user PRIMARY KEY (sso_user_id)
;

ALTER TABLE esy_sso_user ADD CONSTRAINT ak_esy_sso_user_1 UNIQUE (user_ident,mandant_id)
;

-- Create triggers for table esy_sso_user

CREATE TRIGGER ti_esy_sso_user
  BEFORE INSERT
  ON esy_sso_user
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_sso_user
  BEFORE UPDATE
  ON esy_sso_user
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lca_car_model

CREATE TABLE lca_car_model(
 car_model_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 car_model_code Character varying(30) NOT NULL,
 car_model_name Character varying(100) NOT NULL,
 car_model_description Text,
 car_model_type Character(1) NOT NULL
        CONSTRAINT car_model_type_check CHECK (car_model_type in ('I', 'M', 'B', 'C')),
 lcdv_code Character varying(16),
 full_lcdv_code Character varying(16),
 active Boolean NOT NULL,
 state Character(1)
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 is_significant Boolean,
 is_specific_car_model Boolean NOT NULL,
 is_update_enabled Boolean NOT NULL,
 created_by Integer,
 created_at Timestamp(3),
 changed_by Integer,
 changed_at Timestamp(3),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_lca_car_model_1 CHECK ((is_specific_car_model = false and lcdv_code is null and full_lcdv_code is null and state is null and is_significant is null) or
(is_specific_car_model = true and lcdv_code is not null and full_lcdv_code is not null and state is not null and is_significant is not null))
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lca_car_model

CREATE INDEX idx_lca_car_model_1 ON lca_car_model (mandant_id)
;

CREATE INDEX idx_lca_car_model_2 ON lca_car_model (created_by)
;

CREATE INDEX idx_lca_car_model_3 ON lca_car_model (changed_by)
;

-- Add keys for table lca_car_model

ALTER TABLE lca_car_model ADD CONSTRAINT pk_lca_car_model PRIMARY KEY (car_model_id)
;

ALTER TABLE lca_car_model ADD CONSTRAINT ak_lca_car_model_1 UNIQUE (mandant_id,year,car_model_code)
;

-- Create triggers for table lca_car_model

CREATE TRIGGER ti_lca_car_model
  BEFORE INSERT
  ON lca_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_model
  BEFORE UPDATE
  ON lca_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_contract_condition

CREATE TABLE lcu_contract_condition(
 contract_condition_id Integer NOT NULL,
 contract_type_id Integer NOT NULL,
 car_model_set_id Integer,
 document_id Integer,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 is_not_used_car_models_allowed Boolean NOT NULL,
 is_car_count_required Boolean NOT NULL,
 is_default_bonus_shown Boolean NOT NULL,
 is_default_discount_recommended Boolean NOT NULL,
 recommended_maximal_car_count Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_contract_condition

CREATE INDEX idx_lcu_contract_condition_1 ON lcu_contract_condition (contract_type_id)
;

CREATE INDEX idx_lcu_contract_condition_2 ON lcu_contract_condition (car_model_set_id)
;

CREATE INDEX idx_lcu_contract_condition_3 ON lcu_contract_condition (document_id)
;

-- Add keys for table lcu_contract_condition

ALTER TABLE lcu_contract_condition ADD CONSTRAINT pk_lcu_contract_condition PRIMARY KEY (contract_condition_id)
;

ALTER TABLE lcu_contract_condition ADD CONSTRAINT ak_lcu_contract_condition_1 UNIQUE (contract_type_id,valid_since)
;

ALTER TABLE lcu_contract_condition ADD CONSTRAINT ak_lcu_contract_condition_2 UNIQUE (contract_type_id,valid_until)
;

-- Create triggers for table lcu_contract_condition

CREATE TRIGGER ti_lcu_contract_condition
  BEFORE INSERT
  ON lcu_contract_condition
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_contract_condition
  BEFORE UPDATE
  ON lcu_contract_condition
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_contract_condition_car_model

CREATE TABLE lcu_contract_condition_car_model(
 contract_condition_car_model_id Integer NOT NULL,
 contract_condition_id Integer NOT NULL,
 car_model_id Integer NOT NULL,
 contract_period_id Integer,
 active Boolean NOT NULL,
 action_code Character varying(30),
 sort_order Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

COMMENT ON TABLE lcu_contract_condition_car_model IS 'contract_period_id is part of the AK1'
;

-- Create indexes for table lcu_contract_condition_car_model

CREATE INDEX idx_lcu_contract_condition_car_model_1 ON lcu_contract_condition_car_model (contract_condition_id)
;

CREATE INDEX idx_lcu_contract_condition_car_model_2 ON lcu_contract_condition_car_model (car_model_id)
;

CREATE INDEX rel_lcu_contract_condition_car_model_3 ON lcu_contract_condition_car_model (contract_period_id)
;

-- Add keys for table lcu_contract_condition_car_model

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT pk_lcu_contract_condition_car_model PRIMARY KEY (contract_condition_car_model_id)
;

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT ak_lcu_contract_condition_car_model_1 UNIQUE (contract_condition_id,car_model_id)
;

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT ak_lcu_contract_condition_car_model_2 UNIQUE (contract_condition_id,sort_order)
;

-- Create triggers for table lcu_contract_condition_car_model

CREATE TRIGGER ti_lcu_contract_condition_car_model
  BEFORE INSERT
  ON lcu_contract_condition_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_contract_condition_car_model
  BEFORE UPDATE
  ON lcu_contract_condition_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_contract_condition_car_model_bonus

CREATE TABLE lcu_contract_condition_car_model_bonus(
 contract_condition_car_model_bonus_id Integer NOT NULL,
 contract_condition_car_model_id Integer NOT NULL,
 dependent_value_from Numeric(4,2) NOT NULL,
 dependent_value_to Numeric(4,2) NOT NULL,
 bonus Numeric(4,2) NOT NULL,
 action_bonus Numeric(4,2),
 is_default Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_lcu_contract_condition_car_model_bonus_1 CHECK ((dependent_value_to >= dependent_value_from) )
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_contract_condition_car_model_bonus

CREATE INDEX idx_lcu_contract_condition_car_model_bonus_1 ON lcu_contract_condition_car_model_bonus (contract_condition_car_model_id)
;

-- Add keys for table lcu_contract_condition_car_model_bonus

ALTER TABLE lcu_contract_condition_car_model_bonus ADD CONSTRAINT pk_lcu_contract_condition_car_model_bonus PRIMARY KEY (contract_condition_car_model_bonus_id)
;

ALTER TABLE lcu_contract_condition_car_model_bonus ADD CONSTRAINT ak_lcu_contract_condition_car_model_bonus_1 UNIQUE (contract_condition_car_model_id,dependent_value_from)
;

ALTER TABLE lcu_contract_condition_car_model_bonus ADD CONSTRAINT ak_lcu_contract_condition_car_model_bonus_2 UNIQUE (contract_condition_car_model_id,dependent_value_to)
;

-- Create triggers for table lcu_contract_condition_car_model_bonus

CREATE TRIGGER ti_lcu_contract_condition_car_model_bonus
  BEFORE INSERT
  ON lcu_contract_condition_car_model_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_contract_condition_car_model_bonus
  BEFORE UPDATE
  ON lcu_contract_condition_car_model_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_contract_period

CREATE TABLE dcu_contract_period(
 contract_period_id Integer NOT NULL,
 contract_id Integer NOT NULL,
 contract_condition_id Integer NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_contract_period

CREATE INDEX idx_dcu_contract_period_1 ON dcu_contract_period (contract_id)
;

CREATE INDEX idx_dcu_contract_period_2 ON dcu_contract_period (contract_condition_id)
;

-- Add keys for table dcu_contract_period

ALTER TABLE dcu_contract_period ADD CONSTRAINT pk_dcu_contract_period PRIMARY KEY (contract_period_id)
;

ALTER TABLE dcu_contract_period ADD CONSTRAINT ak_dcu_contract_period_1 UNIQUE (contract_id,contract_condition_id,valid_since)
;

ALTER TABLE dcu_contract_period ADD CONSTRAINT ak_dcu_contract_period_2 UNIQUE (contract_id,contract_condition_id,valid_until)
;

-- Create triggers for table dcu_contract_period

CREATE TRIGGER ti_dcu_contract_period
  BEFORE INSERT
  ON dcu_contract_period
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_contract_period
  BEFORE UPDATE
  ON dcu_contract_period
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_contract_car_model_bonus

CREATE TABLE dcu_contract_car_model_bonus(
 contract_car_model_bonus_id Integer NOT NULL,
 contract_period_id Integer NOT NULL,
 contract_condition_car_model_id Integer NOT NULL,
 car_count Integer,
 discount Numeric(4,2),
 bonus Numeric(4,2),
 volume_bonus Numeric(4,2),
 action_bonus Numeric(4,2),
 advertising_subsidy Numeric(10,2),
 car_model_comment Text,
 bonus_comment Text,
 action_code Character varying(30),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_contract_car_model_bonus

CREATE INDEX idx_dcu_contract_car_model_bonus_1 ON dcu_contract_car_model_bonus (contract_period_id)
;

CREATE INDEX idx_dcu_contract_car_model_bonus_2 ON dcu_contract_car_model_bonus (contract_condition_car_model_id)
;

-- Add keys for table dcu_contract_car_model_bonus

ALTER TABLE dcu_contract_car_model_bonus ADD CONSTRAINT pk_dcu_contract_car_model_bonus PRIMARY KEY (contract_car_model_bonus_id)
;

ALTER TABLE dcu_contract_car_model_bonus ADD CONSTRAINT ak_dcu_contract_car_model_bonus_1 UNIQUE (contract_period_id,contract_condition_car_model_id)
;

-- Create triggers for table dcu_contract_car_model_bonus

CREATE TRIGGER ti_dcu_contract_car_model_bonus
  BEFORE INSERT
  ON dcu_contract_car_model_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_contract_car_model_bonus
  BEFORE UPDATE
  ON dcu_contract_car_model_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_dealer_access

CREATE TABLE dcu_customer_dealer_access(
 customer_dealer_access_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 dealer_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_dealer_access

CREATE INDEX idx_dcu_customer_dealer_access_1 ON dcu_customer_dealer_access (customer_id)
;

CREATE INDEX idx_dcu_customer_dealer_access_2 ON dcu_customer_dealer_access (dealer_id)
;

-- Add keys for table dcu_customer_dealer_access

ALTER TABLE dcu_customer_dealer_access ADD CONSTRAINT pk_dcu_customer_dealer_access PRIMARY KEY (customer_dealer_access_id)
;

ALTER TABLE dcu_customer_dealer_access ADD CONSTRAINT ak_dcu_customer_dealer_access_1 UNIQUE (customer_id,dealer_id)
;

-- Create triggers for table dcu_customer_dealer_access

CREATE TRIGGER ti_dcu_customer_dealer_access
  BEFORE INSERT
  ON dcu_customer_dealer_access
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_dealer_access
  BEFORE UPDATE
  ON dcu_customer_dealer_access
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_contract_type_user_role

CREATE TABLE lcu_contract_type_user_role(
 contract_type_user_role_id Integer NOT NULL,
 contract_type_id Integer NOT NULL,
 user_role_def_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_contract_type_user_role

CREATE INDEX idx_lcu_contract_type_user_role_1 ON lcu_contract_type_user_role (contract_type_id)
;

CREATE INDEX idx_lcu_contract_type_user_role_2 ON lcu_contract_type_user_role (user_role_def_id)
;

-- Add keys for table lcu_contract_type_user_role

ALTER TABLE lcu_contract_type_user_role ADD CONSTRAINT pk_lcu_contract_type_user_role PRIMARY KEY (contract_type_user_role_id)
;

ALTER TABLE lcu_contract_type_user_role ADD CONSTRAINT ak_lcu_contract_type_user_role_1 UNIQUE (contract_type_id,user_role_def_id)
;

-- Create triggers for table lcu_contract_type_user_role

CREATE TRIGGER ti_lcu_contract_type_user_role
  BEFORE INSERT
  ON lcu_contract_type_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_contract_type_user_role
  BEFORE UPDATE
  ON lcu_contract_type_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_business_number_sequence

CREATE TABLE dcu_customer_business_number_sequence(
 customer_business_number_sequence_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 next_customer_business_number Character varying(10) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_business_number_sequence

CREATE UNIQUE INDEX uidx_dcu_customer_business_number_sequence_1 ON dcu_customer_business_number_sequence (mandant_id)
;

-- Add keys for table dcu_customer_business_number_sequence

ALTER TABLE dcu_customer_business_number_sequence ADD CONSTRAINT pk_customer_business_number_sequence PRIMARY KEY (customer_business_number_sequence_id)
;

-- Create triggers for table dcu_customer_business_number_sequence

CREATE TRIGGER ti_dcu_customer_business_number_sequence
  BEFORE INSERT
  ON dcu_customer_business_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_business_number_sequence
  BEFORE UPDATE
  ON dcu_customer_business_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car

CREATE TABLE eca_external_car(
 external_car_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 order_number Character varying(6) NOT NULL,
 order_date Timestamp(3),
 production_order_number Character varying(10),
 sales_contract_number Character varying(30),
 sales_contract_date Timestamp(3),
 registration_date Timestamp(3),
 vin Character varying(17),
 car_line_code Character varying(30),
 car_line_name Character varying(50),
 car_body_code Character varying(30),
 car_design_code Character varying(30),
 car_engine_type Character varying(30),
 car_gear_type Character varying(30),
 car_country_code Character varying(30),
 car_customer_segment Character varying(30),
 car_model_year Character varying(30),
 car_model_year_version Character varying(30),
 car_model_version Character varying(30),
 car_external_equipment Character varying(30),
 car_external_equipment_name Character varying(50),
 car_external_colour_code Character varying(30),
 car_external_colour_name Character varying(50),
 car_internal_equipment Character varying(30),
 car_internal_equipment_name Character varying(50),
 car_internal_colour_code Character varying(30),
 car_internal_colour_name Character varying(50),
 car_licence_plate Character varying(30),
 customer_contract_usage_type Character varying(10),
 customer_care_type Integer,
 customer_salutation_type Integer,
 customer_name_1 Character varying(100),
 customer_name_2 Character varying(100),
 street_and_number Character varying(50),
 street_and_number_2 Character varying(50),
 city Character varying(50),
 zip Character varying(10),
 region Character varying(50),
 country Character varying(50),
 phone Character varying(20),
 birthday Date,
 dealer_number Character varying(10),
 dealer_subsidiary_number Character varying(10),
 ignore_dealer Boolean NOT NULL,
 salesman_number Character varying(30),
 export_date Timestamp(3),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car

CREATE INDEX idx_eca_external_car_1 ON eca_external_car (mandant_id)
;

CREATE UNIQUE INDEX uidx_eca_external_car_1 ON eca_external_car (mandant_id,vin)
WHERE vin is not null
;

CREATE UNIQUE INDEX uidx_eca_external_car_2 ON eca_external_car (mandant_id,production_order_number)
WHERE production_order_number is not null
;

CREATE UNIQUE INDEX uidx_eca_external_car_3 ON eca_external_car (mandant_id,sales_contract_number)
WHERE sales_contract_number is not null
;

-- Add keys for table eca_external_car

ALTER TABLE eca_external_car ADD CONSTRAINT pk_eca_external_car PRIMARY KEY (external_car_id)
;

ALTER TABLE eca_external_car ADD CONSTRAINT ak_eca_external_car_1 UNIQUE (mandant_id,order_number)
;

-- Create triggers for table eca_external_car

CREATE TRIGGER ti_eca_external_car
  BEFORE INSERT
  ON eca_external_car
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car
  BEFORE UPDATE
  ON eca_external_car
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_region

CREATE TABLE lsy_region(
 region_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 region_code Character varying(30) NOT NULL,
 region_name Character varying(50) NOT NULL,
 is_dealer_region Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lsy_region

CREATE INDEX idx_lsy_region_1 ON lsy_region (mandant_id)
;

-- Add keys for table lsy_region

ALTER TABLE lsy_region ADD CONSTRAINT pk_lsy_region PRIMARY KEY (region_id)
;

ALTER TABLE lsy_region ADD CONSTRAINT ak_lsy_region_1 UNIQUE (mandant_id,region_code)
;

-- Create triggers for table lsy_region

CREATE TRIGGER ti_lsy_region
  BEFORE INSERT
  ON lsy_region
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_region
  BEFORE UPDATE
  ON lsy_region
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dsy_region_sales_target

CREATE TABLE dsy_region_sales_target(
 region_sales_target_id Integer NOT NULL,
 region_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 month Integer NOT NULL
        CONSTRAINT month_check CHECK ((month >= 1 and month <= 12)),
 sales_target Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_region_sales_target

CREATE INDEX idx_dsy_region_sales_target_1 ON dsy_region_sales_target (region_id)
;

-- Add keys for table dsy_region_sales_target

ALTER TABLE dsy_region_sales_target ADD CONSTRAINT pk_dsy_region_sales_target PRIMARY KEY (region_sales_target_id)
;

ALTER TABLE dsy_region_sales_target ADD CONSTRAINT ak_dsy_region_sales_target_1 UNIQUE (region_id,year,month)
;

-- Create triggers for table dsy_region_sales_target

CREATE TRIGGER ti_dsy_region_sales_target
  BEFORE INSERT
  ON dsy_region_sales_target
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_region_sales_target
  BEFORE UPDATE
  ON dsy_region_sales_target
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_external_system

CREATE TABLE lsy_external_system(
 external_system_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 external_system_code Character varying(30) NOT NULL,
 external_system_name Character varying(50) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lsy_external_system

CREATE INDEX idx_lsy_external_system_1 ON lsy_external_system (mandant_id)
;

-- Add keys for table lsy_external_system

ALTER TABLE lsy_external_system ADD CONSTRAINT pk_lsy_external_system PRIMARY KEY (external_system_id)
;

ALTER TABLE lsy_external_system ADD CONSTRAINT ak_lsy_external_system_1 UNIQUE (mandant_id,external_system_code)
;

-- Create triggers for table lsy_external_system

CREATE TRIGGER ti_lsy_external_system
  BEFORE INSERT
  ON lsy_external_system
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_external_system
  BEFORE UPDATE
  ON lsy_external_system
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table ecu_external_customer_person

CREATE TABLE ecu_external_customer_person(
 external_customer_person_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 customer_person_id Integer NOT NULL,
 external_customer_person_ident Character varying(30) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table ecu_external_customer_person

CREATE INDEX idx_ecu_external_customer_person_1 ON ecu_external_customer_person (external_system_id)
;

CREATE INDEX idx_ecu_external_customer_person_2 ON ecu_external_customer_person (customer_person_id)
;

-- Add keys for table ecu_external_customer_person

ALTER TABLE ecu_external_customer_person ADD CONSTRAINT pk_ecu_external_customer_person PRIMARY KEY (external_customer_person_id)
;

ALTER TABLE ecu_external_customer_person ADD CONSTRAINT ak_ecu_external_customer_person_1 UNIQUE (external_system_id,customer_person_id)
;

ALTER TABLE ecu_external_customer_person ADD CONSTRAINT ak_ecu_external_customer_person_2 UNIQUE (external_system_id,external_customer_person_ident)
;

-- Create triggers for table ecu_external_customer_person

CREATE TRIGGER ti_ecu_external_customer_person
  BEFORE INSERT
  ON ecu_external_customer_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ecu_external_customer_person
  BEFORE UPDATE
  ON ecu_external_customer_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table ecu_external_customer

CREATE TABLE ecu_external_customer(
 external_customer_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 external_customer_ident Character varying(30) NOT NULL,
 business_customer_number Character varying(10),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table ecu_external_customer

CREATE INDEX idx_ecu_external_customer_1 ON ecu_external_customer (external_system_id)
;

CREATE INDEX idx_ecu_external_customer_2 ON ecu_external_customer (customer_id)
;

-- Add keys for table ecu_external_customer

ALTER TABLE ecu_external_customer ADD CONSTRAINT pk_ecu_external_customer PRIMARY KEY (external_customer_id)
;

ALTER TABLE ecu_external_customer ADD CONSTRAINT ak_ecu_external_customer_1 UNIQUE (external_system_id,customer_id)
;

ALTER TABLE ecu_external_customer ADD CONSTRAINT ak_ecu_external_customer_2 UNIQUE (external_system_id,external_customer_ident)
;

-- Create triggers for table ecu_external_customer

CREATE TRIGGER ti_ecu_external_customer
  BEFORE INSERT
  ON ecu_external_customer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ecu_external_customer
  BEFORE UPDATE
  ON ecu_external_customer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table esy_external_dealer_person

CREATE TABLE esy_external_dealer_person(
 external_dealer_person_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 dealer_person_id Integer NOT NULL,
 external_dealer_person_ident Character varying(30) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table esy_external_dealer_person

CREATE INDEX idx_esy_external_dealer_person_1 ON esy_external_dealer_person (external_system_id)
;

CREATE INDEX idx_esy_external_dealer_person_2 ON esy_external_dealer_person (dealer_person_id)
;

-- Add keys for table esy_external_dealer_person

ALTER TABLE esy_external_dealer_person ADD CONSTRAINT pk_esy_external_dealer_person PRIMARY KEY (external_dealer_person_id)
;

ALTER TABLE esy_external_dealer_person ADD CONSTRAINT ak_esy_external_dealer_person_1 UNIQUE (external_system_id,dealer_person_id)
;

ALTER TABLE esy_external_dealer_person ADD CONSTRAINT ak_esy_external_dealer_person_2 UNIQUE (external_system_id,external_dealer_person_ident)
;

-- Create triggers for table esy_external_dealer_person

CREATE TRIGGER ti_esy_external_dealer_person
  BEFORE INSERT
  ON esy_external_dealer_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_external_dealer_person
  BEFORE UPDATE
  ON esy_external_dealer_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dca_car_bonus_application

CREATE TABLE dca_car_bonus_application(
 car_bonus_application_id Integer NOT NULL,
 car_bonus_application_number Character varying(10) NOT NULL,
 mandant_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 dealer_id Integer NOT NULL,
 order_number Character varying(6) NOT NULL,
 order_number_index Integer NOT NULL,
 sales_contract_date Timestamp(3) NOT NULL,
 lcdv_code Character varying(16),
 customer_contract_usage_type Character varying(10),
 short_vin Character varying(17),
 external_car_id Integer,
 contract_car_model_bonus_id Integer NOT NULL,
 discount Numeric(4,2) NOT NULL,
 bonus Numeric(4,2) NOT NULL,
 financing_type Character(1) NOT NULL
        CONSTRAINT car_bonus_application_financing_type_check CHECK (financing_type in ('N', 'B', 'F', 'O')),
 bank_product_number Character varying(30),
 original_bank_product_number Character varying(30),
 financing_provider_id Integer,
 employee_certificate_number Character varying(30),
 financing_type_id Integer,
 financing_contract_end_date Timestamp(3),
 buy_back_type Character(1)
        CONSTRAINT buy_back_type_check CHECK (buy_back_type in ('C', 'O')),
 other_buy_back_party Character varying(100),
 car_bonus_application_export_log_id Integer,
 special_bonus_export_log_id Integer,
 advertising_subsidy_export_required Boolean NOT NULL,
 application_state Character(1) NOT NULL
        CONSTRAINT car_bonus_application_state_check CHECK (application_state in ('A', 'I', 'E', 'R', 'F', 'T', 'L', 'P', 'D')),
 application_state_changed_by Integer,
 application_state_changed_at Timestamp(3),
 is_charged_back Boolean NOT NULL,
 deleted Boolean NOT NULL,
 deleted_by Integer,
 deleted_at Timestamp(3),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dca_car_bonus_application_1 CHECK ((deleted = false and order_number_index = 0) or
(deleted = true and order_number_index > 0)),
  CONSTRAINT check_dca_car_bonus_application_2 CHECK ((deleted = true and deleted_by is not null and deleted_at is not null) or
(deleted = false and deleted_by is null and deleted_at is null)),
  CONSTRAINT check_dca_car_bonus_application_3 CHECK ((financing_type = 'N' and bank_product_number is null and original_bank_product_number is null and financing_provider_id is null) or
(financing_type = 'B' and bank_product_number is not null and financing_provider_id is null) or
(financing_type = 'F' and bank_product_number is null and original_bank_product_number is null and financing_provider_id is not null) or
(financing_type = 'O' and bank_product_number is null and original_bank_product_number is null and financing_provider_id is null)
)
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dca_car_bonus_application

CREATE INDEX idx_dca_car_bonus_application_1 ON dca_car_bonus_application (customer_id)
;

CREATE INDEX idx_dca_car_bonus_application_2 ON dca_car_bonus_application (dealer_id)
;

CREATE INDEX idx_dca_car_bonus_application_3 ON dca_car_bonus_application (external_car_id)
;

CREATE INDEX idx_dca_car_bonus_application_4 ON dca_car_bonus_application (contract_car_model_bonus_id)
;

CREATE INDEX idx_dca_car_bonus_application_5 ON dca_car_bonus_application (financing_type_id)
;

CREATE INDEX idx_dca_car_bonus_application_7 ON dca_car_bonus_application (car_bonus_application_export_log_id)
;

CREATE INDEX idx_dca_car_bonus_application_8 ON dca_car_bonus_application (special_bonus_export_log_id)
;

CREATE INDEX idx_dca_car_bonus_application_9 ON dca_car_bonus_application (deleted_by)
;

CREATE INDEX idx_dca_car_bonus_application_10 ON dca_car_bonus_application (financing_provider_id)
;

CREATE INDEX idx_dca_car_bonus_application_6 ON dca_car_bonus_application (mandant_id)
;

CREATE INDEX idx_dca_car_bonus_application_11 ON dca_car_bonus_application (application_state_changed_by)
;

-- Add keys for table dca_car_bonus_application

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT pk_dca_car_bonus_application PRIMARY KEY (car_bonus_application_id)
;

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT ak_dca_car_bonus_application_1 UNIQUE (mandant_id,order_number,order_number_index)
;

-- Create triggers for table dca_car_bonus_application

CREATE TRIGGER ti_dca_car_bonus_application
  BEFORE INSERT
  ON dca_car_bonus_application
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_bonus_application
  BEFORE UPDATE
  ON dca_car_bonus_application
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dca_car_bonus_application_payment

CREATE TABLE dca_car_bonus_application_payment(
 car_bonus_application_payment_id Integer NOT NULL,
 car_bonus_application_id Integer NOT NULL,
 external_payment_ident Character varying(30) NOT NULL,
 payment_number Character varying(30) NOT NULL,
 payment_type Character(1) NOT NULL
        CONSTRAINT car_bonus_application_payment_type_check CHECK (payment_type in ('C', 'A')),
 payment_date Timestamp(3) NOT NULL,
 amount Numeric(10,2) NOT NULL,
 dealer_number Character varying(10),
 invoice_number Character varying(30),
 invoice_date Timestamp(3),
 car_price Numeric(10,2),
 action_code Character varying(30),
 action_description Character varying(100),
 external_payment_created_at Timestamp(3),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dca_car_bonus_application_payment

CREATE INDEX idx_car_bonus_application_payment_1 ON dca_car_bonus_application_payment (car_bonus_application_id)
;

-- Add keys for table dca_car_bonus_application_payment

ALTER TABLE dca_car_bonus_application_payment ADD CONSTRAINT pk_dca_car_bonus_application_payment PRIMARY KEY (car_bonus_application_payment_id)
;

ALTER TABLE dca_car_bonus_application_payment ADD CONSTRAINT ak_dca_car_bonus_application_payment_1 UNIQUE (external_payment_ident)
;

-- Create triggers for table dca_car_bonus_application_payment

CREATE TRIGGER ti_dca_car_bonus_application_payment
  BEFORE INSERT
  ON dca_car_bonus_application_payment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_bonus_application_payment
  BEFORE UPDATE
  ON dca_car_bonus_application_payment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dsy_external_system_log

CREATE TABLE dsy_external_system_log(
 external_system_log_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 operation_type Character(1) NOT NULL
        CONSTRAINT external_system_operation_type_check CHECK (operation_type in ('I', 'E')),
 performed_by Integer NOT NULL,
 performed_at Timestamp(3) NOT NULL,
 data_export_type Character varying(10)
        CONSTRAINT external_system_data_export_type_check CHECK (data_export_type in ('ECBA', 'EAS', 'EASAP', 'ESB', 'PF')),
 processed_record_count Integer,
 document_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_external_system_log

CREATE INDEX idx_dsy_external_system_log_1 ON dsy_external_system_log (external_system_id)
;

CREATE INDEX idx_dsy_external_system_log_2 ON dsy_external_system_log (performed_by)
;

CREATE INDEX idx_dsy_external_system_log_3 ON dsy_external_system_log (document_id)
;

-- Add keys for table dsy_external_system_log

ALTER TABLE dsy_external_system_log ADD CONSTRAINT pk_dsy_external_system_log PRIMARY KEY (external_system_log_id)
;

-- Create triggers for table dsy_external_system_log

CREATE TRIGGER ti_dsy_external_system_log
  BEFORE INSERT
  ON dsy_external_system_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_external_system_log
  BEFORE UPDATE
  ON dsy_external_system_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dca_car_bonus_application_number_sequence

CREATE TABLE dca_car_bonus_application_number_sequence(
 car_bonus_application_number_sequence_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 next_car_bonus_application_number Character varying(10) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dca_car_bonus_application_number_sequence

CREATE INDEX idx_dca_car_bonus_application_number_sequence_1 ON dca_car_bonus_application_number_sequence (mandant_id)
;

-- Add keys for table dca_car_bonus_application_number_sequence

ALTER TABLE dca_car_bonus_application_number_sequence ADD CONSTRAINT pk_dca_car_bonus_application_number_sequence PRIMARY KEY (car_bonus_application_number_sequence_id)
;

-- Create triggers for table dca_car_bonus_application_number_sequence

CREATE TRIGGER ti_dca_car_bonus_application_number_sequence
  BEFORE INSERT
  ON dca_car_bonus_application_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_bonus_application_number_sequence
  BEFORE UPDATE
  ON dca_car_bonus_application_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_opt_in_email

CREATE TABLE dcu_customer_opt_in_email(
 customer_opt_in_email_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 email_id Integer NOT NULL,
 sent_by Integer NOT NULL,
 sent_at Timestamp(3) NOT NULL,
 email Character varying(100) NOT NULL,
 email_support_type Character(1) NOT NULL
        CONSTRAINT email_support_type_check CHECK (email_support_type in ('N', 'R', 'C')),
 response_received_at Timestamp(3),
 canceled_at Timestamp(3),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_opt_in_email_1 CHECK ((response_received_at is null or canceled_at is null))
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_opt_in_email

CREATE INDEX idx_dcu_customer_opt_in_email_1 ON dcu_customer_opt_in_email (customer_id)
;

CREATE INDEX idx_dcu_customer_opt_in_email_2 ON dcu_customer_opt_in_email (email_id)
;

CREATE INDEX idx_dcu_customer_opt_in_email_3 ON dcu_customer_opt_in_email (sent_by)
;

-- Add keys for table dcu_customer_opt_in_email

ALTER TABLE dcu_customer_opt_in_email ADD CONSTRAINT pk_dcu_customer_opt_in_email PRIMARY KEY (customer_opt_in_email_id)
;

ALTER TABLE dcu_customer_opt_in_email ADD CONSTRAINT ak_dcu_customer_opt_in_email_1 UNIQUE (customer_id,email_id)
;

-- Create triggers for table dcu_customer_opt_in_email

CREATE TRIGGER ti_dcu_customer_opt_in_email
  BEFORE INSERT
  ON dcu_customer_opt_in_email
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_opt_in_email
  BEFORE UPDATE
  ON dcu_customer_opt_in_email
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_person_opt_in_email

CREATE TABLE dcu_customer_person_opt_in_email(
 customer_person_opt_in_email_id Integer NOT NULL,
 customer_person_id Integer NOT NULL,
 email_id Integer NOT NULL,
 sent_by Integer NOT NULL,
 sent_at Timestamp(3) NOT NULL,
 email Character varying(100) NOT NULL,
 email_support_type Character(1) NOT NULL
        CONSTRAINT email_support_type_check CHECK (email_support_type in ('N', 'R', 'C')),
 response_received_at Timestamp(3),
 canceled_at Timestamp(3),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_person_opt_in_email_1 CHECK ((response_received_at is null or canceled_at is null))
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_person_opt_in_email

CREATE INDEX idx_dcu_customer_person_opt_in_email_1 ON dcu_customer_person_opt_in_email (customer_person_id)
;

CREATE INDEX idx_dcu_customer_person_opt_in_email_2 ON dcu_customer_person_opt_in_email (email_id)
;

CREATE INDEX idx_dcu_customer_person_opt_in_email_3 ON dcu_customer_person_opt_in_email (sent_by)
;

-- Add keys for table dcu_customer_person_opt_in_email

ALTER TABLE dcu_customer_person_opt_in_email ADD CONSTRAINT pk_dcu_customer_person_opt_in_email PRIMARY KEY (customer_person_opt_in_email_id)
;

-- Create triggers for table dcu_customer_person_opt_in_email

CREATE TRIGGER ti_dcu_customer_person_opt_in_email
  BEFORE INSERT
  ON dcu_customer_person_opt_in_email
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_person_opt_in_email
  BEFORE UPDATE
  ON dcu_customer_person_opt_in_email
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_system_message

CREATE TABLE lsy_system_message(
 system_message_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 system_message_code Character varying(30) NOT NULL,
 system_message_type Character(1) NOT NULL
        CONSTRAINT system_message_type_check CHECK (system_message_type in ('D', 'P')),
 active Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lsy_system_message

CREATE INDEX idx_lsy_system_message_1 ON lsy_system_message (mandant_id)
;

-- Add keys for table lsy_system_message

ALTER TABLE lsy_system_message ADD CONSTRAINT pk_lsy_system_message PRIMARY KEY (system_message_id)
;

ALTER TABLE lsy_system_message ADD CONSTRAINT ak_lsy_system_message_1 UNIQUE (mandant_id,system_message_code)
;

-- Create triggers for table lsy_system_message

CREATE TRIGGER ti_lsy_system_message
  BEFORE INSERT
  ON lsy_system_message
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_system_message
  BEFORE UPDATE
  ON lsy_system_message
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dsy_user_system_message

CREATE TABLE dsy_user_system_message(
 user_system_message_id Integer NOT NULL,
 system_message_id Integer NOT NULL,
 user_id Integer NOT NULL,
 confirmed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_user_system_message

CREATE INDEX idx_dsy_user_system_message_1 ON dsy_user_system_message (system_message_id)
;

CREATE INDEX idx_dsy_user_system_message_2 ON dsy_user_system_message (user_id)
;

-- Add keys for table dsy_user_system_message

ALTER TABLE dsy_user_system_message ADD CONSTRAINT pk_dsy_user_system_message PRIMARY KEY (user_system_message_id)
;

ALTER TABLE dsy_user_system_message ADD CONSTRAINT ak_dsy_use_system_message_1 UNIQUE (system_message_id,user_id)
;

-- Create triggers for table dsy_user_system_message

CREATE TRIGGER ti_dsy_user_system_message
  BEFORE INSERT
  ON dsy_user_system_message
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_user_system_message
  BEFORE UPDATE
  ON dsy_user_system_message
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dsy_user_session

CREATE TABLE dsy_user_session(
 user_session_id Integer NOT NULL,
 user_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 user_role_def_id Integer NOT NULL,
 dealer_id Integer,
 login_date Timestamp(3) NOT NULL,
 last_activity_at Timestamp(3) NOT NULL,
 logout_date Timestamp(3),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dsy_user_session_1 CHECK ((logout_date is null) or (logout_date >= last_activity_at) )
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_user_session

CREATE INDEX idx_dsy_user_session_1 ON dsy_user_session (user_id)
;

CREATE INDEX idx_dsy_user_session_2 ON dsy_user_session (mandant_id)
;

CREATE INDEX idx_dsy_user_session_3 ON dsy_user_session (user_role_def_id)
;

CREATE INDEX idx_dsy_user_session_4 ON dsy_user_session (dealer_id)
;

-- Add keys for table dsy_user_session

ALTER TABLE dsy_user_session ADD CONSTRAINT pk_dsy_user_session PRIMARY KEY (user_session_id)
;

-- Create triggers for table dsy_user_session

CREATE TRIGGER ti_dsy_user_session
  BEFORE INSERT
  ON dsy_user_session
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_user_session
  BEFORE UPDATE
  ON dsy_user_session
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_customer_interest

CREATE TABLE dcu_customer_customer_interest(
 customer_customer_interest_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 customer_interest_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_customer_interest

CREATE INDEX idx_dcu_customer_customer_interest_1 ON dcu_customer_customer_interest (customer_id)
;

CREATE INDEX idx_dcu_customer_customer_interest_2 ON dcu_customer_customer_interest (customer_interest_id)
;

-- Add keys for table dcu_customer_customer_interest

ALTER TABLE dcu_customer_customer_interest ADD CONSTRAINT pk_dcu_customer_customer_interest PRIMARY KEY (customer_customer_interest_id)
;

ALTER TABLE dcu_customer_customer_interest ADD CONSTRAINT ak_dcu_customer_customer_selection_1 UNIQUE (customer_id,customer_interest_id)
;

-- Create triggers for table dcu_customer_customer_interest

CREATE TRIGGER ti_dcu_customer_customer_interest
  BEFORE INSERT
  ON dcu_customer_customer_interest
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_customer_interest
  BEFORE UPDATE
  ON dcu_customer_customer_interest
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_selection

CREATE TABLE dcu_customer_selection(
 customer_selection_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 customer_selection_name Character varying(100) NOT NULL,
 exported_by Integer,
 exported_at Timestamp(3),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_selection

CREATE INDEX idx_dcu_customer_selection_1 ON dcu_customer_selection (mandant_id)
;

CREATE INDEX idx_dcu_customer_selection_2 ON dcu_customer_selection (exported_by)
;

-- Add keys for table dcu_customer_selection

ALTER TABLE dcu_customer_selection ADD CONSTRAINT pk_dcu_customer_selection PRIMARY KEY (customer_selection_id)
;

ALTER TABLE dcu_customer_selection ADD CONSTRAINT ak_dcu_customer_selection_1 UNIQUE (mandant_id,customer_selection_name)
;

-- Create triggers for table dcu_customer_selection

CREATE TRIGGER ti_dcu_customer_selection
  BEFORE INSERT
  ON dcu_customer_selection
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_selection
  BEFORE UPDATE
  ON dcu_customer_selection
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_selection_member

CREATE TABLE dcu_customer_selection_member(
 customer_selection_member_id Integer NOT NULL,
 customer_selection_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 customer_person_id Integer,
 is_preferred_customer_person_address Boolean NOT NULL,
 is_preferred_customer_person_interest Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_selection_member

CREATE INDEX idx_dcu_customer_selection_member_1 ON dcu_customer_selection_member (customer_selection_id)
;

CREATE INDEX idx_dcu_customer_selection_member_2 ON dcu_customer_selection_member (customer_id)
;

CREATE INDEX idx_dcu_customer_selection_member_3 ON dcu_customer_selection_member (customer_person_id)
;

CREATE UNIQUE INDEX uidx_dcu_customer_selection_member_1 ON dcu_customer_selection_member (customer_selection_id,customer_id,customer_person_id,is_preferred_customer_person_interest)
;

-- Add keys for table dcu_customer_selection_member

ALTER TABLE dcu_customer_selection_member ADD CONSTRAINT pk_dcu_customer_selection_member PRIMARY KEY (customer_selection_member_id)
;

-- Create triggers for table dcu_customer_selection_member

CREATE TRIGGER ti_dcu_customer_selection_member
  BEFORE INSERT
  ON dcu_customer_selection_member
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_selection_member
  BEFORE UPDATE
  ON dcu_customer_selection_member
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_person_responsible_person

CREATE TABLE dcu_customer_person_responsible_person(
 customer_person_responsible_person_id Integer NOT NULL,
 customer_person_id Integer NOT NULL,
 user_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_person_responsible_person

CREATE INDEX idx_dcu_customer_person_responsible_person_1 ON dcu_customer_person_responsible_person (customer_person_id)
;

CREATE INDEX idx_dcu_customer_person_responsible_person_2 ON dcu_customer_person_responsible_person (user_id)
;

-- Add keys for table dcu_customer_person_responsible_person

ALTER TABLE dcu_customer_person_responsible_person ADD CONSTRAINT pk_dcu_customer_person_responsible_person PRIMARY KEY (customer_person_responsible_person_id)
;

ALTER TABLE dcu_customer_person_responsible_person ADD CONSTRAINT ak_dcu_customer_person_responsible_person_1 UNIQUE (customer_person_id,user_id)
;

-- Create triggers for table dcu_customer_person_responsible_person

CREATE TRIGGER ti_dcu_customer_person_responsible_person
  BEFORE INSERT
  ON dcu_customer_person_responsible_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_person_responsible_person
  BEFORE UPDATE
  ON dcu_customer_person_responsible_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;
       
-- Table dcu_contract_advertising_subsidy

CREATE TABLE dcu_contract_advertising_subsidy(
 contract_advertising_subsidy_id Integer NOT NULL,
 contract_id Integer NOT NULL,
 application_from Integer NOT NULL,
 application_to Integer NOT NULL,
 advertising_subsidy Numeric(10,2),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_contract_advertising_subsidy_1 CHECK (application_from <= application_to)
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_contract_advertising_subsidy

CREATE INDEX idx_dcu_contract_advertising_subsidy_1 ON dcu_contract_advertising_subsidy (contract_id)
;

-- Add keys for table dcu_contract_advertising_subsidy

ALTER TABLE dcu_contract_advertising_subsidy ADD CONSTRAINT pk_dcu_contract_advertising_subsidy PRIMARY KEY (contract_advertising_subsidy_id)
;

ALTER TABLE dcu_contract_advertising_subsidy ADD CONSTRAINT ak_dcu_contract_advertising_subsidy_1 UNIQUE (contract_id,application_from)
;

-- Create triggers for table dcu_contract_advertising_subsidy

CREATE TRIGGER ti_dcu_contract_advertising_subsidy
  BEFORE INSERT
  ON dcu_contract_advertising_subsidy
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_contract_advertising_subsidy
  BEFORE UPDATE
  ON dcu_contract_advertising_subsidy
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_contract_car_model_bonus_advertising_subsidy

CREATE TABLE dcu_contract_car_model_bonus_advertising_subsidy(
 contract_car_model_bonus_advertising_subsidy_id Integer NOT NULL,
 contract_car_model_bonus_id Integer NOT NULL,
 contract_advertising_subsidy_id Integer NOT NULL,
 advertising_subsidy Numeric(10,2) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_contract_car_model_bonus_advertising_subsidy

CREATE INDEX idx_dcu_contract_car_model_bonus_advertising_subsidy_1 ON dcu_contract_car_model_bonus_advertising_subsidy (contract_car_model_bonus_id)
;

CREATE INDEX idx_dcu_contract_car_model_bonus_advertising_subsidy_2 ON dcu_contract_car_model_bonus_advertising_subsidy (contract_advertising_subsidy_id)
;

-- Add keys for table dcu_contract_car_model_bonus_advertising_subsidy

ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy ADD CONSTRAINT pk_dcu_contract_car_model_bonus_advertising_subsidy PRIMARY KEY (contract_car_model_bonus_advertising_subsidy_id)
;

ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy ADD CONSTRAINT ak_dcu_contract_car_model_bonus_advertising_subsidy UNIQUE (contract_car_model_bonus_id,contract_advertising_subsidy_id)
;

-- Create triggers for table dcu_contract_car_model_bonus_advertising_subsidy

CREATE TRIGGER ti_dcu_contract_car_model_bonus_advertising_subsidy
  BEFORE INSERT
  ON dcu_contract_car_model_bonus_advertising_subsidy
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_contract_car_model_bonus_advertising_subsidy
  BEFORE UPDATE
  ON dcu_contract_car_model_bonus_advertising_subsidy
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dca_car_bonus_application_advertising_subsidy_export

CREATE TABLE dca_car_bonus_application_advertising_subsidy_export(
 car_bonus_application_advertising_subsidy_export_id Integer NOT NULL,
 car_bonus_application_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 advertising_subsidy_type Character(1) NOT NULL
        CONSTRAINT advertising_subsidy_type_check CHECK (advertising_subsidy_type in ('P', 'E')),
 advertising_subsidy Numeric(10,2) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dca_car_bonus_application_advertising_subsidy_export

CREATE INDEX idx_dca_car_bonus_application_advertising_subsidy_export_1 ON dca_car_bonus_application_advertising_subsidy_export (car_bonus_application_id)
;

CREATE INDEX idx_dca_car_bonus_application_advertising_subsidy_export_2 ON dca_car_bonus_application_advertising_subsidy_export (external_system_log_id)
;

-- Add keys for table dca_car_bonus_application_advertising_subsidy_export

ALTER TABLE dca_car_bonus_application_advertising_subsidy_export ADD CONSTRAINT pk_dca_car_bonus_application_advertising_subsidy_export PRIMARY KEY (car_bonus_application_advertising_subsidy_export_id)
;

ALTER TABLE dca_car_bonus_application_advertising_subsidy_export ADD CONSTRAINT ak_dca_car_bonus_application_advertising_subsidy_export_1 UNIQUE (car_bonus_application_id,external_system_log_id)
;

-- Create triggers for table dca_car_bonus_application_advertising_subsidy_export

CREATE TRIGGER ti_dca_car_bonus_application_advertising_subsidy_export
  BEFORE INSERT
  ON dca_car_bonus_application_advertising_subsidy_export
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_bonus_application_advertising_subsidy_export
  BEFORE UPDATE
  ON dca_car_bonus_application_advertising_subsidy_export
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_contract_condition_volume_bonus
    
CREATE TABLE lcu_contract_condition_volume_bonus(
 contract_condition_volume_bonus_id Integer NOT NULL,
 contract_condition_id Integer NOT NULL,
 volume_from Integer NOT NULL,
 volume_to Integer NOT NULL,
 bonus Numeric(4,2) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_lcu_contract_condition_volume_bonus_1 CHECK ((volume_to >= volume_from))
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_contract_condition_volume_bonus

CREATE INDEX idx_lcu_contract_condition_volume_bonus_1 ON lcu_contract_condition_volume_bonus (contract_condition_id)
;

-- Add keys for table lcu_contract_condition_volume_bonus

ALTER TABLE lcu_contract_condition_volume_bonus ADD CONSTRAINT pk_lcu_contract_condition_volume_bonus PRIMARY KEY (contract_condition_volume_bonus_id)
;

ALTER TABLE lcu_contract_condition_volume_bonus ADD CONSTRAINT ak_lcu_contract_condition_volume_bonus_1 UNIQUE (contract_condition_id,volume_from)
;

ALTER TABLE lcu_contract_condition_volume_bonus ADD CONSTRAINT ak_lcu_contract_condition_volume_bonus_2 UNIQUE (contract_condition_id,volume_to)
;

-- Create triggers for table lcu_contract_condition_volume_bonus

CREATE TRIGGER ti_lcu_contract_condition_volume_bonus
  BEFORE INSERT
  ON lcu_contract_condition_volume_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_contract_condition_volume_bonus
  BEFORE UPDATE
  ON lcu_contract_condition_volume_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_user

CREATE TABLE dcu_customer_user(
 customer_user_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 user_id Integer NOT NULL,
 salutation_id Integer NOT NULL,
 job_name Character varying(100),
 street Character varying(50) NOT NULL,
 street_number Character varying(20) NOT NULL,
 city Character varying(50) NOT NULL,
 zip Character varying(10) NOT NULL,
 business_phone Character varying(20),
 fax Character varying(20),
 password_sent_by Integer,
 password_sent_at Timestamp(3),
 first_login_date Timestamp(3),
 is_consent_to_personal_data_processing_given Boolean NOT NULL,
 consent_to_personal_data_processing_given_by Integer,
 consent_to_personal_data_processing_given_at Timestamp(3),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dcu_customer_user_1 CHECK ((is_consent_to_personal_data_processing_given = false and consent_to_personal_data_processing_given_by is null and consent_to_personal_data_processing_given_at is null) or
(is_consent_to_personal_data_processing_given = true and consent_to_personal_data_processing_given_by is not null and consent_to_personal_data_processing_given_at is not null)  )
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_user

CREATE INDEX idx_dcu_customer_user_1 ON dcu_customer_user (customer_id)
;

CREATE UNIQUE INDEX idx_dcu_customer_user_2 ON dcu_customer_user (user_id)
;

CREATE INDEX idx_dcu_customer_user_3 ON dcu_customer_user (salutation_id)
;

CREATE INDEX idx_dcu_customer_user_4 ON dcu_customer_user (password_sent_by)
;

CREATE INDEX idx_dcu_customer_user_5 ON dcu_customer_user (consent_to_personal_data_processing_given_by)
;

-- Add keys for table dcu_customer_user

ALTER TABLE dcu_customer_user ADD CONSTRAINT pk_dcu_customer_user PRIMARY KEY (customer_user_id)
;

ALTER TABLE dcu_customer_user ADD CONSTRAINT ak_dcu_customer_user_1 UNIQUE (user_id)
;

-- Create triggers for table dcu_customer_user

CREATE TRIGGER ti_dcu_customer_user
  BEFORE INSERT
  ON dcu_customer_user
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_user
  BEFORE UPDATE
  ON dcu_customer_user
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_contract_employee_certificate

CREATE TABLE dcu_contract_employee_certificate(
 contract_employee_certificate_id Integer NOT NULL,
 contract_id Integer NOT NULL,
 certificate_number Character varying(30) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 first_name Character varying(30) NOT NULL,
 last_name Character varying(50) NOT NULL,
 street Character varying(50),
 street_number Character varying(20),
 city Character varying(50),
 zip Character varying(10),
 generated_by Integer NOT NULL,
 generated_at Timestamp(3) NOT NULL,
 is_used Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_contract_employee_certificate

CREATE INDEX idx_dcu_contract_employee_certificate_1 ON dcu_contract_employee_certificate (contract_id)
;

CREATE INDEX idx_dcu_contract_employee_certificate_2 ON dcu_contract_employee_certificate (generated_by)
;

-- Add keys for table dcu_contract_employee_certificate

ALTER TABLE dcu_contract_employee_certificate ADD CONSTRAINT pk_dcu_contract_employee_certificate PRIMARY KEY (contract_employee_certificate_id)
;

-- Create triggers for table dcu_contract_employee_certificate

CREATE TRIGGER ti_dcu_contract_employee_certificate
  BEFORE INSERT
  ON dcu_contract_employee_certificate
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_contract_employee_certificate
  BEFORE UPDATE
  ON dcu_contract_employee_certificate
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dsy_system_contact_person

CREATE TABLE dsy_system_contact_person(
 system_contact_person_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 first_name Character varying(30) NOT NULL,
 last_name Character varying(50) NOT NULL,
 job_name Character varying(100),
 phone Character varying(20),
 fax Character varying(20),
 email Character varying(100),
 photo_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dsy_system_contact_person

CREATE INDEX idx_dsy_system_contact_person_1 ON dsy_system_contact_person (mandant_id)
;

CREATE INDEX idx_dsy_system_contact_person_2 ON dsy_system_contact_person (photo_id)
;

-- Add keys for table dsy_system_contact_person

ALTER TABLE dsy_system_contact_person ADD CONSTRAINT pk_dsy_system_contact_person PRIMARY KEY (system_contact_person_id)
;

-- Create triggers for table dsy_system_contact_person

CREATE TRIGGER ti_dsy_system_contact_person
  BEFORE INSERT
  ON dsy_system_contact_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_system_contact_person
  BEFORE UPDATE
  ON dsy_system_contact_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dca_car_bonus_application_log

CREATE TABLE dca_car_bonus_application_log(
 car_bonus_application_log_id Integer NOT NULL,
 car_bonus_application_id Integer NOT NULL,
 reference_date Timestamp(3) NOT NULL,
 description Text NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dca_car_bonus_application_log

CREATE INDEX idx_dca_car_bonus_application_log_1 ON dca_car_bonus_application_log (car_bonus_application_id)
;

-- Add keys for table dca_car_bonus_application_log

ALTER TABLE dca_car_bonus_application_log ADD CONSTRAINT pk_dca_car_bonus_application_log PRIMARY KEY (car_bonus_application_log_id)
;

-- Create triggers for table dca_car_bonus_application_log

CREATE TRIGGER ti_dca_car_bonus_application_log
  BEFORE INSERT
  ON dca_car_bonus_application_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_bonus_application_log
  BEFORE UPDATE
  ON dca_car_bonus_application_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_system_message_user_role

CREATE TABLE lsy_system_message_user_role(
 system_message_user_role_id Integer NOT NULL,
 system_message_id Integer NOT NULL,
 user_role_def_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lsy_system_message_user_role

CREATE INDEX idx_lsy_system_message_user_role_1 ON lsy_system_message_user_role (system_message_id)
;

CREATE INDEX idx_lsy_system_message_user_role_2 ON lsy_system_message_user_role (user_role_def_id)
;

-- Add keys for table lsy_system_message_user_role

ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT pk_lsy_system_message_user_role PRIMARY KEY (system_message_user_role_id)
;

ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT ak_lsy_system_message_user_role_1 UNIQUE (system_message_id,user_role_def_id)
;

-- Create triggers for table lsy_system_message_user_role

CREATE TRIGGER ti_lsy_system_message_user_role
  BEFORE INSERT
  ON lsy_system_message_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_system_message_user_role
  BEFORE UPDATE
  ON lsy_system_message_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_contract_condition_special_bonus

CREATE TABLE lcu_contract_condition_special_bonus(
 contract_condition_special_bonus_id Integer NOT NULL,
 contract_condition_id Integer NOT NULL,
 action_code Character varying(30) NOT NULL,
 action_name Character varying(100) NOT NULL,
 is_available Boolean NOT NULL,
 is_applicable Boolean NOT NULL,
 special_bonus_application_comment Character varying(100),
 is_readonly Boolean NOT NULL,
 is_bank_product Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_contract_condition_special_bonus

CREATE INDEX idx_lcu_contract_condition_special_bonus_1 ON lcu_contract_condition_special_bonus (contract_condition_id)
;

-- Add keys for table lcu_contract_condition_special_bonus

ALTER TABLE lcu_contract_condition_special_bonus ADD CONSTRAINT pk_lcu_contract_condition_special_bonus PRIMARY KEY (contract_condition_special_bonus_id)
;

ALTER TABLE lcu_contract_condition_special_bonus ADD CONSTRAINT ak_lcu_contract_condition_special_bonus_1 UNIQUE (contract_condition_id,action_code)
;

-- Create triggers for table lcu_contract_condition_special_bonus

CREATE TRIGGER ti_lcu_contract_condition_special_bonus
  BEFORE INSERT
  ON lcu_contract_condition_special_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_contract_condition_special_bonus
  BEFORE UPDATE
  ON lcu_contract_condition_special_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dca_car_bonus_application_special_bonus

CREATE TABLE dca_car_bonus_application_special_bonus(
 car_bonus_application_special_bonus_id Integer NOT NULL,
 car_bonus_application_id Integer NOT NULL,
 contract_condition_special_bonus_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dca_car_bonus_application_special_bonus

CREATE INDEX idx_dca_car_bonus_application_special_bonus_1 ON dca_car_bonus_application_special_bonus (car_bonus_application_id)
;

CREATE INDEX idx_dca_car_bonus_application_special_bonus_2 ON dca_car_bonus_application_special_bonus (contract_condition_special_bonus_id)
;

-- Add keys for table dca_car_bonus_application_special_bonus

ALTER TABLE dca_car_bonus_application_special_bonus ADD CONSTRAINT pk_dca_car_bonus_application_special_bonus PRIMARY KEY (car_bonus_application_special_bonus_id)
;

-- Create triggers for table dca_car_bonus_application_special_bonus

CREATE TRIGGER ti_dca_car_bonus_application_special_bonus
  BEFORE INSERT
  ON dca_car_bonus_application_special_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_bonus_application_special_bonus
  BEFORE UPDATE
  ON dca_car_bonus_application_special_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_contract_special_bonus

CREATE TABLE dcu_contract_special_bonus(
 contract_special_bonus_id Integer NOT NULL,
 contract_period_id Integer NOT NULL,
 contract_condition_special_bonus_id Integer NOT NULL,
 is_available Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_contract_special_bonus

CREATE INDEX idx_dcu_contract_special_bonus_1 ON dcu_contract_special_bonus (contract_period_id)
;

CREATE INDEX idx_dcu_contract_special_bonus_2 ON dcu_contract_special_bonus (contract_condition_special_bonus_id)
;

-- Add keys for table dcu_contract_special_bonus

ALTER TABLE dcu_contract_special_bonus ADD CONSTRAINT pk_dcu_contract_special_bonus PRIMARY KEY (contract_special_bonus_id)
;

ALTER TABLE dcu_contract_special_bonus ADD CONSTRAINT ak_dcu_contract_special_bonus_1 UNIQUE (contract_period_id,contract_condition_special_bonus_id)
;

-- Create triggers for table dcu_contract_special_bonus

CREATE TRIGGER ti_dcu_contract_special_bonus
  BEFORE INSERT
  ON dcu_contract_special_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_contract_special_bonus
  BEFORE UPDATE
  ON dcu_contract_special_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lsy_zip_sales_area

CREATE TABLE lsy_zip_sales_area(
 zip_sales_area_id Integer NOT NULL,
 sales_area_id Integer NOT NULL,
 zip_rule Character varying(30) NOT NULL,
 included Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lsy_zip_sales_area

CREATE INDEX idx_lsy_zip_sales_area_1 ON lsy_zip_sales_area (sales_area_id)
;

-- Add keys for table lsy_zip_sales_area

ALTER TABLE lsy_zip_sales_area ADD CONSTRAINT pk_lsy_zip_sales_area PRIMARY KEY (zip_sales_area_id)
;

-- Create triggers for table lsy_zip_sales_area

CREATE TRIGGER ti_lsy_zip_sales_area
  BEFORE INSERT
  ON lsy_zip_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_zip_sales_area
  BEFORE UPDATE
  ON lsy_zip_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dcu_customer_sales_target

CREATE TABLE dcu_customer_sales_target(
 customer_sales_target_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 month Integer NOT NULL
        CONSTRAINT month_check CHECK ((month >= 1 and month <= 12)),
 sales_target Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dcu_customer_sales_target

CREATE INDEX idx_dcu_customer_sales_target_1 ON dcu_customer_sales_target (customer_id)
;

-- Add keys for table dcu_customer_sales_target

ALTER TABLE dcu_customer_sales_target ADD CONSTRAINT pk_dcu_customer_sales_target PRIMARY KEY (customer_sales_target_id)
;

ALTER TABLE dcu_customer_sales_target ADD CONSTRAINT ak_dcu_customer_sales_target_1 UNIQUE (customer_id,year,month)
;

-- Create triggers for table dcu_customer_sales_target

CREATE TRIGGER ti_dcu_customer_sales_target
  BEFORE INSERT
  ON dcu_customer_sales_target
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_sales_target
  BEFORE UPDATE
  ON dcu_customer_sales_target
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lca_car_model_attribute

CREATE TABLE lca_car_model_attribute(
 car_model_attribute_id Integer NOT NULL,
 car_model_id Integer NOT NULL,
 attribute_type Character(1) NOT NULL
        CONSTRAINT car_model_attribute_type_check CHECK (attribute_type in ('L', 'B', 'D', 'E', 'G', 'O', 'C', 'M', 'F', 'U')),
 included Boolean NOT NULL,
 value Character varying(30) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lca_car_model_attribute

CREATE INDEX idx_lca_car_model_attribute_1 ON lca_car_model_attribute (car_model_id)
;

-- Add keys for table lca_car_model_attribute

ALTER TABLE lca_car_model_attribute ADD CONSTRAINT pk_lca_car_model_attribute PRIMARY KEY (car_model_attribute_id)
;

-- Create triggers for table lca_car_model_attribute

CREATE TRIGGER ti_lca_car_model_attribute
  BEFORE INSERT
  ON lca_car_model_attribute
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_model_attribute
  BEFORE UPDATE
  ON lca_car_model_attribute
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lca_car_model_set

CREATE TABLE lca_car_model_set(
 car_model_set_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 car_model_set_code Character varying(30) NOT NULL,
 car_model_set_name Character varying(100) NOT NULL,
 car_model_set_description Text,
 car_model_set_type Character(1) NOT NULL
        CONSTRAINT car_model_set_type_check CHECK (car_model_set_type in ('I', 'M', 'B', 'C')),
 active Boolean NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lca_car_model_set

CREATE INDEX idx_lca_car_model_set_1 ON lca_car_model_set (mandant_id)
;

CREATE INDEX idx_lca_car_model_set_2 ON lca_car_model_set (created_by)
;

CREATE INDEX idx_lca_car_model_set_3 ON lca_car_model_set (changed_by)
;

-- Add keys for table lca_car_model_set

ALTER TABLE lca_car_model_set ADD CONSTRAINT pk_lca_car_model_set PRIMARY KEY (car_model_set_id)
;

ALTER TABLE lca_car_model_set ADD CONSTRAINT ak_lca_car_model_set_1 UNIQUE (mandant_id,year,car_model_set_code)
;

ALTER TABLE lca_car_model_set ADD CONSTRAINT ak_lca_car_model_set_2 UNIQUE (mandant_id,year,car_model_set_name)
;

-- Create triggers for table lca_car_model_set

CREATE TRIGGER ti_lca_car_model_set
  BEFORE INSERT
  ON lca_car_model_set
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_model_set
  BEFORE UPDATE
  ON lca_car_model_set
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lca_car_model_set_item

CREATE TABLE lca_car_model_set_item(
 car_model_set_item_id Integer NOT NULL,
 car_model_set_id Integer NOT NULL,
 car_model_id Integer NOT NULL,
 sort_order Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lca_car_model_set_item

CREATE INDEX idx_lca_car_model_set_item_1 ON lca_car_model_set_item (car_model_set_id)
;

CREATE INDEX idx_lca_car_model_set_item_2 ON lca_car_model_set_item (car_model_id)
;

-- Add keys for table lca_car_model_set_item

ALTER TABLE lca_car_model_set_item ADD CONSTRAINT pk_lca_car_model_set_item PRIMARY KEY (car_model_set_item_id)
;

ALTER TABLE lca_car_model_set_item ADD CONSTRAINT ak_lca_car_model_set_item_1 UNIQUE (car_model_set_id,car_model_id)
;

ALTER TABLE lca_car_model_set_item ADD CONSTRAINT ak_lca_car_model_set_item_2 UNIQUE (car_model_set_id,sort_order)
;

-- Create triggers for table lca_car_model_set_item

CREATE TRIGGER ti_lca_car_model_set_item
  BEFORE INSERT
  ON lca_car_model_set_item
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_model_set_item
  BEFORE UPDATE
  ON lca_car_model_set_item
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dca_car_model_number_sequence

CREATE TABLE dca_car_model_number_sequence(
 car_model_number_sequence_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 car_model_type Character(1) NOT NULL
        CONSTRAINT car_model_type_check CHECK (car_model_type in ('I', 'M', 'B', 'C')),
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 next_car_model_number Integer NOT NULL,
 next_car_model_set_number Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dca_car_model_number_sequence

CREATE INDEX idx_dca_car_model_number_sequence_1 ON dca_car_model_number_sequence (mandant_id)
;

-- Add keys for table dca_car_model_number_sequence

ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT pk_dca_car_model_number_sequence PRIMARY KEY (car_model_number_sequence_id)
;

ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT ak_dca_car_model_number_sequence_1 UNIQUE (mandant_id,car_model_type,year)
;

-- Create triggers for table dca_car_model_number_sequence

CREATE TRIGGER ti_dca_car_model_number_sequence
  BEFORE INSERT
  ON dca_car_model_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_model_number_sequence
  BEFORE UPDATE
  ON dca_car_model_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_contract_type_report

CREATE TABLE lcu_contract_type_report(
 contract_type_report_id Integer NOT NULL,
 contract_type_id Integer NOT NULL,
 report_type Character(1) NOT NULL
        CONSTRAINT customer_contract_report_type_check CHECK (report_type in ('G', '1', 'A', 'B', 'F')),
 contract_type_alias Character varying(100),
 discount_value_alias Character varying(50),
 is_internal Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_contract_type_report

CREATE INDEX idx_lcu_contract_type_report_1 ON lcu_contract_type_report (contract_type_id)
;

-- Add keys for table lcu_contract_type_report

ALTER TABLE lcu_contract_type_report ADD CONSTRAINT pk_lcu_contract_type_report PRIMARY KEY (contract_type_report_id)
;

ALTER TABLE lcu_contract_type_report ADD CONSTRAINT ak_lcu_contract_type_report_1 UNIQUE (contract_type_id,report_type)
;

-- Create triggers for table lcu_contract_type_report

CREATE TRIGGER ti_lcu_contract_type_report
  BEFORE INSERT
  ON lcu_contract_type_report
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_contract_type_report
  BEFORE UPDATE
  ON lcu_contract_type_report
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table lcu_contract_type_workflow

CREATE TABLE lcu_contract_type_workflow(
 contract_type_workflow_id Integer NOT NULL,
 contract_type_id Integer NOT NULL,
 contract_state Character(1) NOT NULL
        CONSTRAINT customer_contract_state_check CHECK (contract_state in ('P', 'R', 'B', 'K', 'U', 'L', 'A', 'E', 'F', 'C')),
 user_role_def_id Integer NOT NULL,
 is_only_one_year_contract Boolean NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table lcu_contract_type_workflow

CREATE INDEX idx_lcu_contract_type_workflow_1 ON lcu_contract_type_workflow (contract_type_id)
;

CREATE INDEX idx_lcu_contract_type_workflow_2 ON lcu_contract_type_workflow (user_role_def_id)
;

-- Add keys for table lcu_contract_type_workflow

ALTER TABLE lcu_contract_type_workflow ADD CONSTRAINT pk_lcu_contract_type_workflow PRIMARY KEY (contract_type_workflow_id)
;

ALTER TABLE lcu_contract_type_workflow ADD CONSTRAINT ak_lcu_contract_type_workflow_1 UNIQUE (contract_type_id,contract_state,user_role_def_id)
;

-- Create triggers for table lcu_contract_type_workflow

CREATE TRIGGER ti_lcu_contract_type_workflow
  BEFORE INSERT
  ON lcu_contract_type_workflow
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lcu_contract_type_workflow
  BEFORE UPDATE
  ON lcu_contract_type_workflow
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_model_version

CREATE TABLE eca_external_car_model_version(
 external_car_model_version_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 lcdv_code Character varying(16) NOT NULL,
 car_line_code Character varying(4) NOT NULL,
 car_body_code Character varying(2) NOT NULL,
 car_design_code Character varying(1) NOT NULL,
 car_engine_code Character varying(2) NOT NULL,
 car_gear_box_code Character varying(1) NOT NULL,
 car_country_code Character varying(2) NOT NULL,
 car_customer_segment_code Character varying(2) NOT NULL,
 car_model_year_code Character varying(1) NOT NULL,
 car_model_year_version_code Character varying(1) NOT NULL,
 car_model_year_name Character varying(30) NOT NULL,
 car_utilization_code Character varying(2) NOT NULL,
 car_fuel_code Character varying(3) NOT NULL,
 car_tax_code Character varying(2),
 car_model_version_name Character varying(100) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 is_significant Boolean NOT NULL,
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_model_version

CREATE INDEX idx_eca_external_car_model_version_1 ON eca_external_car_model_version (mandant_id)
;

-- Add keys for table eca_external_car_model_version

ALTER TABLE eca_external_car_model_version ADD CONSTRAINT pk_eca_external_car_model_version PRIMARY KEY (external_car_model_version_id)
;

ALTER TABLE eca_external_car_model_version ADD CONSTRAINT ak_eca_external_car_model_version_1 UNIQUE (mandant_id,lcdv_code)
;

-- Create triggers for table eca_external_car_model_version

CREATE TRIGGER ti_eca_external_car_model_version
  BEFORE INSERT
  ON eca_external_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_model_version
  BEFORE UPDATE
  ON eca_external_car_model_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_line

CREATE TABLE eca_external_car_line(
 external_car_line_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 car_line_code Character varying(4) NOT NULL,
 car_line_name Character varying(50) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_line

CREATE INDEX idx_eca_external_car_line_1 ON eca_external_car_line (mandant_id)
;

-- Add keys for table eca_external_car_line

ALTER TABLE eca_external_car_line ADD CONSTRAINT pk_eca_external_car_line PRIMARY KEY (external_car_line_id)
;

ALTER TABLE eca_external_car_line ADD CONSTRAINT ak_eca_external_car_line_1 UNIQUE (mandant_id,car_line_code)
;

-- Create triggers for table eca_external_car_line

CREATE TRIGGER ti_eca_external_car_line
  BEFORE INSERT
  ON eca_external_car_line
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_line
  BEFORE UPDATE
  ON eca_external_car_line
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_body

CREATE TABLE eca_external_car_body(
 external_car_body_id Integer NOT NULL,
 external_car_line_id Integer NOT NULL,
 car_body_code Character varying(2) NOT NULL,
 car_body_name Character varying(50) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_body

CREATE INDEX idx_eca_external_car_body_1 ON eca_external_car_body (external_car_line_id)
;

-- Add keys for table eca_external_car_body

ALTER TABLE eca_external_car_body ADD CONSTRAINT pk_eca_external_car_body PRIMARY KEY (external_car_body_id)
;

ALTER TABLE eca_external_car_body ADD CONSTRAINT ak_eca_external_car_body_1 UNIQUE (external_car_line_id,car_body_code)
;

-- Create triggers for table eca_external_car_body

CREATE TRIGGER ti_eca_external_car_body
  BEFORE INSERT
  ON eca_external_car_body
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_body
  BEFORE UPDATE
  ON eca_external_car_body
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_design

CREATE TABLE eca_external_car_design(
 external_car_design_id Integer NOT NULL,
 external_car_line_id Integer NOT NULL,
 car_design_code Character varying(1) NOT NULL,
 car_design_name Character varying(50) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_design

CREATE INDEX idx_eca_external_car_design_1 ON eca_external_car_design (external_car_line_id)
;

-- Add keys for table eca_external_car_design

ALTER TABLE eca_external_car_design ADD CONSTRAINT pk_eca_external_car_design PRIMARY KEY (external_car_design_id)
;

ALTER TABLE eca_external_car_design ADD CONSTRAINT ak_eca_external_car_design_1 UNIQUE (external_car_line_id,car_design_code)
;

-- Create triggers for table eca_external_car_design

CREATE TRIGGER ti_eca_external_car_design
  BEFORE INSERT
  ON eca_external_car_design
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_design
  BEFORE UPDATE
  ON eca_external_car_design
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_engine

CREATE TABLE eca_external_car_engine(
 external_car_engine_id Integer NOT NULL,
 external_car_line_id Integer NOT NULL,
 car_engine_code Character varying(2) NOT NULL,
 car_engine_name Character varying(50) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_engine

CREATE INDEX idx_eca_external_car_engine_1 ON eca_external_car_engine (external_car_line_id)
;

-- Add keys for table eca_external_car_engine

ALTER TABLE eca_external_car_engine ADD CONSTRAINT pk_eca_external_car_engine PRIMARY KEY (external_car_engine_id)
;

ALTER TABLE eca_external_car_engine ADD CONSTRAINT ak_eca_external_car_engine_1 UNIQUE (external_car_line_id,car_engine_code)
;

-- Create triggers for table eca_external_car_engine

CREATE TRIGGER ti_eca_external_car_engine
  BEFORE INSERT
  ON eca_external_car_engine
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_engine
  BEFORE UPDATE
  ON eca_external_car_engine
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_gear_box

CREATE TABLE eca_external_car_gear_box(
 external_car_gear_box_id Integer NOT NULL,
 external_car_line_id Integer NOT NULL,
 car_gear_box_code Character varying(1) NOT NULL,
 car_gear_box_name Character varying(50) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_gear_box

CREATE INDEX idx_eca_external_car_gear_box_1 ON eca_external_car_gear_box (external_car_line_id)
;

-- Add keys for table eca_external_car_gear_box

ALTER TABLE eca_external_car_gear_box ADD CONSTRAINT pk_eca_external_car_gear_box PRIMARY KEY (external_car_gear_box_id)
;

ALTER TABLE eca_external_car_gear_box ADD CONSTRAINT ak_eca_external_car_gear_box_1 UNIQUE (external_car_line_id,car_gear_box_code)
;

-- Create triggers for table eca_external_car_gear_box

CREATE TRIGGER ti_eca_external_car_gear_box
  BEFORE INSERT
  ON eca_external_car_gear_box
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_gear_box
  BEFORE UPDATE
  ON eca_external_car_gear_box
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_country

CREATE TABLE eca_external_car_country(
 external_car_country_id Integer NOT NULL,
 external_car_line_id Integer NOT NULL,
 car_country_code Character varying(2) NOT NULL,
 car_country_name Character varying(50) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_country

CREATE INDEX idx_eca_external_car_country_1 ON eca_external_car_country (external_car_line_id)
;

-- Add keys for table eca_external_car_country

ALTER TABLE eca_external_car_country ADD CONSTRAINT pk_eca_external_car_country PRIMARY KEY (external_car_country_id)
;

ALTER TABLE eca_external_car_country ADD CONSTRAINT ak_eca_external_car_country_1 UNIQUE (external_car_line_id,car_country_code)
;

-- Create triggers for table eca_external_car_country

CREATE TRIGGER ti_eca_external_car_country
  BEFORE INSERT
  ON eca_external_car_country
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_country
  BEFORE UPDATE
  ON eca_external_car_country
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_customer_segment

CREATE TABLE eca_external_car_customer_segment(
 external_car_customer_segment_id Integer NOT NULL,
 external_car_line_id Integer NOT NULL,
 car_customer_segment_code Character varying(2) NOT NULL,
 car_customer_segment_name Character varying(50) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_customer_segment

CREATE INDEX idx_eca_external_car_customer_segment_1 ON eca_external_car_customer_segment (external_car_line_id)
;

-- Add keys for table eca_external_car_customer_segment

ALTER TABLE eca_external_car_customer_segment ADD CONSTRAINT pk_eca_external_car_customer_segment PRIMARY KEY (external_car_customer_segment_id)
;

ALTER TABLE eca_external_car_customer_segment ADD CONSTRAINT ak_eca_external_car_customer_segment_1 UNIQUE (external_car_line_id,car_customer_segment_code)
;

-- Create triggers for table eca_external_car_customer_segment

CREATE TRIGGER ti_eca_external_car_customer_segment
  BEFORE INSERT
  ON eca_external_car_customer_segment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_customer_segment
  BEFORE UPDATE
  ON eca_external_car_customer_segment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_fuel

CREATE TABLE eca_external_car_fuel(
 external_car_fuel_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 car_fuel_code Character varying(3) NOT NULL,
 car_fuel_name Character varying(50) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_fuel

CREATE INDEX idx_eca_external_car_fuel_1 ON eca_external_car_fuel (mandant_id)
;

-- Add keys for table eca_external_car_fuel

ALTER TABLE eca_external_car_fuel ADD CONSTRAINT pk_eca_external_car_fuel PRIMARY KEY (external_car_fuel_id)
;

ALTER TABLE eca_external_car_fuel ADD CONSTRAINT ak_eca_external_car_fuel_1 UNIQUE (mandant_id,car_fuel_code)
;

-- Create triggers for table eca_external_car_fuel

CREATE TRIGGER ti_eca_external_car_fuel
  BEFORE INSERT
  ON eca_external_car_fuel
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_fuel
  BEFORE UPDATE
  ON eca_external_car_fuel
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_tax

CREATE TABLE eca_external_car_tax(
 external_car_tax_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 car_tax_code Character varying(2) NOT NULL,
 car_tax_name Character varying(50) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_tax

CREATE INDEX idx_eca_external_car_tax_1 ON eca_external_car_tax (mandant_id)
;

-- Add keys for table eca_external_car_tax

ALTER TABLE eca_external_car_tax ADD CONSTRAINT pk_eca_external_car_tax PRIMARY KEY (external_car_tax_id)
;

ALTER TABLE eca_external_car_tax ADD CONSTRAINT ak_eca_external_car_tax_1 UNIQUE (mandant_id,car_tax_code)
;

-- Create triggers for table eca_external_car_tax

CREATE TRIGGER ti_eca_external_car_tax
  BEFORE INSERT
  ON eca_external_car_tax
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_tax
  BEFORE UPDATE
  ON eca_external_car_tax
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_utilization

CREATE TABLE eca_external_car_utilization(
 external_car_utilization_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 car_utilization_code Character varying(2) NOT NULL,
 car_utilization_name Character varying(50) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_utilization

CREATE INDEX idx_eca_external_car_utilization_1 ON eca_external_car_utilization (mandant_id)
;

-- Add keys for table eca_external_car_utilization

ALTER TABLE eca_external_car_utilization ADD CONSTRAINT pk_eca_external_car_utilization PRIMARY KEY (external_car_utilization_id)
;

ALTER TABLE eca_external_car_utilization ADD CONSTRAINT ak_eca_external_car_utilization_1 UNIQUE (mandant_id,car_utilization_code)
;

-- Create triggers for table eca_external_car_utilization

CREATE TRIGGER ti_eca_external_car_utilization
  BEFORE INSERT
  ON eca_external_car_utilization
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_utilization
  BEFORE UPDATE
  ON eca_external_car_utilization
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_property

CREATE TABLE eca_external_car_property(
 external_car_property_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 car_property_code Character varying(30) NOT NULL,
 car_property_name Character varying(500) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_property

CREATE INDEX idx_eca_external_car_property_1 ON eca_external_car_property (mandant_id)
;

-- Add keys for table eca_external_car_property

ALTER TABLE eca_external_car_property ADD CONSTRAINT pk_eca_external_car_property PRIMARY KEY (external_car_property_id)
;

ALTER TABLE eca_external_car_property ADD CONSTRAINT ak_eca_external_car_property_1 UNIQUE (mandant_id,car_property_code)
;

-- Create triggers for table eca_external_car_property

CREATE TRIGGER ti_eca_external_car_property
  BEFORE INSERT
  ON eca_external_car_property
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_property
  BEFORE UPDATE
  ON eca_external_car_property
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_property_type

CREATE TABLE eca_external_car_property_type(
 external_car_property_type_id Integer NOT NULL,
 external_car_property_id Integer NOT NULL,
 car_property_type_code Character varying(30) NOT NULL,
 car_property_type_name Character varying(500) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Integer NOT NULL,
 import_date Timestamp(3) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_property_type

CREATE INDEX idx_eca_external_car_property_type_1 ON eca_external_car_property_type (external_car_property_id)
;

-- Add keys for table eca_external_car_property_type

ALTER TABLE eca_external_car_property_type ADD CONSTRAINT pk_eca_external_car_property_type PRIMARY KEY (external_car_property_type_id)
;

ALTER TABLE eca_external_car_property_type ADD CONSTRAINT ak_eca_external_car_property_type_1 UNIQUE (external_car_property_id,car_property_type_code)
;

-- Create triggers for table eca_external_car_property_type

CREATE TRIGGER ti_eca_external_car_property_type
  BEFORE INSERT
  ON eca_external_car_property_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_property_type
  BEFORE UPDATE
  ON eca_external_car_property_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_model_property_value

CREATE TABLE eca_external_car_model_property_value(
 external_car_model_property_value_id Integer NOT NULL,
 external_car_model_version_id Integer NOT NULL,
 external_car_property_type_id Integer NOT NULL,
 property_value Character varying(500) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_model_property_value

CREATE INDEX idx_eca_external_car_model_property_value_1 ON eca_external_car_model_property_value (external_car_model_version_id)
;

CREATE INDEX idx_eca_external_car_model_property_value_2 ON eca_external_car_model_property_value (external_car_property_type_id)
;

-- Add keys for table eca_external_car_model_property_value

ALTER TABLE eca_external_car_model_property_value ADD CONSTRAINT pk_eca_external_car_model_property_value PRIMARY KEY (external_car_model_property_value_id)
;

ALTER TABLE eca_external_car_model_property_value ADD CONSTRAINT ak_eca_external_car_model_property_value_1 UNIQUE (external_car_model_version_id,external_car_property_type_id)
;

-- Create triggers for table eca_external_car_model_property_value

CREATE TRIGGER ti_eca_external_car_model_property_value
  BEFORE INSERT
  ON eca_external_car_model_property_value
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_model_property_value
  BEFORE UPDATE
  ON eca_external_car_model_property_value
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dca_car_bonus_application_fault

CREATE TABLE dca_car_bonus_application_fault(
 car_bonus_application_fault_id Integer NOT NULL,
 car_bonus_application_id Integer NOT NULL,
 application_fault_type Character(1) NOT NULL
        CONSTRAINT car_bonus_application_fault_type_check CHECK (application_fault_type in ('S', 'L', 'U', 'B')),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dca_car_bonus_application_fault

CREATE INDEX idx_dca_car_bonus_application_fault_1 ON dca_car_bonus_application_fault (car_bonus_application_id)
;

-- Add keys for table dca_car_bonus_application_fault

ALTER TABLE dca_car_bonus_application_fault ADD CONSTRAINT pk_dca_car_bonus_application_fault PRIMARY KEY (car_bonus_application_fault_id)
;

ALTER TABLE dca_car_bonus_application_fault ADD CONSTRAINT ak_dca_car_bonus_application_fault_1 UNIQUE (car_bonus_application_id,application_fault_type)
;

-- Create triggers for table dca_car_bonus_application_fault

CREATE TRIGGER ti_dca_car_bonus_application_fault
  BEFORE INSERT
  ON dca_car_bonus_application_fault
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_bonus_application_fault
  BEFORE UPDATE
  ON dca_car_bonus_application_fault
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table esy_external_bank_product

CREATE TABLE esy_external_bank_product(
 external_bank_product_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 bank_product_number Character varying(30) NOT NULL,
 bank_product_code Character varying(30) NOT NULL,
 bank_product_name Character varying(100) NOT NULL,
 campaign_name Character varying(100),
 dealer_number Character varying(10) NOT NULL,
 customer_contract_usage_types Character varying(30),
 vin Character varying(17),
 request_date Timestamp(3) NOT NULL,
 amount Numeric(10,2),
 invoice_date Timestamp(3),
 update_enabled Boolean NOT NULL,
 deleted Boolean NOT NULL,
 bank_product_deletion_type Character(1)
        CONSTRAINT external_bank_product_deletion_type CHECK (bank_product_deletion_type in ('S', 'C')),
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_esy_external_bank_product_1 CHECK ((deleted = false and bank_product_deletion_type is null) or
(deleted = true and bank_product_deletion_type is not null))
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table esy_external_bank_product

CREATE INDEX idx_esy_external_bank_product_1 ON esy_external_bank_product (mandant_id)
;

-- Add keys for table esy_external_bank_product

ALTER TABLE esy_external_bank_product ADD CONSTRAINT pk_esy_external_bank_product PRIMARY KEY (external_bank_product_id)
;

ALTER TABLE esy_external_bank_product ADD CONSTRAINT ak_esy_external_bank_product_1 UNIQUE (bank_product_number)
;

-- Create triggers for table esy_external_bank_product

CREATE TRIGGER ti_esy_external_bank_product
  BEFORE INSERT
  ON esy_external_bank_product
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_external_bank_product
  BEFORE UPDATE
  ON esy_external_bank_product
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table dca_car_bonus_application_bank_product

CREATE TABLE dca_car_bonus_application_bank_product(
 car_bonus_application_bank_product_id Integer NOT NULL,
 car_bonus_application_id Integer NOT NULL,
 external_bank_product_id Integer NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table dca_car_bonus_application_bank_product

CREATE INDEX idx_dca_car_bonus_application_bank_product_1 ON dca_car_bonus_application_bank_product (car_bonus_application_id)
;

CREATE UNIQUE INDEX uidx_dca_car_bonus_application_bank_product_1 ON dca_car_bonus_application_bank_product (external_bank_product_id)
;

-- Add keys for table dca_car_bonus_application_bank_product

ALTER TABLE dca_car_bonus_application_bank_product ADD CONSTRAINT pk_dca_car_bonus_application_bank_product PRIMARY KEY (car_bonus_application_bank_product_id)
;

-- Create triggers for table dca_car_bonus_application_bank_product

CREATE TRIGGER ti_dca_car_bonus_application_bank_product
  BEFORE INSERT
  ON dca_car_bonus_application_bank_product
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dca_car_bonus_application_bank_product
  BEFORE UPDATE
  ON dca_car_bonus_application_bank_product
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Table eca_external_car_lcdv_code

CREATE TABLE eca_external_car_lcdv_code(
 external_car_lcdv_code_id Integer NOT NULL,
 mandant_id Integer NOT NULL,
 car_model_version_name Character varying(100) NOT NULL,
 lcdv_code Character varying(16) NOT NULL,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

-- Create indexes for table eca_external_car_lcdv_code

CREATE INDEX idx_eca_external_car_lcdv_code_1 ON eca_external_car_lcdv_code (mandant_id)
;

-- Add keys for table eca_external_car_lcdv_code

ALTER TABLE eca_external_car_lcdv_code ADD CONSTRAINT pk_eca_external_car_lcdv_code PRIMARY KEY (external_car_lcdv_code_id)
;

ALTER TABLE eca_external_car_lcdv_code ADD CONSTRAINT ak_eca_external_car_lcdv_code_1 UNIQUE (mandant_id,car_model_version_name,lcdv_code)
;

-- Create triggers for table eca_external_car_lcdv_code

CREATE TRIGGER ti_eca_external_car_lcdv_code
  BEFORE INSERT
  ON eca_external_car_lcdv_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_lcdv_code
  BEFORE UPDATE
  ON eca_external_car_lcdv_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


