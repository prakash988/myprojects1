SELECT 'protocol - protocol_base_condition_car_model protocol_type mismatch' as error, 'dpr_protocol_car_model' as entity_name, pcm.protocol_car_model_id as entity_id, CAST(pbc.protocol_type_id AS varchar) as value1, CAST(pbc2.protocol_type_id AS varchar) as value2, '' as value3
FROM dpr_protocol_car_model pcm
		JOIN dpr_protocol p on p.protocol_id = pcm.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		JOIN dpr_protocol_base_condition_car_model pbccm on pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id
		JOIN dpr_protocol_base_condition pbc2 on pbc2.protocol_base_condition_id = pbccm.protocol_base_condition_id
WHERE pbc.protocol_type_id != pbc2.protocol_type_id

UNION ALL

SELECT 'protocol valid_since is not between protocol_base_condition.valid_since and pbc.valid_until' as error, 'dpr_protocol' as entity_name, p.protocol_id as entity_id, CAST(p.valid_since AS varchar) as value1, CAST(pbc.valid_since AS varchar) as value2, CAST(pbc.valid_until AS varchar) as value3
FROM dpr_protocol p
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
WHERE p.valid_since < pbc.valid_since or p.valid_since > pbc.valid_until

UNION ALL

SELECT 'promo_code valid_since is greater than protocol_base_condition valid_since' as error, 'dpr_protocol_base_condition_promo_code' as entity_name, pbcpc.protocol_base_condition_promo_code_id as entity_id, CAST(pc.valid_since AS varchar) as value1, CAST(pbc.valid_since AS varchar) as value2, '' as value3
FROM dpr_protocol_base_condition_promo_code pbcpc
		JOIN dpr_promo_code pc on pc.promo_code_id = pbcpc.promo_code_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = pbcpc.protocol_base_condition_id
WHERE pc.valid_since > pbc.valid_since

UNION ALL

