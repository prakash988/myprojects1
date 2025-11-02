/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


DROP VIEW v_external_cronos_sale
;
CREATE VIEW v_external_cronos_sale
 AS

select 
  cf1x.cronos_cf1x_id as cronos_cf1x_id,
  cf1x.market_mandant_id as market_mandant_id,
  case when cf1x.num_aff is null then 'Indirect' else 'Direct' end as sales_type,
  cf1x.ccf as order_number,
  case when cf1x.num_aff is null then cf1x.date_creation_bdc else af1x.date_bdc end as order_date,
  case when cf1x.num_aff is null then cf1x.co_cdc_proto_id_prt else af1x.code_proto end as protocol_code,
  case when cf1x.num_aff is null then ecdc.co_en_code else null end as dealer_number,
  case when cf1x.num_aff is null then cf1x.promo1 else af1x.ope_promo1 end as promo_code_1,
  case when cf1x.num_aff is null then cf1x.promo2 else af1x.ope_promo2 end as promo_code_2,
  case when cf1x.num_aff is null then cf1x.canal else af1x.canal end as channel,
  case when cf1x.num_aff is null then cf1x.ss_canal else af1x.ss_canal end as sub_channel,
  case when cf1x.num_aff is null then cf1x.ss_ss_canal else af1x.ss_ss_canal end as sub_sub_channel,
  case when cf1x.num_aff is null then cf1x.co_cdc_rem_por_b2b else dt1x.dt_discount end as b2b_discount,
  cf1x.num_aff as deal_number,
  case when cf1x.num_aff is null then null else af1x.pt_buyback_type end as buyback_type,
  ve1x.caf as caf,
  ve1x.vin as vin,
  ti1x.version as lcdv_code,
  ve1x.num_immat as registration_number,
  ve1x.date_immat as registration_date,
  case when cf1x.num_aff is null then ve1x.date_vente else lo1x.date_liv_lot end as sales_date,
  case when cf1x.num_aff is null then ve1x.date_annul_vente else af1x.date_annulation end as sales_cancellation_date,
  cf1x.titre as ti1x_id, 
  c_cf2x.entreprise as contact_company_name,
  c_cf2x.tva as contact_tva,
  rc_cf2x.entreprise as r_contact_company_name,
  rc_cf2x.tva as r_contact_tva,
  case when cf1x.num_aff is null then null else af1x.client end as direct_customer_rrdi,
  case when cf1x.num_aff is null then null else af1x.od_leaser_en_code end as direct_leaser_customer_rrdi,
  case when cf1x.num_aff is null then null else af1x.psv_souscrip_proto end as subscriber_direct_customer_rrdi,
  cf1x.last_external_system_log_id as cf1x_last_external_system_log_id,
  c_cf2x.last_external_system_log_id as contact_cf2x_last_external_system_log_id,
  rc_cf2x.last_external_system_log_id as r_contact_cf2x_last_external_system_log_id,
  af1x.last_external_system_log_id as af1x_last_external_system_log_id,
  ecdc.last_external_system_log_id as ecdc_last_external_system_log_id,
  ve1x.last_external_system_log_id as ve1x_last_external_system_log_id,
  la1x.last_external_system_log_id as la1x_last_external_system_log_id,
  dt1x.last_external_system_log_id as dt1x_last_external_system_log_id,
  lo1x.last_external_system_log_id as lo1x_last_external_system_log_id

from esy_cronos_cf1x cf1x
     left outer join esy_cronos_cf2x c_cf2x on (c_cf2x.market_mandant_id = cf1x.market_mandant_id and c_cf2x.ccf = cf1x.ccf and c_cf2x.type = 'CONTACT')
     left outer join esy_cronos_cf2x rc_cf2x on (rc_cf2x.market_mandant_id = cf1x.market_mandant_id and rc_cf2x.ccf = cf1x.ccf and rc_cf2x.type = 'R_CONTACT')
     left outer join esy_cronos_af1x af1x on (af1x.market_mandant_id = cf1x.market_mandant_id and af1x.num_aff = cf1x.num_aff)
     left outer join esy_cronos_ecdc ecdc on (ecdc.market_mandant_id = cf1x.market_mandant_id and ecdc.co_number = cf1x.ccf)     
     left outer join esy_cronos_ve1x ve1x on (ve1x.market_mandant_id = cf1x.market_mandant_id and ve1x.car = cf1x.car)
     left outer join 
      (select x.market_mandant_id, x.id, x.version 
       from esy_cronos_ti1x x
       group by x.market_mandant_id, x.id, x.version) ti1x on (ti1x.market_mandant_id = cf1x.market_mandant_id and ti1x.id = cf1x.titre)
     left outer join esy_cronos_la1x la1x on (la1x.market_mandant_id = cf1x.market_mandant_id and la1x.num_aff = cf1x.num_aff and la1x.num_lig_aff = cf1x.num_ligne_aff)
     left outer join esy_cronos_dt1x dt1x on (dt1x.market_mandant_id = la1x.market_mandant_id and dt1x.dt_od_number = la1x.num_aff and dt1x.dt_dl_number = la1x.num_lig_aff and dt1x.dt_code = ti1x.version)
     left outer join esy_cronos_lo1x lo1x on (lo1x.market_mandant_id = cf1x.market_mandant_id and lo1x.num_aff = cf1x.num_aff and lo1x.num_lot_aff = cf1x.num_lot)


;

