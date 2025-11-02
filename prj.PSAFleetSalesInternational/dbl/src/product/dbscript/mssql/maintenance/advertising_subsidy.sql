--update advertising_subsidy
update ccmb set ccmb.advertising_subsidy = vd.WKZ
 from dcu_contract_car_model_bonus ccmb 
join FleetSales_20140418..VEREINBARUNG_DETAIL vd on ccmb.contract_car_model_bonus_id = vd.ID_VEREINBARUNG_DETAIL + 1000000
join FleetSales_20140418..vereinbarung v on v.ID_VEREINBARUNG = vd.ID_VEREINBARUNG
join dcu_contract_period cp on cp.contract_period_id = ccmb.contract_period_id
join dcu_contract c on c.contract_id = cp.contract_id
where vd.WKZ is not null and LEN(v.HDL_NR_VERBAND) > 1

update c set c.advertising_subsidy = 1, c.advertising_subsidy_type = 'P', c.dealer_number_for_customer = v.HDL_NR_VERBAND
 from dcu_contract_car_model_bonus ccmb 
join FleetSales_20140418..VEREINBARUNG_DETAIL vd on ccmb.contract_car_model_bonus_id = vd.ID_VEREINBARUNG_DETAIL + 1000000
join FleetSales_20140418..vereinbarung v on v.ID_VEREINBARUNG = vd.ID_VEREINBARUNG
join dcu_contract_period cp on cp.contract_period_id = ccmb.contract_period_id
join dcu_contract c on c.contract_id = cp.contract_id
where vd.WKZ is not null and LEN(v.HDL_NR_VERBAND) > 1

update c set c.advertising_subsidy_type = 'E',c.global_advertising_subsidy=v.VKP_EUR,c.dealer_number_for_customer = v.HDL_NR_VERBAND,
c.advertising_subsidy = 1
 from dcu_contract c 
join FleetSales_20140418..vereinbarung v on c.contract_id = v.ID_VEREINBARUNG + 1000000
join dcu_contract_period cp on c.contract_id = cp.contract_id
join dcu_contract_car_model_bonus ccmb on cp.contract_period_id = ccmb.contract_period_id
where VKP_EUR is not null

update ccmb set ccmb.advertising_subsidy = v.VKP_EUR
 from dcu_contract c 
join FleetSales_20140418..vereinbarung v on c.contract_id = v.ID_VEREINBARUNG + 1000000
join dcu_contract_period cp on c.contract_id = cp.contract_id
join dcu_contract_car_model_bonus ccmb on cp.contract_period_id = ccmb.contract_period_id
where VKP_EUR is not null

update c set c.advertising_subsidy_type = 'P',c.global_advertising_subsidy=v.VKP_PERC,c.dealer_number_for_customer = v.HDL_NR_VERBAND,
c.advertising_subsidy = 1
from dcu_contract c 
join FleetSales_20140418..vereinbarung v on c.contract_id = v.ID_VEREINBARUNG + 1000000
join dcu_contract_period cp on c.contract_id = cp.contract_id
join dcu_contract_car_model_bonus ccmb on cp.contract_period_id = ccmb.contract_period_id
where VKP_PERC is not null

update ccmb set ccmb.advertising_subsidy = v.VKP_PERC
 from dcu_contract c 
join FleetSales_20140418..vereinbarung v on c.contract_id = v.ID_VEREINBARUNG + 1000000
join dcu_contract_period cp on c.contract_id = cp.contract_id
join dcu_contract_car_model_bonus ccmb on cp.contract_period_id = ccmb.contract_period_id
where VKP_PERC is not null

