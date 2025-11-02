package com.bcpraha.prj.psafs.dal.dao.common;

import java.util.Set;

/**
 * <p>
 * Title: {@link BCsCommonDaoConsts}
 * </p>
 * <p>
 * Description: Common DAL constants
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 12.3.2013 19:02:37
 */
public final class BCsCommonDaoConsts {

	public static final String DEALER_STATUS_ACTIVE = "1";

	public static final String OTHER_REGION_CODE = "10";

	/* PEUGEOT */

	public static final String CUSTOMER_CONTRACT_TYPE_PEU_LEASING_COMPANIES_CODE = "3";

	public static final String CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_CODE = "BKML";

	public static final String CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_GENERAL_AGREEMENT_CODE = "8";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_GENERAL_AGREEMENT_TYPE_2_CODE = "14";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_GENERAL_AGREEMENT_TYPE_3_CODE = "19";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_GENERAL_AGREEMENT_TYPE_OTHER_CODE = "20";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_BK_TYPE_OTHER_CODE = "24";

	public static final String CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G_CODE = "38";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G1_CODE = "39";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G2_CODE = "40";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_SUPPLY_AGREEMENT_TYPE_G_CODE = "41";

	public static final String CUSTOMER_CONTRACT_TYPE_PEU_ASSOCIATION_CODE = "6";

	public static final String CUSTOMER_CONTRACT_TYPE_PEU_CAR_RENTAL_REGIONALLY_CODE = "5";

	public static final String CUSTOMER_CONTRACT_TYPE_PEU_EU_CONTRACT_CODE = "9";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_EU_CONTRACT_TYPE_2_CODE = "15";

	public static final String CUSTOMER_CONTRACT_TYPE_PEU_SPECIAL_PREMIUM_ASS_CODE = "SA";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_HANDICAPPED_PERSON_CODE = "BEHIN";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_SPECIAL_COMMERCIAL_CARS_PRODUCER_CODE = "ABH";
	public static final String CUSTOMER_CONTRACT_TYPE_PEU_SPECIAL_COMMERCIAL_CARS_PRODUCER_TYPE_2_CODE = "ABH2";

	public static final Set<String> IGNORED_PEU_CUSTOMER_CONTRACT_USAGE_TYPE_SET = Set.of("1", "2", "5");

	/* CITROEN */

	public static final String CUSTOMER_CONTRACT_TYPE_CIT_LEASING_COMPANIES_CODE = "114";

	public static final String CUSTOMER_CONTRACT_TYPE_CIT_CUSTOMER_GROUP_G1_CODE = "110";
	public static final String CUSTOMER_CONTRACT_TYPE_CIT_CUSTOMER_GROUP_G2_CODE = "111";

	public static final String CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G_CODE = "121";
	public static final String CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G1_CODE = "122";
	public static final String CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G2_CODE = "123";

	public static final String CUSTOMER_CONTRACT_TYPE_CIT_SPECIAL_CUSTOMER_GROUP_K_CODE = "137";

	public static final String CUSTOMER_CONTRACT_TYPE_CIT_SUPPLY_AGREEMENT_TYPE_G_CODE = "142";

	public static final Set<String> IGNORED_CIT_CUSTOMER_CONTRACT_USAGE_TYPE_SET = Set.of("1", "2", "3", "5");

	/* DS */
	public static final String CUSTOMER_CONTRACT_TYPE_DS_LEASING_COMPANIES_CODE = "214";

	public static final String CUSTOMER_CONTRACT_TYPE_DS_CUSTOMER_GROUP_G1_CODE = "210";
	public static final String CUSTOMER_CONTRACT_TYPE_DS_CUSTOMER_GROUP_G2_CODE = "211";

	public static final String CUSTOMER_CONTRACT_TYPE_DS_SPECIAL_CUSTOMER_GROUP_K_CODE = "237";

	public static final String CUSTOMER_CONTRACT_TYPE_DS_SUPPLY_AGREEMENT_TYPE_G_CODE = "242";

	public static final Set<String> IGNORED_DS_CUSTOMER_CONTRACT_USAGE_TYPE_SET = Set.of("1", "2", "3", "5");


	/* CAR MODEL ATTRIBUTES */

	public static final String PRIVATE_CAR_MODEL_UTILIZATION_CODE = "VP";
	public static final String BUSINESS_CAR_MODEL_UTILIZATION_CODE = "VU";

	/* COMMON */

	public static final String CUSTOMER_CLASSIFICATION_A_CODE = "A";

	public static final String SYSTEM_USER_LOGIN_NAME = "JOB";

	/**
	 * Constructs {@link BCsCommonDaoConsts}
	 */
	private BCsCommonDaoConsts() {
		super();
	}

}
