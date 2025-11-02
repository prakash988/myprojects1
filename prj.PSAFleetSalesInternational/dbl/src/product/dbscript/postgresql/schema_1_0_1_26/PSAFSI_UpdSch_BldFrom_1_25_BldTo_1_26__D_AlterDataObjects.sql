/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_car_model ADD is_deleted Boolean;
ALTER TABLE dpr_protocol_car_model ADD deleted_in_protocol_request_id Integer;

begin transaction;

update dpr_protocol_car_model 
set is_deleted = false;

commit;



ALTER TABLE dpr_protocol_car_model ALTER COLUMN is_deleted SET NOT NULL;

ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT check_dpr_protocol_car_model_1 CHECK ((is_deleted = true and deleted_in_protocol_request_id is not null) or
(is_deleted = false and deleted_in_protocol_request_id is null));

CREATE INDEX idx_dpr_protocol_car_model_3 ON dpr_protocol_car_model (deleted_in_protocol_request_id)
;

DROP VIEW v_protocol_car_model_for_grid
;

CREATE VIEW v_protocol_car_model_for_grid
 AS
select
  pcm.protocol_car_model_id as protocol_car_model_id, 
  pcm.protocol_id as protocol_id,          
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,  
  pcm.protocol_car_model_code as protocol_car_model_code, 
  pcm.valid_since as valid_since,
  pcm.valid_until as valid_until,
  resolveDataLifecycleState(pcm.valid_since, pcm.valid_until, false) as state,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,    
  cm.lcdv_code as lcdv_code,
  pbccm.sort_order as car_model_sort_order,
  pcm.car_count as car_count,
  pcm.discount as discount,
  pcm.car_model_comment as car_model_comment,
  pcm.premium_comment as premium_comment,    
  coalesce(
	  (select count(*) 
	   from dpr_protocol_request_car_model prcm 
	        join dpr_protocol_request pr on (pr.protocol_request_id = prcm.protocol_request_id)
	   where prcm.protocol_car_model_id = pcm.protocol_car_model_id and pr.protocol_request_state in ('C', 'W') and prcm.state in ('P', 'A')), 0) as request_count,  
  pcm.change_date as protocol_car_model_change_date                        

from dpr_protocol_car_model pcm
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)  
where pcm.is_deleted = false
;

ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT rel_dpr_protocol_car_model_3 FOREIGN KEY (deleted_in_protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
					 