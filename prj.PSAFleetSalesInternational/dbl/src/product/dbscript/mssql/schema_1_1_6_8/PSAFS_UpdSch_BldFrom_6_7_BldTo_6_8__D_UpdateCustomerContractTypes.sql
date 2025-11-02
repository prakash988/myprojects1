/*
  Updates the customer contract types 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go


update ct
set ct.for_non_mandant_customer = 0, ct.for_mandant_customer = 1
from lcu_contract_type ct
where ct.contract_type_group_id = 101 and ct.contract_type_name in ('Sonderzusage "A" (Verband)', 'Sonderzusage "G" (Groﬂflotte)', 'Sonderzusage "E" (Sondergesch‰ft)');


commit
go


