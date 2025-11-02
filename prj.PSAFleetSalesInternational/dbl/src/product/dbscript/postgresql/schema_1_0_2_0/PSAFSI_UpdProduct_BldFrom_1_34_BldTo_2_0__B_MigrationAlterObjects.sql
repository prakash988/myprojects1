-- s_mig_account_owner_ifdb

CREATE SEQUENCE s_mig_account_owner_ifdb
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

-- s_mig_account_ifdb

CREATE SEQUENCE s_mig_account_ifdb
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

-- s_mig_car_pool_ifdb	

CREATE SEQUENCE s_mig_car_pool_ifdb
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

-- s_mig_contact_ifdb	

CREATE SEQUENCE s_mig_contact_ifdb
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

-- s_mig_protocol_ifdb	

CREATE SEQUENCE s_mig_protocol_ifdb
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

-- s_mig_protocol_leaser_ifdb

CREATE SEQUENCE s_mig_protocol_leaser_ifdb
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

-- s_mig_products_ifdb

CREATE SEQUENCE s_mig_products_ifdb
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

-- s_mig_ifdb_opportunity

CREATE SEQUENCE s_mig_ifdb_opportunity_csv
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

-- mig_ifdb_discount_csv

CREATE SEQUENCE s_mig_ifdb_discount_csv
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;


--mig_account_owner_idbf

CREATE TABLE mig_account_owner_ifdb
(
    id_mig_account_owner_ifdb integer NOT NULL DEFAULT nextval('s_mig_account_owner_ifdb'::regclass),
    dsy_user_id integer,
    account_owner_user_id character varying(30) ,
    first_name character varying(50) ,
    surname character varying(80) ,
    fullname character varying(100) ,
    type_role character varying(100) ,
    brand character varying(30) ,
    district character varying(30) ,
    row_nr bigint,
    market character varying(10) ,
    type_role_ifdb character varying(30) ,
    CONSTRAINT ak_mig_account_owner_ifdb_f_e_1 UNIQUE (account_owner_user_id)
        
)
WITH (
    OIDS = FALSE
)
;



-- mig_account_idbf

