/*
 Inserts users

  (c) 2015 Baader Computer, Jiri Pergl
*/


delete from tsy_user_role;
delete from tsy_user;

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(201, 10201, '40789', 'Ferda', 'Ferda', 'Mravenec', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(1, 201, 'P2062R300');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(2, 201, 'P2062R340');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(202, 202, '40789', 'Rudolf', 'Rudolf', 'Blažek', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(5, 202, 'P2062R100');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(6, 202, 'P2062R110');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(7, 202, 'P2062R200');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(8, 202, 'P2062R210');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(9, 202, 'P2062R220');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(3, 202, 'P2062R300');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(4, 202, 'P2062R310');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(11, 202, 'P2062R320');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(12, 202, 'P2062R330');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(203, 203, '40789', 'Lorenc', 'Antonin', 'Lorenc', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(13, 203, 'P2062R100');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(14, 203, 'P2062R110');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(15, 203, 'P2062R200');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(16, 203, 'P2062R330');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(204, 204, 40789, 'AutoDealer', 'Pavel', 'Jirotka', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(17, 204, 'P2062R330');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(205, 205, '41921', 'Smutny', 'Jan', 'Smutny', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(18, 205, 'P2062R320');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(206, 206, '49581', 'Hruška', 'Hruška', 'Boøivoj', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(19, 206, 'P2062R330');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(207, 207, '49581', 'Tomek', 'Tomek', 'Karel', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(20, 207, 'P2062R300');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(21, 207, 'P2062R310');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(24, 207, 'P2062R340');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(22, 207, 'P2062R320');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(208, 208, '22222', 'Analytik', 'Libor', 'Šiška', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(23, 208, 'P2062R110');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(209, 209, '41921', 'NewSalesmanRetail', 'Petr', 'Troník', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(25, 209, 'P2062R300');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(26, 209, 'P2062R340');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(210, 210, '41921', 'NewSalesmanWholesale', 'Josef', 'Krupka', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(27, 210, 'P2062R310');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(28, 210, 'P2062R340');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(211, 211, '41921', 'NewSalesmanUsedcar', 'Jan', 'Plašil', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(29, 211, 'P2062R320');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(212, 10212, '41921', 'Kniha', 'Tomáš', 'Kniha', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(30, 212, 'P2062R310');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(31, 212, 'P2062R340');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(213, 213, '40313', 'dealerWithDealerGroupMembers', 'Jan', 'Krátký', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(32, 213, 'P2062R330');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(214, 214, '40789', 'Regionalní representant', 'Rudolf', 'Remek', 'M', 'Nord', '01, 02, 03, 04, 05, 06, 07, 08');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(33, 214, 'P2062R210');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(215, 215, '40789', 'Okresní manažer', 'Ota', 'Mouèka', 'M', null, '05, 06');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(10, 215, 'P2062R220');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(216, 216, '40789', 'Bezvazební', 'Rudolf', 'Bezvazební', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(34, 216, 'P2062R300');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(35, 216, 'P2062R340');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(217, 217, '40789', 'Starý', 'Pavel', 'Starý', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(36, 217, 'P2062R300');

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(37, 217, 'P2062R340');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(218, 218, '44563', 'dealerWithoutRankingGroup', 'Otakar', 'Kurpièka', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(38, 218, 'P2062R330');

insert into tsy_user
(portal_user_id, user_session_id, dealer_number, login_name, first_name, last_name, salutation_type, region_codes, district_codes)
values
(219, 219, 'SEATD', 'Novotny', 'Jan', 'Novotny', 'M', null, null);

insert into tsy_user_role
(user_role_id, portal_user_id, user_role_code)
values 
(39, 219, 'P2062R230');

commit;