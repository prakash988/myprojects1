

DROP INDEX idx_mig_account_ifdb_lookup;

CREATE INDEX idx_mig_account_ifdb_lookup_1
    ON public.mig_account_ifdb USING btree
    (account_id  ASC NULLS LAST);

CREATE INDEX idx_mig_account_ifdb_lookup_2
    ON public.mig_account_ifdb USING btree
    (customer_national_ident  ASC NULLS LAST);

DROP INDEX idx_mig_account_from_excel_lookup;

CREATE INDEX idx_mig_account_from_excel_lookup_1
    ON public.mig_account_from_excel USING btree
    (account_id  ASC NULLS LAST);

CREATE INDEX idx_mig_account_from_excel_lookup_2
    ON public.mig_account_from_excel USING btree
    (customer_national_ident  ASC NULLS LAST);


-- already defined:
--CREATE INDEX idx_mig_contact_ifdb_lookup_1
--    ON public.mig_contact_ifdb USING btree
--    (id_mig_contact_ifdb ASC NULLS LAST);

ALTER TABLE public.mig_account_from_excel
    ADD COLUMN national_direct boolean;

 --  public.s_mig_control_file_import

CREATE SEQUENCE public.s_mig_control_file_import
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

--ALTER SEQUENCE public.s_mig_control_file_import
--  OWNER TO psafsi_user;
 
 
 CREATE TABLE public.mig_control_file_import
(
 id_mig_control_file_import integer NOT NULL DEFAULT nextval('s_mig_control_file_import'::regclass)	
, account_id character varying(30)
, account_id_new character varying(30)
, customer_national_ident character varying(30)
, account_owner character varying(80)
, customer_legal_name character varying(100)
, market character varying(50)
, brand character varying(50)
, ap_arcad character varying(30)
, ac_arcad character varying(30)
, processed character varying(30)
, migrate character varying(30)
, account_source character varying(30)
, duplgrp integer
)
;CREATE INDEX idx_mig_control_file_import_lookup
 ON mig_control_file_import
( 
  account_id
);

--ALTER TABLE public.mig_control_file_import
--    OWNER to psafsi_user;
	
ALTER TABLE public.mig_account_ifdb
    add account_id_orig character varying(30);
	
ALTER TABLE public.mig_account_ifdb
    add account_id_new character varying(30);
	
ALTER TABLE public.mig_account_from_excel
    add account_id_orig character varying(30);
	
ALTER TABLE public.mig_account_from_excel
    add account_id_new character varying(30);
	
alter table mig_account_from_excel
  add nomigrate smallint NULL;
  
ALTER TABLE public.mig_account_from_excel
    add control_file integer;
	
ALTER TABLE public.mig_account_ifdb
    add control_file integer;
	
ALTER TABLE public.mig_control_file_import
	add import_start timestamp without time zone;

ALTER TABLE public.mig_control_file_import
	add import_end timestamp without time zone;
	
ALTER TABLE public.mig_account_from_excel
    add processed integer;
	
ALTER TABLE public.mig_account_ifdb
    add processed integer;
	
ALTER TABLE public.mig_account_from_excel
    add parent_account_orig character varying(30);
	
ALTER TABLE public.mig_account_ifdb
    add parent_account_orig character varying(30);
	
ALTER TABLE public.mig_contact_from_excel
    add account_id_orig character varying(30);
	
ALTER TABLE public.mig_contact_ifdb
    add account_id_orig character varying(30);
	
ALTER TABLE public.mig_car_pool_from_excel
    add account_id_orig character varying(30);
	
ALTER TABLE public.mig_car_pool_ifdb
    add account_id_orig character varying(30);
	
ALTER TABLE public.mig_protocol_from_excel
    add account_id_orig character varying(30);
	
ALTER TABLE public.mig_ifdb_opportunity_csv
    add account_id_orig character varying(30);
	
ALTER TABLE public.mig_protocol_leaser_from_excel
    add account_id_orig character varying(30);
	
ALTER TABLE public.mig_protocol_leaser_ifdb
    add account_id_orig character varying(30);
	

