/*
Created: 26.08.2013
Modified: 15.01.2019
Model: HD Sales Management (1.0.1.0)
Database: MS SQL Server 2008
*/


CREATE VIEW v_user_for_grid
 AS
  select 
  u.user_id as user_id,
  ssou.sso_user_ident as sso_user_ident,
  ssou.sso_user_name as sso_user_name,
  u.first_name as first_name,
  u.last_name as last_name,
  ssou.sso_user_created_at as sso_user_created_at,
  ssou.sso_user_changed_at as sso_user_changed_at,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  d.city as dealer_city,
  ' ' as dealer_type_name,
  d.active as is_dealer_active,
  md.dealer_number as main_dealer_number,
  md.dealer_name as main_dealer_name,
  ssou.email as email,
  ssou.phone as phone,
  ssou.position_name as position_name,
  ' ' as sso_user_roles,
  ' ' as user_roles,
  ' ' as districts,
  ' ' as regions,
  u.create_date as created_at,
  u.change_date as changed_at,
  dbo.resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  (select max(us.login_date) from dsy_user_session us where us.user_id = u.user_id) as last_login_at
  
from dsy_user u
     join esy_sso_user ssou on (ssou.user_id = u.user_id)
     left outer join dsy_dealer d on (d.dealer_id = u.dealer_id)
     left outer join dsy_dealer md on (md.dealer_id = d.main_dealer_id)
     left outer join dsy_user chu on (chu.user_id = u.change_user_id)

go