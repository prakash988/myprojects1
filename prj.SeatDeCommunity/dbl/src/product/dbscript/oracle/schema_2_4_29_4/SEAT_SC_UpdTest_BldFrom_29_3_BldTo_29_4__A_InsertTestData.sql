/*
  This script inserts new available cars for registration and prepared data for valid "Duel 2014" evaluation

  (c) 2014 Baader Computer, Jiri Pergl
*/

update dsc_duel_race set duel_race_end_date = to_date('2014-11-25 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where duel_race_id = 101;
update dsc_duel_race set duel_race_start_date = to_date('2014-11-26 00:00:00', 'yyyy-mm-dd hh24:mi:ss') where duel_race_id = 102;

insert into TSY_CAR (CAR_ID, COMMISSION_NUMBER, COMMISSION_YEAR, VIN, CAR_MODEL_CODE, CAR_MODEL_NAME, CAR_LINE_NAME, CAR_MODEL_EQUIPMENT,   CUSTOMER_NAME1, CUSTOMER_NAME2, CUSTOMER_CATEGORY, WHOLESALE_CONTRACT_NUMBER, DEALER_NUMBER, SELLING_DATE, SALE_REPORTING_DATE,   FIRST_REGISTRATION_DATE, INVOICE_UPE,CATALOG_UPE, IS_USED_CAR, IS_CAR_DELIVERED_DIRECTLY) values (211, '100211', '2014', 'XXXXXXXXXXXXXX211', '5F88NU', 'Ibiza ST Style 1.4 85 HP', 'Ibiza ST Kombi', 'STYLE', null, null, 'PRIVAT', null, '42153', to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), 16193.28, null, 0, 0);
insert into TSY_CAR (CAR_ID, COMMISSION_NUMBER, COMMISSION_YEAR, VIN, CAR_MODEL_CODE, CAR_MODEL_NAME, CAR_LINE_NAME, CAR_MODEL_EQUIPMENT,   CUSTOMER_NAME1, CUSTOMER_NAME2, CUSTOMER_CATEGORY, WHOLESALE_CONTRACT_NUMBER, DEALER_NUMBER, SELLING_DATE, SALE_REPORTING_DATE,   FIRST_REGISTRATION_DATE, INVOICE_UPE,CATALOG_UPE, IS_USED_CAR, IS_CAR_DELIVERED_DIRECTLY) values (212, '100212', '2014', 'XXXXXXXXXXXXXX212', '5F88NU', 'Ibiza ST Style 1.4 85 HP', 'Ibiza ST Kombi', 'STYLE', null, null, 'PRIVAT', null, '42153', to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), 12193.28, null, 0, 0);
insert into TSY_CAR (CAR_ID, COMMISSION_NUMBER, COMMISSION_YEAR, VIN, CAR_MODEL_CODE, CAR_MODEL_NAME, CAR_LINE_NAME, CAR_MODEL_EQUIPMENT,   CUSTOMER_NAME1, CUSTOMER_NAME2, CUSTOMER_CATEGORY, WHOLESALE_CONTRACT_NUMBER, DEALER_NUMBER, SELLING_DATE, SALE_REPORTING_DATE,   FIRST_REGISTRATION_DATE, INVOICE_UPE,CATALOG_UPE, IS_USED_CAR, IS_CAR_DELIVERED_DIRECTLY) values (213, '100213', '2014', 'XXXXXXXXXXXXXX213', '5F88NU', 'Ibiza ST Style 1.4 85 HP', 'Ibiza ST Kombi', 'STYLE', null, null, 'DEMOCAR', null, '42153', to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), 16143.28, null, 0, 0);
insert into TSY_CAR (CAR_ID, COMMISSION_NUMBER, COMMISSION_YEAR, VIN, CAR_MODEL_CODE, CAR_MODEL_NAME, CAR_LINE_NAME, CAR_MODEL_EQUIPMENT,   CUSTOMER_NAME1, CUSTOMER_NAME2, CUSTOMER_CATEGORY, WHOLESALE_CONTRACT_NUMBER, DEALER_NUMBER, SELLING_DATE, SALE_REPORTING_DATE,   FIRST_REGISTRATION_DATE, INVOICE_UPE,CATALOG_UPE, IS_USED_CAR, IS_CAR_DELIVERED_DIRECTLY) values (214, '100214', '2014', 'XXXXXXXXXXXXXX214', '5F88NU', 'Ibiza ST Style 1.4 85 HP', 'Ibiza ST Kombi', 'STYLE', null, null, 'DEMOCAR', null, '42153', to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), 26193.28, null, 0, 0);
insert into TSY_CAR (CAR_ID, COMMISSION_NUMBER, COMMISSION_YEAR, VIN, CAR_MODEL_CODE, CAR_MODEL_NAME, CAR_LINE_NAME, CAR_MODEL_EQUIPMENT,   CUSTOMER_NAME1, CUSTOMER_NAME2, CUSTOMER_CATEGORY, WHOLESALE_CONTRACT_NUMBER, DEALER_NUMBER, SELLING_DATE, SALE_REPORTING_DATE,   FIRST_REGISTRATION_DATE, INVOICE_UPE,CATALOG_UPE, IS_USED_CAR, IS_CAR_DELIVERED_DIRECTLY) values (215, '100215', '2014', 'XXXXXXXXXXXXXX215', '5F88NU', 'Ibiza ST Style 1.4 85 HP', 'Ibiza ST Kombi', 'STYLE', null, null, 'PRIVAT', null, '42153', to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), 14193.28, null, 0, 0);
insert into TSY_CAR (CAR_ID, COMMISSION_NUMBER, COMMISSION_YEAR, VIN, CAR_MODEL_CODE, CAR_MODEL_NAME, CAR_LINE_NAME, CAR_MODEL_EQUIPMENT,   CUSTOMER_NAME1, CUSTOMER_NAME2, CUSTOMER_CATEGORY, WHOLESALE_CONTRACT_NUMBER, DEALER_NUMBER, SELLING_DATE, SALE_REPORTING_DATE,   FIRST_REGISTRATION_DATE, INVOICE_UPE,CATALOG_UPE, IS_USED_CAR, IS_CAR_DELIVERED_DIRECTLY) values (216, '100216', '2014', 'XXXXXXXXXXXXXX216', '5F88NU', 'Ibiza ST Style 1.4 85 HP', 'Ibiza ST Kombi', 'STYLE', null, null, 'PRIVAT', null, '42153', to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), to_date('2014-11-27','yyyy-mm-dd'), 11193.28, null, 0, 0);

