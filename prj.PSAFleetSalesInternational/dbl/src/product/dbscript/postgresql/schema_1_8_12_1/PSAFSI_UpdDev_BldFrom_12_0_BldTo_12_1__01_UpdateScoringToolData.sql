begin transaction;

update dsy_system_configuration set 
is_scoring_tool_supported=true,
is_scoring_tool_supported_for_all_dealers=false,
max_automatic_solicitation_car_pool_difference_threshold=20,
max_automatic_solicitation_car_pool_car_count_ratio_threshold=15
where market_mandant_id=201;

update dsy_dealer set is_scoring_tool_supported=true where dealer_id=1003;
 
update dpr_scoring_group_protocol_type set points_from=0,points_to=9.99 where scoring_group_protocol_type_id=11;
update dpr_scoring_group_protocol_type set points_to=9999.99 where scoring_group_protocol_type_id=12; 
 
commit;
