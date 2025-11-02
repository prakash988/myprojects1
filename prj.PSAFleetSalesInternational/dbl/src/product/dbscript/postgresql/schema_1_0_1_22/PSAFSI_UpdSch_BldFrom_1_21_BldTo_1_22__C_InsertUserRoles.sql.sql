/*
  Inserts new user roles

  (c) 2020 Baader Computer, Vojtech Foret

*/

begin transaction;

delete from lsy_user_role_def where user_role_def_id=27;


insert into lsy_user_role_def (user_role_def_id,
                               user_role_code,
                               user_role_name,
                               external_user_role_code)
values (28,
        'WS_SDH',
        'Webservice SDH',
        'Sollicitation');

insert into lsy_user_role_def (user_role_def_id,
                               user_role_code,
                               user_role_name,
                               external_user_role_code)
values (29,
        'WS_C1ST',
        'Webservice C1ST',
        'CreationCustomer');

insert into lsy_user_role_def (user_role_def_id,
                               user_role_code,
                               user_role_name,
                               external_user_role_code)
values (30,
        'WS_CONTRIB_RENTABILITY',
        'Webservice Contrib Rentability',
        'EtudeRentabilite');

insert into lsy_user_role_def (user_role_def_id,
                               user_role_code,
                               user_role_name,
                               external_user_role_code)
values (31,
        'WS_CONTRIB_COMMERCIAL',
        'Webservice Contrib Commercial',
        'AppellCommerciale');

insert into lsy_user_role_def (user_role_def_id,
                               user_role_code,
                               user_role_name,
                               external_user_role_code)
values (32,
        'WS_CONTRIB_PROTOCOL_INFO',
        'Webservice Contrib Protocol Info',
        'InfoOpportunite');


commit;