/*
  Create migration tables

  (c) 2021 Baader Computer, Alena Cernikova, Artur Linhart

*/



/*mig_account_fom_excel*/

CREATE TABLE mig_account_from_excel
(
    id_mig_account_from_excel integer NOT NULL DEFAULT nextval('s_mig_account_from_excel'::regclass),
    dcu_customer_id integer,
    account_id text COLLATE pg_catalog."default",
    psa_account_id text COLLATE pg_catalog."default",
    peugeot_account_id text COLLATE pg_catalog."default",
    citroen_ds_account_id text COLLATE pg_catalog."default",
    opel_account_id text COLLATE pg_catalog."default",
    customer_legal_name text COLLATE pg_catalog."default",
    customer_national_ident text COLLATE pg_catalog."default",
    ap_arcad text COLLATE pg_catalog."default",
    ac_arcad text COLLATE pg_catalog."default",
    ov_arcad text COLLATE pg_catalog."default",
    validated text COLLATE pg_catalog."default",
    account_owner text COLLATE pg_catalog."default",
    account_name text COLLATE pg_catalog."default",
    parent_account text COLLATE pg_catalog."default",
    account_type text COLLATE pg_catalog."default",
    account_perimeter text COLLATE pg_catalog."default",
    account_category text COLLATE pg_catalog."default",
    account_currency text COLLATE pg_catalog."default",
    web_site text COLLATE pg_catalog."default",
    brand text COLLATE pg_catalog."default",
    market_country text COLLATE pg_catalog."default",
    industry text COLLATE pg_catalog."default",
    national_activity_code text COLLATE pg_catalog."default",
    out_of_business text COLLATE pg_catalog."default",
    business_classification text COLLATE pg_catalog."default",
    employee_count text COLLATE pg_catalog."default",
    national_turnover text COLLATE pg_catalog."default",
    account_status text COLLATE pg_catalog."default",
    traffic_light text COLLATE pg_catalog."default",
    customer_traffic_light_comment text COLLATE pg_catalog."default",
    nat_brand_experience text COLLATE pg_catalog."default",
    customer_branch_experience_comment text COLLATE pg_catalog."default",
    invoicing text COLLATE pg_catalog."default",
    first_contact_date text COLLATE pg_catalog."default",
    account_source text COLLATE pg_catalog."default",
    is_psa_supplier text COLLATE pg_catalog."default",
    supplier_turnover text COLLATE pg_catalog."default",
    country text COLLATE pg_catalog."default",
    street text COLLATE pg_catalog."default",
    street_number character varying(20) COLLATE pg_catalog."default",
    customer_address_2 text COLLATE pg_catalog."default",
    zip text COLLATE pg_catalog."default",
    city text COLLATE pg_catalog."default",
    province text COLLATE pg_catalog."default",
    cedex text COLLATE pg_catalog."default",
    main_phone text COLLATE pg_catalog."default",
    main_fax text COLLATE pg_catalog."default",
    leaser text COLLATE pg_catalog."default",
    client_deatil text COLLATE pg_catalog."default",
    merge text COLLATE pg_catalog."default",
    is_public_company text COLLATE pg_catalog."default",
    priority text COLLATE pg_catalog."default",
    row_nr integer
)
    WITH (
        OIDS = FALSE
        )
;

CREATE INDEX idx_mig_account_from_excel_lookup
    ON mig_account_from_excel USING btree
    (opel_account_id COLLATE pg_catalog."default" ASC NULLS LAST);


/*mig_account_owner_from_excel*/
CREATE TABLE mig_account_owner_from_excel
(
    id_mig_account_owner_from_excel integer NOT NULL DEFAULT nextval('s_mig_account_owner_from_excel'::regclass),
    dsy_user_id integer,
    account_owner_user_id text COLLATE pg_catalog."default",
    first_name text COLLATE pg_catalog."default",
    surname text COLLATE pg_catalog."default",
    type text COLLATE pg_catalog."default",
    brand text COLLATE pg_catalog."default",
    district text COLLATE pg_catalog."default",
    row_nr bigint
)
    WITH (
        OIDS = FALSE
        )
;


CREATE INDEX idx_mig_account_owner_from_excel_lookup
    ON mig_account_owner_from_excel USING btree
    (account_owner_user_id COLLATE pg_catalog."default" ASC NULLS LAST);



/*mig_contact_from_excel*/
CREATE TABLE mig_contact_from_excel
(
    id_mig_contact_from_excel integer NOT NULL DEFAULT nextval('s_mig_contact_from_excel'::regclass),
    dcu_customer_person_id integer,
    account_id text COLLATE pg_catalog."default",
    first_name text COLLATE pg_catalog."default",
    surname text COLLATE pg_catalog."default",
    salutation text COLLATE pg_catalog."default",
    position text COLLATE pg_catalog."default",
    cellphone text COLLATE pg_catalog."default",
    email text COLLATE pg_catalog."default",
    phone text COLLATE pg_catalog."default",
    fax text COLLATE pg_catalog."default",
    street character varying(50) COLLATE pg_catalog."default",
    number_street text COLLATE pg_catalog."default",
    city text COLLATE pg_catalog."default",
    zip text COLLATE pg_catalog."default",
    country text COLLATE pg_catalog."default",
    spoken_language text COLLATE pg_catalog."default",
    row_nr bigint,
    exists_account_id boolean
)
    WITH (
        OIDS = FALSE
        )
