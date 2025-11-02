SELECT 'customer has customer_sales_area and care_type != D' as error, 'dcu_customer_sales_area' as entity_name, csa.customer_sales_area_id as entity_id, CAST(c.customer_care_type AS varchar) as value1, '' as value2
FROM dcu_customer_sales_area csa
		JOIN dcu_customer c on c.customer_id = csa.customer_id
WHERE c.customer_care_type != 'D'

UNION ALL

SELECT 'customer has kam_district or preferred_kam_district and care_type != K' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, CAST(c.customer_care_type AS varchar) as value1, '' as value2
FROM dcu_customer c
WHERE (c.kam_district_id is not null or c.preferred_kam_district_id is not null) and c.customer_care_type != 'K'

UNION ALL

SELECT 'customer_classification customer_care_type mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, CAST(c.customer_care_type AS varchar) as value1, CAST(cc.customer_care_type AS varchar) as value2
FROM dcu_customer c
		JOIN lcu_customer_classification cc on cc.customer_classification_id = c.customer_classification_id
WHERE c.customer_care_type != cc.customer_care_type

UNION ALL

SELECT 'customer_origin_group customer_care_type mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, CAST(c.customer_care_type AS varchar) as value1, CAST(cog.customer_care_type AS varchar) as value2
FROM dcu_customer c
		JOIN lcu_customer_origin co on co.customer_origin_id = c.customer_origin_id
		JOIN lcu_customer_origin_group cog on cog.customer_origin_group_id = co.customer_origin_group_id
WHERE c.customer_care_type != cog.customer_care_type

UNION ALL

SELECT 'customer_business_type customer_care_type mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, CAST(c.customer_care_type AS varchar) as value1, CAST(cbt.customer_care_type AS varchar) as value2
FROM dcu_customer c
		JOIN lcu_customer_business_type cbt on cbt.customer_business_type_id = c.customer_business_type_id
WHERE c.customer_care_type != cbt.customer_care_type

UNION ALL

SELECT 'customer_business_type is_leaser and customer is not' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, CAST(c.is_leaser AS varchar) as value1, CAST(cbt.is_leaser AS varchar) as value2
FROM dcu_customer c
		JOIN lcu_customer_business_type cbt on cbt.customer_business_type_id = c.customer_business_type_id
WHERE cbt.is_leaser = true and c.is_leaser != true

UNION ALL

SELECT 'customer_business_type is_international mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, CAST(m.is_international_market AS varchar) as value1, CAST(cbt.is_international AS varchar) as value2
FROM dcu_customer c
		JOIN lcu_customer_business_type cbt on cbt.customer_business_type_id = c.customer_business_type_id
		JOIN lsy_market m on m.market_id = c.market_id
WHERE m.is_international_market != cbt.is_international

UNION ALL

SELECT 'customer_traffic_light is_international mismatch' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, CAST(m.is_international_market AS varchar) as value1, CAST(ctl.is_international AS varchar) as value2
FROM dcu_customer c
		JOIN lcu_customer_traffic_light ctl on ctl.customer_traffic_light_id = c.customer_traffic_light_id
		JOIN lsy_market m on m.market_id = c.market_id
WHERE m.is_international_market != ctl.is_international

UNION ALL

SELECT 'secretary_customer_person has secretary' as error, 'dcu_customer_person' as entity_name, cp2.customer_person_id as entity_id, CAST(cp1.customer_person_id AS varchar) as value1, '' as value2
FROM dcu_customer_person cp1
		JOIN dcu_customer_person cp2 on cp2.customer_person_id = cp1.secretary_customer_person_id
WHERE cp2.secretary_customer_person_id is not null

UNION ALL

SELECT 'secretary_customer_person customer mismatch' as error, 'dcu_customer_person' as entity_name, cp1.customer_person_id as entity_id, CAST(cp1.customer_id AS varchar) as value1, CAST(cp2.customer_id AS varchar) as value2
FROM dcu_customer_person cp1
		JOIN dcu_customer_person cp2 on cp2.customer_person_id = cp1.secretary_customer_person_id
WHERE cp1.customer_id != cp2.customer_id

UNION ALL

SELECT 'customer_car_pool_profile - car_segment year mismatch' as error, 'dcu_customer_car_pool' as entity_name, ccp.customer_car_pool_id as entity_id, CAST(ccpp.year AS varchar) as value1, '' as value2
FROM dcu_customer_car_pool ccp
		JOIN dcu_customer_car_pool_profile ccpp on ccpp.customer_car_pool_profile_id = ccp.customer_car_pool_profile_id
		JOIN lca_car_segment cs on cs.car_segment_id = ccp.car_segment_id
WHERE not exists (select 1 from dca_car_segment_configuration csc where csc.car_segment_id = csc.car_segment_id and csc.year = ccpp.year)

UNION ALL

SELECT 'customer.care_type = K and customer_classification is null' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, '' as value1, '' as value2
FROM dcu_customer c
WHERE c.customer_care_type = 'K' and c.customer_classification_id = null

UNION ALL

SELECT 'master_customer.master_customer is not null' as error, 'dcu_customer' as entity_name, c.customer_id as entity_id, CAST(c.master_customer_id AS varchar) as value1, CAST(mc.master_customer_id AS varchar) as value2
FROM dcu_customer c
		JOIN dcu_customer mc on mc.customer_id = c.master_customer_id
WHERE mc.master_customer_id is not null

UNION ALL

SELECT 'customer with two main customer_person' as error, 'dcu_customer' as entity_name, cp1.customer_id as entity_id, CAST(cp1.customer_person_id AS varchar) as value1, '' as value2
FROM dcu_customer_person cp1
WHERE cp1.is_main = true and exists (select 1 from dcu_customer_person cp2 where cp1.customer_id = cp2.customer_id and cp2.is_main = true and cp1.customer_person_id != cp2.customer_person_id)

UNION ALL

SELECT 'dcu_customer_leaser valid_since is greater than valid_until' as error, 'dcu_customer_leaser' as entity_name, cl.customer_leaser_id as entity_id, CAST(cl.valid_since AS varchar) as value1, CAST(cl.valid_until AS varchar) as value2
FROM dcu_customer_leaser cl
WHERE cl.valid_since > cl.valid_until

UNION ALL

SELECT 'dcu_customer_relation valid_since is greater than valid_until' as error, 'dcu_customer_relation' as entity_name, cr.customer_relation_id as entity_id, CAST(cr.valid_since AS varchar) as value1, CAST(cr.valid_until AS varchar) as value2
FROM dcu_customer_relation cr
WHERE cr.valid_since > cr.valid_until;