--(a.origin_type = 'A' and b.origin_type != 'A')
--or (b.origin_type = 'A' and a.origin_type != 'A')
--or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
--or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

SELECT 'car_model_set - car_model origin_type mismatch' as error, 'lca_car_model_set_item' as entity_name, cmsi.car_model_set_item_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM lca_car_model_set_item cmsi
		JOIN lca_car_model_set a on a.car_model_set_id = cmsi.car_model_set_id
		JOIN lca_car_model b on b.car_model_id = cmsi.car_model_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol - protocol_base_condition origin_type mismatch' as error, 'dpr_protocol_request' as entity_name, pr.protocol_request_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_request pr
		JOIN dpr_protocol a on a.protocol_id = pr.protocol_id
		JOIN dpr_protocol_base_condition b on b.protocol_base_condition_id = pr.protocol_base_condition_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol - protocol_request origin_type mismatch' as error, 'dpr_protocol_car_model' as entity_name, pcm.protocol_car_model_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_car_model pcm
		JOIN dpr_protocol a on a.protocol_id = pcm.protocol_id
		JOIN dpr_protocol_request pr on pr.protocol_request_id = pcm.deleted_in_protocol_request_id
		JOIN dpr_protocol b on b.protocol_id = pr.protocol_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_history - protocol_car_model origin_type mismatch' as error, 'dpr_protocol_car_model_history' as entity_name, pcmh.protocol_car_model_history_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_car_model_history pcmh
		JOIN dpr_protocol_history ph on ph.protocol_history_id = pcmh.protocol_history_id
		JOIN dpr_protocol a on a.protocol_id = ph.protocol_id
		JOIN dpr_protocol_car_model pcm on pcm.protocol_car_model_id = pcmh.protocol_car_model_id
		JOIN dpr_protocol b on b.protocol_id = pcm.protocol_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_history - protocol_request_car_model origin_type mismatch' as error, 'dpr_protocol_car_model_history' as entity_name, pcmh.protocol_car_model_history_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_car_model_history pcmh
		JOIN dpr_protocol_history ph on ph.protocol_history_id = pcmh.protocol_history_id
		JOIN dpr_protocol a on a.protocol_id = ph.protocol_id
		JOIN dpr_protocol_request_car_model prcm on prcm.protocol_request_car_model_id = pcmh.protocol_request_car_model_id
		JOIN dpr_protocol_request pr on pr.protocol_request_id = prcm.protocol_request_id
		JOIN dpr_protocol b on b.protocol_id = pr.protocol_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_history - protocol_base_condition_car_model origin_type mismatch' as error, 'dpr_protocol_car_model_history' as entity_name, pcmh.protocol_car_model_history_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_car_model_history pcmh
		JOIN dpr_protocol_history ph on ph.protocol_history_id = pcmh.protocol_history_id
		JOIN dpr_protocol a on a.protocol_id = ph.protocol_id
		JOIN dpr_protocol_request pr on pr.protocol_request_id = pcmh.deleted_in_protocol_request_id
		JOIN dpr_protocol b on b.protocol_id = pr.protocol_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_base_condition origin_type mismatch' as error, 'dpr_protocol' as entity_name, a.protocol_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol a
		JOIN dpr_protocol_base_condition b on b.protocol_base_condition_id = a.protocol_base_condition_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'last_protocol_history origin_type mismatch' as error, 'dpr_protocol' as entity_name, a.protocol_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol a
		JOIN dpr_protocol_history ph on ph.protocol_history_id = a.last_protocol_history_id
		JOIN dpr_protocol b on b.protocol_id = ph.protocol_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_history - promo_code origin_type mismatch' as error, 'dpr_protocol_promo_code_history' as entity_name, ppch.protocol_promo_code_history_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_promo_code_history ppch
		JOIN dpr_protocol_history ph on ph.protocol_history_id = ppch.protocol_history_id
		JOIN dpr_protocol a on a.protocol_id = ph.protocol_id
		JOIN dpr_promo_code b on b.promo_code_id = ppch.promo_code_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_history - protocol_dealer_access origin_type mismatch' as error, 'dpr_protocol_dealer_access_history' as entity_name, pdah.protocol_dealer_access_history_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_dealer_access_history pdah
		JOIN dpr_protocol_history ph on ph.protocol_history_id = pdah.protocol_history_id
		JOIN dpr_protocol a on a.protocol_id = ph.protocol_id
		JOIN dpr_protocol_dealer_access pda on pda.protocol_dealer_access_id = pdah.protocol_dealer_access_id
		JOIN dpr_protocol b on b.protocol_id = pda.protocol_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_history - protocol_leaser origin_type mismatch' as error, 'dpr_protocol_leaser_history' as entity_name, plh.protocol_leaser_history_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_leaser_history plh
		JOIN dpr_protocol_history ph on ph.protocol_history_id = plh.protocol_history_id
		JOIN dpr_protocol a on a.protocol_id = ph.protocol_id
		JOIN dpr_protocol_leaser pl on pl.protocol_leaser_id = plh.protocol_leaser_id
		JOIN dpr_protocol b on b.protocol_id = pl.protocol_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_history - protocol_benefit origin_type mismatch' as error, 'dpr_protocol_benefit_history' as entity_name, pbh.protocol_benefit_history_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_benefit_history pbh
		JOIN dpr_protocol_history ph on ph.protocol_history_id = pbh.protocol_history_id
		JOIN dpr_protocol a on a.protocol_id = ph.protocol_id
		JOIN dpr_protocol_benefit pb on pb.protocol_benefit_id = pbh.protocol_benefit_id
		JOIN dpr_protocol b on b.protocol_id = pb.protocol_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol - promo_code origin_type mismatch' as error, 'dpr_protocol_promo_code' as entity_name, ppc.protocol_promo_code_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_promo_code ppc
		JOIN dpr_protocol a on a.protocol_id = ppc.protocol_id
		JOIN dpr_promo_code b on b.promo_code_id = ppc.promo_code_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_type origin_type mismatch' as error, 'dpr_protocol_base_condition' as entity_name, a.protocol_base_condition_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_base_condition a
		JOIN dpr_protocol_type b on b.protocol_type_id = a.protocol_type_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'car_model_set origin_type mismatch' as error, 'dpr_protocol_base_condition' as entity_name, a.protocol_base_condition_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_base_condition a
		JOIN lca_car_model_set b on b.car_model_set_id = a.car_model_set_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_base_condition - protocol_type origin_type mismatch' as error, 'dpr_protocol_base_condition_history' as entity_name, pbch.protocol_base_condition_history_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_base_condition_history pbch
		JOIN dpr_protocol_base_condition a on a.protocol_base_condition_id = pbch.protocol_base_condition_id
		JOIN dpr_protocol_type b on b.protocol_type_id = pbch.protocol_type_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_base_condition - car_model_set origin_type mismatch' as error, 'dpr_protocol_base_condition_history' as entity_name, pbch.protocol_base_condition_history_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_base_condition_history pbch
		JOIN dpr_protocol_base_condition a on a.protocol_base_condition_id = pbch.protocol_base_condition_id
		JOIN lca_car_model_set b on b.car_model_set_id = pbch.car_model_set_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'car_model origin_type mismatch' as error, 'lca_car_model_trn' as entity_name, a.car_model_trn_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM lca_car_model_trn a
		JOIN lca_car_model b on b.car_model_id = a.car_model_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_base_condition - promo_code origin_type mismatch' as error, 'lca_car_model_attribute' as entity_name, cma.car_model_attribute_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM lca_car_model_attribute cma
		JOIN lca_car_model_trn a on a.car_model_trn_id = cma.car_model_trn_id
		JOIN lca_car_model b on b.car_model_id = cma.car_model_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
