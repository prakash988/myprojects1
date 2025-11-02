/*
  Initialize protocol base condition options data

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dpr_protocol_base_condition_option (
  protocol_base_condition_option_id,
  protocol_base_condition_id,
  external_car_model_option_id	
)
select
  case when x.protocol_base_condition_id > 1000000 then nextval('s_dpr_protocol_base_condition_option')
  else x.protocol_base_condition_id*100 + row_number() over (partition by x.protocol_base_condition_id order by x.external_car_model_option_id)  end,
  x.protocol_base_condition_id,
  x.external_car_model_option_id
from
(select pbc.protocol_base_condition_id, cmo.external_car_model_option_id
from dpr_protocol_base_condition pbc
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.protocol_id is null)
	 join lca_car_model_option cmo on (cmo.car_model_id = pbccm.car_model_id)
where not exists (select 1 from dpr_protocol_base_condition_option pbco where pbco.protocol_base_condition_id = pbc.protocol_base_condition_id)      
group by pbc.protocol_base_condition_id, cmo.external_car_model_option_id) x;

commit;
