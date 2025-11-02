/*
  Updates the contract types

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go


update lcu_contract_type
set is_default_discount_recommended_per_default = 1 
where contract_type_name in ('Behinderte "H"', 'Kundengruppe "K"', 'Lieferabkommen "G"', 'VIP-Geschäfte "Z"');


delete from ctr
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ctr.report_type = 'F' and ct.contract_type_group_id = 201;


commit
go

