ALTER TABLE public.mig_protocol_from_excel DROP CONSTRAINT ak_mig_protocol_f_e_1;

ALTER TABLE public.mig_protocol_from_excel
    ADD CONSTRAINT ak_mig_protocol_f_e_1 UNIQUE (protocol_id, market, account_id, promo_code, ov_model, valid_from)
    ;


ALTER TABLE public.mig_ifdb_opportunity_csv
    drop to_migrate ;
	
ALTER TABLE public.mig_ifdb_opportunity_csv
    add to_migrate character varying(1);
	
ALTER TABLE public.mig_protocol_ifdb
    add origin_type character varying(1);
	
ALTER TABLE public.mig_protocol_leaser_from_excel
    add role character varying(30);

CREATE SEQUENCE public.s_mig_import_reclid_file
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;



-- DROP TABLE public.import_reclid_file

CREATE TABLE public.mig_import_reclid_file
(
	id integer NOT NULL DEFAULT nextval('s_mig_import_reclid_file'::regclass),
	COMPTE_PA_CODE character varying(30),
	COMPTE_MA_CODE character varying(30),
	CODE_PSV_COURANT character varying(30),
	CODE_IFDB_NAT character varying(30),
	PROTO_PA_CODE character varying(30),
	PROTO_MA_CODE character varying(30),
	DATE_DEBUT_APPLICATION character varying(30),
	DATE_FIN_APPLICATION character varying(30),
	SOUSCRIPTEUR_PARTIE character varying(30),
	CODE_PSV_SOUSCRIPTEUR_PARTIE character varying(30),
	ACCOUNT_ID character varying(30),
	ACCOUNT_ID_RECLID character varying(30),
	Opportunity_ID_IFDB character varying(30),
	Account_ID_IFDB character varying(30),
	protocol_id integer,
	customer_id integer,
	market_mandant_id integer,
	external_customer_id integer,
	customer_rrdi_number_id integer,
	market character varying(30)
)
WITH (
    OIDS = FALSE
)
;

CREATE INDEX px_irf_id
    ON public.mig_import_reclid_file USING btree
    (id  ASC NULLS LAST);

CREATE INDEX idx_ifr_protocol_id
    ON public.mig_import_reclid_file USING btree
    (CODE_IFDB_NAT  ASC NULLS LAST);

CREATE INDEX idx_ifr_customer_id
    ON public.mig_import_reclid_file USING btree
    (customer_id  ASC NULLS LAST);

CREATE INDEX idx_ifr_protocol_id2
    ON public.mig_import_reclid_file USING btree
    (protocol_id  ASC NULLS LAST);

