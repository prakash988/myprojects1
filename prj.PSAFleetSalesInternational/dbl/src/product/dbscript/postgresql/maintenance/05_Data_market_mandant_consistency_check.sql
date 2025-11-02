--PROMO CODE

SELECT 'protocol_promo_code market_mandant mismatch' as error, 'dpr_protocol_promo_code' as entity_name, ppc.protocol_promo_code_id as entity_id, pt.market_mandant_id as market_mandant_id, pc.market_mandant_id as market_mandant_id2
FROM dpr_protocol_promo_code ppc
		JOIN dpr_protocol p on p.protocol_id = ppc.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dpr_promo_code pc on pc.promo_code_id = ppc.promo_code_id
WHERE pt.market_mandant_id != pc.market_mandant_id

UNION ALL

SELECT 'protocol_base_condition_promo_code market_mandant mismatch' as error, 'dpr_protocol_base_condition_promo_code' as entity_name, pbcpc.protocol_base_condition_promo_code_id as entity_id, pt.market_mandant_id as market_mandant_id, pc.market_mandant_id as market_mandant_id2
FROM dpr_protocol_base_condition_promo_code pbcpc
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = pbcpc.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dpr_promo_code pc on pc.promo_code_id = pbcpc.promo_code_id
WHERE pt.market_mandant_id != pc.market_mandant_id

UNION ALL

SELECT 'protocol - sales_area market_mandant mismatch' as error, 'dpr_protocol' as entity_name, p.protocol_id as entity_id, pt.market_mandant_id as market_mandant_id, sa.market_mandant_id as market_mandant_id2
FROM dpr_protocol p
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN lsy_sales_area sa on sa.sales_area_id = p.sales_area_id
WHERE pt.market_mandant_id != sa.market_mandant_id

UNION ALL

SELECT 'protocol_request - dealer market_mandant mismatch' as error, 'dpr_protocol_request' as entity_name, pr.protocol_request_id as entity_id, pt.market_mandant_id as market_mandant_id, d.market_mandant_id as market_mandant_id2
FROM dpr_protocol_request pr
		JOIN dpr_protocol p on p.protocol_id = pr.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dsy_dealer d on d.dealer_id = pr.dealer_id
WHERE pt.market_mandant_id != d.market_mandant_id

UNION ALL

SELECT 'protocol_leaser - customer_leaser market_mandant mismatch' as error, 'dpr_protocol_leaser' as entity_name, pl.protocol_leaser_id as entity_id, pt.market_mandant_id as market_mandant_id, cl.market_mandant_id as market_mandant_id2
FROM dpr_protocol_leaser pl
		JOIN dpr_protocol p on p.protocol_id = pl.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dcu_customer_leaser cl on cl.customer_leaser_id = pl.customer_leaser_id
WHERE pt.market_mandant_id != cl.market_mandant_id

UNION ALL

SELECT 'protocol_dealer_access market_mandant mismatch' as error, 'dpr_protocol_dealer_access' as entity_name, pda.protocol_dealer_access_id as entity_id, pt.market_mandant_id as market_mandant_id, d.market_mandant_id as market_mandant_id2
FROM dpr_protocol_dealer_access pda
		JOIN dpr_protocol p on p.protocol_id = pda.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dsy_dealer d on d.dealer_id = pda.dealer_id
WHERE pt.market_mandant_id != d.market_mandant_id

UNION ALL

SELECT 'protocol_car_model market_mandant mismatch' as error, 'dpr_protocol_car_model' as entity_name, pcm.protocol_car_model_id as entity_id, pt.market_mandant_id as market_mandant_id, cm.market_mandant_id as market_mandant_id2
FROM dpr_protocol_car_model pcm
		JOIN dpr_protocol p on p.protocol_id = pcm.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dpr_protocol_base_condition_car_model pbccm on pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id
		JOIN lca_car_model cm on cm.car_model_id = pbccm.car_model_id
WHERE pt.market_mandant_id != cm.market_mandant_id

UNION ALL

SELECT 'protocol_car_model - protocol_request market_mandant mismatch' as error, 'dpr_protocol_car_model' as entity_name, pcm.protocol_car_model_id as entity_id, pt.market_mandant_id as market_mandant_id, pt2.market_mandant_id as market_mandant_id2
FROM dpr_protocol_car_model pcm
		JOIN dpr_protocol p on p.protocol_id = pcm.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dpr_protocol_request pr on pr.protocol_request_id = pcm.deleted_in_protocol_request_id
		JOIN dpr_protocol p2 on p2.protocol_id = pr.protocol_id
		JOIN dpr_protocol_base_condition pbc2 on pbc2.protocol_base_condition_id = p2.protocol_base_condition_id
		JOIN dpr_protocol_type pt2 on pt2.protocol_type_id = pbc2.protocol_type_id
WHERE pt.market_mandant_id != pt2.market_mandant_id

UNION ALL

SELECT 'protocol_base_condition_car_model market_mandant mismatch' as error, 'dpr_protocol_base_condition_car_model' as entity_name, pbccm.protocol_base_condition_car_model_id as entity_id, pt.market_mandant_id as market_mandant_id, cm.market_mandant_id as market_mandant_id2
FROM dpr_protocol_base_condition_car_model pbccm
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = pbccm.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN lca_car_model cm on cm.car_model_id = pbccm.car_model_id
WHERE pt.market_mandant_id != cm.market_mandant_id

