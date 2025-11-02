/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_for_grid;
DROP VIEW v_protocol_request_for_grid;


ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_16;
DROP INDEX idx_dcu_customer_16;

ALTER TABLE dpr_protocol DROP CONSTRAINT rel_dpr_protocol_2;
DROP INDEX idx_dpr_protocol_2;

ALTER TABLE dpr_protocol_history DROP COLUMN new_protocol_not_required;

ALTER TABLE dpr_protocol
  DROP COLUMN follow_up_protocol_id,
  DROP COLUMN new_protocol_not_required;

ALTER TABLE dcu_customer
  DROP COLUMN is_new_customer,
  DROP COLUMN last_protocol_id;


DROP FUNCTION resolveProtocolProlongationType( Integer,  character(1),  Boolean);

CREATE FUNCTION resolveProtocolOwnerUserId(aKamDistrictId Integer,
aSalesAreaId Integer)
RETURNS Integer
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE
  userId Integer;     
       
BEGIN
  if (aSalesAreaId is not null) then

    select usa.user_id
    into userId
    from lsy_sales_area sa
         join dsy_user_sales_area usa on (usa.sales_area_id = sa.sales_area_id) 
    where sa.sales_area_id = aSalesAreaId;
  elsif (aKamDistrictId is not null) then

    select kamud.user_id      
    into userId
    from lsy_kam_district kamd
         join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
    where kamd.kam_district_id = aKamDistrictId;
  else 
    return null;  
  end if;

  if (not FOUND) then
    return null;
  end if;
  
  return userId;
END
$$
;
CREATE FUNCTION resolveProtocolOwnerAreaName(aKamDistrictId Integer,
aSalesAreaId Integer)
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE
  areaName Text;     
       
BEGIN
  if (aSalesAreaId is not null) then

    select sa.sales_area_name
    into areaName
    from lsy_sales_area sa
    where sa.sales_area_id = aSalesAreaId;
  elsif (aKamDistrictId is not null) then

    select kamd.kam_district_name      
    into areaName
    from lsy_kam_district kamd
    where kamd.kam_district_id = aKamDistrictId;
  else 
    return null;  
  end if;

  if (not FOUND) then
    return null;
  end if;
  
  return areaName;
END
$$
;

