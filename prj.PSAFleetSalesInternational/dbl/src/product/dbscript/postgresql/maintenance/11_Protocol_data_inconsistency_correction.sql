/*
  Protocol data inconsistency - corrections

  (c) 2021 Baader Computer, Roman Kunovsky

*/

/* 1. Invalid assignment of the protocol base conditions - reference dates do not match */

/*
SELECT pcm.*, newpbccm.protocol_base_condition_car_model_id
FROM dpr_protocol_car_model pcm
	 JOIN dpr_protocol_base_condition_car_model pbccm on pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id
	 join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pbccm.protocol_base_condition_id)
	 left outer join dpr_protocol_base_condition newpbc on (newpbc.protocol_type_id = pbc.protocol_type_id and pcm.protocol_base_condition_reference_date between newpbc.valid_since and newpbc.valid_until and newpbc.is_prepared = true)
	 left outer join dpr_protocol_base_condition_car_model newpbccm on (newpbccm.protocol_base_condition_id = newpbc.protocol_base_condition_id and newpbccm.car_model_id = pbccm.car_model_id)
WHERE pcm.protocol_base_condition_reference_date < pbc.valid_since or pcm.protocol_base_condition_reference_date > pbc.valid_until
*/

begin transaction;

update dpr_protocol p 
set protocol_base_condition_id = (select newpbc.protocol_base_condition_id from dpr_protocol_base_condition newpbc where newpbc.protocol_type_id = pbc.protocol_type_id and p.valid_since between newpbc.valid_since and newpbc.valid_until and newpbc.is_prepared = true)
FROM dpr_protocol_base_condition pbc  
WHERE (pbc.protocol_base_condition_id = p.protocol_base_condition_id) and (p.valid_since < pbc.valid_since or p.valid_since > pbc.valid_until);

update dpr_protocol_car_model pcm
set protocol_base_condition_car_model_id = 
    (select newpbccm.protocol_base_condition_car_model_id 
	 from dpr_protocol_base_condition newpbc 
	      left outer join dpr_protocol_base_condition_car_model newpbccm on (newpbccm.protocol_base_condition_id = newpbc.protocol_base_condition_id and newpbccm.car_model_id = pbccm.car_model_id)
	 where (newpbc.protocol_type_id = pbc.protocol_type_id and pcm.protocol_base_condition_reference_date between newpbc.valid_since and newpbc.valid_until and newpbc.is_prepared = true)
)
FROM dpr_protocol_base_condition_car_model pbccm 
	 join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pbccm.protocol_base_condition_id)
WHERE (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id) and (pcm.protocol_base_condition_reference_date < pbc.valid_since or pcm.protocol_base_condition_reference_date > pbc.valid_until);

commit;