UNION ALL

SELECT 'protocol_base_condition_car_model - protocol market_mandant mismatch' as error, 'dpr_protocol_base_condition_car_model' as entity_name, pbccm.protocol_base_condition_car_model_id as entity_id, pt.market_mandant_id as market_mandant_id, pt2.market_mandant_id as market_mandant_id2
FROM dpr_protocol_base_condition_car_model pbccm
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = pbccm.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dpr_protocol p on p.protocol_id = pbccm.protocol_id
		JOIN dpr_protocol_base_condition pbc2 on pbc2.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt2 on pt2.protocol_type_id = pbc2.protocol_type_id
WHERE pt.market_mandant_id != pt2.market_mandant_id

UNION ALL

SELECT 'customer_protocol_statistics market_mandant mismatch' as error, 'dcu_customer_protocol_statistics' as entity_name, cps.customer_protocol_statistics_id as entity_id, cps.market_mandant_id as market_mandant_id, pt.market_mandant_id as market_mandant_id2
FROM dcu_customer_protocol_statistics cps
		JOIN dpr_protocol p on p.protocol_id = cps.last_protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
WHERE pt.market_mandant_id != cps.market_mandant_id

-- CAR

UNION ALL

SELECT 'protocol_request_car_model - protocol_car_model market_mandant mismatch' as error, 'dpr_protocol_request_car_model' as entity_name, prcm.protocol_request_car_model_id as entity_id, pt.market_mandant_id as market_mandant_id, pt2.market_mandant_id as market_mandant_id2
FROM dpr_protocol_request_car_model prcm
		JOIN dpr_protocol_request pr on pr.protocol_request_id = prcm.protocol_request_id
		JOIN dpr_protocol p on p.protocol_id = pr.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dpr_protocol_car_model pcm on pcm.protocol_car_model_id = prcm.protocol_car_model_id
		JOIN dpr_protocol p2 on p2.protocol_id = pcm.protocol_id
		JOIN dpr_protocol_base_condition pbc2 on pbc2.protocol_base_condition_id = p2.protocol_base_condition_id
		JOIN dpr_protocol_type pt2 on pt2.protocol_type_id = pbc2.protocol_type_id
WHERE pt.market_mandant_id != pt2.market_mandant_id

UNION ALL

SELECT 'protocol_request_car_model - protocol_base_condition_car_model market_mandant mismatch' as error, 'dpr_protocol_request_car_model' as entity_name, prcm.protocol_request_car_model_id as entity_id, pt.market_mandant_id as market_mandant_id, cm.market_mandant_id as market_mandant_id2
FROM dpr_protocol_request_car_model prcm
		JOIN dpr_protocol_request pr on pr.protocol_request_id = prcm.protocol_request_id
		JOIN dpr_protocol p on p.protocol_id = pr.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dpr_protocol_base_condition_car_model pbccm on pbccm.protocol_base_condition_car_model_id =  prcm.protocol_base_condition_car_model_id
		JOIN lca_car_model cm on cm.car_model_id = pbccm.car_model_id
WHERE pt.market_mandant_id != cm.market_mandant_id

UNION ALL

SELECT 'protocol_request_car_model market_mandant mismatch' as error, 'dpr_protocol_request_car_model' as entity_name, prcm.protocol_request_car_model_id as entity_id, pt.market_mandant_id as market_mandant_id, cm.market_mandant_id as market_mandant_id2
FROM dpr_protocol_request_car_model prcm
		JOIN dpr_protocol_request pr on pr.protocol_request_id = prcm.protocol_request_id
		JOIN dpr_protocol p on p.protocol_id = pr.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN lca_car_model cm on cm.car_model_id = prcm.car_model_id
WHERE pt.market_mandant_id != cm.market_mandant_id

UNION ALL

SELECT 'car_model_set_item market_mandant mismatch' as error, 'lca_car_model_set_item' as entity_name, cmsi.car_model_set_item_id as entity_id, cms.market_mandant_id as market_mandant_id, cm.market_mandant_id as market_mandant_id2
FROM lca_car_model_set_item cmsi
		JOIN lca_car_model_set cms on cms.car_model_set_id = cmsi.car_model_set_id
		 
		JOIN lca_car_model cm on cm.car_model_id = cmsi.car_model_id
WHERE cms.market_mandant_id != cm.market_mandant_id

UNION ALL

SELECT 'protocol_base_condition_history - protocol_type market_mandant mismatch' as error, 'dpr_protocol_base_condition_history' as entity_name, pbch.protocol_base_condition_history_id as entity_id, pt.market_mandant_id as market_mandant_id, pt2.market_mandant_id as market_mandant_id2
FROM dpr_protocol_base_condition_history pbch
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = pbch.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN dpr_protocol_type pt2 on pt2.protocol_type_id = pbch.protocol_type_id
WHERE pt.market_mandant_id != pt2.market_mandant_id

UNION ALL

