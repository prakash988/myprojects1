/*
  Updates new customer contract type 

  (c) 2019 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_type
set is_default_discount_recommended_per_default = 1
where contract_type_group_id in (101, 201) and contract_type_name in ('Behinderte "H"', 'Fahrschulen "F"', 'Fahrzeugumbauer "U"', 'Kommunen "X"', 'Kundengruppe "K"', 'Lieferabkommen "G"', 'Taxen "T"', 'VIP-Geschäfte "Z"');

update lcu_contract_type
set action_bonus_supported = 1
where contract_type_group_id in (101, 201) and contract_type_name in ('Lieferabkommen "G"');

update lcu_contract_type
set for_mandant_customer = 1, for_non_mandant_customer = 0, is_car_count_required_per_default = 1
where contract_type_id = 146;


update lcu_contract_type
set is_car_count_required_per_default = 0
where contract_type_id in (143, 243);

update lcu_contract_type
set action_bonus_supported = 1
where contract_type_group_id = 201 and contract_type_name in ('Rahmenabkommen "C"', 'Kundengruppe "A"', 'Kundengruppe "A+1"', 'Kundengruppe "A+2"', 'Kundengruppe "A+3"', 'Kundengruppe "A+4"');


commit
go