CREATE TABLE mig_account_ifdb
(
id_mig_account_ifdb integer NOT NULL DEFAULT nextval('s_mig_account_ifdb'::regclass),
dcu_customer_id integer,  
account_id character varying(30) ,
psa_account_id character varying(30) ,
peugeot_account_id character varying(30) ,
citroen_ds_account_id character varying(30) ,
opel_account_id character varying(30) ,
customer_legal_name character varying(100) ,
customer_national_ident character varying(30) ,
ap_arcad character varying(30) ,
ac_arcad character varying(30) ,
ov_arcad character varying(30) ,
validated character varying(1) ,
account_owner character varying(80) ,
account_name character varying(100) ,
parent_account character varying(30) ,
account_type character varying(50) ,
account_perimeter character varying(50) ,
account_category character varying(50) ,
account_currency character varying(5) ,
web_site character varying(200) ,
brand character varying(50) ,
market_country character varying(50) ,
industry character varying(50) ,
national_activity_code character varying(50) ,
out_of_business character varying(20) ,
business_classification character varying(50) ,
employee_count integer,  
national_turnover numeric(10,2),  
account_status character varying(50) ,
traffic_light character varying(50) ,
customer_traffic_light_comment character varying ,
nat_brand_experience character varying(100) ,
customer_branch_experience_comment character varying ,
invoicing character varying(50) ,
first_contact_date timestamp,  
account_source character varying(50) ,
is_psa_supplier character varying(1) ,
supplier_turnover numeric(10,2),  
country character varying(50) ,
street character varying(70) ,
street_number character varying(20) ,
customer_address_2 character varying(100) ,
zip character varying(10) ,
city character varying(50) ,
province character varying(50) ,
cedex character varying(30) ,
main_phone character varying(20) ,
main_fax character varying(20) ,
leaser character varying(1) ,
client_deatil character varying ,
to_merge character varying(1) ,
is_public_company character varying(1) ,
priority character varying(50) ,
create_by character varying(80) ,
create_date timestamp,  
change_by character varying(80) ,
change_date timestamp,  
row_nr integer,  

    CONSTRAINT rel_mig_account_owner_f_e FOREIGN KEY (account_owner)
        REFERENCES mig_account_owner_ifdb (account_owner_user_id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
)
WITH (
    OIDS = FALSE
)
;



CREATE INDEX idx_mig_account_ifdb_lookup
    ON mig_account_ifdb USING btree
    (opel_account_id  ASC NULLS LAST)
    ;
	

-- mig_car_pool_ifdb


CREATE TABLE mig_car_pool_ifdb
(
    id_mig_car_pool_ifdb integer NOT NULL DEFAULT nextval('s_mig_car_pool_ifdb'::regclass),
    dcu_customer_car_pool_profile_id integer,
	account_fleet_id character varying(30),
    account_id character varying(30) ,
    segment character varying(20) ,
    all_brands integer,
    peugeot integer,
    citroen integer,
    ds integer,
    ov integer,
    fiat integer,
    alfa_romeo integer,
    lancia integer,
    jeep integer,
    others integer,
    toyota integer,
    vw integer,
    ford integer,
	create_by character varying(80) COLLATE pg_catalog.default,
	create_date timestamp,
	change_by character varying(80) COLLATE pg_catalog.default,
	change_date timestamp
)
WITH (
    OIDS = FALSE
)
;


	

-- mig_contact_ifdb


CREATE TABLE mig_contact_ifdb
(
    id_mig_contact_ifdb integer NOT NULL DEFAULT nextval('s_mig_contact_ifdb'::regclass),
    dcu_customer_person_id integer,
    account_id character varying(30) ,
    first_name character varying(30) ,
    surname character varying(50) ,
	title character varying(50) ,
    salutation character varying(25) ,
    "position" character varying(100) ,
	mobil character varying(20) ,
    cellphone character varying(20)	,
    email character varying(100) ,
    phone character varying(20) ,
    fax character varying(20) ,
    street character varying(50) ,
    number_street character varying(20) ,
    city character varying(50) ,
    zip character varying(10) ,
    country character varying(30) ,
    spoken_language character varying(30) ,
	birthdate date,
    row_nr bigint,
    exists_account_id boolean,
	create_by character varying(80) ,
	create_date timestamp,
	change_by character varying(80) ,
	change_date timestamp
)
WITH (
    OIDS = FALSE
)
;




CREATE INDEX idx_mig_contact_ifdb_lookup
    ON mig_contact_ifdb USING btree
    (account_id  ASC NULLS LAST, first_name  ASC NULLS LAST, surname  ASC NULLS LAST)
    ;
	
	
	
-- mig_protocol_leaser_ifdb



CREATE TABLE mig_protocol_leaser_ifdb
(
    id_mig_protocol_leaser_ifdb integer NOT NULL DEFAULT nextval('s_mig_protocol_leaser_ifdb'::regclass),
    dpr_protocol_leaser_id integer,
    dcu_customer_leaser_id integer,
    account_id_leaser character varying(30) ,
    protocol_id_customer character varying(30) ,
	leaser_name character varying(100) ,
	role character varying(30) ,
	reverse_role character varying(30) ,
	primary_contact character varying(30) ,
	valid_from timestamp,
	valid_till timestamp,
	market character varying(10)
)
WITH (
    OIDS = FALSE
)
;


	
	
--mig_ifdb_opportunity


CREATE TABLE mig_ifdb_opportunity_csv
(
    protocol_id character varying(30) ,
	account_id character varying(30) ,
	client character varying ,
	protocol_name character varying ,
	owner character varying(100) ,
	offer_origin character varying(30) ,
	offer_stage character varying(50) ,
	protocol_state character varying(50) ,
	sign_date date,
	protocol_period character varying(20) ,
	protocol_type character varying(20) ,
	brand character varying(30) ,
	market character varying(50) ,
	invoicing character varying(15) ,
	buy_back_type character varying(20) ,
	serv boolean,
	currency character varying(15) ,
	closed_date date,
	PSA_approach character varying(10),
	priority character varying(20) ,
	suplier_mode character varying(20) ,
	model_type character varying(15) ,
	valid_from timestamp,
	valid_till timestamp,
	validation_status character varying(50) ,
	rejected boolean,
	create_date timestamp,
	create_by character varying(100) ,
	change_date timestamp,
	change_by character varying(100) ,
	to_migrate boolean

)
WITH (
    OIDS = FALSE
)
;




CREATE INDEX idx_mig_ifdb_opportunity_csv_lookup
    ON mig_ifdb_opportunity_csv USING btree
    (protocol_id  ASC NULLS LAST)
    ;
	
	
-- mig_ifdb_discount_csv

CREATE TABLE mig_ifdb_discount_csv
(
    discount_id character varying(30) ,
	protocol_id character varying(30) ,
	protocol_name character varying ,
	owner character varying(100) ,
	market character varying(50) ,
	currency character varying(15) ,
	product_category character varying ,
	valid_from timestamp,
	model_description character varying ,
	valid_till timestamp,
	discount_detail character varying ,
	status character varying(80) ,
	discount_type character varying(50) ,
	discount_pct numeric,
	discount_abs numeric,
	to_closed boolean,
	create_date timestamp,
	create_by character varying(80) ,
	external_id character varying(30) ,
	description character varying ,
	change_date timestamp,
	change_by character varying(80) ,
	valid_date timestamp
)
WITH (
    OIDS = FALSE
)
;




CREATE INDEX idx_mig_ifdb_discount_csv_lookup
    ON mig_ifdb_discount_csv USING btree
    (protocol_id  ASC NULLS LAST)
    ;
	
--mig_ifdb_appointments_csv

CREATE TABLE mig_ifdb_appointments_csv
(
 protocol_id character varying(30) ,
 account_id character varying(30) ,
 appoitment_id character varying(30) ,
 account_id_1 character varying(30) ,
 protocol_id_1 character varying(30),
 primary_contact_id character varying(30) ,
 owner_name character varying(100) ,
 perimeter character varying(20) ,
 subject character varying ,
 location_app character varying ,
 channel character varying(30) ,
 start_time TIMESTAMP,
 type_app character varying ,
 end_time TIMESTAMP,
 priority character varying(25) ,
 privat BOOLEAN,
 next_activity_date TIMESTAMP,
 create_date TIMESTAMP,
 create_by character varying(80) ,
 change_date TIMESTAMP,
 change_by character varying(80) ,
 report_status character varying(25) ,
 report_status_comment character varying ,
 description character varying 
)

WITH (
    OIDS = FALSE
)
;


	
;CREATE INDEX idx_mig_ifdb_appointments_csv_lookup
 ON mig_ifdb_appointments_csv USING btree
( 
  protocol_id
, account_id
, appoitment_id
)
;

-- mig_ifdb_extern_ident_csv

CREATE TABLE mig_ifdb_extern_ident_csv
(
    extern_id character varying(30) ,
    protocol_id character varying(30) ,
    account_id character varying(30) ,
    owner character varying(100) ,
    brand character varying(30) ,
    market character varying(50) ,
    ident_type character varying(30) ,
    ident_subtype character varying(20) ,
    object_ character varying(20) ,
    extern_ident_detail character varying(100) ,
    is_active boolean,
    perimeter character varying(30) ,
    valid_from timestamp,
    valid_till timestamp,
    promo_code character varying(20) ,
    create_date timestamp,
    create_by character varying(80) ,
    change_date timestamp,
    change_by character varying(80) 
)
WITH (
    OIDS = FALSE
)
;





CREATE INDEX idx_mig_ifdb_extern_ident_csv_lookup
    ON mig_ifdb_extern_ident_csv USING btree
    (protocol_id  ASC NULLS LAST)
    ;



CREATE TABLE mig_products_ifdb
(
  mig_products_ifdb_id integer NOT NULL DEFAULT nextval('s_mig_products_ifdb'::regclass),	
  lca_car_model_id integer,
  product_id character varying(30) 
, Parent_Product character varying(100) 
, Brand character varying(30) 
, Product_Type character varying(30) 
, Commercial_Brand character varying(100) 
, Product_Category character varying(30) 
, Country character varying(30) 
, Product_Name character varying(100) 
, Orderable character varying(1) 
, Product_Long_Name character varying(100) 
, LCDV_Code character varying(16) 
, Display_Order character varying(10) 
, Status character varying(30) 
, Excluded_Dealer_For_Country character varying(30) 
, Excluded_Car_Family_For_Country character varying(30) 
, Manufacturing_Category_Code character varying(30) 
, Manufacturing_Category character varying(100) 
, Family_Code character varying(30) 
, Family character varying(100) 
, Fuel_Code character varying(30) 
, Fuel character varying(100) 
, CO2_Emission character varying(100) 
, Conception_Category_Code character varying(30) 
, Conception_Category character varying(100) 
, Marke_Code character varying(30) 
, Marke character varying(100) 
, Product_Line_Code character varying(30) 
, Product_Line character varying(100) 
, Body_Type_Code character varying(30) 
, Body_Type character varying(100) 
, Trim_Level_Code character varying(30) 
, Trim_Level character varying(100) 
, Engine_Code character varying(30) 
, Engine character varying(100) 
, Gear_Box_Code character varying(30) 
, Gear_Box character varying(100) 
, Base_Conception_Code character varying(30) 
, Base_Conception character varying(100) 
, Customer_Code character varying(30) 
, Customer character varying(100) 
, Manufacturing_Category_Criteria character varying(30) 
, LCDV_Family character varying(30) 
, LCDV_Body_Type character varying(30) 
, LCDV_Trim_Level character varying(30) 
, LCDV_Body_Type_1 character varying(30) 
, LCDV_Trim_Level_1 character varying(30) 
, LCDV_Body_Type_2 character varying(30) 
, LCDV_Trim_Level_2 character varying(30) 
, LCDV_Body_Type_3 character varying(30) 
, LCDV_Trim_Level_3 character varying(30) 
, LCDV_Body_Type_4 character varying(30) 
, LCDV_Trim_Level_4 character varying(30) 
, LCDV_Body_Type_5 character varying(30) 
, LCDV_Trim_Level_5 character varying(30) 
, LCDV_Engine character varying(30) 
, LCDV_Gear_Box character varying(30) 
, LCDV_Engine_1 character varying(30) 
, LCDV_Gear_Box_1 character varying(30) 
, LCDV_Engine_2 character varying(30) 
, LCDV_Gear_Box_2 character varying(30) 
, LCDV_Engine_3 character varying(30) 
, LCDV_Gear_Box_3 character varying(30) 
, LCDV_Engine_4 character varying(30) 
, LCDV_Gear_Box_4 character varying(30) 
, LCDV_Engine_5 character varying(30) 
, LCDV_Gear_Box_5 character varying(30) 
, LCDV_Base_Conc character varying(30) 
, LCDV_Customer character varying(30) 
, LCDV_Base_Conc_1 character varying(30) 
, LCDV_Customer_1 character varying(30) 
, LCDV_Base_Conc_2 character varying(30) 
, LCDV_Customer_2 character varying(30) 
, LCDV_Base_Conc_3 character varying(30) 
, LCDV_Customer_3 character varying(30) 
, LCDV_Base_Conc_4 character varying(30) 
, LCDV_Customer_4 character varying(30) 
, LCDV_Base_Conc_5 character varying(30) 
, LCDV_Customer_5 character varying(30) 
, LCDV_Model_Year character varying(30) 
, Energy character varying(30) 
, LCDV_Model_Year_1 character varying(30) 
, Energy_1 character varying(30) 
, LCDV_Model_Year_2 character varying(30) 
, Energy_2 character varying(30) 
, LCDV_Model_Year_3 character varying(30) 
, Energy_3 character varying(30) 
, LCDV_Model_Year_4 character varying(30) 
, Energy_4 character varying(30) 
, LCDV_Model_Year_5 character varying(30) 
, Energy_5 character varying(30) 
, Created TIMESTAMP
, Created_By character varying(30) 
, Modified TIMESTAMP
, Modified_By character varying(30) 
)
WITH (
    OIDS = FALSE
)
;



CREATE INDEX idx_mig_products_ifdb_lookup
 ON mig_products_ifdb USING btree
    (product_id  ASC NULLS LAST)
    ;
-- Table: mig_protocol_ifdb

-- DROP TABLE mig_protocol_ifdb;

CREATE TABLE mig_protocol_ifdb
(
    id_mig_protocol_ifdbl integer NOT NULL DEFAULT nextval('s_mig_protocol_ifdb'::regclass),
    dpr_protocol_base_condition_id integer,
	lca_car_model_id integer,
    dpr_protocol_car_model_id integer,
    dpr_protocol_id integer,
    protocol_id text ,
    market text ,
    account_id text ,
    national_id text ,
    client text ,
    brand2 text ,
    protocol_level text ,
    sales_type text ,
    promo_code text ,
    car_model_type text ,
    buy_back_type text ,
    ov_model text ,
    model_name text ,
    remarks text ,
    row_nr bigint,
    valid_from timestamp without time zone,
    valid_till timestamp without time zone,
    base_condition_info text ,
    discount double precision,
    CONSTRAINT ak_mig_protocol_ifdb_f_e_1 UNIQUE (protocol_id, account_id, promo_code, ov_model)
        
)
WITH (
    OIDS = FALSE
)
;



CREATE INDEX idx_mig_protocol_ifdb_lookup
    ON mig_protocol_ifdb USING btree
    (protocol_id  ASC NULLS LAST)
    ;	
------------------------------------------------------------------------------------------------------------------------	
-- mig_ifdb_dealer
	
CREATE TABLE mig_ifdb_dealer
(
  dealer_id character varying(30) ,
  account_id character varying(30) ,
  dealer_name_legal character varying(100) ,
  brand character varying(30) ,
  dealer_name_usage character varying(100) ,
  country character varying(50) ,
  keyword character varying(100) ,
  subsidiary character varying(100) ,
  rrdi_Code character varying(30) ,
  regional_division character varying(30) ,
  frr_brs_code character varying(30) ,
  regional_division_code character varying(30) ,
  actor_type character varying(15) ,
  zone character varying(30) ,
  dealer_currency character varying(25) ,
  sub_brand character varying(30) ,
  owner character varying(100) ,
  vn_contract_starting_date date,
  succession_date date,
  vn_contract_ending_date date,
  successor_rrdi7 character varying(30) ,
  termination_date date,
  country_1 character varying(50) ,
  number_street character varying(100) ,
  address_2 character varying(100) ,
  zip character varying(15) ,
  city character varying(50) ,
  cedex_code character varying ,
  main_phone character varying(20) ,
  main_fax character varying(20) ,
  create_date TIMESTAMP,
  create_by character varying(100) ,
  change_date TIMESTAMP,
  change_by character varying(100) 
)
WITH (
    OIDS = FALSE
)
;




CREATE INDEX idx_mig_ifdb_dealer_lookup
 ON mig_ifdb_dealer USING btree
    (dealer_id  ASC NULLS LAST)
    ;
  	

 