SELECT 'protocol_base_condition_history - car_model_set market_mandant mismatch' as error, 'dpr_protocol_base_condition_history' as entity_name, pbch.protocol_base_condition_history_id as entity_id, pt.market_mandant_id as market_mandant_id, cms.market_mandant_id as market_mandant_id2
FROM dpr_protocol_base_condition_history pbch
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = pbch.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN lca_car_model_set cms on cms.car_model_set_id = pbch.car_model_set_id
WHERE pt.market_mandant_id != cms.market_mandant_id

UNION ALL

SELECT 'protocol_base_condition - car_model_set market_mandant mismatch' as error, 'dpr_protocol_base_condition' as entity_name, pbc.protocol_base_condition_id as entity_id, pt.market_mandant_id as market_mandant_id, cms.market_mandant_id as market_mandant_id2
FROM dpr_protocol_base_condition pbc
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
		 
		JOIN lca_car_model_set cms on cms.car_model_set_id = pbc.car_model_set_id
WHERE pt.market_mandant_id != cms.market_mandant_id

UNION ALL

SELECT 'external_car_model_property_value - external_car_model_version market_mandant mismatch' as error, 'eca_external_car_model_property_value' as entity_name, ecmpv.external_car_model_property_value_id as entity_id, ecp.market_mandant_id as market_mandant_id, ecmv.market_mandant_id as market_mandant_id2
FROM eca_external_car_model_property_value ecmpv
		JOIN eca_external_car_property_type ecpt on ecpt.external_car_property_type_id = ecmpv.external_car_property_type_id
		JOIN eca_external_car_property ecp on ecp.external_car_property_id = ecpt.external_car_property_id
		 
		JOIN eca_external_car_model_version ecmv on ecmv.external_car_model_version_id = ecmpv.external_car_model_version_id
WHERE ecp.market_mandant_id != ecmv.market_mandant_id

-- CUSTOMER

UNION ALL

SELECT 'customer_sales_area - sales_area market_mandant mismatch' as error, 'dcu_customer_sales_area' as entity_name, csa.customer_sales_area_id as entity_id, csa.market_mandant_id as market_mandant_id, sa.market_mandant_id as market_mandant_id2
FROM dcu_customer_sales_area csa
		JOIN lsy_sales_area sa on sa.sales_area_id = csa.sales_area_id
WHERE csa.market_mandant_id != sa.market_mandant_id

UNION ALL

SELECT 'customer_sales_area - preferred_sales_area market_mandant mismatch' as error, 'dcu_customer_sales_area' as entity_name, csa.customer_sales_area_id as entity_id, csa.market_mandant_id as market_mandant_id, psa.market_mandant_id as market_mandant_id2
FROM dcu_customer_sales_area csa
		JOIN lsy_sales_area psa on psa.sales_area_id = csa.preferred_sales_area_id
WHERE csa.market_mandant_id != psa.market_mandant_id

-- DEALER

UNION ALL

SELECT 'dealer - sales_area market_mandant mismatch' as error, 'dsy_dealer' as entity_name, d.dealer_id as entity_id, d.market_mandant_id as market_mandant_id, sa.market_mandant_id as market_mandant_id2
FROM dsy_dealer d
		JOIN lsy_sales_area sa on sa.sales_area_id = d.sales_area_id
WHERE d.market_mandant_id != sa.market_mandant_id

UNION ALL

SELECT 'dealer - preferred_sales_area market_mandant mismatch' as error, 'dsy_dealer' as entity_name, d.dealer_id as entity_id, d.market_mandant_id as market_mandant_id, psa.market_mandant_id as market_mandant_id2
FROM dsy_dealer d
		JOIN lsy_sales_area psa on psa.sales_area_id = d.preferred_sales_area_id
WHERE d.market_mandant_id != psa.market_mandant_id

UNION ALL

SELECT 'dealer - main_dealer market_mandant mismatch' as error, 'dsy_dealer' as entity_name, d.dealer_id as entity_id, d.market_mandant_id as market_mandant_id, md.market_mandant_id as market_mandant_id2
FROM dsy_dealer d
		JOIN dsy_dealer md on md.dealer_id = d.main_dealer_id
WHERE d.market_mandant_id != md.market_mandant_id

-- SALE

UNION ALL

SELECT 'sale - protocol market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, pt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol p on p.protocol_id = s.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
WHERE s.market_mandant_id != pt.market_mandant_id

UNION ALL

SELECT 'sale - protocol_car_model market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, pt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol_car_model pcm on pcm.protocol_car_model_id = s.protocol_car_model_id
		JOIN dpr_protocol p on p.protocol_id = pcm.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
WHERE s.market_mandant_id != pt.market_mandant_id

UNION ALL

SELECT 'sale - dealer market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, d.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dsy_dealer d on d.dealer_id = s.dealer_id
WHERE s.market_mandant_id != d.market_mandant_id

UNION ALL

SELECT 'sale - contact_protocol market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, cpt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol cp on cp.protocol_id = s.contact_protocol_id
		JOIN dpr_protocol_base_condition cpbc on cpbc.protocol_base_condition_id = cp.protocol_base_condition_id
		JOIN dpr_protocol_type cpt on cpt.protocol_type_id = cpbc.protocol_type_id