SELECT 'promo_code valid_until is smaller than protocol_base_condition valid_until' as error, 'dpr_protocol_base_condition_promo_code' as entity_name, pbcpc.protocol_base_condition_promo_code_id as entity_id, CAST(pc.valid_until AS varchar) as value1, CAST(pbc.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_base_condition_promo_code pbcpc
		JOIN dpr_promo_code pc on pc.promo_code_id = pbcpc.promo_code_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = pbcpc.protocol_base_condition_id
WHERE pc.valid_until < pbc.valid_until

UNION ALL

SELECT 'protocol valid_since is greater than protocol_car_model valid_since' as error, 'dpr_protocol_car_model' as entity_name, pcm.protocol_car_model_id as entity_id, CAST(p.valid_since AS varchar) as value1, CAST(pcm.valid_since AS varchar) as value2, '' as value3
FROM dpr_protocol_car_model pcm
		JOIN dpr_protocol p on p.protocol_id = pcm.protocol_id
WHERE p.origin_type not in ('M','H') and p.valid_since > pcm.valid_since and pcm.is_deleted = false

UNION ALL

SELECT 'protocol valid_until is smaller than protocol_car_model valid_until' as error, 'dpr_protocol_car_model' as entity_name, pcm.protocol_car_model_id as entity_id, CAST(p.valid_until AS varchar) as value1, CAST(pcm.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_car_model pcm
		JOIN dpr_protocol p on p.protocol_id = pcm.protocol_id
WHERE p.origin_type not in ('M','H') and p.valid_until < pcm.valid_until and pcm.is_deleted = false

UNION ALL

SELECT 'car_model_set and car_model year mismatch' as error, 'lca_car_model_set_item' as entity_name, cmsi.car_model_set_item_id as entity_id, CAST(cms.year AS varchar) as value1, CAST(cm.year AS varchar) as value2, '' as value3
FROM lca_car_model_set_item cmsi
		JOIN lca_car_model_set cms on cms.car_model_set_id = cmsi.car_model_set_id
		JOIN lca_car_model cm on cm.car_model_id = cmsi.car_model_id
WHERE cms.year != cm.year

UNION ALL

SELECT 'car_model_set and car_model car_model_type mismatch' as error, 'lca_car_model_set_item' as entity_name, cmsi.car_model_set_item_id as entity_id, CAST(cms.car_model_set_type AS varchar) as value1, CAST(cm.car_model_type AS varchar) as value2, '' as value3
FROM lca_car_model_set_item cmsi
		JOIN lca_car_model_set cms on cms.car_model_set_id = cmsi.car_model_set_id
		JOIN lca_car_model cm on cm.car_model_id = cmsi.car_model_id
WHERE cms.origin_type not in ('M','H') and cms.car_model_set_type != cm.car_model_type

UNION ALL

SELECT 'protocol and car_model_set car_model_set_type mismatch' as error, 'dpr_protocol_base_condition' as entity_name, pbc.protocol_base_condition_id as entity_id, CAST(pt.car_model_set_type AS varchar) as value1, CAST(cms.car_model_set_type AS varchar) as value2, '' as value3
FROM dpr_protocol_base_condition pbc
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		JOIN lca_car_model_set cms on cms.car_model_set_id = pbc.car_model_set_id
WHERE (pt.car_model_set_type = 'S' and cms.car_model_set_type != 'M') or (pt.car_model_set_type = 'C' and cms.car_model_set_type != 'I')

UNION ALL

SELECT 'car_model_type is not basic and there is not exactly 1 L attribute and U attribute' as error, 'lca_car_model' as entity_name, cm.car_model_id as entity_id, '' as value1, '' as value2, '' as value3
FROM lca_car_model cm
WHERE cm.car_model_type != 'B' and
(((select count(*) from lca_car_model_attribute cma where cma.car_model_id = cm.car_model_id and cma.attribute_type = 'L') != 1)
or
((select count(*) from lca_car_model_attribute cma where cma.car_model_id = cm.car_model_id and cma.attribute_type = 'U') != 1))

UNION ALL

SELECT 'protocol is null and car_model_set is null and car_model_type is not BASIC' as error, 'dpr_protocol_base_condition_car_model' as entity_name, pbccm.protocol_base_condition_car_model_id as entity_id, CAST(cm.car_model_type AS varchar) as value1, '' as value2, '' as value3
FROM dpr_protocol_base_condition_car_model pbccm
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = pbccm.protocol_base_condition_id
		JOIN lca_car_model cm on cm.car_model_id = pbccm.car_model_id
WHERE pbccm.protocol_id is null and pbc.car_model_set_id is null and cm.car_model_type != 'B'

UNION ALL

SELECT 'protocol is null and car_model is not in car_model_set' as error, 'dpr_protocol_base_condition_car_model' as entity_name, pbccm.protocol_base_condition_car_model_id as entity_id, '' as value1, '' as value2, '' as value3
FROM dpr_protocol_base_condition_car_model pbccm
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = pbccm.protocol_base_condition_id
		JOIN lca_car_model cm on cm.car_model_id = pbccm.car_model_id
WHERE pbccm.protocol_id is null and pbc.car_model_set_id is not null and 
not exists (select 1 from lca_car_model_set_item cmsi where cmsi.car_model_set_id = pbc.car_model_set_id and cmsi.car_model_id = pbccm.car_model_id)

UNION ALL

SELECT 'protocol is null and car_model_type is CUSTOM' as error, 'dpr_protocol_base_condition_car_model' as entity_name, pbccm.protocol_base_condition_car_model_id as entity_id, '' as value1, '' as value2, '' as value3
FROM dpr_protocol_base_condition_car_model pbccm
		JOIN lca_car_model cm on cm.car_model_id = pbccm.car_model_id
WHERE pbccm.protocol_id is null and cm.car_model_type = 'C'

UNION ALL

SELECT 'protocol is not null and car_model_type is not CUSTOM' as error, 'dpr_protocol_base_condition_car_model' as entity_name, pbccm.protocol_base_condition_car_model_id as entity_id, CAST(cm.car_model_type AS varchar) as value1, '' as value2, '' as value3
FROM dpr_protocol_base_condition_car_model pbccm
		JOIN lca_car_model cm on cm.car_model_id = pbccm.car_model_id
WHERE pbccm.protocol_id is not null and cm.car_model_type != 'C'

UNION ALL

SELECT 'protocol is not null and car_model is in car_model_set' as error, 'dpr_protocol_base_condition_car_model' as entity_name, pbccm.protocol_base_condition_car_model_id as entity_id, '' as value1, '' as value2, '' as value3
FROM dpr_protocol_base_condition_car_model pbccm
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = pbccm.protocol_base_condition_id
WHERE pbccm.protocol_id is not null and pbc.car_model_set_id is not null and 
exists (select 1 from lca_car_model_set_item cmsi where cmsi.car_model_set_id = pbc.car_model_set_id and cmsi.car_model_id = pbccm.car_model_id)

UNION ALL

SELECT 'protocol_leaser valid_since is smaller than customer_leaser valid_since' as error, 'dpr_protocol_leaser' as entity_name, pl.protocol_leaser_id as entity_id, CAST(pl.valid_since AS varchar) as value1, CAST(cl.valid_since AS varchar) as value2, '' as value3
FROM dpr_protocol_leaser pl
		JOIN dcu_customer_leaser cl on cl.customer_leaser_id = pl.customer_leaser_id
WHERE pl.valid_since is not null and pl.valid_since < cl.valid_since and pl.is_deleted = false and cl.is_deleted = false

UNION ALL

SELECT 'protocol valid_since is smaller than customer_leaser valid_since' as error, 'dpr_protocol_leaser' as entity_name, pl.protocol_leaser_id as entity_id, CAST(p.valid_since AS varchar) as value1, CAST(cl.valid_since AS varchar) as value2, '' as value3
FROM dpr_protocol_leaser pl
		JOIN dcu_customer_leaser cl on cl.customer_leaser_id = pl.customer_leaser_id
		JOIN dpr_protocol p on p.protocol_id = pl.protocol_id
WHERE pl.valid_since is null and p.valid_since < cl.valid_since and pl.is_deleted = false and cl.is_deleted = false

UNION ALL

SELECT 'protocol_leaser valid_until is greater than customer_leaser valid_until' as error, 'dpr_protocol_leaser' as entity_name, pl.protocol_leaser_id as entity_id, CAST(pl.valid_until AS varchar) as value1, CAST(cl.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_leaser pl
		JOIN dcu_customer_leaser cl on cl.customer_leaser_id = pl.customer_leaser_id
WHERE pl.valid_until is not null and pl.valid_until > cl.valid_until and pl.is_deleted = false and cl.is_deleted = false

UNION ALL

SELECT 'protocol valid_until is greater than customer_leaser valid_until' as error, 'dpr_protocol_leaser' as entity_name, pl.protocol_leaser_id as entity_id, CAST(p.valid_until AS varchar) as value1, CAST(cl.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_leaser pl
		JOIN dcu_customer_leaser cl on cl.customer_leaser_id = pl.customer_leaser_id
		JOIN dpr_protocol p on p.protocol_id = pl.protocol_id
WHERE pl.valid_until is null and p.valid_until > cl.valid_until and pl.is_deleted = false and cl.is_deleted = false

UNION ALL

SELECT 'customer_leaser is deleted and protocol_leaser is not' as error, 'dpr_protocol_leaser' as entity_name, pl.protocol_leaser_id as entity_id, '' as value1, '' as value2, '' as value3
FROM dpr_protocol_leaser pl
		JOIN dcu_customer_leaser cl on cl.customer_leaser_id = pl.customer_leaser_id
WHERE pl.is_deleted = false and cl.is_deleted = true

UNION ALL

SELECT 'protocol overlap for one customer and same promo_code' as error, 'dpr_protocol_promo_code' as entity_name, ppc.protocol_promo_code_id as entity_id, '' as value1, '' as value2, '' as value3
FROM dpr_protocol_promo_code ppc
		JOIN dpr_protocol p ON p.protocol_id = ppc.protocol_id
		JOIN dcu_customer c ON c.customer_id = p.customer_id
WHERE p.origin_type = 'A' AND not p.protocol_state in ('F', 'C') AND
EXISTS (
	SELECT 1 FROM dpr_protocol_promo_code ppc2 
		JOIN dpr_protocol p2 ON p2.protocol_id = ppc2.protocol_id
	WHERE ppc2.protocol_id != ppc.protocol_id 
	    AND not p.protocol_state in ('F', 'C')
		AND p2.customer_id = p.customer_id
		AND p2.valid_since < p.valid_until
		AND p.valid_since < p2.valid_until
		AND ppc2.promo_code_id = ppc.promo_code_id
)

UNION ALL

SELECT 'dsy_news valid_since is greater than valid_until' as error, 'dsy_news' as entity_name, n.news_id as entity_id, CAST(n.valid_since AS varchar) as value1, CAST(n.valid_until AS varchar) as value2, '' as value3
FROM dsy_news n
WHERE n.valid_since > n.valid_until

UNION ALL
/*
SELECT 'dpr_profitability_study valid_since is greater than valid_until' as error, 'dpr_profitability_study' as entity_name, ps.profitability_study_id as entity_id, CAST(ps.valid_since AS varchar) as value1, CAST(ps.valid_until AS varchar) as value2, '' as value3
FROM dpr_profitability_study ps
WHERE ps.valid_since is not null and ps.valid_until is not null and ps.valid_since > ps.valid_until

UNION ALL
*/
SELECT 'dpr_promo_code valid_since is greater than valid_until' as error, 'dpr_promo_code' as entity_name, pc.promo_code_id as entity_id, CAST(pc.valid_since AS varchar) as value1, CAST(pc.valid_until AS varchar) as value2, '' as value3
FROM dpr_promo_code pc
WHERE pc.valid_since > pc.valid_until

UNION ALL

SELECT 'dpr_promo_code_history valid_since is greater than valid_until' as error, 'dpr_promo_code_history' as entity_name, pch.promo_code_history_id as entity_id, CAST(pch.valid_since AS varchar) as value1, CAST(pch.valid_until AS varchar) as value2, '' as value3
FROM dpr_promo_code_history pch
WHERE pch.valid_since > pch.valid_until

UNION ALL

SELECT 'dpr_protocol_base_condition valid_since is greater than valid_until' as error, 'dpr_protocol_base_condition' as entity_name, pbc.protocol_base_condition_id as entity_id, CAST(pbc.valid_since AS varchar) as value1, CAST(pbc.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_base_condition pbc
WHERE pbc.valid_since > pbc.valid_until

UNION ALL

SELECT 'dpr_protocol_base_condition_history valid_since is greater than valid_until' as error, 'dpr_protocol_base_condition_history' as entity_name, pbch.protocol_base_condition_history_id as entity_id, CAST(pbch.valid_since AS varchar) as value1, CAST(pbch.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_base_condition_history pbch
WHERE pbch.valid_since > pbch.valid_until

UNION ALL

SELECT 'dpr_protocol_car_model valid_since is greater than valid_until' as error, 'dpr_protocol_car_model' as entity_name, pcm.protocol_car_model_id as entity_id, CAST(pcm.valid_since AS varchar) as value1, CAST(pcm.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_car_model pcm
WHERE pcm.valid_since > pcm.valid_until and pcm.is_deleted = false

UNION ALL

SELECT 'dpr_protocol_car_model_history valid_since is greater than valid_until' as error, 'dpr_protocol_car_model_history' as entity_name, pcmh.protocol_car_model_history_id as entity_id, CAST(pcmh.valid_since AS varchar) as value1, CAST(pcmh.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_car_model_history pcmh
WHERE pcmh.valid_since > pcmh.valid_until and pcmh.is_deleted = false

UNION ALL

SELECT 'dpr_protocol_car_model_trn valid_since is greater than valid_until' as error, 'dpr_protocol_car_model_trn' as entity_name, pcmt.protocol_car_model_trn_id as entity_id, CAST(pcmt.valid_since AS varchar) as value1, CAST(pcmt.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_car_model_trn pcmt
WHERE pcmt.valid_since is not null and pcmt.valid_until is not null and pcmt.valid_since > pcmt.valid_until

UNION ALL

SELECT 'dpr_protocol_customer_subsidiary_access valid_since is greater than valid_until' as error, 'dpr_protocol_customer_subsidiary_access' as entity_name, pcsa.protocol_customer_subsidiary_access_id as entity_id, CAST(pcsa.valid_since AS varchar) as value1, CAST(pcsa.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_customer_subsidiary_access pcsa
WHERE pcsa.valid_since is not null and pcsa.valid_until is not null and pcsa.valid_since > pcsa.valid_until

UNION ALL

SELECT 'dpr_protocol_dealer_access valid_since is greater than valid_until' as error, 'dpr_protocol_dealer_access' as entity_name, pda.protocol_dealer_access_id as entity_id, CAST(pda.valid_since AS varchar) as value1, CAST(pda.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_dealer_access pda
WHERE pda.valid_since is not null and pda.valid_until is not null and pda.valid_since > pda.valid_until and pda.is_deleted = false

UNION ALL

SELECT 'dpr_protocol_dealer_access_history valid_since is greater than valid_until' as error, 'dpr_protocol_dealer_access_history' as entity_name, pdah.protocol_dealer_access_history_id as entity_id, CAST(pdah.valid_since AS varchar) as value1, CAST(pdah.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_dealer_access_history pdah
WHERE pdah.valid_since is not null and pdah.valid_until is not null and pdah.valid_since > pdah.valid_until and pdah.is_deleted = false

UNION ALL

SELECT 'dpr_protocol valid_since is greater than valid_until' as error, 'dpr_protocol' as entity_name, p.protocol_id as entity_id, CAST(p.valid_since AS varchar) as value1, CAST(p.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol p
WHERE p.valid_since > p.valid_until and not p.protocol_state in ('C', 'F')

UNION ALL

SELECT 'dpr_protocol_history valid_since is greater than valid_until' as error, 'dpr_protocol_history' as entity_name, ph.protocol_history_id as entity_id, CAST(ph.valid_since AS varchar) as value1, CAST(ph.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_history ph
WHERE ph.valid_since > ph.valid_until and not ph.protocol_state in ('C', 'F')

UNION ALL

SELECT 'dpr_protocol_leaser valid_since is greater than valid_until' as error, 'dpr_protocol_leaser' as entity_name, pl.protocol_leaser_id as entity_id, CAST(pl.valid_since AS varchar) as value1, CAST(pl.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_leaser pl
WHERE pl.valid_since is not null and pl.valid_until is not null and pl.valid_since > pl.valid_until and pl.is_deleted = false

UNION ALL

SELECT 'dpr_protocol_leaser_history valid_since is greater than valid_until' as error, 'dpr_protocol_leaser_history' as entity_name, plh.protocol_leaser_history_id as entity_id, CAST(plh.valid_since AS varchar) as value1, CAST(plh.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_leaser_history plh
WHERE plh.valid_since is not null and plh.valid_until is not null and plh.valid_since > plh.valid_until and plh.is_deleted = false

UNION ALL

SELECT 'dpr_protocol_request_car_model valid_since is greater than valid_until' as error, 'dpr_protocol_request_car_model' as entity_name, prcm.protocol_request_car_model_id as entity_id, CAST(prcm.valid_since AS varchar) as value1, CAST(prcm.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_request_car_model prcm
WHERE prcm.valid_since is not null and prcm.valid_until is not null and prcm.valid_since > prcm.valid_until

UNION ALL

SELECT 'dpr_protocol_request valid_since is greater than valid_until' as error, 'dpr_protocol_request' as entity_name, pr.protocol_request_id as entity_id, CAST(pr.valid_since AS varchar) as value1, CAST(pr.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_request pr
WHERE pr.valid_since > pr.valid_until

UNION ALL

SELECT 'dpr_protocol_trn valid_since is greater than valid_until' as error, 'dpr_protocol_trn' as entity_name, pt.protocol_trn_id as entity_id, CAST(pt.valid_since AS varchar) as value1, CAST(pt.valid_until AS varchar) as value2, '' as value3
FROM dpr_protocol_trn pt
WHERE pt.valid_since is not null and pt.valid_until is not null and pt.valid_since > pt.valid_until

UNION ALL

SELECT 'dpr_protocol_car_model overlap for one car_model and protocol' as error, 'dpr_protocol' as entity_name, p.protocol_id as entity_id, 'car_model_id' as value1, CAST(cm.car_model_id AS varchar) as value2, '' as value3
FROM dpr_protocol_car_model pcm
	JOIN dpr_protocol p on p.protocol_id = pcm.protocol_id
	JOIN dpr_protocol_base_condition_car_model pbccm on pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id
	JOIN lca_car_model cm on cm.car_model_id = pbccm.car_model_id
WHERE pcm.is_deleted = false AND p.origin_type = 'A' AND
EXISTS (
	SELECT 1 FROM dpr_protocol_car_model pcm2 
		JOIN dpr_protocol_base_condition_car_model pbccm2 on pbccm2.protocol_base_condition_car_model_id = pcm2.protocol_base_condition_car_model_id
	WHERE pcm.protocol_car_model_id != pcm2.protocol_car_model_id
		AND pcm2.is_deleted = false 
		AND p.protocol_id = pcm2.protocol_id
		AND cm.car_model_id = pbccm2.car_model_id
		AND pcm.valid_since < pcm2.valid_until
		AND pcm2.valid_since < pcm.valid_until
);
