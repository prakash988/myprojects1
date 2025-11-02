/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dfa_financial_approval_state_history
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dpr_protocol_request_state_history
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

ALTER TABLE dpr_protocol_history ADD protocol_request_state_history_id Integer;
ALTER TABLE dpr_protocol_history ADD financial_approval_state_history_id Integer;

CREATE INDEX idx_dpr_protocol_history_7 ON dpr_protocol_history (protocol_request_state_history_id);
CREATE INDEX idx_dpr_protocol_history_8 ON dpr_protocol_history (financial_approval_state_history_id);


CREATE TABLE dfa_financial_approval_state_history
(
  financial_approval_state_history_id Integer NOT NULL,
  financial_approval_id Integer NOT NULL,
  financial_approval_state Character(1) NOT NULL
    CONSTRAINT financial_approval_state_check CHECK (financial_approval_state in ('P', 'R', 'A', 'C', 'E', 'W', 'L')),
  cancellation_reason Bigint,
  changed_by Integer NOT NULL,
  changed_at Timestamp(3) NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer,
  CONSTRAINT check_dfa_financial_approval_state_history_1 CHECK ((financial_approval_state = 'C' and cancellation_reason is not null) or
(cancellation_reason is null))
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dfa_financial_approval_state_history_1 ON dfa_financial_approval_state_history (financial_approval_id)
;


CREATE INDEX idx_dfa_financial_approval_state_history_2 ON dfa_financial_approval_state_history (changed_by)
;


ALTER TABLE dfa_financial_approval_state_history ADD CONSTRAINT pk_dfa_financial_approval_state_history PRIMARY KEY (financial_approval_state_history_id)
;


CREATE TRIGGER ti_dfa_financial_approval_state_history
  BEFORE INSERT
  ON dfa_financial_approval_state_history
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dfa_financial_approval_state_history
  BEFORE UPDATE
  ON dfa_financial_approval_state_history
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dpr_protocol_request_state_history
(
  protocol_request_state_history_id Integer NOT NULL,
  protocol_request_id Integer NOT NULL,
  protocol_request_state Character(1) NOT NULL
    CONSTRAINT protocol_request_state_check CHECK (protocol_request_state in ('C', 'I', 'W', 'F', 'P', 'D', 'A', 'R')),
  financial_approval_state_history_id Integer,
  changed_by Integer NOT NULL,
  changed_at Timestamp(3) NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_protocol_request_state_history_1 ON dpr_protocol_request_state_history (protocol_request_id)
;


CREATE INDEX idx_dpr_protocol_request_state_history_2 ON dpr_protocol_request_state_history (changed_by)
;


CREATE INDEX idx_dpr_protocol_request_state_history_3 ON dpr_protocol_request_state_history (financial_approval_state_history_id)
;


ALTER TABLE dpr_protocol_request_state_history ADD CONSTRAINT pk_dpr_protocol_request_state_history PRIMARY KEY (protocol_request_state_history_id)
;


CREATE TRIGGER ti_dpr_protocol_request_state_history
  BEFORE INSERT
  ON dpr_protocol_request_state_history
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_request_state_history
  BEFORE UPDATE
  ON dpr_protocol_request_state_history
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



DROP VIEW v_protocol_request_for_grid
;
CREATE VIEW v_protocol_request_for_grid AS
  select
    pr.protocol_request_id as protocol_request_id,
    mm.market_id as market_id,
    mm.mandant_id as mandant_id,
    mm.market_mandant_id as market_mandant_id,
    mk.market_name as market_name,
    md.mandant_code as mandant_code,
    pr.protocol_request_code as protocol_request_code,
    pr.protocol_request_type as protocol_request_type,  
    p.protocol_id as protocol_id, 
    p.protocol_code as protocol_code, 
    pt.protocol_type_name as  protocol_type_name,
    pt.protocol_level as protocol_level,
    pt.protocol_sales_type as protocol_sales_type,
    p.is_confidential as is_confidential, 
    ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
    ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
    ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
    ptlt.lead_time_in_days as payment_term_lead_time_in_days,  
    (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code ppc       
          join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
     where ppc.protocol_id = p.protocol_id) as promo_codes,
    (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code ppc       
          join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
     where ppc.protocol_id = p.protocol_id) as promo_code_names,     
    p.kam_district_id as kam_district_id,  
    p.sales_area_id as sales_area_id,
    sa.sales_area_type as sales_area_type,
    resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
    resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,   
    resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,  
    resolveProtocolOwnerAreaType(p.kam_district_id, p.sales_area_id) as owner_area_type,
    c.customer_id as customer_id,           
    c.customer_code as customer_code,
    c.customer_national_ident as customer_national_ident,
    c.customer_legal_name as customer_legal_name,
    d.dealer_id as dealer_id,
    d.dealer_number as dealer_number,
    d.dealer_name as dealer_name,
    (select count(*) from dpr_protocol_request_car_model prcm where prcm.protocol_request_id = pr.protocol_request_id and prcm.state in ('P', 'A')) as car_model_count,
    ccpp.total_annual_demand as total_annual_demand,
    pr.comment as comment,
    pr.protocol_request_state as protocol_request_state,
    (case when pr.protocol_request_state in ('A', 'R') then true else false end) as is_processed,
    coalesce(prs.financing_type, p.financing_type) as financing_type,       
    resolveProtocolProfitabilityStudyState(cps.profitability_study_id, cps.state) as current_profitability_study_state, 
    resolveDisplayName(cu.first_name, cu.last_name) as created_by_user_name,
    pr.created_at as created_at,                 
    pr.responsible_user_id as responsible_user_id, 
    resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
    pr.responsible_user_group
  
  from dpr_protocol_request pr
       join dpr_protocol p on (p.protocol_id = pr.protocol_id)
       join dcu_customer c on (c.customer_id = p.customer_id)     
       left outer join dcu_customer_payment_term cpt on (cpt.customer_payment_term_id = c.current_customer_payment_term_id)
       left outer join lsy_payment_term_lead_time_type dptltt on (dptltt.is_default = true)             
       left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id))
       left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
       left outer join dpr_protocol_request_solicitation prs on (prs.protocol_request_id = pr.protocol_request_id)
       left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', currentTimestamp()))
       left outer join dsy_dealer d on (d.dealer_id = pr.dealer_id)  
       left outer join lsy_sales_area sa on (sa.sales_area_id = p.sales_area_id)
       join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
       join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
       join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
       join lsy_market mk on (mk.market_id = mm.market_id)
       join lsy_mandant md on (md.mandant_id = mm.mandant_id)         
       left outer join dpr_profitability_study cps on (cps.profitability_study_id = pr.current_profitability_study_id)        
       join dsy_user cu on (cu.user_id = pr.created_by)
       left outer join dsy_user ru on (ru.user_id = pr.responsible_user_id)  
