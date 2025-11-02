/*
  Updates the protocol data

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dpr_protocol
set dealer_access_type = 'D'
where dealer_access_type <> 'D' and 
      exists (select 1 
			  from dpr_protocol_base_condition pbc 
			       join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
			  where pbc.protocol_base_condition_id = dpr_protocol.protocol_base_condition_id and pt.protocol_level = 'L');

commit;