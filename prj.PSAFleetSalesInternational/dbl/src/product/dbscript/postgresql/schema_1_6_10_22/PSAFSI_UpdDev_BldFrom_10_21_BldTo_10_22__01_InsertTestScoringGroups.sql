begin
transaction;

/* SG L1 */

insert into dpr_protocol_type (protocol_type_id,
                               market_mandant_id,
                               protocol_type_code,
                               protocol_type_name,
                               protocol_bonus_type,
                               protocol_level,
                               protocol_sales_type,
                               protocol_buyback_type,
                               active,
                               car_model_set_type,
                               protocol_creation_strategy,
                               is_car_count_required,
                               is_imported_car_model_supported,
                               is_custom_car_model_supported,
                               created_by,
                               created_at,
                               changed_by,
                               changed_at,
                               origin_type)
values (5005,
        201,
        '5005',
        'DE-PEU Scoring group L1',
        'D',
        'L',
        'I',
        'N',
        true,
        'S',
        'R',
        false,
        false,
        false,
        1,
        '2020-11-12 16:00:00.000',
        1,
        '2020-11-12 16:00:00.000',
        'A');

insert into dpr_protocol_base_condition (protocol_base_condition_id,
                                         protocol_base_condition_code,
                                         protocol_base_condition_name,
                                         protocol_type_id,
                                         car_model_set_id,
                                         document_id,
                                         valid_since,
                                         valid_until,
                                         state,
                                         origin_type,
                                         default_discount_type,
                                         created_by,
                                         created_at,
                                         changed_by,
                                         changed_at,
                                         tco_usage_type,
                                         ccb_usage_type)
values (516,
        '516',
        'Protocol base conditions - SG1 - 2023',
        5005,
        1101,
        null,
        '2023-01-01 00:00:00.000',
        '2023-12-31 23:59:59.999',
        'A',
        'A',
        'N',
        1,
        '2022-12-21 16:00:00.000',
        1,
        '2022-12-21 16:00:00.000',
        'P',
        'H');

insert into dpr_protocol_base_condition_promo_code (protocol_base_condition_promo_code_id,
                                                    protocol_base_condition_id,
                                                    promo_code_id,
                                                    is_default)
values (5161,
        516,
        1001,
        true);

insert into dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id,
                                                   protocol_base_condition_id,
                                                   car_model_id,
                                                   active,
                                                   sort_order,
                                                   default_discount,
                                                   is_default_car_model_version_defined)
select 516 * 1000 + sort_order,
       516,
       car_model_id,
       true,
       sort_order,
       5,
       false
from lca_car_model_set_item
where car_model_set_id = 1101;


/* SG L2 */

insert into dpr_protocol_type (protocol_type_id,
                               market_mandant_id,
                               protocol_type_code,
                               protocol_type_name,
                               protocol_bonus_type,
                               protocol_level,
                               protocol_sales_type,
                               protocol_buyback_type,
                               active,
                               car_model_set_type,
                               protocol_creation_strategy,
                               is_car_count_required,
                               is_imported_car_model_supported,
                               is_custom_car_model_supported,
                               created_by,
                               created_at,
                               changed_by,
                               changed_at,
                               origin_type)
values (5006,
        201,
        '5006',
        'DE-PEU Scoring group L2',
        'D',
        'L',
        'I',
        'N',
        true,
        'S',
        'R',
        false,
        false,
        false,
        1,
        '2020-11-12 16:00:00.000',
        1,
        '2020-11-12 16:00:00.000',
        'A');

insert into dpr_protocol_base_condition (protocol_base_condition_id,
                                         protocol_base_condition_code,
                                         protocol_base_condition_name,
                                         protocol_type_id,
                                         car_model_set_id,
                                         document_id,
                                         valid_since,
                                         valid_until,
                                         state,
                                         origin_type,
                                         default_discount_type,
                                         created_by,
                                         created_at,
                                         changed_by,
                                         changed_at,
                                         tco_usage_type,
                                         ccb_usage_type)
values (517,
        '517',
        'Protocol base conditions - SG L2 - 2023',
        5006,
        1101,
        null,
        '2023-01-01 00:00:00.000',
        '2023-12-31 23:59:59.999',
        'A',
        'A',
        'N',
        1,
        '2022-12-21 16:00:00.000',
        1,
        '2022-12-21 16:00:00.000',
        'P',
        'H');

insert into dpr_protocol_base_condition_promo_code (protocol_base_condition_promo_code_id,
                                                    protocol_base_condition_id,
                                                    promo_code_id,
                                                    is_default)
values (5171,
        517,
        1011,
        true);

insert into dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id,
                                                   protocol_base_condition_id,
                                                   car_model_id,
                                                   active,
                                                   sort_order,
                                                   default_discount,
                                                   is_default_car_model_version_defined)
select 517 * 1000 + sort_order,
       517,
       car_model_id,
       true,
       sort_order,
       10,
       false
from lca_car_model_set_item
where car_model_set_id = 1101;

/* Scoring group */

INSERT INTO dpr_scoring_group(scoring_group_id,
                              market_mandant_id,
                              scoring_group_code,
                              scoring_group_name,
                              car_model_set_id,
                              valid_since,
                              valid_until,
                              state,
                              solicitation_order,
                              is_automatic_scoring_allowed,
                              promo_code_selection_type,
                              default_protocol_validity_type,
                              created_by,
                              created_at,
                              changed_by,
                              changed_at)
VALUES (1,
        201,
        '2023-SG-1',
        '2023 Test Scoring group',
        1101,
        '2023-01-01 00:00:00.000',
        '2023-12-31 23:59:59.999',
        'A',
        1,
        true,
        'A',
        'EY',
        1,
        '2022-12-21 16:00:00.000',
        1,
        '2022-12-21 16:00:00.000');

INSERT INTO dpr_scoring_group_protocol_type(scoring_group_protocol_type_id,
                                            scoring_group_id,
                                            scoring_level_id,
                                            protocol_type_id,
                                            scoring_level,
                                            points_from,
                                            points_to)
VALUES (11,
        1,
        1,
        5005,
        1,
        5,
        10);

INSERT INTO dpr_scoring_group_protocol_base_condition(scoring_group_protocol_base_condition_id,
                                                      scoring_group_protocol_type_id,
                                                      protocol_base_condition_id)
VALUES (1101,
        11,
        516);

INSERT INTO dpr_scoring_group_protocol_type_promo_code(scoring_group_protocol_type_promo_code_id,
                                                       scoring_group_protocol_type_id,
                                                       promo_code_id)
VALUES (1101,
        11,
        1001);

INSERT INTO dpr_scoring_group_protocol_type(scoring_group_protocol_type_id,
                                            scoring_group_id,
                                            scoring_level_id,
                                            protocol_type_id,
                                            scoring_level,
                                            points_from,
                                            points_to)
VALUES (12,
        1,
        2,
        5006,
        2,
        10,
        9999);

INSERT INTO dpr_scoring_group_protocol_base_condition(scoring_group_protocol_base_condition_id,
                                                      scoring_group_protocol_type_id,
                                                      protocol_base_condition_id)
VALUES (1102,
        12,
        517);

INSERT INTO dpr_scoring_group_protocol_type_promo_code(scoring_group_protocol_type_promo_code_id,
                                                       scoring_group_protocol_type_id,
                                                       promo_code_id)
VALUES (1102,
        11,
        1011);

COMMIT;