/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_solicitation DROP CONSTRAINT check_dpr_protocol_solicitation_1;

ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT check_dpr_protocol_solicitation_1 CHECK ((protocol_type_id is null and protocol_base_condition_id is null) or
(protocol_type_id is not null and protocol_base_condition_id is null) or
(protocol_type_id is null and protocol_base_condition_id is not null));



CREATE VIEW v_protocol_solicitation_car_model_for_grid
 AS
select
  pscm.protocol_solicitation_car_model_id as protocol_solicitation_car_model_id,
  pscm.protocol_solicitation_id as protocol_solicitation_id,    
  cm.car_model_code as car_model_code, 
  cm.car_model_name as car_model_name,
  pscm.current_car_count as current_car_count,  
  pscm.current_discount as current_discount,    
  pscm.requested_car_count as requested_car_count, 
  pscm.requested_discount as requested_discount

from dpr_protocol_solicitation_car_model pscm
     join dpr_protocol_solicitation ps on (ps.protocol_solicitation_id = pscm.protocol_solicitation_id)
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = ps.protocol_base_condition_id and (pbccm.protocol_id is null or pbccm.protocol_id = ps.protocol_id))
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)     
	 
;


ALTER TABLE dpr_protocol_request_solicitation RENAME COLUMN is_psa_financing TO is_stellantis_financing;
