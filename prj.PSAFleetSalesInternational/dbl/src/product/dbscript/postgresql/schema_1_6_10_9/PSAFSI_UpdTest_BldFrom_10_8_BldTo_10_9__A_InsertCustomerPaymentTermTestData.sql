/*
  Inserts the payment terms test data

  (c) 2023 Baader Computer, Simon Kohout

*/


begin transaction;

insert into dsy_payment_term_approval_type(payment_term_approval_type_id,
                                           market_id,
                                           created_by,
                                           created_at,
                                           changed_by,
                                           changed_at)
values (2, 2, 1, '2023-04-18 13:00:00.000', 1, '2023-04-18 13:00:00.000');

insert into dsy_payment_term_approval_type_version(payment_term_approval_type_version_id,
                                                   payment_term_approval_type_id,
                                                   created_by,
                                                   created_at,
                                                   changed_by,
                                                   chnaged_at)
values (21, 2, 1, '2023-04-18 13:00:00.000', 1, '2023-04-18 13:00:00.000');

update dsy_payment_term_approval_type
set current_payment_term_approval_type_version_id=21
where payment_term_approval_type_id = 2;

insert into dsy_payment_term_approval_authorization(payment_term_approval_authorization_id,
                                                    payment_term_approval_type_version_id,
                                                    payment_term_approval_authorization_group_id,
                                                    ranking,
                                                    sort_order)
values (211, 21, 4, 1, 1);
insert into dsy_payment_term_approval_authorization(payment_term_approval_authorization_id,
                                                    payment_term_approval_type_version_id,
                                                    payment_term_approval_authorization_group_id,
                                                    ranking,
                                                    sort_order)
values (212, 21, 33, 2, 2);
insert into dsy_payment_term_approval_authorization(payment_term_approval_authorization_id,
                                                    payment_term_approval_type_version_id,
                                                    payment_term_approval_authorization_group_id,
                                                    ranking,
                                                    sort_order)
values (213, 21, 48, 2, 3);
insert into dsy_payment_term_approval_authorization(payment_term_approval_authorization_id,
                                                    payment_term_approval_type_version_id,
                                                    payment_term_approval_authorization_group_id,
                                                    ranking,
                                                    sort_order)
values (214, 21, 47, 3, 4);

update dcu_customer
set customer_vat_ident='VT-1001'
where customer_id = 4;
update dcu_customer
set customer_vat_ident='VT-1002'
where customer_id = 3;

insert into dcu_customer_payment_term(customer_payment_term_id,
                                      customer_id,
                                      payment_term_lead_time_type_id,
                                      payment_term_lead_time_id,
                                      valid_since,
                                      valid_until,
                                      customer_national_ident,
                                      customer_vat_ident,
                                      state,
                                      created_by,
                                      created_at,
                                      changed_by,
                                      changed_at)
values (31,
        3,
        1,
        null,
        '2020-01-01 00:00:00.000',
        '2099-12-31 23:59:59.999',
        null,
        'VT-1002',
        'A',
        1,
        '2023-04-18 13:00:00.000'
           , 1,
        '2023-04-18 13:00:00.000');

insert into dcu_customer_payment_term(customer_payment_term_id,
                                      customer_id,
                                      payment_term_lead_time_type_id,
                                      payment_term_lead_time_id,
                                      valid_since,
                                      valid_until,
                                      customer_national_ident,
                                      customer_vat_ident,
                                      state,
                                      created_by,
                                      created_at,
                                      changed_by,
                                      changed_at)
values (32,
        3,
        1,
        null,
        '2030-01-01 00:00:00.000',
        '2099-12-31 23:59:59.999',
        null,
        'VT-1002',
        'R',
        1,
        '2023-04-18 13:00:00.000'
           , 1,
        '2023-04-18 13:00:00.000');

insert into dcu_customer_payment_term_approval(customer_payment_term_approval_id,
                                               customer_payment_term_approval_code,
                                               payment_term_approval_type_version_id)
values (1, 'PWA-001', 21);

insert into dcu_customer_payment_term_approval_item(customer_payment_term_approval_item_id,
                                                    customer_payment_term_approval_id,
                                                    customer_payment_term_id,
                                                    customer_relation_type,
												    state)
values (11,
        1,
        32,
        'N',
	    'R');

insert into dcu_customer_payment_term_approval_auth_ranking_group(customer_payment_term_approval_auth_ranking_group_id,
                                                                  customer_payment_term_approval_item_id,
                                                                  ranking,
                                                                  authorization_state,
                                                                  validation_started_at,
                                                                  validation_finished_at)
values (111,
        11,
        1,
        'P',
        '2023-04-018 16:00:00.000',
        null);

insert into dcu_customer_payment_term_approval_authorization(customer_payment_term_approval_authorization_id,
                                                             customer_payment_term_approval_auth_ranking_group_id,
                                                             payment_term_approval_authorization_group_id,
                                                             authorization_state,
                                                             sort_order)
values (1111,
        111,
        4,
        'P',
        1);

insert into dcu_customer_payment_term_approval_auth_ranking_group(customer_payment_term_approval_auth_ranking_group_id,
                                                                  customer_payment_term_approval_item_id,
                                                                  ranking,
                                                                  authorization_state,
                                                                  validation_started_at,
                                                                  validation_finished_at)
values (112,
        11,
        2,
        'N',
        null,
        null);
insert into dcu_customer_payment_term_approval_authorization(customer_payment_term_approval_authorization_id,
                                                             customer_payment_term_approval_auth_ranking_group_id,
                                                             payment_term_approval_authorization_group_id,
                                                             authorization_state,
                                                             sort_order)
values (1121,
        112,
        33,
        'P',
        2);
insert into dcu_customer_payment_term_approval_authorization(customer_payment_term_approval_authorization_id,
                                                             customer_payment_term_approval_auth_ranking_group_id,
                                                             payment_term_approval_authorization_group_id,
                                                             authorization_state,
                                                             sort_order)
values (1122,
        112,
        48,
        'P',
        3);

insert into dcu_customer_payment_term_approval_auth_ranking_group(customer_payment_term_approval_auth_ranking_group_id,
                                                                  customer_payment_term_approval_item_id,
                                                                  ranking,
                                                                  authorization_state,
                                                                  validation_started_at,
                                                                  validation_finished_at)
values (113,
        11,
        3,
        'N',
        null,
        null);
insert into dcu_customer_payment_term_approval_authorization(customer_payment_term_approval_authorization_id,
                                                             customer_payment_term_approval_auth_ranking_group_id,
                                                             payment_term_approval_authorization_group_id,
                                                             authorization_state,
                                                             sort_order)
values (1131,
        113,
        47,
        'P',
        3);

update dcu_customer_payment_term_approval_authorization
set authorization_state='A',
    changed_at='2023-04-18 16:00:00.000',
    changed_by=1
where customer_payment_term_approval_authorization_id = 1111;

commit;