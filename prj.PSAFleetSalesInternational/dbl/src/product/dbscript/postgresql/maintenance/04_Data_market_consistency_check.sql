--CONTACT

SELECT 'contact - dealer market mismatch' as error, 'dco_contact' as entity_name, c.contact_id as entity_id, cc.market_id as market_id, mm.market_id as market_id2
FROM dco_contact c
		 JOIN dco_contact_category cc on cc.contact_category_id = c.contact_category_id

		 JOIN dsy_dealer d on d.dealer_id = c.dealer_id
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = d.market_mandant_id
WHERE cc.market_id != mm.market_id

UNION ALL

SELECT 'contact - customer market mismatch' as error, 'dco_contact' as entity_name, c.contact_id as entity_id, cc.market_id as market_id, c1.market_id as market_id2
FROM dco_contact c
		 JOIN dco_contact_category cc on cc.contact_category_id = c.contact_category_id
		 
		 JOIN dcu_customer c1 on c1.customer_id = c.customer_id
WHERE cc.market_id != c1.market_id

UNION ALL

SELECT 'contact_participant - dealer_person market mismatch' as error, 'dco_contact_participant' as entity_name, cp.contact_participant_id as entity_id, cc.market_id as market_id, mm.market_id as market_id2
FROM dco_contact_participant cp
		 JOIN dco_contact c on c.contact_id = cp.contact_id
		 JOIN dco_contact_category cc on cc.contact_category_id = c.contact_category_id
		 
		 JOIN dsy_dealer_person dp on dp.dealer_person_id = cp.dealer_person_id
		 JOIN dsy_dealer d on d.dealer_id = dp.dealer_id
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = d.market_mandant_id
WHERE cc.market_id != mm.market_id

UNION ALL

SELECT 'contact_participant - customer_person market mismatch' as error, 'dco_contact_participant' as entity_name, cp.contact_participant_id as entity_id, cc.market_id as market_id, c1.market_id as market_id2
FROM dco_contact_participant cp
		 JOIN dco_contact c on c.contact_id = cp.contact_id
		 JOIN dco_contact_category cc on cc.contact_category_id = c.contact_category_id
		 
		 JOIN dcu_customer_person cp1 on cp1.customer_person_id = cp.customer_person_id
		 JOIN dcu_customer c1 on c1.customer_id = cp1.customer_id
WHERE cc.market_id != c1.market_id

--CUSTOMER

UNION ALL

SELECT 'customer - kam_district market mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, c.market_id as market_id, kd.market_id as market_id2
FROM dcu_customer c
         JOIN lsy_kam_district kd on kd.kam_district_id = c.kam_district_id
WHERE c.market_id != kd.market_id

UNION ALL

SELECT 'customer - preferred_kam_district market mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, c.market_id as market_id, kd.market_id as market_id2
FROM dcu_customer c
         JOIN lsy_kam_district kd on kd.kam_district_id = c.preferred_kam_district_id
WHERE c.market_id != kd.market_id

UNION ALL

SELECT 'customer - customer_classification market mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, c.market_id as market_id, cc.market_id as market_id2
FROM dcu_customer c
         JOIN lcu_customer_classification cc on cc.customer_classification_id = c.customer_classification_id
WHERE c.market_id != cc.market_id

UNION ALL

SELECT 'customer - customer_origin market mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, c.market_id as market_id, cog.market_id as market_id2
FROM dcu_customer c
         JOIN lcu_customer_origin co on co.customer_origin_id = c.customer_origin_id
         JOIN lcu_customer_origin_group cog on cog.customer_origin_group_id = co.customer_origin_group_id
WHERE c.market_id != cog.market_id

UNION ALL

SELECT 'customer - customer_branch market mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, c.market_id as market_id, cbg.market_id as market_id2
FROM dcu_customer c
         JOIN lcu_customer_branch cb on cb.customer_branch_id = c.customer_branch_id
         JOIN lcu_customer_branch_group cbg on cbg.customer_branch_group_id = cb.customer_branch_group_id
WHERE c.market_id != cbg.market_id

UNION ALL

SELECT 'customer - customer_business_classification market mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, c.market_id as market_id, cbc.market_id as market_id2
FROM dcu_customer c
         JOIN lcu_customer_business_classification cbc on cbc.customer_business_classification_id = c.customer_business_classification_id
WHERE c.market_id != cbc.market_id

UNION ALL

SELECT 'customer - master_customer market mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, c.market_id as market_id, mc.market_id as market_id2
FROM dcu_customer c
         JOIN dcu_customer mc on mc.customer_id = c.master_customer_id
