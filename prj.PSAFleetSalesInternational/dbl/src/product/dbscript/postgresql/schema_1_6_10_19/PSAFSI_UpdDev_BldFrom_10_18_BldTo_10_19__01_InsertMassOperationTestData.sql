/*
  Inserts test data

  (c) 2023 Baader Computer, Simon Kohout

*/
begin transaction;

insert into dpr_protocol_mass_operation(protocol_mass_operation_id,
                                        protocol_base_condition_id,
                                        operation_type,
                                        operation_state,
                                        document_id,
                                        changed_by,
                                        changed_at,
                                        operation_state_changed_by,
                                        operation_state_changed_at,
                                        created_by,
                                        created_at)
values (1,
        501,
        'PC',
        'P',
        null,
        1,
        '2023-06-15 10:00:00.00',
        1,
        '2023-06-15 10:00:00.00',
        1,
        '2023-06-15 10:00:00.00');

insert into dpr_protocol_operation_descriptor(protocol_operation_descriptor_id,
                                              protocol_mass_operation_id,
                                              operation_type,
                                              data_consistency_state,
                                              customer_id,
                                              customer_national_ident,
                                              customer_name,
                                              protocol_id,
                                              protocol_valid_since,
                                              protocol_valid_until,
                                              protocol_state,
                                              kam_district_id,
                                              sales_area_id,
                                              owner_area_name,
                                              protocol_dealer_access_type,
                                              follow_up_protocol_operation_descriptor_id)
values (101,
        1,
        'N',
        'O',
        1,
        '111111',
        '111111',
        null,
        '2023-11-01 00:00:00.000',
        '2023-11-01 00:00:00.000',
        'L',
        410,
        null,
        '100',
        'A',
        null);

insert into dpr_protocol_operation_descriptor_promo_code(protocol_operation_descriptor_promo_code_id,
                                                         protocol_operation_descriptor_id,
                                                         promo_code,
                                                         promo_code_id)
values (1011, 101, 'XA', 1001);


insert into dpr_protocol_operation_descriptor(protocol_operation_descriptor_id,
                                              protocol_mass_operation_id,
                                              operation_type,
                                              data_consistency_state,
                                              customer_id,
                                              customer_national_ident,
                                              customer_name,
                                              protocol_id,
                                              protocol_valid_since,
                                              protocol_valid_until,
                                              protocol_state,
                                              kam_district_id,
                                              sales_area_id,
                                              owner_area_name,
                                              protocol_dealer_access_type,
                                              follow_up_protocol_operation_descriptor_id)
values (102,
        1,
        'N',
        'E',
        null,
        'invalid_ident',
        'Test',
        null,
        '2023-11-01 00:00:00.000',
        '2023-11-01 00:00:00.000',
        'L',
        null,
        null,
        'KAM123',
        'A',
        null);
insert into dpr_protocol_operation_descriptor_promo_code(protocol_operation_descriptor_promo_code_id,
                                                         protocol_operation_descriptor_id,
                                                         promo_code,
                                                         promo_code_id)
values (1021, 102, 'XARR', null);

commit;