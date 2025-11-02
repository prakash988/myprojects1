/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_user_role ADD dealer_id Integer;

ALTER TABLE dsy_user_role ADD CONSTRAINT check_dsy_user_role_1 CHECK ((mandant_id is not null and dealer_id is not null) or
(dealer_id is null));

DROP INDEX uidx_dsy_user_role_2;

CREATE UNIQUE INDEX uidx_dsy_user_role_2 ON dsy_user_role (user_id,user_role_def_id,market_id,mandant_id)
WHERE mandant_id is not null and dealer_id is null;

CREATE UNIQUE INDEX uidx_dsy_user_role_3 ON dsy_user_role (user_id,user_role_def_id,market_id,mandant_id,dealer_id)
WHERE mandant_id is not null and dealer_id is not null;

CREATE INDEX idx_dsy_user_role_5 ON dsy_user_role (dealer_id);


DROP VIEW v_user_for_grid
;
CREATE VIEW v_user_for_grid
 AS
select 
  u.user_id as user_id,
  u.user_ident as user_ident,
  u.username as username,
  u.external_user_ident as external_user_ident,
  u.first_name as first_name,
  u.last_name as last_name,
  coalesce(u.preferred_email, u.email) as email,
  coalesce(u.preferred_phone, u.phone) as phone,
  u.active as active,
  u.visible as visible,
  (select string_agg(coalesce(urd.external_user_role_code, urd.user_role_code) || '.' || mk.market_code || (case when mm.external_mandant_code is not null then '.' || mm.external_mandant_code else '' end), ', ' order by urd.user_role_def_id, mk.market_id, mm.market_mandant_id)
   from dsy_user_role ur
        join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
        join lsy_market mk on (mk.market_id = ur.market_id)
        left outer join lsy_market_mandant mm on (mm.market_id = mk.market_id and mm.mandant_id = ur.mandant_id)
   where ur.user_id = u.user_id) as user_roles
  
from dsy_user u
;


ALTER TABLE dsy_user_role ADD CONSTRAINT rel_dsy_user_role_5 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
