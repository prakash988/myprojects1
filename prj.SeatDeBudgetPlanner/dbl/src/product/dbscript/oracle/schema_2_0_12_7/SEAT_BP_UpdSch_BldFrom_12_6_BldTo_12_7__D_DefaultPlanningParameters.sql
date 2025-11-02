/*
  Default pp parameters

  (c) 2021 Baader Computer, Simon Kohout
*/


update DSY_SYS_CONFIGURATION
set next_stock_pp_number=200002,
    next_correction_pp_number=300001
where system_configuration_id = 1;

insert into DPL_TRANSPORT_PP(transport_planning_param_id, transport_planning_param_code, transit_in_days, transship_in_days,
                             transit_to_dealer_in_days, is_default, active)
values (1, '100001', 0, 0, 0, 1, 1);

insert into DPL_STOCK_PP(stock_planning_param_id, stock_planning_param_code, stock_in_days, is_default, active)
values (1, '200001', 0, 1, 1);

commit;