WHERE s.market_mandant_id != cpt.market_mandant_id

UNION ALL

SELECT 'sale - contact_protocol_car_model market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, cpt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol_car_model cpcm on cpcm.protocol_car_model_id = s.contact_protocol_car_model_id
		JOIN dpr_protocol cp on cp.protocol_id = cpcm.protocol_id
		JOIN dpr_protocol_base_condition cpbc on cpbc.protocol_base_condition_id = cp.protocol_base_condition_id
		JOIN dpr_protocol_type cpt on cpt.protocol_type_id = cpbc.protocol_type_id
WHERE s.market_mandant_id != cpt.market_mandant_id

UNION ALL

SELECT 'sale - r_contact_protocol market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, rcpt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol rcp on rcp.protocol_id = s.r_contact_protocol_id
		JOIN dpr_protocol_base_condition rcpbc on rcpbc.protocol_base_condition_id = rcp.protocol_base_condition_id
		JOIN dpr_protocol_type rcpt on rcpt.protocol_type_id = rcpbc.protocol_type_id
WHERE s.market_mandant_id != rcpt.market_mandant_id

UNION ALL

SELECT 'sale - r_contact_protocol_car_model market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, rcpt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol_car_model rcpcm on rcpcm.protocol_car_model_id = s.r_contact_protocol_car_model_id
		JOIN dpr_protocol rcp on rcp.protocol_id = rcpcm.protocol_id
		JOIN dpr_protocol_base_condition rcpbc on rcpbc.protocol_base_condition_id = rcp.protocol_base_condition_id
		JOIN dpr_protocol_type rcpt on rcpt.protocol_type_id = rcpbc.protocol_type_id
WHERE s.market_mandant_id != rcpt.market_mandant_id

UNION ALL

SELECT 'sale - direct_protocol market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, dpt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol dp on dp.protocol_id = s.direct_protocol_id
		JOIN dpr_protocol_base_condition dpbc on dpbc.protocol_base_condition_id = dp.protocol_base_condition_id
		JOIN dpr_protocol_type dpt on dpt.protocol_type_id = dpbc.protocol_type_id
WHERE s.market_mandant_id != dpt.market_mandant_id

UNION ALL

SELECT 'sale - direct_protocol_car_model market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, dpt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol_car_model dpcm on dpcm.protocol_car_model_id = s.direct_protocol_car_model_id
		JOIN dpr_protocol dp on dp.protocol_id = dpcm.protocol_id
		JOIN dpr_protocol_base_condition dpbc on dpbc.protocol_base_condition_id = dp.protocol_base_condition_id
		JOIN dpr_protocol_type dpt on dpt.protocol_type_id = dpbc.protocol_type_id
WHERE s.market_mandant_id != dpt.market_mandant_id

UNION ALL

SELECT 'sale - direct_leaser_protocol market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, dlpt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol dlp on dlp.protocol_id = s.direct_leaser_protocol_id
		JOIN dpr_protocol_base_condition dlpbc on dlpbc.protocol_base_condition_id = dlp.protocol_base_condition_id
		JOIN dpr_protocol_type dlpt on dlpt.protocol_type_id = dlpbc.protocol_type_id
WHERE s.market_mandant_id != dlpt.market_mandant_id

UNION ALL

SELECT 'sale - direct_leaser_protocol_car_model market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, dlpt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol_car_model dlpcm on dlpcm.protocol_car_model_id = s.direct_leaser_protocol_car_model_id
		JOIN dpr_protocol dlp on dlp.protocol_id = dlpcm.protocol_id
		JOIN dpr_protocol_base_condition dlpbc on dlpbc.protocol_base_condition_id = dlp.protocol_base_condition_id
		JOIN dpr_protocol_type dlpt on dlpt.protocol_type_id = dlpbc.protocol_type_id
WHERE s.market_mandant_id != dlpt.market_mandant_id


UNION ALL

SELECT 'sale - subscriber_direct_protocol market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, sdpt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol sdp on sdp.protocol_id = s.subscriber_direct_protocol_id
		JOIN dpr_protocol_base_condition sdpbc on sdpbc.protocol_base_condition_id = sdp.protocol_base_condition_id
		JOIN dpr_protocol_type sdpt on sdpt.protocol_type_id = sdpbc.protocol_type_id
WHERE s.market_mandant_id != sdpt.market_mandant_id

UNION ALL

SELECT 'sale - subscriber_direct_protocol_car_model market_mandant mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, s.market_mandant_id as market_mandant_id, sdpt.market_mandant_id as market_mandant_id2
FROM dsa_sale s
		JOIN dpr_protocol_car_model sdpcm on sdpcm.protocol_car_model_id = s.subscriber_direct_protocol_car_model_id
		JOIN dpr_protocol sdp on sdp.protocol_id = sdpcm.protocol_id
		JOIN dpr_protocol_base_condition sdpbc on sdpbc.protocol_base_condition_id = sdp.protocol_base_condition_id
		JOIN dpr_protocol_type sdpt on sdpt.protocol_type_id = sdpbc.protocol_type_id
WHERE s.market_mandant_id != sdpt.market_mandant_id

UNION ALL

