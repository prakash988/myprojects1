/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lsy_market_mandant ADD external_mandant_code Character varying(30);

CREATE UNIQUE INDEX uidx_lsy_market_mandant_1 ON lsy_market_mandant (market_id,external_mandant_code)
WHERE external_mandant_code is not null;

DROP VIEW v_user_for_grid;

CREATE VIEW v_user_for_grid
 AS
select 
  u.user_id as user_id,
  u.user_ident as user_ident,
  u.username as username,
  u.first_name as first_name,
  u.last_name as last_name,
  u.email as email,
  u.active as active,
  u.visible as visible,
  (select string_agg(coalesce(urd.external_user_role_code, urd.user_role_code) || '.' || ma.market_code, ', ' order by urd.user_role_def_id, ma.market_id )
   from dsy_user_role ur
        join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
        join lsy_market ma on (ma.market_id = ur.market_id)
   where ur.user_id = u.user_id) as user_roles
  
from dsy_user u;

