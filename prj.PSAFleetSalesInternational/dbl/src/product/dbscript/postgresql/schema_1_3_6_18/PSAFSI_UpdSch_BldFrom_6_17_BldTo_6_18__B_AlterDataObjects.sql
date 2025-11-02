/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dfa_financial_approval_number_sequence
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dfa_financial_approval_number_sequence(
 financial_approval_number_sequence_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 year Integer NOT NULL
        CONSTRAINT year_check CHECK ((year >= 1900) and (year <= 2100) ),
 next_financial_approval_type_number Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_number_sequence_1 ON dfa_financial_approval_number_sequence (market_mandant_id)
;

ALTER TABLE dfa_financial_approval_number_sequence ADD CONSTRAINT pk_dfa_financial_approval_number_sequence PRIMARY KEY (financial_approval_number_sequence_id)
;

ALTER TABLE dfa_financial_approval_number_sequence ADD CONSTRAINT ak_dfa_financial_approval_number_sequence_1 UNIQUE (market_mandant_id,year)
;

CREATE TRIGGER ti_dfa_financial_approval_number_sequence
  BEFORE INSERT
  ON dfa_financial_approval_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_number_sequence
  BEFORE UPDATE
  ON dfa_financial_approval_number_sequence
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE ONLY dfa_financial_approval_type_authorization_trn DROP CONSTRAINT check_dfa_financial_approval_type_authorization_trn_1
;
ALTER TABLE dfa_financial_approval_type_authorization_trn ADD CONSTRAINT check_dfa_financial_approval_type_authorization_trn_1 CHECK ((financial_approval_type_version_id is not null and financial_approval_type_authorization_id is null) or
(financial_approval_type_version_id is null and financial_approval_type_authorization_id is not null) or 
(financial_approval_type_version_id is null and financial_approval_type_authorization_id is null));

DROP VIEW v_sales_analysis_for_grid
;
CREATE VIEW v_sales_analysis_for_grid
 AS
select
  s.sale_id as sale_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  s.customer_id as customer_id,
  s.leaser_customer_id as leaser_customer_id,
  s.protocol_id as protocol_id,
  s.protocol_car_model_id as protocol_car_model_id,
  s.dealer_id as dealer_id,
  case when s.deal_number is null then 'Indirect' else 'Direct' end as sales_type,
  case when s.deal_number is not null or pc.promo_code_id is not null then true else false end as is_b2b_sale,
  s.order_number as order_number,
  s.leaser_order_number as leaser_order_number,
  s.order_date as order_date,
  s.protocol_code as protocol_code,
  s.dealer_number as dealer_number,
  s.promo_code_1 as promo_code_1,   
  case when s.deal_number is null then
    case when exists (select 1 from dpr_promo_code pc  
                    where pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1) then true else false 
    end
  else
    case when exists (select 1 from dpr_protocol_promo_code ppc 
                                  join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
                    where ppc.protocol_id = s.protocol_id and pc.promo_code = s.promo_code_1) then true else false 
    end
  end as is_promo_code_1_matching,
  s.promo_code_2 as promo_code_2,    
  s.c1st_channel as c1st_channel,
  s.channel as channel,
  s.sub_channel as sub_channel,
  s.sub_sub_channel as sub_sub_channel,
  s.deal_number as deal_number,     
  s.deal_line_number as deal_line_number,
  s.deal_line_ident as deal_line_ident,
  s.buyback_type as buyback_type,
  s.buyback_type_name as buyback_type_name,     
  s.fleet_code as fleet_code,
  s.payment_method_code as payment_method_code,
  s.promotional_operation_1 as promotional_operation_1,
  s.promotional_operation_2 as promotional_operation_2,
  s.promotional_operation_3 as promotional_operation_3,
  s.promotional_operation_4 as promotional_operation_4,
  s.promotional_operation_5 as promotional_operation_5,
  s.financing_company_code as financing_company_code,
  s.net_price_without_taxes as net_price_without_taxes,
  s.net_price_including_taxes as net_price_including_taxes,
  s.price_without_taxes as price_without_taxes,
  s.price_including_taxes as price_including_taxes,
  s.b2b_discount as b2b_discount,
  s.b2b_discount_without_taxes as b2b_discount_without_taxes,
  s.b2b_discount_including_taxes as b2b_discount_including_taxes,
  s.global_discount as global_discount,
  s.global_discount_without_taxes as global_discount_without_taxes,
  s.global_discount_including_taxes as global_discount_including_taxes,
  s.benefits as benefits, 
  s.car_discount as car_discount,
  s.catalogue_price as catalogue_price,  
  s.catalogue_price_including_vat as catalogue_price_including_vat,
  s.invoice_amount as invoice_amount,  
  s.invoice_amount_including_vat as invoice_amount_including_vat,   
  (select sum(scmo.catalogue_price) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_catalogue_price,
  (select sum(scmo.invoice_amount) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_invoice_amount,
  (select count(*) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_count,
  s.car as car,
  s.caf as caf,
  s.vin as vin,
  s.vehicle_status as vehicle_status,
  s.lcdv_code as lcdv_code,
  s.registration_number as registration_number,
  s.registration_date as registration_date,
  s.sales_date as sales_date,
  s.sales_cancellation_date as sales_cancellation_date,
  s.announced_delivery_date as announced_delivery_date,
  s.expected_delivery_date as expected_delivery_date,
  s.deal_create_date as deal_create_date,
  s.warranty_valid_since as warranty_valid_since,

  ecmv.car_model_version_name as car_model_version_name,
  ecmv.car_line_code as car_line_code,
  ecl.car_line_name as car_line_name,
  ecmv.car_body_code as car_body_code,
  ecmv.car_design_code as car_design_code,
  ecmv.car_engine_code as car_engine_code,
  ecmv.car_gear_box_code as car_gear_box_code,
  ecmv.car_country_code as car_country_code,
  ecmv.car_customer_segment_code as car_customer_segment_code,
  ecmv.car_model_year_code as car_model_year_code,
  ecmv.car_utilization_code as car_utilization_code,
  ecmv.car_fuel_code as car_fuel_code,
                
  s.arcad_actor_code as arcad_actor_code,
  s.c1st_customer_ident as c1st_customer_ident,
  s.business_customer_number as business_customer_number,
  s.salesman_ident as salesman_ident,
  s.countermark as countermark,
  s.tenant_type as tenant_type,

  s.contact_company_name as contact_company_name,
  s.contact_tva as contact_tva,          
  case when s.contact_customer_id is not null then true else false end as is_contact_customer_exists,
  s.contact_customer_id as contact_customer_id, 
  cc.customer_code as contact_customer_code,
  cc.customer_legal_name as contact_customer_legal_name,
  case when s.contact_protocol_id is not null then true else false end as is_contact_protocol_exists,
  s.contact_protocol_id as contact_protocol_id, 
  cp.protocol_code as contact_protocol_code,
  cpt.protocol_type_name as contact_protocol_type_name,
  case when s.protocol_id = cp.protocol_id then true else false end as is_contact_protocol_matches,
  case when s.contact_protocol_car_model_id is not null then true else false end as is_contact_protocol_car_model_exists,

  s.r_contact_company_name as r_contact_company_name,
  s.r_contact_tva as r_contact_tva,
  case when s.r_contact_customer_id is not null then true else false end as is_r_contact_customer_exists,
  s.r_contact_customer_id as r_contact_customer_id, 
  rcc.customer_code as r_contact_customer_code,
  rcc.customer_legal_name as r_contact_customer_legal_name,
  case when s.r_contact_protocol_id is not null then true else false end as is_r_contact_protocol_exists,
  s.r_contact_protocol_id as r_contact_protocol_id, 
  rcp.protocol_code as r_contact_protocol_code,
  rcpt.protocol_type_name as r_contact_protocol_type_name,
  case when s.protocol_id = rcp.protocol_id then true else false end as is_r_contact_protocol_matches,
  case when s.r_contact_protocol_car_model_id is not null then true else false end as is_r_contact_protocol_car_model_exists,

  s.direct_customer_rrdi as direct_customer_rrdi,
  case when s.direct_customer_id is not null then true else false end as is_direct_customer_exists,
  s.direct_customer_id as direct_customer_id, 
  dc.customer_code as direct_customer_code,
  dc.customer_legal_name as direct_customer_legal_name,
  case when s.direct_protocol_id is not null then true else false end as is_direct_protocol_exists,
  s.direct_protocol_id as direct_protocol_id, 
  dp.protocol_code as direct_protocol_code,
  dpt.protocol_type_name as direct_protocol_type_name,
  case when s.protocol_id = dp.protocol_id then true else false end as is_direct_protocol_matches,
  case when s.direct_protocol_car_model_id is not null then true else false end as is_direct_protocol_car_model_exists,

  s.direct_leaser_customer_rrdi as direct_leaser_customer_rrdi,
  case when s.direct_leaser_customer_id is not null then true else false end as is_direct_leaser_customer_exists,
  s.direct_leaser_customer_id as direct_leaser_customer_id, 
  dlc.customer_code as direct_leaser_customer_code,
  dlc.customer_legal_name as direct_leaser_customer_legal_name,
  case when s.direct_leaser_protocol_id is not null then true else false end as is_direct_leaser_protocol_exists,
  s.direct_leaser_protocol_id as direct_leaser_protocol_id, 
  dlp.protocol_code as direct_leaser_protocol_code,
  dlpt.protocol_type_name as direct_leaser_protocol_type_name,
  case when s.protocol_id = dlp.protocol_id then true else false end as is_direct_leaser_protocol_matches,
  case when s.direct_leaser_protocol_car_model_id is not null then true else false end as is_direct_leaser_protocol_car_model_exists,

  s.subscriber_direct_customer_rrdi as subscriber_direct_customer_rrdi,
  case when s.subscriber_direct_customer_id is not null then true else false end as is_subscriber_direct_customer_exists,
  s.subscriber_direct_customer_id as subscriber_direct_customer_id, 
  sdc.customer_code as subscriber_direct_customer_code,
  sdc.customer_legal_name as subscriber_direct_customer_legal_name,
  case when s.subscriber_direct_protocol_id is not null then true else false end as is_subscriber_direct_protocol_exists,
  s.subscriber_direct_protocol_id as subscriber_direct_protocol_id, 
  sdp.protocol_code as subscriber_direct_protocol_code,
  sdpt.protocol_type_name as subscriber_direct_protocol_type_name,
  case when s.protocol_id = sdp.protocol_id then true else false end as is_subscriber_direct_protocol_matches,
  case when s.subscriber_direct_protocol_car_model_id is not null then true else false end as is_subscriber_direct_protocol_car_model_exists,
  
  case when s.direct_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_customer,
  case when s.direct_leaser_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_leaser

from dsa_sale s
     join lsy_market_mandant mm on (mm.market_mandant_id = s.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     left outer join dpr_promo_code pc on (pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1 and s.order_date between pc.valid_since and pc.valid_until)
     left outer join eca_external_car_model_version ecmv on (ecmv.market_mandant_id = s.market_mandant_id and ecmv.lcdv_code = s.lcdv_code)
     left outer join eca_external_car_line ecl on (ecl.market_mandant_id = ecmv.market_mandant_id and ecl.car_line_code = ecmv.car_line_code)
     left outer join dcu_customer cc on (cc.customer_id = s.contact_customer_id)
     left outer join dpr_protocol cp on (cp.protocol_id = s.contact_protocol_id)
     left outer join dpr_protocol_base_condition cpbc on (cpbc.protocol_base_condition_id = cp.protocol_base_condition_id)
     left outer join dpr_protocol_type cpt on (cpt.protocol_type_id = cpbc.protocol_type_id)
     left outer join dcu_customer rcc on (rcc.customer_id = s.r_contact_customer_id)
     left outer join dpr_protocol rcp on (rcp.protocol_id = s.r_contact_protocol_id)
     left outer join dpr_protocol_base_condition rcpbc on (rcpbc.protocol_base_condition_id = rcp.protocol_base_condition_id)
     left outer join dpr_protocol_type rcpt on (rcpt.protocol_type_id = rcpbc.protocol_type_id)
     left outer join dcu_customer dc on (dc.customer_id = s.direct_customer_id)
     left outer join dpr_protocol dp on (dp.protocol_id = s.direct_protocol_id)
     left outer join dpr_protocol_base_condition dpbc on (dpbc.protocol_base_condition_id = dp.protocol_base_condition_id)
     left outer join dpr_protocol_type dpt on (dpt.protocol_type_id = dpbc.protocol_type_id)
     left outer join dcu_customer dlc on (dlc.customer_id = s.direct_leaser_customer_id)
     left outer join dpr_protocol dlp on (dlp.protocol_id = s.direct_leaser_protocol_id)
     left outer join dpr_protocol_base_condition dlpbc on (dlpbc.protocol_base_condition_id = dlp.protocol_base_condition_id)
     left outer join dpr_protocol_type dlpt on (dlpt.protocol_type_id = dlpbc.protocol_type_id)
     left outer join dcu_customer sdc on (sdc.customer_id = s.subscriber_direct_customer_id)
     left outer join dpr_protocol sdp on (sdp.protocol_id = s.subscriber_direct_protocol_id)
     left outer join dpr_protocol_base_condition sdpbc on (sdpbc.protocol_base_condition_id = sdp.protocol_base_condition_id)
     left outer join dpr_protocol_type sdpt on (sdpt.protocol_type_id = sdpbc.protocol_type_id)

;


ALTER TABLE dfa_financial_approval_number_sequence ADD CONSTRAINT rel_dfa_financial_approval_number_sequence_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