SELECT 'sales_area - region market_mandant mismatch' as error, 'lsy_sales_area' as entity_name, sa.sales_area_id as entity_id, sa.market_mandant_id as market_mandant_id, r.market_mandant_id as market_mandant_id2
FROM lsy_sales_area sa
		JOIN lsy_region r on r.region_id = sa.region_id
WHERE sa.market_mandant_id != r.market_mandant_id

--EXTERNAL_SYSTEM_LOG

UNION ALL

SELECT 'external_sales_area_log market_mandant mismatch' as error, 'esy_external_sales_area_log' as entity_name, esal.external_sales_area_log_id as entity_id, mm.market_mandant_id as market_mandant_id, sa.market_mandant_id as market_mandant_id2
FROM esy_external_sales_area_log esal
		JOIN dsy_external_system_log esl on esl.external_system_log_id = esal.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN esy_external_sales_area esa on esa.external_sales_area_id = esal.external_sales_area_id
		JOIN lsy_sales_area sa on sa.sales_area_id = esa.sales_area_id
WHERE mm.market_mandant_id != sa.market_mandant_id

UNION ALL

SELECT 'external_region_log market_mandant mismatch' as error, 'esy_external_region_log' as entity_name, erl.external_region_log_id as entity_id, mm.market_mandant_id as market_mandant_id, r.market_mandant_id as market_mandant_id2
FROM esy_external_region_log erl
		JOIN dsy_external_system_log esl on esl.external_system_log_id = erl.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN esy_external_region er on er.external_region_id = erl.external_region_id
		JOIN lsy_region r on r.region_id = er.region_id
WHERE mm.market_mandant_id != r.market_mandant_id

UNION ALL

SELECT 'external_protocol_promo_code_log market_mandant mismatch' as error, 'epr_external_protocol_promo_code_log' as entity_name, eppcl.external_protocol_promo_code_log_id as entity_id, mm.market_mandant_id as market_mandant_id, pc.market_mandant_id as market_mandant_id2
FROM epr_external_protocol_promo_code_log eppcl
		JOIN dsy_external_system_log esl on esl.external_system_log_id = eppcl.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN epr_external_protocol_promo_code eppc on eppc.external_protocol_promo_code_id = eppcl.external_protocol_promo_code_id
		JOIN dpr_protocol_promo_code ppc on ppc.protocol_promo_code_id = eppc.protocol_promo_code_id
		JOIN dpr_promo_code pc on pc.promo_code_id = ppc.promo_code_id
WHERE mm.market_mandant_id != pc.market_mandant_id

UNION ALL

SELECT 'external_protocol_log market_mandant mismatch' as error, 'epr_external_protocol_log' as entity_name, epl.external_protocol_log_id as entity_id, mm.market_mandant_id as market_mandant_id, pt.market_mandant_id as market_mandant_id2
FROM epr_external_protocol_log epl
		JOIN dsy_external_system_log esl on esl.external_system_log_id = epl.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN epr_external_protocol ep on ep.external_protocol_id = epl.external_protocol_id
		JOIN dpr_protocol p on p.protocol_id = ep.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
WHERE mm.market_mandant_id != pt.market_mandant_id

UNION ALL

SELECT 'external_protocol_leaser_log market_mandant mismatch' as error, 'epr_external_protocol_leaser_log' as entity_name, epll.external_protocol_leaser_log_id as entity_id, mm.market_mandant_id as market_mandant_id, cl.market_mandant_id as market_mandant_id2
FROM epr_external_protocol_leaser_log epll
		JOIN dsy_external_system_log esl on esl.external_system_log_id = epll.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN epr_external_protocol_leaser epl on epl.external_protocol_leaser_id = epll.external_protocol_leaser_id
		JOIN dpr_protocol_leaser pl on pl.protocol_leaser_id = epl.protocol_leaser_id
		JOIN dcu_customer_leaser cl on cl.customer_leaser_id = pl.customer_leaser_id
WHERE mm.market_mandant_id != cl.market_mandant_id

UNION ALL

SELECT 'external_protocol_dealer_access_log market_mandant mismatch' as error, 'epr_external_protocol_dealer_access_log' as entity_name, epdal.external_protocol_dealer_access_log_id as entity_id, mm.market_mandant_id as market_mandant_id, d.market_mandant_id as market_mandant_id2
FROM epr_external_protocol_dealer_access_log epdal
		JOIN dsy_external_system_log esl on esl.external_system_log_id = epdal.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN epr_external_protocol_dealer_access epda on epda.external_protocol_dealer_access_id = epdal.external_protocol_dealer_access_id
		JOIN dpr_protocol_dealer_access pda on pda.protocol_dealer_access_id = epda.protocol_dealer_access_id
		JOIN dsy_dealer d on d.dealer_id = pda.dealer_id
WHERE mm.market_mandant_id != d.market_mandant_id

UNION ALL