;



ALTER TABLE dfa_financial_approval_state_history
  ADD CONSTRAINT rel_dfa_financial_approval_state_history_1
    FOREIGN KEY (financial_approval_id)
    REFERENCES dfa_financial_approval (financial_approval_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dfa_financial_approval_state_history
  ADD CONSTRAINT rel_dfa_financial_approval_state_history_2
    FOREIGN KEY (changed_by)
    REFERENCES dsy_user (user_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_request_state_history
  ADD CONSTRAINT rel_dpr_protocol_request_state_history_1
    FOREIGN KEY (protocol_request_id)
    REFERENCES dpr_protocol_request (protocol_request_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_request_state_history
  ADD CONSTRAINT rel_dpr_protocol_request_state_history_2
    FOREIGN KEY (changed_by)
    REFERENCES dsy_user (user_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_request_state_history
  ADD CONSTRAINT rel_dpr_protocol_request_state_history_3
    FOREIGN KEY (financial_approval_state_history_id)
    REFERENCES dfa_financial_approval_state_history (financial_approval_state_history_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_history
  ADD CONSTRAINT rel_dpr_protocol_history_7
    FOREIGN KEY (protocol_request_state_history_id)
    REFERENCES dpr_protocol_request_state_history (protocol_request_state_history_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_history
  ADD CONSTRAINT rel_dpr_protocol_history_8
    FOREIGN KEY (financial_approval_state_history_id)
    REFERENCES dfa_financial_approval_state_history (financial_approval_state_history_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;
