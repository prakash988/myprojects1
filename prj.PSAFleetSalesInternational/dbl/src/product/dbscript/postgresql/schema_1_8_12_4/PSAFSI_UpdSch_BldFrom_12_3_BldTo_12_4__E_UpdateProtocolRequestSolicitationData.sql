/*
  Updates the protocol request solicitation data

  (c) 2023 Baader Computer, Roman Kunovsky

*/


begin transaction;

insert into dpr_protocol_request_solicitation_scoring_kpi_value (
  protocol_request_solicitation_scoring_kpi_value_id,
  protocol_request_id,
  scoring_kpi_value_id,
  volume	
)
select 
  nextval('s_dpr_protocol_request_solicitation_scoring_kpi_value'),
  prs.protocol_request_id,
  psskv.scoring_kpi_value_id,
  psskv.volume	
from dpr_protocol_solicitation_scoring_kpi_value psskv
     join dpr_protocol_request_solicitation prs on (prs.protocol_solicitation_id = psskv.protocol_solicitation_id)
where not exists (select 1 from dpr_protocol_request_solicitation_scoring_kpi_value prsskv
				                join dpr_protocol_request_solicitation prs on (prs.protocol_request_id = prsskv.protocol_request_id)
				           where prs.protocol_solicitation_id = psskv.protocol_solicitation_id);

commit;
