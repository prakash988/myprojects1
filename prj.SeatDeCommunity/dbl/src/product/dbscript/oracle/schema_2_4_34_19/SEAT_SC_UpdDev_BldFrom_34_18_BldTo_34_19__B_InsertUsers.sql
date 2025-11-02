INSERT INTO tsy_user (user_session_id, portal_user_id, dealer_number, login_name, first_name, last_name, active)
VALUES ('99001', '99001', 'SEAT', 'BROWN', 'Markus', 'Brown', '1');

INSERT INTO tsy_user_role (user_role_id, portal_user_id, user_role_code)
VALUES ('89', '99001', 'P2062R100');

commit;