or (b.origin_type = 'A' and a.origin_type != 'A')
or (a.origin_type in ('M','H') and b.origin_type not in ('M','H'))
or (b.origin_type in ('M','H') and a.origin_type not in ('M','H'))

UNION ALL

SELECT 'protocol_request - protocol_car_model origin_type mismatch' as error, 'dpr_protocol_request_car_model' as entity_name, prcm.protocol_request_car_model_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_request_car_model prcm
		JOIN dpr_protocol_request pr on pr.protocol_request_id = prcm.protocol_request_id
		JOIN dpr_protocol a on a.protocol_id = pr.protocol_id
		JOIN dpr_protocol_car_model pcm on pcm.protocol_car_model_id = prcm.protocol_car_model_id
		JOIN dpr_protocol b on b.protocol_id = pcm.protocol_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')

UNION ALL

SELECT 'protocol_request - car_model origin_type mismatch' as error, 'dpr_protocol_request_car_model' as entity_name, prcm.protocol_request_car_model_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_request_car_model prcm
		JOIN dpr_protocol_request pr on pr.protocol_request_id = prcm.protocol_request_id
		JOIN dpr_protocol a on a.protocol_id = pr.protocol_id
		JOIN lca_car_model b on b.car_model_id = prcm.car_model_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')

UNION ALL

