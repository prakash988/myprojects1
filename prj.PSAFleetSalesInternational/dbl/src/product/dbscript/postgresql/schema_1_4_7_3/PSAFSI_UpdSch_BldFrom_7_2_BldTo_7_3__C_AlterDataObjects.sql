/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/


CREATE VIEW v_user_role_for_grid
 AS
select 
  ur.user_role_id as user_role_id,  
  mk.market_id as market_id,
  mk.market_name as market_name,
  u.user_id as user_id,
  u.user_ident as user_ident,
  u.username as username,
  u.first_name as first_name,
  u.last_name as last_name,
  urd.user_role_code as user_role_code,
  (select string_agg(md.mandant_name, ', ' order by md.mandant_id)
   from lsy_mandant md
   where md.mandant_id = ur.mandant_id or md.mandant_id in (
       select urmmr.mandant_id
       from dsy_user_role_market_mandant_restriction  urmmr
            join dsy_user_role_market_restriction urmr on (urmr.user_role_market_restriction_id = urmmr.user_role_market_restriction_id)
       where urmr.user_role_id = ur.user_role_id and urmr.market_id = ur.market_id)) as mandant_names,
  coalesce(u.preferred_email, u.email) as email,
  coalesce(u.preferred_phone, u.phone) as phone,
  u.active as active,
  u.visible as visible
  
from dsy_user_role ur
     join dsy_user u on (u.user_id = ur.user_id)
     join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
     join lsy_market mk on (mk.market_id = ur.market_id)

;


DROP VIEW v_user_for_grid;


CREATE VIEW v_user_for_grid
 AS
select 
  u.user_id as user_id,
  u.user_ident as user_ident,
  u.username as username,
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


