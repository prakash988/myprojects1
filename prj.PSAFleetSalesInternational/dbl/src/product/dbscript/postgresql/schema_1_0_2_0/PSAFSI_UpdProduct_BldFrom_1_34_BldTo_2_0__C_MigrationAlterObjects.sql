ALTER TABLE mig_account_ifdb
    RENAME citroen_ds_account_id TO citroen_account_id;
	
ALTER TABLE mig_account_ifdb
    RENAME psa_account_id TO ds_account_id;

ALTER TABLE mig_protocol_ifdb DROP CONSTRAINT ak_mig_protocol_ifdb_f_e_1;

ALTER TABLE mig_protocol_ifdb
    ADD CONSTRAINT ak_mig_protocol_ifdb_f_e_1 UNIQUE (protocol_id, account_id, promo_code, ov_model, valid_from);

alter table mig_account_ifdb
  add nomigrate smallint NULL;

CREATE INDEX idx_mig_contact_ifdb_lookup_1
    ON mig_contact_ifdb USING btree
    (id_mig_contact_ifdb ASC NULLS LAST)
;