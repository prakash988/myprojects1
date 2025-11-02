/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_solicitation_car_model_for_grid;

ALTER TABLE dpr_protocol_solicitation ADD reference_date Timestamp(3) NOT NULL;

ALTER TABLE dpr_protocol_solicitation_trn ALTER COLUMN protocol_solicitation_id DROP NOT NULL;
ALTER TABLE dpr_protocol_solicitation_trn ADD is_car_pool_committed Boolean NOT NULL;

CREATE UNIQUE INDEX uidx_dpr_protocol_solicitation_trn_1 ON dpr_protocol_solicitation_trn (protocol_solicitation_id)
WHERE protocol_solicitation_id is not null
;

ALTER TABLE dpr_protocol_solicitation_car_model ADD car_model_comment Text;


CREATE VIEW v_protocol_solicitation_car_model_for_grid
 AS

select
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
  pscm.protocol_solicitation_car_model_id as protocol_solicitation_car_model_id,
  pscm.protocol_solicitation_id as protocol_solicitation_id,    
  cm.car_model_code as car_model_code, 
  cm.car_model_name as car_model_name,
  pscm.current_car_count as current_car_count,  
  pscm.current_discount as current_discount,    
  pscm.requested_car_count as requested_car_count, 
  pscm.requested_discount as requested_discount,
  pscm.car_model_comment as car_model_comment,
  pscm.change_date as change_date

from dpr_protocol_solicitation ps
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = ps.protocol_base_condition_id and (pbccm.protocol_id is null or pbccm.protocol_id = ps.protocol_id))
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)     
	 left outer join dpr_protocol_solicitation_car_model pscm on (pscm.protocol_solicitation_id = ps.protocol_solicitation_id and pscm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id)

;
