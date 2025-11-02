/*
  Update library data

  (c) 2014 Baader Computer, Roman Kunovsky

*/

BEGIN TRANSACTION
go

update lcu_contract_type
set contract_type_name = 'Kundengruppe "M"'
where contract_type_name = 'M'
go

update lcu_contract_type
set contract_type_name = 'Kundengruppe "L"'
where contract_type_name = 'L'
go

update lcu_contract_type
set contract_type_name = 'Kundengruppe "XL"'
where contract_type_name = 'XL'
go

update lcu_contract_type
set contract_type_name = 'Kundengruppe "TL"'
where contract_type_name = 'TL'
go

COMMIT
go