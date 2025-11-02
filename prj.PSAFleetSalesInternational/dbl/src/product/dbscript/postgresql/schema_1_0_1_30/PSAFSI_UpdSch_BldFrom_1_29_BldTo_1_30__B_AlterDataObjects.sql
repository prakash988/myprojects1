/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_esy_cronos_af1x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_dt1x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_dp1x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_la1x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_en1x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_cf1x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_cf2x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_ti1x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_ve1x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_cr1x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_esy_cronos_ecdc
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE esy_cronos_af1x(
 cronos_af1x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 num_aff Character varying(10) NOT NULL,
 date_bdc Timestamp(3),
 ref_cli Character varying(20),
 ref_int Character varying(20),
 vip_taxi_amb Character varying(1),
 client Character varying(7),
 code_proto Character varying(30),
 url_proto Character varying(200),
 canal Character varying(30),
 ss_canal Character varying(30),
 ss_ss_canal Character varying(30),
 user_creation Character varying(8),
 date_creation Timestamp(3),
 date_modif Timestamp(3),
 user_modif Character varying(8),
 date_annulation Timestamp(3),
 user_annulation Character varying(8),
 date_liv_souh Timestamp(3),
 contact Character varying(20),
 mode_acq Character varying(30),
 type_servi Character varying(1),
 date_liv_ann Timestamp(3),
 aff_fac Character varying(1),
 eotp_remise_princ Character varying(30),
 eotp_remise_excep Character varying(30),
 ope_promo1 Character varying(2),
 ope_promo2 Character varying(2),
 commentaire_pf Character varying(140),
 commentaire_client Character varying(140),
 commentaire_distri Character varying(140),
 nb_vhl Character varying(5),
 code_flotte Character varying(6),
 statut Character varying(1),
 psv_souscrip_proto Character varying(7),
 rd_label Character varying(12),
 od_adm_project_code Character varying(15),
 od_adm_offer_ident Character varying(15),
 od_leaser_en_code Character varying(7),
 pt_buyback_type Character varying(1),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_af1x_1 ON esy_cronos_af1x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_af1x_2 ON esy_cronos_af1x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_af1x ADD CONSTRAINT pk_esy_cronos_af1x PRIMARY KEY (cronos_af1x_id)
;

ALTER TABLE esy_cronos_af1x ADD CONSTRAINT ak_esy_cronos_af1x UNIQUE (market_mandant_id,num_aff)
;

CREATE TRIGGER ti_esy_cronos_af1x
  BEFORE INSERT
  ON esy_cronos_af1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_af1x
  BEFORE UPDATE
  ON esy_cronos_af1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_dt1x(
 cronos_dt1x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 dt_id Character varying(20) NOT NULL,
 dt_code Character varying(16),
 dt_label Character varying(256),
 dt_price Character varying(11),
 dt_discount Character varying(11),
 dt_od_number Character varying(10),
 dt_dl_number Character varying(5),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_dt1x_1 ON esy_cronos_dt1x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_dt1x_2 ON esy_cronos_dt1x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_dt1x ADD CONSTRAINT pk_esy_cronos_dt1x PRIMARY KEY (cronos_dt1x_id)
;

ALTER TABLE esy_cronos_dt1x ADD CONSTRAINT ak_esy_cronos_dt1x_1 UNIQUE (market_mandant_id,dt_id)
;

CREATE TRIGGER ti_esy_cronos_dt1x
  BEFORE INSERT
  ON esy_cronos_dt1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_dt1x
  BEFORE UPDATE
  ON esy_cronos_dt1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_dp1x(
 cronos_dp1x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 dp_id Character varying(20) NOT NULL,
 dp_rd_code Character varying(16),
 dp_ld_value Character varying(256),
 dp_purchasing_price Numeric(12,2),
 dp_selling_price Numeric(12,2),
 dp_outgoings Character varying(10),
 dp_eotp Character varying(30),
 dp_od_number Character varying(10),
 dp_dl_number Character varying(5),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_dp1x_1 ON esy_cronos_dp1x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_dp1x_2 ON esy_cronos_dp1x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_dp1x ADD CONSTRAINT pk_esy_cronos_dp1x PRIMARY KEY (cronos_dp1x_id)
;

ALTER TABLE esy_cronos_dp1x ADD CONSTRAINT ak_esy_cronos_dp1x_1 UNIQUE (market_mandant_id,dp_id)
;

CREATE TRIGGER ti_esy_cronos_dp1x
  BEFORE INSERT
  ON esy_cronos_dp1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_dp1x
  BEFORE UPDATE
  ON esy_cronos_dp1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_la1x(
 cronos_la1x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 num_aff Character varying(10) NOT NULL,
 num_lig_aff Character varying(5) NOT NULL,
 id_titre Character varying(15),
 nb_veh Character varying(5),
 commentaire Character varying(140),
 type_fiche_prix Character varying(1),
 delai_paiement Character varying(5),
 montant_remise_ex Character varying(11),
 libelle_remise_ex Character varying(256),
 texte_bas_fac Character varying(420),
 montant_valo Character varying(11),
 statut_valo Character varying(1),
 date_maj_valo Timestamp(3),
 user_creation Character varying(8),
 date_creation Timestamp(3),
 date_modif Timestamp(3),
 user_modif Character varying(8),
 psv_demandeur Character varying(7),
 psv_facture Character varying(7),
 psv_bene_vente Character varying(7),
 date_annulation_aff Timestamp(3),
 user_annulation Character varying(8),
 options_creation Character varying(1000),
 statut Character varying(1),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_la1x_1 ON esy_cronos_la1x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_la1x_2 ON esy_cronos_la1x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_la1x ADD CONSTRAINT pk_esy_cronos_la1x PRIMARY KEY (cronos_la1x_id)
;

ALTER TABLE esy_cronos_la1x ADD CONSTRAINT ak_esy_cronos_la1x_1 UNIQUE (market_mandant_id,num_aff,num_lig_aff)
;

CREATE TRIGGER ti_esy_cronos_la1x
  BEFORE INSERT
  ON esy_cronos_la1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_la1x
  BEFORE UPDATE
  ON esy_cronos_la1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_en1x(
 cronos_en1x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 code_enti Character varying(7) NOT NULL,
 raison_sociale Character varying(128),
 id_fiscal Character varying(16),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_en1x_1 ON esy_cronos_en1x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_en1x_2 ON esy_cronos_en1x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_en1x ADD CONSTRAINT pk_esy_cronos_en1x PRIMARY KEY (cronos_en1x_id)
;

ALTER TABLE esy_cronos_en1x ADD CONSTRAINT ak_esy_cronos_en1x_1 UNIQUE (market_mandant_id,code_enti)
;

CREATE TRIGGER ti_esy_cronos_en1x
  BEFORE INSERT
  ON esy_cronos_en1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_en1x
  BEFORE UPDATE
  ON esy_cronos_en1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_cf1x(
 cronos_cf1x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 ccf Character varying(8) NOT NULL,
 type Character varying(2),
 car Character varying(6),
 user_creation Character varying(8),
 date_creation Timestamp(3),
 user_modif Character varying(8),
 date_modif Timestamp(3),
 user_modif_servi Character varying(8),
 date_modif_servi Timestamp(3),
 date_annul Timestamp(3),
 motif_annul Character varying(10),
 bdc Character varying(8),
 num_dossier Character varying(20),
 psv Character varying(7),
 apporteur_affaires Character varying(7),
 code_vendeur Character varying(12),
 canal Character varying(30),
 ss_canal Character varying(30),
 ss_ss_canal Character varying(30),
 date_liv_annoncee Timestamp(3),
 ind_flag_tot Character varying(1),
 origine Character varying(30),
 observations Character varying(10),
 type_client Character varying(1),
 filler Character varying(1),
 num_aff Character varying(10),
 num_ligne_aff Character varying(5),
 instruction Character varying(1),
 num_contrat_fin Character varying(20),
 date_contrat_fin Timestamp(3),
 mode_paiement Character varying(30),
 date_creation_bdc Timestamp(3),
 date_ann_sys_rds Timestamp(3),
 date_ann_saisie_bdc Timestamp(3),
 date_ann_sys_ccf Timestamp(3),
 date_ann_saisie_ccf1 Timestamp(3),
 date_ann_saisie_ccf Timestamp(3),
 titre Character varying(15),
 date_ann_servi3 Timestamp(3),
 promo1 Character varying(2),
 promo2 Character varying(2),
 flotte Character varying(6),
 remise Character varying(13),
 ancien_vhl Character varying(1),
 reprise_ancien_vhl Character varying(1),
 vin_repris Character varying(17),
 marque_repris Character varying(30),
 modele Character varying(200),
 am Character varying(6),
 typutil_ccf Character varying(1),
 num_lot Character varying(5),
 ccf_vs Boolean,
 co_vs_ocvs Character varying(10),
 co_vs_park Character varying(4),
 co_vs_manager_code Character varying(2),
 co_vs_centre_anim Character varying(5),
 co_vs_use_mode Character varying(2),
 indicateur_vcg Boolean,
 co_funded_battery Boolean,
 co_renter_cust_type Character varying(1),
 co_trn_codigo_out Character varying(8),
 co_cli_c1st_id Character varying(18),
 co_oxc_avantage Numeric(12,2),
 co_pai_prixcataloht Numeric(12,2),
 co_pai_prixcatalottc Numeric(12,2),
 co_pai_prixnetht Numeric(12,2),
 co_pai_prixnetttc Numeric(12,2),
 co_cdc_rem_por_glob Numeric(12,2),
 co_cdc_rem_por_b2b Numeric(12,2),
 co_cdc_mont_ht_b2b Numeric(12,2),
 co_cdc_mont_ttc_b2b Numeric(12,2),
 co_cdc_mont_ht_glob Numeric(12,2),
 co_cdc_mont_ttc_glob Numeric(12,2),
 co_cdc_proto_id_prt Character varying(30),
 co_oxc_typeacquis Integer,
 co_sfi_codsocfinan Character varying(3),
 co_cli_numero_ra Character varying(6),
 co_cdc_commde_leaser Character varying(30),
 co_cdc_contremarque Character varying(64),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_cf1x_1 ON esy_cronos_cf1x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_cf1x_2 ON esy_cronos_cf1x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_cf1x ADD CONSTRAINT pk_esy_cronos_cf1x PRIMARY KEY (cronos_cf1x_id)
;

ALTER TABLE esy_cronos_cf1x ADD CONSTRAINT ak_esy_cronos_cf1x_2 UNIQUE (market_mandant_id,ccf)
;

CREATE TRIGGER ti_esy_cronos_cf1x
  BEFORE INSERT
  ON esy_cronos_cf1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_cf1x
  BEFORE UPDATE
  ON esy_cronos_cf1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_cf2x(
 cronos_cf2x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 ccf Character varying(8) NOT NULL,
 type Character varying(10) NOT NULL,
 civil Character varying(30),
 nom Character varying(120),
 prenom Character varying(60),
 entreprise Character varying(60),
 societe_mere Character varying(200),
 secteur Character varying(30),
 tva Character varying(15),
 ad Character varying(38),
 complement_ad Character varying(280),
 province_ad Character varying(128),
 cp_ad Character varying(24),
 ville_ad Character varying(128),
 pays_ad Character varying(32),
 profession Character varying(30),
 langue Character varying(30),
 date_naissance Timestamp(3),
 num_secu Character varying(64),
 prog_fidel Character varying(30),
 tel_port_perso Character varying(80),
 tel_fixe_pro Character varying(80),
 tel_fixe_perso Character varying(80),
 mail_perso Character varying(160),
 mail_pro Character varying(160),
 type_ccf Character varying(2),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_cf2x_1 ON esy_cronos_cf2x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_cf2x_2 ON esy_cronos_cf2x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_cf2x ADD CONSTRAINT pk_esy_cronos_cf2x PRIMARY KEY (cronos_cf2x_id)
;

ALTER TABLE esy_cronos_cf2x ADD CONSTRAINT ak_esy_cronos_cf2x_1 UNIQUE (market_mandant_id,ccf,type)
;

CREATE TRIGGER ti_esy_cronos_cf2x
  BEFORE INSERT
  ON esy_cronos_cf2x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_cf2x
  BEFORE UPDATE
  ON esy_cronos_cf2x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_ti1x(
 cronos_ti1x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 id Character varying(15) NOT NULL,
 version Character varying(16),
 hab_ext Character varying(4),
 hab_int Character varying(4),
 option Character varying(7) NOT NULL,
 groupante Character varying(7),
 ind_confid Character varying(1),
 ind_visi_reseau Character varying(1),
 ind_gv Character varying(1),
 ind_ssl Character varying(1),
 ind_vpvu Character varying(1),
 ind_etranger Character varying(1),
 ind_modif_reseau Character varying(1),
 ind_visi_flotte Character varying(1),
 statut_tit_groupante Character varying(1),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_ti1x_1 ON esy_cronos_ti1x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_ti1x_2 ON esy_cronos_ti1x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_ti1x ADD CONSTRAINT pk_esy_cronos_ti1x PRIMARY KEY (cronos_ti1x_id)
;

ALTER TABLE esy_cronos_ti1x ADD CONSTRAINT ak_esy_cronos_ti1x_1 UNIQUE (market_mandant_id,id,option)
;

CREATE TRIGGER ti_esy_cronos_ti1x
  BEFORE INSERT
  ON esy_cronos_ti1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_ti1x
  BEFORE UPDATE
  ON esy_cronos_ti1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_ve1x(
 cronos_ve1x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 caf Character varying(8),
 date_annulation Timestamp(3),
 car Character varying(6) NOT NULL,
 vin Character varying(17),
 pos_log Character varying(3),
 pos_log_simpl Character varying(2),
 titre Character varying(15),
 titre_ec_modif Character varying(1),
 ref_loc Character varying(10),
 nre Character varying(20),
 attributs_gestion Character varying(350),
 num_moteur Character varying(11),
 homologue Character varying(1),
 contremarque Character varying(5),
 service_resp Character varying(7),
 periode_imputation Character varying(8),
 up Character varying(2),
 crise Character varying(1),
 date_prev_extr Timestamp(3),
 date_extr Timestamp(3),
 date_prev_rep Timestamp(3),
 date_rep Timestamp(3),
 date_efer Timestamp(3),
 date_smon Timestamp(3),
 date_prod Timestamp(3),
 ano_carter Character varying(5),
 date_ecom_prev Timestamp(3),
 date_ecom Timestamp(3),
 date_prev_mad_pays Timestamp(3),
 date_mad_pays Timestamp(3),
 exp_directe Character varying(1),
 date_arrivee_parc Timestamp(3),
 parc Character varying(9),
 avarie Character varying(1),
 date_sortie_parc Timestamp(3),
 transport_hors_zone Character varying(1),
 date_aad_prev Timestamp(3),
 date_aad_t Timestamp(3),
 lieu_aad_t_psv Character varying(7),
 lieu_aad_t_occu Character varying(2),
 avarie_aad_t Character varying(1),
 reserve_aad_t Character varying(1),
 date_aad_c Timestamp(3),
 lieu_aad_c_psv Character varying(7),
 lieu_aad_c_occu Character varying(2),
 avarie_aad_c Character varying(1),
 reserve_aad_c Character varying(1),
 code_agios Character varying(20),
 sd Character varying(10),
 date_entree_sd Timestamp(3),
 code_reserve Character varying(3),
 date_modif_reserve Timestamp(3),
 desc_mise_en_sd Character varying(50),
 blc_qual Character varying(1),
 num_dossier_qual Character varying(5),
 date_prev_deblc_qual Timestamp(3),
 date_deblc_qual Timestamp(3),
 date_oe2 Timestamp(3),
 oe1_fige Character varying(1),
 oe2_fige Character varying(1),
 date_mad_pdv Timestamp(3),
 ind_ad_oe2_non_vn Character varying(1),
 date_prev_pk_stock Timestamp(3),
 parc_stock Character varying(9),
 date_arr_pk_stock Timestamp(3),
 date_call_off Timestamp(3),
 user_call_off Character varying(8),
 oe3_fige Character varying(1),
 date_modif_call_off Timestamp(3),
 user_modif_call_off Character varying(8),
 date_arrivee_souh Timestamp(3),
 date_sortie_pk_stock Timestamp(3),
 ad_liv_souh_psv Character varying(7),
 ad_liv_souh_occu Character varying(2),
 ind_ad_oe3_non_vn Character varying(1),
 date_vente Timestamp(3),
 date_annul_vente Timestamp(3),
 ddg Character varying(8),
 date_immat Timestamp(3),
 num_immat Character varying(10),
 date_decla_revente Timestamp(3),
 date_revente Timestamp(3),
 num_immat_vo Character varying(10),
 date_immat_vo Timestamp(3),
 date_annul_revente Timestamp(3),
 statut_caf Character varying(1),
 statut_vin Character varying(1),
 inddemo Character varying(1),
 topvead Character varying(2),
 ve_sale_reg_date Timestamp(3),
 ve_sale_reg_number Character varying(10),
 wty_start_dt_auto Character varying(1),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_ve1x_1 ON esy_cronos_ve1x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_ve1x_2 ON esy_cronos_ve1x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_ve1x ADD CONSTRAINT pk_esy_cronos_ve1x PRIMARY KEY (cronos_ve1x_id)
;

ALTER TABLE esy_cronos_ve1x ADD CONSTRAINT ak_esy_cronos_ve1x_1 UNIQUE (market_mandant_id,car)
;

CREATE TRIGGER ti_esy_cronos_ve1x
  BEFORE INSERT
  ON esy_cronos_ve1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_ve1x
  BEFORE UPDATE
  ON esy_cronos_ve1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_cr1x(
 cronos_cr1x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 numcar Character varying(6) NOT NULL,
 psv_demandeur Character varying(7),
 psv_livreur Character varying(7),
 psv_bene_vene Character varying(7),
 adliv_psv Character varying(7),
 adliv_occu Character varying(2),
 date_liv_acceptee Timestamp(3),
 date_liv_prevue Timestamp(3),
 date_liv_annoncee Timestamp(3),
 user_creation Character varying(8),
 date_creation Timestamp(3),
 user_modif Character varying(8),
 date_modif Timestamp(3),
 user_modif_titre Character varying(8),
 date_modif_titre Timestamp(3),
 user_annulation Character varying(8),
 date_annulation Timestamp(3),
 motif_annulation Character varying(30),
 observations Character varying(50),
 ind_ve Character varying(1),
 ind_exclu_histo Character varying(1),
 numccf Character varying(8),
 date_liv_ann_servi Timestamp(3),
 date_servi_car_ccf Timestamp(3),
 ind_car_reservee Character varying(1),
 titre_commande Character varying(15),
 titre_servi Character varying(15),
 gv_creation Character varying(1),
 alerte_nongv_prod Character varying(1),
 titre_ec_modif Character varying(1),
 date_servi_car_veh Timestamp(3),
 caf_servie Character varying(8),
 user_modif_servi Character varying(8),
 date_modif_servi Timestamp(3),
 mode_servi Character varying(1),
 stock_solu_servi Character varying(30),
 servi_eq_secrete Character varying(1),
 ind_imposer_titre Character varying(1),
 ind_derive_servi Character varying(1),
 ind_en_bourse Character varying(1),
 ind_bourse_auto Character varying(1),
 user_mise_bourse Character varying(8),
 user_sortie_bourse Character varying(8),
 date_entree_bourse Timestamp(3),
 date_sortie_bourse Timestamp(3),
 cedant Character varying(7),
 preneur Character varying(7),
 comment_cedant Character varying(50),
 nb_demandes Character varying(4),
 statut_blc_fin Character varying(1),
 date_blc_fin Timestamp(3),
 date_deblc_fin Timestamp(3),
 user_deblc_fin Character varying(8),
 motif_deblc_fin Character varying(30),
 comment_deblc_fin Character varying(50),
 valo Character varying(11),
 date_valo Timestamp(3),
 statut_valo Character varying(1),
 ligne_fin Character varying(8),
 code_agios Character varying(20),
 nbj_agios_servi Character varying(3),
 nbj_agios_facture Character varying(3),
 blc_comm Character varying(1),
 date_blc_comm Timestamp(3),
 user_blc_comm Character varying(8),
 motif_blc_comm Character varying(30),
 comment_blc_comm Character varying(50),
 date_prev_deblc_comm Timestamp(3),
 date_deblc_comm Timestamp(3),
 user_deblc_comm Character varying(8),
 duree_deblc_comm Character varying(4),
 blc_la Character varying(1),
 date_blc_la Timestamp(3),
 date_deblc_la Timestamp(3),
 user_deblc_la Character varying(8),
 blc_eq Character varying(1),
 date_blc_eq Timestamp(3),
 typutil_car Character varying(1),
 semlacc Character varying(6),
 semlann Character varying(6),
 semlpre Character varying(6),
 mois_imput Character varying(6),
 date_facture Timestamp(3),
 num_facture Character varying(50),
 montant_facture Character varying(11),
 date_reglement Timestamp(3),
 client_souscripteur Character varying(7),
 date_fixe_agios Timestamp(3),
 or_cust_int_ref Character varying(22),
 bk_label Character varying(50),
 bk_iban Character varying(34),
 or_tbv Boolean,
 or_in_prog Boolean,
 or_tbv_status Character varying(1),
 or_tbv_typ_quota Boolean,
 or_tbv_typ_gam_ant Boolean,
 or_tbv_typ_hors_pdp Boolean,
 or_caf_quota Boolean,
 or_to_date Boolean,
 or_to_date_min_date Timestamp(3),
 or_to_date_min_sem Timestamp(3),
 or_to_date_max_sem Timestamp(3),
 qc_qd_id Character varying(1000),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_cr1x_1 ON esy_cronos_cr1x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_cr1x_2 ON esy_cronos_cr1x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_cr1x ADD CONSTRAINT pk_esy_cronos_cr1x PRIMARY KEY (cronos_cr1x_id)
;

ALTER TABLE esy_cronos_cr1x ADD CONSTRAINT ak_esy_cronos_cr1x_1 UNIQUE (market_mandant_id,numcar)
;

CREATE TRIGGER ti_esy_cronos_cr1x
  BEFORE INSERT
  ON esy_cronos_cr1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_cr1x
  BEFORE UPDATE
  ON esy_cronos_cr1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE esy_cronos_ecdc(
 cronos_ecdc_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 co_en_code Character varying(6),
 fecc_numlivia Character varying(7),
 co_number Character varying(8) NOT NULL,
 fecc_numsvp Character varying(6),
 cn_last_name Character varying(32),
 vt_family_code Character varying(4),
 vt_body_code Character varying(2),
 vt_badge_code Character varying(1),
 vt_engine_code Character varying(2),
 vt_gearbox_code Character varying(1),
 vt_base_code Character varying(2),
 vt_customer_code Character varying(2),
 vt_year_code Character varying(2),
 vt_paint_code Character varying(4),
 vt_trim_code Character varying(4),
 co_creation_date Timestamp(3),
 co_trade_in Character varying(1),
 code_vendeur Character varying(3),
 co_broker Character varying(6),
 co_origin Character varying(1),
 typutil Character varying(1),
 vt_equipments_flat4 Character varying(100),
 vt_commercial Character varying(1),
 fecc_libmoteur Character varying(4),
 fecc_codop1 Character varying(10),
 fecc_codop2 Character varying(10),
 fecc_codop3 Character varying(10),
 fecc_codop4 Character varying(10),
 fecc_codop5 Character varying(10),
 fecc_origop1 Character varying(1),
 fecc_origop2 Character varying(1),
 fecc_origop3 Character varying(1),
 fecc_origop4 Character varying(1),
 fecc_origop5 Character varying(1),
 remise_pourcen Character varying(5),
 co_discount Character varying(12),
 co_promotion_code1 Character varying(2),
 co_promotion_code2 Character varying(2),
 co_dis_channel Character varying(30),
 dis_libelle Character varying(30),
 co_sub_dis_channel Character varying(30),
 subdis_libelle Character varying(30),
 co_ssub_dis_chan Character varying(30),
 ssubdis_libelle Character varying(30),
 vt_equipments4 Character varying(100),
 fecc_numprot Character varying(30),
 fecc_numligprot Character varying(30),
 co_acquisition_type Character varying(1),
 is_deleted Boolean,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_ecdc_1 ON esy_cronos_ecdc (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_ecdc_2 ON esy_cronos_ecdc (last_external_system_log_id)
;

ALTER TABLE esy_cronos_ecdc ADD CONSTRAINT pk_esy_cronos_ecdc PRIMARY KEY (cronos_ecdc_id)
;

ALTER TABLE esy_cronos_ecdc ADD CONSTRAINT ak_esy_cronos_ecdc_1 UNIQUE (market_mandant_id,co_number)
;

CREATE TRIGGER ti_esy_cronos_ecdc
  BEFORE INSERT
  ON esy_cronos_ecdc
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_ecdc
  BEFORE UPDATE
  ON esy_cronos_ecdc
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lca_calculated_car_model_attribute_conditions(
 car_model_id Integer NOT NULL,
 car_line_code Character varying(4),
 car_line_name Character varying(50),
 body_condition Character varying(50),
 is_body_condition_included Boolean NOT NULL,
 design_condition Character varying(50),
 is_design_condition_included Boolean NOT NULL,
 engine_condition Character varying(50),
 is_engine_condition_included Boolean NOT NULL,
 gear_box_condition Character varying(50),
 is_gear_box_condition_included Boolean NOT NULL,
 country_condition Character varying(50),
 is_country_condition_included Boolean NOT NULL,
 customer_segment_condition Character varying(50),
 is_customer_segment_condition_included Boolean NOT NULL,
 model_year_condition Character varying(50),
 is_model_year_condition_included Boolean NOT NULL,
 fuel_type_condition Character varying(50),
 is_fuel_type_condition_included Boolean NOT NULL,
 utilization_type_condition Character varying(50),
 is_utilization_type_condition_included Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lca_calculated_car_model_attribute_conditions ADD CONSTRAINT pk_lca_calculated_car_model_attribute_conditions PRIMARY KEY (car_model_id)
;

CREATE TRIGGER ti_lca_calculated_car_model_attribute_conditions
  BEFORE INSERT
  ON lca_calculated_car_model_attribute_conditions
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_calculated_car_model_attribute_conditions
  BEFORE UPDATE
  ON lca_calculated_car_model_attribute_conditions
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE esy_cronos_af1x ADD CONSTRAINT rel_esy_cronos_af1x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_af1x ADD CONSTRAINT rel_esy_cronos_af1x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_dt1x ADD CONSTRAINT rel_esy_cronos_dt1x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_dt1x ADD CONSTRAINT rel_esy_cronos_dt1x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_dp1x ADD CONSTRAINT rel_esy_cronos_dp1x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_dp1x ADD CONSTRAINT rel_esy_cronos_dp1x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_la1x ADD CONSTRAINT rel_esy_cronos_la1x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_la1x ADD CONSTRAINT rel_esy_cronos_la1x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_en1x ADD CONSTRAINT rel_esy_cronos_en1x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_en1x ADD CONSTRAINT rel_esy_cronos_en1x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_cf1x ADD CONSTRAINT rel_esy_cronos_cf1x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_cf1x ADD CONSTRAINT rel_esy_cronos_cf1x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_cf2x ADD CONSTRAINT rel_esy_cronos_cf2x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_cf2x ADD CONSTRAINT rel_esy_cronos_cf2x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_ti1x ADD CONSTRAINT rel_esy_cronos_ti1x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_ti1x ADD CONSTRAINT rel_esy_cronos_ti1x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_ve1x ADD CONSTRAINT rel_esy_cronos_ve1x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_ve1x ADD CONSTRAINT rel_esy_cronos_ve1x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_cr1x ADD CONSTRAINT rel_esy_cronos_cr1x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_cr1x ADD CONSTRAINT rel_esy_cronos_cr1x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_ecdc ADD CONSTRAINT rel_esy_cronos_ecdc_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_ecdc ADD CONSTRAINT rel_esy_cronos_ecdc_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_calculated_car_model_attribute_conditions ADD CONSTRAINT rel_lca_calculated_car_model_attribute_conditions_1 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
