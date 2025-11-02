/*
user_session_id;portal_user_id;dealer_number;login_name;first_name;last_name;user_role_code

CORE FILE DIFFERENCES
database: 
10201;201;40789;Ferda;Ferda;Mravenec;P2062R300,P2062R340
x
10201;99001;SEAT;BROWN;Markus;Brown;P2062R100
--------------------------------------------------------------
database: 
207;207;49581;Tomek;Tomek;Karel;P2062R300,P2062R310,P2062R320,P2062R340
x
207;207;42153;Tomek;Tomek;Karel;P2062R300,P2062R310,P2062R320,P2062R340
------------------------------------------------------------------------

MISSING
10601;601;42153;dampf;Hans;Dampf;P2062R300
10602;602;42153;racho;Volker;Racho;P2062R300
10603;603;42153;meyer;Manfred;Meyer;P2062R300
10604;604;42153;uwe;Max;Uwe;P2062R300
10605;605;42153;hubert;Hubert;Lehmen;P2062R300
*/


INSERT INTO tsy_user (user_session_id, portal_user_id, dealer_number, login_name, first_name, last_name, active)
VALUES ('10601', '601', '42153', 'dampf', 'Hans', 'Dampf', '1');
INSERT INTO tsy_user (user_session_id, portal_user_id, dealer_number, login_name, first_name, last_name, active)
VALUES ('10602', '602', '42153', 'racho', 'Volker', 'Racho', '1');
INSERT INTO tsy_user (user_session_id, portal_user_id, dealer_number, login_name, first_name, last_name, active)
VALUES ('10603', '603', '42153', 'meyer', 'Manfred', 'Meyer', '1');
INSERT INTO tsy_user (user_session_id, portal_user_id, dealer_number, login_name, first_name, last_name, active)
VALUES ('10604', '604', '42153', 'uwe', 'Max', 'Uwe', '1');
INSERT INTO tsy_user (user_session_id, portal_user_id, dealer_number, login_name, first_name, last_name, active)
VALUES ('10605', '605', '42153', 'hubert', 'Hubert', 'Lehmen', '1');

INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('76', '601', 'P2062R300');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('77', '602', 'P2062R300');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('78', '603', 'P2062R300');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('79', '604', 'P2062R300');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('80', '605', 'P2062R300');

/*----------------------------------------------------------------------------------*/
INSERT INTO tsy_user (user_session_id, portal_user_id, dealer_number, login_name, first_name, last_name, active)
VALUES ('10606', '606', '34029', 'wrede', 'Wrede', 'Mark', '1');
INSERT INTO tsy_user (user_session_id, portal_user_id, dealer_number, login_name, first_name, last_name, active)
VALUES ('10607', '607', '34088', 'patane', 'Patane', 'Max', '1');
INSERT INTO tsy_user (user_session_id, portal_user_id, dealer_number, login_name, first_name, last_name, active)
VALUES ('10609', '609', '42153', 'scholl', 'Bernhardt', 'Scholl', '1');


INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('81', '606', 'P2062R300');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('82', '606', 'P2062R310');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('83', '606', 'P2062R340');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('84', '607', 'P2062R300');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('85', '607', 'P2062R310');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('86', '607', 'P2062R340');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('87', '609', 'P2062R300');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('88', '609', 'P2062R310');

commit;