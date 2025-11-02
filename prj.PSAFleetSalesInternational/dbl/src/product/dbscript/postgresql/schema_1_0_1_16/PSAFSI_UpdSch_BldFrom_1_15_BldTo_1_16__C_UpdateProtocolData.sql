/*
  Updates the protocol data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dpr_protocol
set kam_district_id = (select coalesce(c.preferred_kam_district_id, c.kam_district_id) from dcu_customer c where c.customer_id = dpr_protocol.customer_id )
where customer_id in (select c.customer_id from dcu_customer c where c.customer_care_type = 'K');

update dpr_protocol
set sales_area_id = (select coalesce(csa.preferred_sales_area_id, csa.sales_area_id) from dcu_customer_sales_area csa 
					 where csa.customer_id = dpr_protocol.customer_id and 
					       csa.market_mandant_id = (select pt.market_mandant_id from dpr_protocol_base_condition pbc
													       join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
													where pbc.protocol_base_condition_id = dpr_protocol.protocol_base_condition_id ))
where customer_id in (select c.customer_id from dcu_customer c where c.customer_care_type = 'D');


commit;


