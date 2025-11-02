/*

user_session_id;portal_user_id;dealer_number;login_name;first_name;last_name;user_role_code

WEBCLIENT FILE DIFFERENCES
database: 
99001;99001;SEAT;BROWN;Markus;Brown;P2062R100
x
10201;99001;SEAT;BROWN;Markus;Brown;P2062R100
ADMIN;99001;SEAT;BROWN;Markus;Brown;P2062R100
10211;99001;SEAT;BROWN;Markus;Brown;P2062R100
---------------------------------------------------
database: 
10608;608;42153;hugo;Lindwurm;Hugo;P2062R310,P2062R330
x
10608;608;42153;hugo;Lindwurm;Hugo;P2062R300,P2062R310
---------------------------------------------------

MISSING
10609;609;42153;scholl;Bernhardt;Scholl;P2062R300,P2062R310
*/

INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('76', '608', 'P2062R300');

INSERT INTO tsy_user (user_session_id, portal_user_id, dealer_number, login_name, first_name, last_name, active)
VALUES ('10609', '609', '42153', 'scholl', 'Bernhardt', 'Scholl', '1');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('77', '609', 'P2062R300');
INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('78', '609', 'P2062R310');

commit;