SELECT 'external_protocol_car_model_log market_mandant mismatch' as error, 'epr_external_protocol_car_model_log' as entity_name, epcml.external_protocol_car_model_log_id as entity_id, mm.market_mandant_id as market_mandant_id, pt.market_mandant_id as market_mandant_id2
FROM epr_external_protocol_car_model_log epcml
		JOIN dsy_external_system_log esl on esl.external_system_log_id = epcml.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN epr_external_protocol_car_model epcm on epcm.external_protocol_car_model_id = epcml.external_protocol_car_model_id
		JOIN dpr_protocol_car_model pcm on pcm.protocol_car_model_id = epcm.protocol_car_model_id
		JOIN dpr_protocol p on p.protocol_id = pcm.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
WHERE mm.market_mandant_id != pt.market_mandant_id

UNION ALL

SELECT 'cronos_ve1x - external_system_log market_mandant mismatch' as error, 'esy_cronos_ve1x' as entity_name, cv.cronos_ve1x_id as entity_id, cv.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_ve1x cv
		JOIN dsy_external_system_log esl on esl.external_system_log_id = cv.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE cv.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_ti1x - external_system_log market_mandant mismatch' as error, 'esy_cronos_ti1x' as entity_name, ct.cronos_ti1x_id as entity_id, ct.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_ti1x ct
		JOIN dsy_external_system_log esl on esl.external_system_log_id = ct.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE ct.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_lo1x - external_system_log market_mandant mismatch' as error, 'esy_cronos_lo1x' as entity_name, cl.cronos_lo1x_id as entity_id, cl.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_lo1x cl
		JOIN dsy_external_system_log esl on esl.external_system_log_id = cl.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE cl.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_lo1x - external_system_log market_mandant mismatch' as error, 'esy_cronos_lo1x' as entity_name, cl.cronos_lo1x_id as entity_id, cl.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_lo1x cl
		JOIN dsy_external_system_log esl on esl.external_system_log_id = cl.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE cl.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_la1x - external_system_log market_mandant mismatch' as error, 'esy_cronos_la1x' as entity_name, cl.cronos_la1x_id as entity_id, cl.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_la1x cl
		JOIN dsy_external_system_log esl on esl.external_system_log_id = cl.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE cl.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_en1x - external_system_log market_mandant mismatch' as error, 'esy_cronos_en1x' as entity_name, ce.cronos_en1x_id as entity_id, ce.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_en1x ce
		JOIN dsy_external_system_log esl on esl.external_system_log_id = ce.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE ce.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_ecdc - external_system_log market_mandant mismatch' as error, 'esy_cronos_ecdc' as entity_name, ce.cronos_ecdc_id as entity_id, ce.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_ecdc ce
		JOIN dsy_external_system_log esl on esl.external_system_log_id = ce.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE ce.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_dt1x - external_system_log market_mandant mismatch' as error, 'esy_cronos_dt1x' as entity_name, cd.cronos_dt1x_id as entity_id, cd.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_dt1x cd
		JOIN dsy_external_system_log esl on esl.external_system_log_id = cd.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE cd.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_cr1x - external_system_log market_mandant mismatch' as error, 'esy_cronos_cr1x' as entity_name, cc.cronos_cr1x_id as entity_id, cc.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_cr1x cc
		JOIN dsy_external_system_log esl on esl.external_system_log_id = cc.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE cc.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_cf2x - external_system_log market_mandant mismatch' as error, 'esy_cronos_cf2x' as entity_name, cc.cronos_cf2x_id as entity_id, cc.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_cf2x cc
		JOIN dsy_external_system_log esl on esl.external_system_log_id = cc.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE cc.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_cf1x - external_system_log market_mandant mismatch' as error, 'esy_cronos_cf1x' as entity_name, cc.cronos_cf1x_id as entity_id, cc.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_cf1x cc
		JOIN dsy_external_system_log esl on esl.external_system_log_id = cc.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE cc.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'cronos_af1x - external_system_log market_mandant mismatch' as error, 'esy_cronos_af1x' as entity_name, ca.cronos_af1x_id as entity_id, ca.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_cronos_af1x ca
		JOIN dsy_external_system_log esl on esl.external_system_log_id = ca.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE ca.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'arcad_zone - external_system_log market_mandant mismatch' as error, 'esy_arcad_zone' as entity_name, az.arcad_zone_id as entity_id, az.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_arcad_zone az
		JOIN dsy_external_system_log esl on esl.external_system_log_id = az.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE az.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'arcad_region - external_system_log market_mandant mismatch' as error, 'esy_arcad_region' as entity_name, ar.arcad_region_id as entity_id, ar.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_arcad_region ar
		JOIN dsy_external_system_log esl on esl.external_system_log_id = ar.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE ar.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'arcad_actor_zone - external_system_log market_mandant mismatch' as error, 'esy_arcad_actor_zone' as entity_name, aaz.arcad_assignment_id as entity_id, aaz.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_arcad_actor_zone aaz
		JOIN dsy_external_system_log esl on esl.external_system_log_id = aaz.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE aaz.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'arcad_actor - external_system_log market_mandant mismatch' as error, 'esy_arcad_actor' as entity_name, aa.arcad_actor_id as entity_id, aa.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM esy_arcad_actor aa
		JOIN dsy_external_system_log esl on esl.external_system_log_id = aa.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE aa.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'external_system_log_item - external_system_log market_mandant mismatch' as error, 'dsy_external_system_log_item' as entity_name, esli.external_system_log_item_id as entity_id, esli.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM dsy_external_system_log_item esli
		JOIN dsy_external_system_log esl on esl.external_system_log_id = esli.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE esli.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'external_dealer_person_log market_mandant mismatch' as error, 'esy_external_dealer_person_log' as entity_name, edpl.external_dealer_person_log_id as entity_id, mm.market_mandant_id as market_mandant_id, d.market_mandant_id as market_mandant_id2