WHERE c.market_id != mc.market_id

UNION ALL

SELECT 'sale - customer market mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dsa_sale s
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = s.market_mandant_id
		 
		 JOIN dcu_customer c on c.customer_id = s.customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'sale - leaser_customer market mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dsa_sale s
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = s.market_mandant_id
		 
		 JOIN dcu_customer c on c.customer_id = s.leaser_customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'sale - contact_customer market mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dsa_sale s
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = s.market_mandant_id
		 
		 JOIN dcu_customer c on c.customer_id = s.contact_customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'sale - r_contact_customer market mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dsa_sale s
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = s.market_mandant_id
		 
		 JOIN dcu_customer c on c.customer_id = s.r_contact_customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'sale - direct_customer market mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dsa_sale s
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = s.market_mandant_id
		 
		 JOIN dcu_customer c on c.customer_id = s.direct_customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'sale - direct_leaser_customer market mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dsa_sale s
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = s.market_mandant_id
		 
		 JOIN dcu_customer c on c.customer_id = s.direct_leaser_customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'sale - subscriber_direct_customer market mismatch' as error, 'dsa_sale' as entity_name, s.sale_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dsa_sale s
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = s.market_mandant_id
		 
		 JOIN dcu_customer c on c.customer_id = s.subscriber_direct_customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'protocol - customer market mismatch' as error, 'dpr_protocol' as entity_name, p.protocol_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dpr_protocol p
         JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
         JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
         JOIN lsy_market_mandant mm on mm.market_mandant_id = pt.market_mandant_id
		 
         JOIN dcu_customer c on c.customer_id = p.customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'protocol - kam_district market mismatch' as error, 'dpr_protocol' as entity_name, p.protocol_id as entity_id, mm.market_id as market_id, kd.market_id as market_id2
FROM dpr_protocol p
         JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
         JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
         JOIN lsy_market_mandant mm on mm.market_mandant_id = pt.market_mandant_id
		 
         JOIN lsy_kam_district kd on kd.kam_district_id = p.kam_district_id
WHERE mm.market_id != kd.market_id

UNION ALL

SELECT 'protocol_customer_subsidiary_access market mismatch' as error, 'dpr_protocol_customer_subsidiary_access' as entity_name, pcsa.protocol_customer_subsidiary_access_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dpr_protocol_customer_subsidiary_access pcsa
         JOIN dpr_protocol p on p.protocol_id = pcsa.protocol_id
         JOIN dpr_protocol_base_condition pbc on pbc.protocol_base_condition_id = p.protocol_base_condition_id
         JOIN dpr_protocol_type pt on pt.protocol_type_id = pbc.protocol_type_id
         JOIN lsy_market_mandant mm on mm.market_mandant_id = pt.market_mandant_id
		 
         JOIN dcu_customer c on c.customer_id = pcsa.customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'customer_selection_member - customer market mismatch' as error, 'dcu_customer_selection_member' as entity_name, csm.customer_selection_member_id as entity_id, cs.market_id as market_id, c.market_id as market_id2
FROM dcu_customer_selection_member csm
         JOIN dcu_customer_selection cs on cs.customer_selection_id = csm.customer_selection_id
		 
         JOIN dcu_customer c on c.customer_id = csm.customer_id
WHERE cs.market_id != c.market_id

UNION ALL

SELECT 'customer_selection_member - customer_person market mismatch' as error, 'dcu_customer_selection_member' as entity_name, csm.customer_selection_member_id as entity_id, cs.market_id as market_id, c.market_id as market_id2
FROM dcu_customer_selection_member csm
         JOIN dcu_customer_selection cs on cs.customer_selection_id = csm.customer_selection_id
		 
         JOIN dcu_customer_person cp on cp.customer_person_id = csm.customer_person_id
		 JOIN dcu_customer c on c.customer_id = cp.customer_id
WHERE cs.market_id != c.market_id

UNION ALL

SELECT 'customer_sales_area - customer market mismatch' as error, 'dcu_customer_sales_area' as entity_name, csa.customer_sales_area_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dcu_customer_sales_area csa
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = csa.market_mandant_id
		 
         JOIN dcu_customer c on c.customer_id = csa.customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'customer_rrdi_number - customer market mismatch' as error, 'dcu_customer_rrdi_number' as entity_name, crn.customer_rrdi_number_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dcu_customer_rrdi_number crn
         JOIN lsy_market_mandant mm on mm.market_mandant_id = crn.market_mandant_id
		 
         JOIN dcu_customer c on c.customer_id = crn.customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'customer_relation market mismatch' as error, 'dcu_customer_relation' as entity_name, cr.customer_relation_id as entity_id, c1.market_id as market_id, c2.market_id as market_id2
