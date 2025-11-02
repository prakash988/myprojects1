--constraint on mig_protocol_from_excel

ALTER TABLE public.mig_protocol_from_excel DROP CONSTRAINT ak_mig_protocol_f_e_1;

ALTER TABLE public.mig_protocol_from_excel
    ADD CONSTRAINT ak_mig_protocol_f_e_1 UNIQUE (protocol_id, market, account_id, promo_code, ov_model);

	
ALTER TABLE public.mig_protocol_from_excel
    ADD CONSTRAINT pk_mig_protocol_from_excel_id PRIMARY KEY (id_mig_protocol_from_excel);

	
ALTER TABLE public.mig_account_owner_from_excel
    ADD COLUMN market character varying(10);
	
ALTER TABLE public.mig_protocol_leaser_from_excel
    ADD COLUMN market character varying(10);