FROM esy_external_dealer_person_log edpl
		JOIN dsy_external_system_log esl on esl.external_system_log_id = edpl.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN esy_external_dealer_person edp on edp.external_dealer_person_id = edpl.external_dealer_person_id
		JOIN dsy_dealer_person dp on dp.dealer_person_id = edp.dealer_person_id
		JOIN dsy_dealer d on d.dealer_id = dp.dealer_id
WHERE mm.market_mandant_id != d.market_mandant_id

UNION ALL

SELECT 'external_dealer_log market_mandant mismatch' as error, 'esy_external_dealer_log' as entity_name, edl.external_dealer_log_id as entity_id, mm.market_mandant_id as market_mandant_id, d.market_mandant_id as market_mandant_id2
FROM esy_external_dealer_log edl
		JOIN dsy_external_system_log esl on esl.external_system_log_id = edl.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN esy_external_dealer ed on ed.external_dealer_id = edl.external_dealer_id
		JOIN dsy_dealer d on d.dealer_id = ed.dealer_id
WHERE mm.market_mandant_id != d.market_mandant_id

UNION ALL

SELECT 'external_customer_leaser_log market_mandant mismatch' as error, 'ecu_external_customer_leaser_log' as entity_name, ecll.external_customer_leaser_log_id as entity_id, mm.market_mandant_id as market_mandant_id, cl.market_mandant_id as market_mandant_id2
FROM ecu_external_customer_leaser_log ecll
		JOIN dsy_external_system_log esl on esl.external_system_log_id = ecll.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN ecu_external_customer_leaser ecl on ecl.external_customer_leaser_id = ecll.external_customer_leaser_id
		JOIN dcu_customer_leaser cl on cl.customer_leaser_id = ecl.customer_leaser_id
WHERE mm.market_mandant_id != cl.market_mandant_id

UNION ALL

SELECT 'external_car_model_log market_mandant mismatch' as error, 'eca_external_car_model_log' as entity_name, ecml.external_car_model_log_id as entity_id, mm.market_mandant_id as market_mandant_id, cm.market_mandant_id as market_mandant_id2
FROM eca_external_car_model_log ecml
		JOIN dsy_external_system_log esl on esl.external_system_log_id = ecml.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN eca_external_car_model ecm on ecm.external_car_model_id = ecml.external_car_model_id
		JOIN lca_car_model cm on cm.car_model_id = ecm.car_model_id
WHERE mm.market_mandant_id != cm.market_mandant_id

UNION ALL

SELECT 'external_car_model_version - external_system_log market_mandant mismatch' as error, 'eca_external_car_model_version' as entity_name, ecmv.external_car_model_version_id as entity_id, ecmv.market_mandant_id as market_mandant_id, mm.market_mandant_id as market_mandant_id2
FROM eca_external_car_model_version ecmv
		JOIN dsy_external_system_log esl on esl.external_system_log_id = ecmv.last_external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
WHERE ecmv.market_mandant_id != mm.market_mandant_id

UNION ALL

SELECT 'external_customer_person_log market_mandant mismatch' as error, 'ecu_external_customer_person_log' as entity_name, ecpl.external_customer_person_log_id as entity_id, mm.market_mandant_id as market_mandant_id, ecp.market_mandant_id as market_mandant_id2
FROM ecu_external_customer_person_log ecpl
		JOIN dsy_external_system_log esl on esl.external_system_log_id = ecpl.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN ecu_external_customer_person ecp on ecp.external_customer_person_id = ecpl.external_customer_person_id
WHERE mm.market_mandant_id != ecp.market_mandant_id

UNION ALL

SELECT 'external_customer_log market_mandant mismatch' as error, 'ecu_external_customer_log' as entity_name, ecl.external_customer_log_id as entity_id, mm.market_mandant_id as market_mandant_id, ec.market_mandant_id as market_mandant_id2
FROM ecu_external_customer_log ecl
		JOIN dsy_external_system_log esl on esl.external_system_log_id = ecl.external_system_log_id
		JOIN lsy_market_mandant mm on mm.market_id = esl.market_id and mm.mandant_id = esl.mandant_id
		 
		JOIN ecu_external_customer ec on ec.external_customer_id = ecl.external_customer_id
WHERE mm.market_mandant_id != ec.market_mandant_id

UNION ALL

SELECT 'dealer_person market_mandant mismatch' as error, 'esy_external_dealer_person' as entity_name, edp.external_dealer_person_id as entity_id, edp.market_mandant_id as market_mandant_id, d.market_mandant_id as market_mandant_id2
FROM esy_external_dealer_person edp
		JOIN dsy_dealer_person dp on dp.dealer_person_id = edp.dealer_person_id
		JOIN dsy_dealer d on d.dealer_id = dp.dealer_id
WHERE edp.market_mandant_id != d.market_mandant_id

