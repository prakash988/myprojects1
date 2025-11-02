/*
  Updates the contract type definitions

  (c) 2021 Baader Computer, Marketa Jarkovska

*/

begin transaction
go

update lcu_contract_type
set action_bonus_supported = 0, action_code_supported = 0
from lcu_contract_type_group ctg
where lcu_contract_type.contract_type_group_id = ctg.contract_type_group_id and
      (ctg.mandant_id in (2, 3)) and (action_bonus_supported = 1 or action_code_supported = 1); 

commit
go