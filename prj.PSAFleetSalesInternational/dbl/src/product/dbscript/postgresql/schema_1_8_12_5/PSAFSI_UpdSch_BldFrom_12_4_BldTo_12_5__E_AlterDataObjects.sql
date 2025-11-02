/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE VIEW v_scoring_group_car_model_for_grid
 AS
select 
  cm.car_model_id as car_model_id,
  sg.scoring_group_id as scoring_group_id,
  sgcr.scoring_group_change_request_id as scoring_group_change_request_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  case
    when sgcr.scoring_group_change_request_id is null then 'A' /* Active */
    when crcmsi.car_model_set_item_id is null then 'O' /* Obsolete / Outdated */
    else 'A' /* Active */
  end as car_model_state

from dpr_scoring_group sg
     left outer join dpr_scoring_group_change_request sgcr on (sgcr.scoring_group_id = sg.scoring_group_id and sgcr.state = 'P') 
     join lca_car_model_set_item cmsi on (cmsi.car_model_set_id = sg.car_model_set_id)
     join lca_car_model cm on (cm.car_model_id = cmsi.car_model_id)
     left outer join lca_car_model_set_item crcmsi on (crcmsi.car_model_set_id = sgcr.car_model_set_id and crcmsi.car_model_id = cm.car_model_id)
     
union all

select 
  cm.car_model_id as car_model_id,
  sg.scoring_group_id as scoring_group_id,
  sgcr.scoring_group_change_request_id as scoring_group_change_request_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  'N' as car_model_state /* New */

from dpr_scoring_group sg
     join dpr_scoring_group_change_request sgcr on (sgcr.scoring_group_id = sg.scoring_group_id and sgcr.state = 'P') 
     join lca_car_model_set_item cmsi on (cmsi.car_model_set_id = sgcr.car_model_set_id)
     join lca_car_model cm on (cm.car_model_id = cmsi.car_model_id)
where not exists (select 1 from lca_car_model_set_item sgcmsi where sgcmsi.car_model_set_id = sg.car_model_set_id and sgcmsi.car_model_id = cm.car_model_id)     
;
