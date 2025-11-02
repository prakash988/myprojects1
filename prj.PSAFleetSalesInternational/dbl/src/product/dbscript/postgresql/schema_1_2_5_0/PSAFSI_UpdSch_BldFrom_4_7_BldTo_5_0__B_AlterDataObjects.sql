/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_dealer_for_grid;
DROP VIEW v_kam_district_for_grid;
DROP VIEW v_sales_area_for_grid;
DROP VIEW v_customer_for_grid;


CREATE SEQUENCE s_lsy_sales_area_relation
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE lsy_sales_area_relation(
 sales_area_relation_id Integer NOT NULL,
 master_sales_area_id Integer NOT NULL,
 master_sales_area_type Character(1) NOT NULL
        CONSTRAINT sales_area_type_check CHECK (master_sales_area_type in ('D', 'Z', 'F')),
 slave_sales_area_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lsy_sales_area_relation_1 ON lsy_sales_area_relation (master_sales_area_id)
;

CREATE INDEX idx_lsy_sales_area_relation_2 ON lsy_sales_area_relation (slave_sales_area_id)
;

ALTER TABLE lsy_sales_area_relation ADD CONSTRAINT pk_lsy_sales_area_relation PRIMARY KEY (sales_area_relation_id);

ALTER TABLE lsy_sales_area_relation ADD CONSTRAINT ak_lsy_sales_area_relation_1 UNIQUE (master_sales_area_id,slave_sales_area_id);
ALTER TABLE lsy_sales_area_relation ADD CONSTRAINT ak_lsy_sales_area_relation_2 UNIQUE (master_sales_area_type,slave_sales_area_id);

CREATE TRIGGER ti_lsy_sales_area_relation
  BEFORE INSERT
  ON lsy_sales_area_relation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_sales_area_relation
  BEFORE UPDATE
  ON lsy_sales_area_relation
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



ALTER TABLE lsy_sales_area DROP CONSTRAINT ak_lsy_sales_area_1;

ALTER TABLE lsy_sales_area ALTER COLUMN region_id DROP NOT NULL;
ALTER TABLE lsy_sales_area ADD sales_area_type Character(1) CONSTRAINT sales_area_type_check CHECK (sales_area_type in ('D', 'Z', 'F'));
ALTER TABLE lsy_sales_area ADD responsible_user_id Integer;


begin transaction;

update lsy_sales_area
set sales_area_type = 'D',
    responsible_user_id = (select usa.user_id from dsy_user_sales_area usa where usa.sales_area_id = lsy_sales_area.sales_area_id);

insert into lsy_sales_area (
  sales_area_id,
  market_mandant_id,
  region_id,
  sales_area_code,
  sales_area_name,
  sales_area_type,
  valid_until,
  responsible_user_id
)
select 
  case when sales_area_id < 1000000 then sales_area_id + 200 else nextval('s_lsy_sales_area') end,
  market_mandant_id,
  null,
  sales_area_code,
  sales_area_name,
  'Z',
  null,
  responsible_user_id
from lsy_sales_area
where sales_area_type = 'D';

update lsy_sales_area
set responsible_user_id = null
where sales_area_type = 'D';

insert into lsy_sales_area_relation (
  sales_area_relation_id,
  master_sales_area_id,
  master_sales_area_type,
  slave_sales_area_id
)
select 
  case when msa.sales_area_id < 1000000 then msa.sales_area_id else nextval('s_lsy_sales_area_relation') end,
  msa.sales_area_id,
  msa.sales_area_type,
  ssa.sales_area_id
from lsy_sales_area msa
     join lsy_sales_area ssa on (ssa.market_mandant_id = msa.market_mandant_id and ssa.sales_area_code = msa.sales_area_code and ssa.sales_area_type = 'D')
where msa.sales_area_type = 'Z';


update dcu_customer_sales_area
set sales_area_id = coalesce((select master_sales_area_id from lsy_sales_area_relation where slave_sales_area_id = sales_area_id), -1)
where sales_area_id is not null;

update dcu_customer_sales_area
set preferred_sales_area_id = coalesce((select master_sales_area_id from lsy_sales_area_relation where slave_sales_area_id = preferred_sales_area_id), -1)
where preferred_sales_area_id is not null;

update dpr_protocol
set sales_area_id = coalesce((select master_sales_area_id from lsy_sales_area_relation where slave_sales_area_id = sales_area_id), -1)
where sales_area_id is not null;

update dpr_protocol_history
set sales_area_id = coalesce((select master_sales_area_id from lsy_sales_area_relation where slave_sales_area_id = sales_area_id), -1)
where sales_area_id is not null;

update dbo_bonus
set sales_area_id = coalesce((select master_sales_area_id from lsy_sales_area_relation where slave_sales_area_id = sales_area_id), -1)
where sales_area_id is not null;


commit;



ALTER TABLE lsy_sales_area ALTER COLUMN sales_area_type SET NOT NULL;

ALTER TABLE lsy_sales_area ADD
  CONSTRAINT check_lsy_sales_area_1 CHECK ((sales_area_type = 'D' and region_id is not null and responsible_user_id is null) or
(sales_area_type in ('Z', 'F') and region_id is null));

CREATE INDEX idx_lsy_sales_area_3 ON lsy_sales_area (responsible_user_id);

ALTER TABLE lsy_sales_area ADD CONSTRAINT ak_lsy_sales_area_1 UNIQUE (market_mandant_id,sales_area_code,sales_area_type);



ALTER TABLE lsy_kam_district ADD responsible_user_id Integer;

CREATE INDEX idx_lsy_kam_district_2 ON lsy_kam_district (responsible_user_id);

begin transaction;

update lsy_kam_district
set responsible_user_id = (select ukd.user_id from dsy_user_kam_district ukd where ukd.kam_district_id = lsy_kam_district.kam_district_id);

commit;


ALTER TABLE dsy_user_kam_district DROP CONSTRAINT rel_dsy_user_kam_district_2;
ALTER TABLE dsy_user_kam_district DROP CONSTRAINT rel_dsy_user_kam_district_1;

ALTER TABLE dsy_user_sales_area DROP CONSTRAINT rel_dsy_user_sales_area_2;
ALTER TABLE dsy_user_sales_area DROP CONSTRAINT rel_dsy_user_sales_area_1;

DROP TRIGGER tu_dsy_user_kam_district ON dsy_user_kam_district;
DROP TRIGGER ti_dsy_user_kam_district ON dsy_user_kam_district;

DROP INDEX uidx_dsy_user_kam_district_2;
DROP INDEX idx_dsy_user_kam_district_1;

ALTER TABLE dsy_user_kam_district DROP CONSTRAINT ak_dsy_user_kam_district_1;
ALTER TABLE dsy_user_kam_district DROP CONSTRAINT pk_dsy_user_kam_district;

DROP TABLE dsy_user_kam_district;


DROP TRIGGER tu_dsy_user_sales_area ON dsy_user_sales_area;
DROP TRIGGER ti_dsy_user_sales_area ON dsy_user_sales_area;

DROP INDEX uidx_dsy_user_sales_area_2;
DROP INDEX idx_dsy_user_sales_area_1;

ALTER TABLE dsy_user_sales_area DROP CONSTRAINT ak_dsy_user_sales_area_1;
ALTER TABLE dsy_user_sales_area DROP CONSTRAINT pk_dsy_user_sales_area;

DROP TABLE dsy_user_sales_area;


DROP SEQUENCE s_dsy_user_kam_district;
DROP SEQUENCE s_dsy_user_sales_area;



ALTER TABLE dpr_protocol ADD financing_type Character(1) 
        CONSTRAINT protocol_financing_type_check CHECK (financing_type in ('C', 'F'));

begin transaction;

update dpr_protocol
set financing_type = 'C';

commit;

ALTER TABLE dpr_protocol ALTER COLUMN financing_type SET NOT NULL;


ALTER TABLE dpr_protocol_history ADD financing_type Character(1) 
        CONSTRAINT protocol_financing_type_check CHECK (financing_type in ('C', 'F'));

begin transaction;

update dpr_protocol_history
set financing_type = 'C';

commit;

ALTER TABLE dpr_protocol_history ALTER COLUMN financing_type SET NOT NULL;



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
         join dsy_user u on (u.user_id = sa.responsible_user_id)   
    where sa.sales_area_id = aSalesAreaId;
  elsif (aKamDistrictId is not null) then

    select resolveDisplayName(kamu.first_name, kamu.last_name)      
    into userName
    from lsy_kam_district kamd
         join dsy_user kamu on (kamu.user_id = kamd.responsible_user_id)   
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

CREATE OR REPLACE FUNCTION resolveProtocolOwnerUserId(aKamDistrictId Integer,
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

    select sa.responsible_user_id
    into userId
    from lsy_sales_area sa
    where sa.sales_area_id = aSalesAreaId;
  elsif (aKamDistrictId is not null) then

    select kamd.responsible_user_id      
    into userId
    from lsy_kam_district kamd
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

CREATE VIEW v_dealer_for_grid
 AS
select 
  d.dealer_id as dealer_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  d.active as active,
  d.city as city,
  d.zip as zip,      
  sa.sales_area_name as sales_area_name, 
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name
  
from dsy_dealer d
     join lsy_market_mandant mm on (mm.market_mandant_id = d.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))   
     left outer join lsy_sales_area_relation sar on (sar.slave_sales_area_id = sa.sales_area_id and sar.master_sales_area_type = 'Z')
     left outer join lsy_sales_area msa on (msa.sales_area_id = sar.master_sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = msa.responsible_user_id)   

;



CREATE VIEW v_customer_for_grid
 AS
select 
  c.customer_id as customer_id,    
  c.market_id as market_id,       
  mk.market_name as market_name, 
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,   
  c.duns_number as duns_number,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,     
  c.customer_care_type as customer_care_type, 
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  (select string_agg(resolveDisplayName(zmu.first_name, zmu.last_name), ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
        left outer join dsy_user zmu on (zmu.user_id = sa.responsible_user_id)   
   where csa.customer_id = c.customer_id) as responsible_zone_manager_user_names,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.customer_type as customer_type,  
  c.is_leaser as is_leaser,  
  c.leaser_type as leaser_type, 
  cbt.customer_business_type_name as customer_business_type_name, 
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  c.customer_relation_type as customer_relation_type, 
  ccpp.total_annual_demand as total_annual_demand, 
  ccpp.peugeot_annual_demand as peugeot_annual_demand,  
  ccpp.citroen_annual_demand as citroen_annual_demand,  
  ccpp.ds_annual_demand as ds_annual_demand,  
  ccpp.opel_annual_demand as opel_annual_demand,
  ccpp.car_pool_car_count as car_count,
  pcps.last_protocol_remaining_days as peugeot_protocol_remaining_days, 
  ccps.last_protocol_remaining_days as citroen_protocol_remaining_days, 
  dcps.last_protocol_remaining_days as ds_protocol_remaining_days, 
  ocps.last_protocol_remaining_days as opel_protocol_remaining_days, 
  vcps.last_protocol_remaining_days as vauxhall_protocol_remaining_days, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  c.create_date as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  c.change_date as changed_at 
  
from dcu_customer c 
     join lsy_market mk on (mk.market_id = c.market_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user kamu on (kamu.user_id = kamd.responsible_user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join lcu_customer_business_type cbt on (cbt.customer_business_type_id = c.customer_business_type_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', currentTimestamp()))
     left outer join lsy_market_mandant pmm on (pmm.market_id = c.market_id and pmm.mandant_id = 1)
     left outer join dcu_customer_protocol_statistics pcps on (pcps.customer_id = c.customer_id and pcps.market_mandant_id = pmm.market_mandant_id) 
     left outer join lsy_market_mandant cmm on (cmm.market_id = c.market_id and cmm.mandant_id = 2)
     left outer join dcu_customer_protocol_statistics ccps on (ccps.customer_id = c.customer_id and ccps.market_mandant_id = cmm.market_mandant_id) 
     left outer join lsy_market_mandant dmm on (dmm.market_id = c.market_id and dmm.mandant_id = 3)
     left outer join dcu_customer_protocol_statistics dcps on (dcps.customer_id = c.customer_id and dcps.market_mandant_id = dmm.market_mandant_id) 
     left outer join lsy_market_mandant omm on (omm.market_id = c.market_id and omm.mandant_id = 4)
     left outer join dcu_customer_protocol_statistics ocps on (ocps.customer_id = c.customer_id and ocps.market_mandant_id = omm.market_mandant_id) 
     left outer join lsy_market_mandant vmm on (omm.market_id = c.market_id and vmm.mandant_id = 5)
     left outer join dcu_customer_protocol_statistics vcps on (vcps.customer_id = c.customer_id and vcps.market_mandant_id = vmm.market_mandant_id) 
     left outer join dsy_user cru on (cru.user_id = c.create_user_id)
     left outer join dsy_user chu on (chu.user_id = c.change_user_id)
;



CREATE VIEW v_kam_district_for_grid
 AS
select 
  kd.kam_district_id as kam_district_id,
  mk.market_id as market_id,
  mk.market_name as market_name,
  kd.kam_district_name as kam_district_name,
  u.user_id as responsible_user_id,
  resolveDisplayName(u.first_name, u.last_name) as responsible_user_name,
  (select string_agg(zkd.zip_rule || '*', ', ') from lsy_zip_kam_district zkd where zkd.kam_district_id = kd.kam_district_id and zkd.included = true) as included_zip_rules,
  (select string_agg(zkd.zip_rule || '*', ', ') from lsy_zip_kam_district zkd where zkd.kam_district_id = kd.kam_district_id and zkd.included = false) as excluded_zip_rules
    
from lsy_kam_district kd
     join lsy_market mk on (mk.market_id = kd.market_id)  
     left outer join dsy_user u on (u.user_id = kd.responsible_user_id)
;



CREATE VIEW v_sales_area_for_grid
 AS
select 
  sa.sales_area_id as sales_area_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,  
  sa.sales_area_code as sales_area_code,
  sa.sales_area_name as sales_area_name, 
  sa.sales_area_type as sales_area_type,
  u.user_id as responsible_user_id,
  resolveDisplayName(u.first_name, u.last_name) as responsible_user_name,
  (select string_agg(sa2.sales_area_name, ', ' order by sa2.sales_area_name) 
   from lsy_sales_area_relation sar 
        left outer join lsy_sales_area sa2 on (sa2.sales_area_id = sar.master_sales_area_id)
   where sar.slave_sales_area_id = sa.sales_area_id) as master_sales_area_names,
  (select string_agg(sa2.sales_area_name, ', ' order by sa2.sales_area_name) 
   from lsy_sales_area_relation sar 
        left outer join lsy_sales_area sa2 on (sa2.sales_area_id = sar.slave_sales_area_id)
   where sar.master_sales_area_id = sa.sales_area_id) as slave_sales_area_names
    
from lsy_sales_area sa
     join lsy_market_mandant mm on (mm.market_mandant_id = sa.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dsy_user u on (u.user_id = sa.responsible_user_id)    
;



ALTER TABLE lsy_sales_area ADD CONSTRAINT rel_lsy_sales_area_3 FOREIGN KEY (responsible_user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_kam_district ADD CONSTRAINT rel_lsy_kam_district_2 FOREIGN KEY (responsible_user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_sales_area_relation ADD CONSTRAINT rel_lsy_sales_area_relation_1 FOREIGN KEY (master_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_sales_area_relation ADD CONSTRAINT rel_lsy_sales_area_relation_2 FOREIGN KEY (slave_sales_area_id) REFERENCES lsy_sales_area (sales_area_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