insert into dsy_user 
    (user_id, portal_user_id, login_name, first_name, last_name, sc_email,active, community_portal_user_ident)
    values (10603, 603, 'meyer', 'Manfred', 'Meyer', 'manfred.meyer@test.test', 1, 'comm_meyer');
  
insert into dsy_salesman(salesman_id, dealer_id, seat_number, seat_bank_number, salesman_type, salesman_status)
    values (10603, (select(dealer_id) from dsy_dealer where dealer_number = '42153'), 'ADE355', 'ADE448', 'R', 'G');
   
   
insert into dsc_duel_match (duel_match_id, duel_id) values (1002, 1);
insert into dsc_duel_match_race (duel_match_race_id, duel_match_id, duel_race_id) values (10021, 1002, 101);
insert into dsc_duel_match_race (duel_match_race_id, duel_match_id, duel_race_id) values (10022, 1002, 102);
insert into dsc_duel_match_participant(duel_match_participant_id, duel_match_id, salesman_id, sort_order) values (10021, 1002, 10603, 1);


insert into dsy_user 
    (user_id, portal_user_id, login_name, first_name, last_name, sc_email,active, community_portal_user_ident)
    values (10604, 604, 'uwe', 'Max', 'Uwe', 'max.uw@test.test', 1, 'comm_uwe');
  
insert into dsy_salesman(salesman_id, dealer_id, seat_number, seat_bank_number, salesman_type, salesman_status)
    values (10604, (select(dealer_id) from dsy_dealer where dealer_number = '42153'), 'AHG355', 'AXE878', 'R', 'G');
    
insert into dsy_user 
  (user_id, portal_user_id, login_name, first_name, last_name, sc_email,active, community_portal_user_ident)
    values (10605, 605, 'hubert', 'Hubert', 'Lehmen', 'hubert.lehmen@test.test', 1, 'comm_uwe');
  
insert into dsy_salesman(salesman_id, dealer_id, seat_number, seat_bank_number, salesman_type, salesman_status)
    values (10605, (select(dealer_id) from dsy_dealer where dealer_number = '42153'), 'ATG355', 'RXE878', 'R', 'G');
   
   
insert into dsc_duel_match (duel_match_id, duel_id) values (1003, 1);
insert into dsc_duel_match_race (duel_match_race_id, duel_match_id, duel_race_id) values (10031, 1003, 101);
insert into dsc_duel_match_race (duel_match_race_id, duel_match_id, duel_race_id) values (10032, 1003, 102);
insert into dsc_duel_match_participant(duel_match_participant_id, duel_match_id, salesman_id, sort_order) values (10031, 1003, 10604, 1);
insert into dsc_duel_match_participant(duel_match_participant_id, duel_match_id, salesman_id, sort_order) values (10032, 1003, 10605, 2);


commit;

