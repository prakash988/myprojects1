/*
  This script generates new database objects

  (c) 2011 Baader Computer, Simon Kohout
*/
insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes,active)
values
(608, 10608, '42153', 'Hugo', 'hugo', 'Lindwurm', 'M', null, null,1);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(56, 608, 'P2062R300');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(57, 608, 'P2062R330');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes,active)
values
(104, 10104, '42153', 'jens', 'Doerr', 'Jens', 'M', null, null,1);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(58, 104, 'P2062R110');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(59, 104, 'P2062R100');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(60, 104, 'P2062R200');

commit;