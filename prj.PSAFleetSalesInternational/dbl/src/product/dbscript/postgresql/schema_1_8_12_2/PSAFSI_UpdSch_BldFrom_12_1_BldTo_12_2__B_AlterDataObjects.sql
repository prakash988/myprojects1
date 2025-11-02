/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_system_configuration RENAME COLUMN max_automatic_solicitation_car_pool_difference_threshold TO max_automatic_solicitation_car_pools_ratio_threshold;
ALTER TABLE dsy_system_configuration ALTER COLUMN max_automatic_solicitation_car_pools_ratio_threshold TYPE Numeric(4,2);

ALTER TABLE dsy_system_configuration DROP CONSTRAINT check_dsy_system_configuration_2;
ALTER TABLE dsy_system_configuration ADD CONSTRAINT check_dsy_system_configuration_2 CHECK ((is_scoring_tool_supported = true and max_automatic_solicitation_car_pools_ratio_threshold is not null and max_automatic_solicitation_car_pool_car_count_ratio_threshold is not null) or
(is_scoring_tool_supported = false and is_scoring_tool_supported_for_all_dealers = false));

ALTER TABLE dcu_customer ADD scoring_reference_protocol_solicitation_id Integer;

CREATE INDEX idx_dcu_customer_25 ON dcu_customer (scoring_reference_protocol_solicitation_id);



ALTER TABLE dpr_protocol_solicitation_car_pool DROP CONSTRAINT protocol_solicitation_car_pool_type_check;

begin transaction;

update dpr_protocol_solicitation_car_pool
set car_pool_type = 'L'
where car_pool_type = 'D';

commit;

ALTER TABLE dpr_protocol_solicitation_car_pool ADD CONSTRAINT protocol_solicitation_car_pool_type_check CHECK (car_pool_type in ('L', 'S', 'E'));



ALTER TABLE dpr_protocol_solicitation DROP CONSTRAINT check_dpr_protocol_solicitation_1;

ALTER TABLE dpr_protocol_solicitation ADD car_pool_type Character(1) 
        CONSTRAINT protocol_solicitation_car_pool_type_check CHECK (car_pool_type in ('L', 'S', 'E'));
		
ALTER TABLE dpr_protocol_solicitation ADD scoring_reference_protocol_solicitation_id Integer;
ALTER TABLE dpr_protocol_solicitation ADD external_car_pool_total_count Integer;

begin transaction;

update dpr_protocol_solicitation
set car_pool_type = case when exists (select 1 from dpr_protocol_solicitation_car_pool cp where cp.protocol_solicitation_id = dpr_protocol_solicitation.protocol_solicitation_id and cp.car_pool_type = 'L') then 'L' else 'S' end;

commit;

ALTER TABLE dpr_protocol_solicitation ALTER COLUMN car_pool_type SET NOT NULL;


ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT check_dpr_protocol_solicitation_1 CHECK ((protocol_solicitation_type = 'P' and scoring_group_id is null and is_forced_manual_solicitation = true and scoring_reference_protocol_solicitation_id is null and external_car_pool_total_count is null and scoring_level is null) or
(protocol_solicitation_type = 'S' and (scoring_group_id is not null or (scoring_group_id is null and protocol_base_condition_id is null))));

CREATE INDEX idx_dpr_protocol_solicitation_6 ON dpr_protocol_solicitation (scoring_reference_protocol_solicitation_id);


ALTER TABLE dpr_protocol_solicitation_trn DROP COLUMN car_pool_type;
ALTER TABLE dpr_protocol_solicitation_trn ADD original_protocol_solicitation_id Integer;

CREATE INDEX idx_dpr_protocol_solicitation_trn_5 ON dpr_protocol_solicitation_trn (original_protocol_solicitation_id);


ALTER TABLE dpr_protocol_solicitation_trn ADD CONSTRAINT rel_dpr_protocol_solicitation_trn_5 FOREIGN KEY (original_protocol_solicitation_id) REFERENCES dpr_protocol_solicitation (protocol_solicitation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT rel_dpr_protocol_solicitation_6 FOREIGN KEY (scoring_reference_protocol_solicitation_id) REFERENCES dpr_protocol_solicitation (protocol_solicitation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_25 FOREIGN KEY (scoring_reference_protocol_solicitation_id) REFERENCES dpr_protocol_solicitation (protocol_solicitation_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

