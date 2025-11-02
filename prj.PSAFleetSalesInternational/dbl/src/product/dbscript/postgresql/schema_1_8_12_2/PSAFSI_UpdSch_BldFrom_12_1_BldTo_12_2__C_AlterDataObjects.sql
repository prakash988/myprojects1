/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_user_for_grid;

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
  (select string_agg(coalesce(urd.external_user_role_code, urd.user_role_code) || '.' || ma.market_code, ', ' order by urd.user_role_def_id, ma.market_id )
   from dsy_user_role ur
        join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
        join lsy_market ma on (ma.market_id = ur.market_id)
   where ur.user_id = u.user_id) as user_roles
  
from dsy_user u

;
