/*
  Create migration sequences

  (c) 2021 Baader Computer, Alena Cernikova, Artur Linhart

*/


/*mig_account_from_excel SEQUENCE*/

CREATE SEQUENCE s_mig_account_from_excel
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;


/*mig_account_owner_from_excel SEQUENCE*/

CREATE SEQUENCE s_mig_account_owner_from_excel
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;


/*mig_contact_from_excel SEQUENCE*/

CREATE SEQUENCE s_mig_contact_from_excel
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

/*mig_product_from_excel SEQUENCE*/

CREATE SEQUENCE s_mig_product_from_excel
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

/*mig_promo_code SEQUENCE*/

CREATE SEQUENCE s_mig_promo_codes_from_excel
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;


/*mig_protocol_from_excel SEQUENCE*/

CREATE SEQUENCE s_mig_protocol_from_excel
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

/*mig_car_pool SEQUENCE*/

CREATE SEQUENCE s_mig_car_pool_from_excel
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

/*mig_protocol_leaser SEQUENCE*/

CREATE SEQUENCE s_mig_protocol_leaser_from_excel
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;