UNION ALL

SELECT 'dealer market_mandant mismatch' as error, 'esy_external_dealer' as entity_name, ed.external_dealer_id as entity_id, ed.market_mandant_id as market_mandant_id, d.market_mandant_id as market_mandant_id2
FROM esy_external_dealer ed
		JOIN dsy_dealer d on d.dealer_id = ed.dealer_id
WHERE ed.market_mandant_id != d.market_mandant_id

UNION ALL

SELECT 'external_sales_area market_mandant mismatch' as error, 'esy_external_sales_area' as entity_name, esa.external_sales_area_id as entity_id, esa.market_mandant_id as market_mandant_id, sa.market_mandant_id as market_mandant_id2
FROM esy_external_sales_area esa
		JOIN lsy_sales_area sa on sa.sales_area_id = esa.sales_area_id
WHERE esa.market_mandant_id != sa.market_mandant_id

UNION ALL

SELECT 'external_region market_mandant mismatch' as error, 'esy_external_region' as entity_name, er.external_region_id as entity_id, er.market_mandant_id as market_mandant_id, r.market_mandant_id as market_mandant_id2
FROM esy_external_region er
		JOIN lsy_region r on r.region_id = er.region_id
WHERE er.market_mandant_id != r.market_mandant_id

UNION ALL

SELECT 'external_protocol market_mandant mismatch' as error, 'epr_external_protocol' as entity_name, ep.external_protocol_id as entity_id, ep.market_mandant_id as market_mandant_id, pt.market_mandant_id as market_mandant_id2
FROM epr_external_protocol ep
		JOIN dpr_protocol p on p.protocol_id = ep.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
WHERE ep.market_mandant_id != pt.market_mandant_id

UNION ALL

SELECT 'external_protocol_leaser market_mandant mismatch' as error, 'epr_external_protocol_leaser' as entity_name, epl.external_protocol_leaser_id as entity_id, epl.market_mandant_id as market_mandant_id, cl.market_mandant_id as market_mandant_id2
FROM epr_external_protocol_leaser epl
		JOIN dpr_protocol_leaser pl on pl.protocol_leaser_id = epl.protocol_leaser_id
		JOIN dcu_customer_leaser cl on cl.customer_leaser_id = pl.customer_leaser_id
WHERE epl.market_mandant_id != cl.market_mandant_id

UNION ALL

SELECT 'external_protocol_promo_code market_mandant mismatch' as error, 'epr_external_protocol_promo_code' as entity_name, eppc.external_protocol_promo_code_id as entity_id, eppc.market_mandant_id as market_mandant_id, pc.market_mandant_id as market_mandant_id2
FROM epr_external_protocol_promo_code eppc
		JOIN dpr_protocol_promo_code ppc on ppc.protocol_promo_code_id = eppc.protocol_promo_code_id
		JOIN dpr_promo_code pc on pc.promo_code_id = ppc.promo_code_id
WHERE eppc.market_mandant_id != pc.market_mandant_id

UNION ALL

SELECT 'external_protocol_dealer_access market_mandant mismatch' as error, 'epr_external_protocol_dealer_access' as entity_name, epda.external_protocol_dealer_access_id as entity_id, epda.market_mandant_id as market_mandant_id, d.market_mandant_id as market_mandant_id2
FROM epr_external_protocol_dealer_access epda
		JOIN dpr_protocol_dealer_access pda on pda.protocol_dealer_access_id = epda.protocol_dealer_access_id
		JOIN dsy_dealer d on d.dealer_id = pda.dealer_id
WHERE epda.market_mandant_id != d.market_mandant_id

UNION ALL

SELECT 'external_protocol_car_model market_mandant mismatch' as error, 'epr_external_protocol_car_model' as entity_name, epcm.external_protocol_car_model_id as entity_id, epcm.market_mandant_id as market_mandant_id, pt.market_mandant_id as market_mandant_id2
FROM epr_external_protocol_car_model epcm
		JOIN dpr_protocol_car_model pcm on pcm.protocol_car_model_id = epcm.protocol_car_model_id
		JOIN dpr_protocol p on p.protocol_id = pcm.protocol_id
		JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
		JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
WHERE epcm.market_mandant_id != pt.market_mandant_id

UNION ALL

SELECT 'external_car_model market_mandant mismatch' as error, 'eca_external_car_model' as entity_name, ecm.external_car_model_id as entity_id, ecm.market_mandant_id as market_mandant_id, cm.market_mandant_id as market_mandant_id2
FROM eca_external_car_model ecm
		JOIN lca_car_model cm on cm.car_model_id = ecm.car_model_id
WHERE ecm.market_mandant_id != cm.market_mandant_id

UNION ALL

SELECT 'external_customer_leaser market_mandant mismatch' as error, 'ecu_external_customer_leaser' as entity_name, ecl.external_customer_leaser_id as entity_id, ecl.market_mandant_id as market_mandant_id, cl.market_mandant_id as market_mandant_id2
FROM ecu_external_customer_leaser ecl
		JOIN dcu_customer_leaser cl on cl.customer_leaser_id = ecl.customer_leaser_id
WHERE ecl.market_mandant_id != cl.market_mandant_id;