;

CREATE INDEX idx_mig_contact_from_excel_lookup
    ON mig_contact_from_excel USING btree
    (account_id COLLATE pg_catalog."default" ASC NULLS LAST, first_name COLLATE pg_catalog."default" ASC NULLS LAST, surname COLLATE pg_catalog."default" ASC NULLS LAST);




/*mig_product_from_excel*/
CREATE TABLE mig_product_from_excel
(
    id_mig_product_from_excel integer NOT NULL DEFAULT nextval('s_mig_product_from_excel'::regclass),
    psafsi_id integer,
    ov_model_code text COLLATE pg_catalog."default",
    model_description text COLLATE pg_catalog."default",
    model_name text COLLATE pg_catalog."default",
    fs_model_id text COLLATE pg_catalog."default",
    row_nr bigint
)
    WITH (
        OIDS = FALSE
        )
;

CREATE INDEX idx_mig_product_from_excel_lookup
    ON mig_product_from_excel USING btree
    (ov_model_code COLLATE pg_catalog."default" ASC NULLS LAST);



/*mig_promo_codes*/
CREATE TABLE mig_promo_codes_from_excel
(
    id_mig_promo_codes_from_excel integer NOT NULL DEFAULT nextval('s_mig_promo_codes_from_excel'::regclass),
    dpr_protocol_id integer,
    dpr_protocol_promo_code_id integer,
    protocol_id text COLLATE pg_catalog."default",
    promo_code_orig text COLLATE pg_catalog."default",
    promocode text COLLATE pg_catalog."default",
    market_mandant_id integer
)
    WITH (
        OIDS = FALSE
        )
;

CREATE INDEX idx_mig_promo_codes_from_excel_lookup
    ON mig_promo_codes_from_excel USING btree
    (protocol_id COLLATE pg_catalog."default" ASC NULLS LAST);




/*mig_protocol_from_excel*/
CREATE TABLE mig_protocol_from_excel
(
    id_mig_protocol_from_excel integer NOT NULL DEFAULT nextval('s_mig_protocol_from_excel'::regclass),
    dpr_protocol_base_condition_id integer,
    dpr_protocol_car_model integer,
    dpr_protocol_id integer,
    protocol_id text COLLATE pg_catalog."default",
    market text COLLATE pg_catalog."default",
    account_id text COLLATE pg_catalog."default",
    national_id text COLLATE pg_catalog."default",
    client text COLLATE pg_catalog."default",
    brand2 text COLLATE pg_catalog."default",
    protocol_level text COLLATE pg_catalog."default",
    sales_type text COLLATE pg_catalog."default",
    promo_code text COLLATE pg_catalog."default",
    busines_type text COLLATE pg_catalog."default",
    buy_back_type text COLLATE pg_catalog."default",
    ov_model text COLLATE pg_catalog."default",
    model_name text COLLATE pg_catalog."default",
    remarks text COLLATE pg_catalog."default",
    row_nr bigint,
    valid_from timestamp without time zone,
    valid_till timestamp without time zone,
    base_condition_info text COLLATE pg_catalog."default",
    discount double precision
)
    WITH (
        OIDS = FALSE
        )
;

CREATE INDEX idx_mig_protocol_from_excel_lookup
    ON mig_protocol_from_excel USING btree
    (protocol_id COLLATE pg_catalog."default" ASC NULLS LAST);

/*mig_car_pool_from_excel*/
CREATE TABLE mig_car_pool_from_excel
(
    id_mig_car_pool_from_excel integer NOT NULL DEFAULT nextval('s_mig_car_pool_from_excel'::regclass),
    dcu_customer_car_pool_profile_id integer,
    account_id text COLLATE pg_catalog."default",
    segment text COLLATE pg_catalog."default",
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
    ford integer
)
    WITH (
        OIDS = FALSE
        )
;

/*mig_protocol_leaser_from_excel*/
CREATE TABLE mig_protocol_leaser_from_excel
(
    id_mig_protocol_leaser_from_excel integer NOT NULL DEFAULT nextval('s_mig_protocol_leaser_from_excel'::regclass),
    dpr_protocol_leaser_id integer,
    dcu_customer_leaser_id integer,
    account_id_leaser text COLLATE pg_catalog."default",
    protocol_id_customer text COLLATE pg_catalog."default",
    leaser_name text COLLATE pg_catalog."default"
)
    WITH (
        OIDS = FALSE
        )
;