FROM dcu_customer_relation cr
         JOIN dcu_customer c1 on c1.customer_id = cr.master_customer_id
		 
         JOIN dcu_customer c2 on c2.customer_id = cr.slave_customer_id
WHERE c1.market_id != c2.market_id

UNION ALL

SELECT 'customer_protocol_statistics - customer market mismatch' as error, 'dcu_customer_protocol_statistics' as entity_name, cps.customer_protocol_statistics_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dcu_customer_protocol_statistics cps
         JOIN lsy_market_mandant mm on mm.market_mandant_id = cps.market_mandant_id
		 
         JOIN dcu_customer c on c.customer_id = cps.customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'customer_person_interest market mismatch' as error, 'dcu_customer_person_interest' as entity_name, cpi.customer_person_interest_id as entity_id, c.market_id as market_id, cig.market_id as market_id2
FROM dcu_customer_person_interest cpi
         JOIN dcu_customer_person cp on cp.customer_person_id = cpi.customer_person_id
         JOIN dcu_customer c on c.customer_id = cp.customer_id
		 
         JOIN lcu_customer_interest ci on ci.customer_interest_id = cpi.customer_interest_id
         JOIN lcu_customer_interest_group cig on cig.customer_interest_group_id = ci.customer_interest_group_id
WHERE c.market_id != cig.market_id

UNION ALL

SELECT 'customer_leaser - customer market mismatch' as error, 'dcu_customer_leaser' as entity_name, cl.customer_leaser_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dcu_customer_leaser cl
         JOIN lsy_market_mandant mm on mm.market_mandant_id = cl.market_mandant_id
		 
         JOIN dcu_customer c on c.customer_id = cl.customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'customer_leaser - leaser_customer market mismatch' as error, 'dcu_customer_leaser' as entity_name, cl.customer_leaser_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM dcu_customer_leaser cl
         JOIN lsy_market_mandant mm on mm.market_mandant_id = cl.market_mandant_id
		 
         JOIN dcu_customer c on c.customer_id = cl.leaser_customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'customer_customer_interest market mismatch' as error, 'dcu_customer_customer_interest' as entity_name, cci.customer_customer_interest_id as entity_id, c.market_id as market_id, cig.market_id as market_id2
FROM dcu_customer_customer_interest cci
         JOIN dcu_customer c on c.customer_id = cci.customer_id
		 
         JOIN lcu_customer_interest ci on ci.customer_interest_id = cci.customer_interest_id
         JOIN lcu_customer_interest_group cig on cig.customer_interest_group_id = ci.customer_interest_group_id
WHERE c.market_id != cig.market_id

--EXTERNAL

UNION ALL

SELECT 'external_system_log_item market mismatch' as error, 'dsy_external_system_log_item' as entity_name, esli.external_system_log_item_id as entity_id, esli.market_id as market_id, mm.market_id as market_id2
FROM dsy_external_system_log_item esli
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = esli.market_mandant_id
WHERE esli.market_id != mm.market_id

UNION ALL

SELECT 'external_customer_person market mismatch' as error, 'ecu_external_customer_person' as entity_name, ecp.external_customer_person_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM ecu_external_customer_person ecp
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = ecp.market_mandant_id
		 
		 JOIN dcu_customer_person cp on cp.customer_person_id = ecp.customer_person_id
		 JOIN dcu_customer c on c.customer_id = cp.customer_id
WHERE mm.market_id != c.market_id

UNION ALL

SELECT 'external_customer market mismatch' as error, 'ecu_external_customer' as entity_name, ec.external_customer_id as entity_id, mm.market_id as market_id, c.market_id as market_id2
FROM ecu_external_customer ec
		 JOIN lsy_market_mandant mm on mm.market_mandant_id = ec.market_mandant_id
		 
		 JOIN dcu_customer c on c.customer_id = ec.customer_id
WHERE mm.market_id != c.market_id

--USER

UNION ALL

SELECT 'user_role_market_restriction market mismatch' as error, 'dsy_user_role_market_restriction' as entity_name, urmr.user_role_market_restriction_id as entity_id, urmr.market_id as market_id, ur.market_id as market_id2
FROM dsy_user_role_market_restriction urmr
		 JOIN dsy_user_role ur on ur.user_role_id = urmr.user_role_id
WHERE ur.market_id != 1 and urmr.market_id != ur.market_id;