SELECT 'protocol - protocol_base_condition_car_model origin_type mismatch' as error, 'dpr_protocol_car_model' as entity_name, pcm.protocol_car_model_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_car_model pcm
		JOIN dpr_protocol a on a.protocol_id = pcm.protocol_id
		JOIN dpr_protocol_base_condition_car_model pbccm on pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id
		JOIN lca_car_model b on b.car_model_id = pbccm.car_model_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')
UNION ALL

SELECT 'protocol_history - protocol_base_condition_car_model origin_type mismatch' as error, 'dpr_protocol_car_model_history' as entity_name, pcmh.protocol_car_model_history_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_car_model_history pcmh
		JOIN dpr_protocol_history ph on ph.protocol_history_id = pcmh.protocol_history_id
		JOIN dpr_protocol a on a.protocol_id = ph.protocol_id
		JOIN dpr_protocol_base_condition_car_model pbccm on pbccm.protocol_base_condition_car_model_id = pcmh.protocol_base_condition_car_model_id
		JOIN lca_car_model b on b.car_model_id = pbccm.car_model_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')

UNION ALL

SELECT 'protocol_base_condition - car_model origin_type mismatch' as error, 'dpr_protocol_base_condition_car_model' as entity_name, pbccm.protocol_base_condition_car_model_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_base_condition_car_model pbccm
		JOIN dpr_protocol_base_condition a on a.protocol_base_condition_id = pbccm.protocol_base_condition_id
		JOIN lca_car_model b on b.car_model_id = pbccm.car_model_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')

UNION ALL

SELECT 'protocol - car_model origin_type mismatch' as error, 'dpr_protocol_base_condition_car_model' as entity_name, pbccm.protocol_base_condition_car_model_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_base_condition_car_model pbccm
		JOIN dpr_protocol a on a.protocol_id = pbccm.protocol_id
		JOIN lca_car_model b on b.car_model_id = pbccm.car_model_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A')

UNION ALL

SELECT 'protocol_request - protocol_base_condition_car_model origin_type mismatch' as error, 'dpr_protocol_request_car_model' as entity_name, prcm.protocol_request_car_model_id as entity_id, a.origin_type as origin_type_1, b.origin_type as origin_type_2
FROM dpr_protocol_request_car_model prcm
		JOIN dpr_protocol_request pr on pr.protocol_request_id = prcm.protocol_request_id
		JOIN dpr_protocol a on a.protocol_id = pr.protocol_id
		JOIN dpr_protocol_base_condition_car_model pbccm on pbccm.protocol_base_condition_car_model_id = prcm.protocol_base_condition_car_model_id
		JOIN lca_car_model b on b.car_model_id = pbccm.car_model_id
WHERE a.origin_type is null or b.origin_type is null
or (a.origin_type = 'A' and b.origin_type != 'A');