CREATE SEQUENCE s_dsa_sale
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dsa_sale(
 sale_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 customer_id Integer,
 leaser_customer_id Integer,
 protocol_id Integer,
 protocol_car_model_id Integer,
 dealer_id Integer,
 order_number Character varying(8) NOT NULL,
 order_date Timestamp(3),
 protocol_code Character varying(30),
 dealer_number Character varying(10),
 promo_code_1 Character varying(2),
 promo_code_2 Character varying(2),
 channel Character varying(30),
 sub_channel Character varying(30),
 sub_sub_channel Character varying(30),
 b2b_discount Numeric(4,2),
 deal_number Character varying(10),
 buyback_type Character varying(1),
 caf Character varying(8),
 vin Character varying(17),
 lcdv_code Character varying(16),
 registration_number Character varying(10),
 registration_date Timestamp(3),
 sales_date Timestamp(3),
 sales_cancellation_date Timestamp(3),
 contact_company_name Character varying(60),
 contact_tva Character varying(15),
 contact_customer_id Integer,
 contact_protocol_id Integer,
 contact_protocol_car_model_id Integer,
 r_contact_company_name Character varying(60),
 r_contact_tva Character varying(15),
 r_contact_customer_id Integer,
 r_contact_protocol_id Integer,
 r_contact_protocol_car_model_id Integer,
 direct_customer_rrdi Character varying(7),
 direct_customer_id Integer,
 direct_protocol_id Integer,
 direct_protocol_car_model_id Integer,
 direct_leaser_customer_rrdi Character varying(7),
 direct_leaser_customer_id Integer,
 direct_leaser_protocol_id Integer,
 direct_leaser_protocol_car_model_id Integer,
 subscriber_direct_customer_rrdi Character varying(7),
 subscriber_direct_customer_id Integer,
 subscriber_direct_protocol_id Integer,
 subscriber_direct_protocol_car_model_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsa_sale_1 ON dsa_sale (market_mandant_id);
CREATE INDEX idx_dsa_sale_2 ON dsa_sale (customer_id);
CREATE INDEX idx_dsa_sale_3 ON dsa_sale (leaser_customer_id);
CREATE INDEX idx_dsa_sale_4 ON dsa_sale (protocol_id);
CREATE INDEX idx_dsa_sale_5 ON dsa_sale (protocol_car_model_id);
CREATE INDEX idx_dsa_sale_6 ON dsa_sale (dealer_id);

CREATE INDEX idx_dsa_sale_7 ON dsa_sale (contact_customer_id);
CREATE INDEX idx_dsa_sale_8 ON dsa_sale (contact_protocol_id);
CREATE INDEX idx_dsa_sale_9 ON dsa_sale (contact_protocol_car_model_id);

CREATE INDEX idx_dsa_sale_10 ON dsa_sale (r_contact_customer_id);
CREATE INDEX idx_dsa_sale_11 ON dsa_sale (r_contact_protocol_id);
CREATE INDEX idx_dsa_sale_12 ON dsa_sale (r_contact_protocol_car_model_id);

CREATE INDEX idx_dsa_sale_13 ON dsa_sale (direct_customer_id);
CREATE INDEX idx_dsa_sale_14 ON dsa_sale (direct_protocol_id);
CREATE INDEX idx_dsa_sale_15 ON dsa_sale (direct_protocol_car_model_id);

CREATE INDEX idx_dsa_sale_16 ON dsa_sale (direct_leaser_customer_id);
CREATE INDEX idx_dsa_sale_17 ON dsa_sale (direct_leaser_protocol_id);
CREATE INDEX idx_dsa_sale_18 ON dsa_sale (direct_leaser_protocol_car_model_id);

CREATE INDEX idx_dsa_sale_19 ON dsa_sale (subscriber_direct_customer_id);
CREATE INDEX idx_dsa_sale_20 ON dsa_sale (subscriber_direct_protocol_id);
CREATE INDEX idx_dsa_sale_21 ON dsa_sale (subscriber_direct_protocol_car_model_id);

ALTER TABLE dsa_sale ADD CONSTRAINT pk_dsa_sale PRIMARY KEY (sale_id);

ALTER TABLE dsa_sale ADD CONSTRAINT ak_dsa_sale_1 UNIQUE (market_mandant_id,order_number);

CREATE TRIGGER ti_dsa_sale
  BEFORE INSERT
  ON dsa_sale
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsa_sale
  BEFORE UPDATE
  ON dsa_sale
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE OR REPLACE FUNCTION resolveProtocolOwnerUserName(aKamDistrictId Integer,
aSalesAreaId Integer)
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE
  userName Text;     
       
BEGIN
  if (aSalesAreaId is not null) then

    select resolveDisplayName(u.first_name, u.last_name)
    into userName
    from lsy_sales_area sa
         join dsy_user_sales_area usa on (usa.sales_area_id = sa.sales_area_id) 
         join dsy_user u on (u.user_id = usa.user_id)   
    where sa.sales_area_id = aSalesAreaId;
  elsif (aKamDistrictId is not null) then

    select resolveDisplayName(kamu.first_name, kamu.last_name)      
    into userName
    from lsy_kam_district kamd
         join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
         join dsy_user kamu on (kamu.user_id = kamud.user_id)   
    where kamd.kam_district_id = aKamDistrictId;
  else 
    return null;  
  end if;

  if (not FOUND) then
    return null;
  end if;
  
  return userName;
END
$$
;

ALTER TABLE dcu_customer_person
  ALTER COLUMN first_name DROP NOT NULL
;


CREATE VIEW v_protocol_for_grid
 AS
select
  p.protocol_id as protocol_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  c.customer_id as customer_id,           
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  null as parent_customer_id,
  null as parent_customer_name,  
  p.protocol_code as protocol_code,  
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,   
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names,     
  resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,
  resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,
  p.valid_since as valid_since,
  p.valid_until as valid_until,      
  p.protocol_state as protocol_state,
  resolveDisplayName(psu.first_name, psu.last_name) as protocol_state_changed_by_user_name,
  p.protocol_state_changed_at as protocol_state_changed_at,    
  case when p.protocol_state in ('P', 'B', 'W') then true else false end as is_open_protocol_state, 
  p.responsible_user_group as responsible_user_group, 
  0 as current_car_count,
  0 as target_car_count,
  p.comment as comment,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  p.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  p.changed_at as changed_at 
  
from dpr_protocol p
     join dcu_customer c on (c.customer_id = p.customer_id)   
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dsy_user psu on (psu.user_id = p.protocol_state_changed_by)
     join dsy_user cru on (cru.user_id = p.created_by)
     join dsy_user chu on (chu.user_id = p.changed_by)

;



CREATE VIEW v_protocol_request_for_grid
 AS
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
  pt.protocol_type_name as  protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names, 
  resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,   
  resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,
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
  resolveDisplayName(cu.first_name, cu.last_name) as created_by_user_name,
  pr.created_at as created_at,
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name

from dpr_protocol_request pr
     join dpr_protocol p on (p.protocol_id = pr.protocol_id)
     join dcu_customer c on (c.customer_id = p.customer_id)     
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', current_date))
     left outer join dsy_dealer d on (d.dealer_id = pr.dealer_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)                 
     join dsy_user cu on (cu.user_id = pr.created_by)
     left outer join dsy_user ru on (ru.user_id = pr.responsible_user_id) 
;

ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_3 FOREIGN KEY (leaser_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_4 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_5 FOREIGN KEY (protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_6 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_7 FOREIGN KEY (contact_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_8 FOREIGN KEY (contact_protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_9 FOREIGN KEY (contact_protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_10 FOREIGN KEY (r_contact_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_11 FOREIGN KEY (r_contact_protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_12 FOREIGN KEY (r_contact_protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_13 FOREIGN KEY (direct_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_14 FOREIGN KEY (direct_protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_15 FOREIGN KEY (direct_protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_16 FOREIGN KEY (direct_leaser_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_17 FOREIGN KEY (direct_leaser_protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_18 FOREIGN KEY (direct_leaser_protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_19 FOREIGN KEY (subscriber_direct_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_20 FOREIGN KEY (subscriber_direct_protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsa_sale ADD CONSTRAINT rel_dsa_sale_21 FOREIGN KEY (subscriber_direct_protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
