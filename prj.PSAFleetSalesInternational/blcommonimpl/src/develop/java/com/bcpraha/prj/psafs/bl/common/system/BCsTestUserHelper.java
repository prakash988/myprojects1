package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;

/**
 * <p>
 * Title: {@link BCsTestUserHelper}
 * </p>
 * <p>
 * Description: Test user helper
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
 * @date 6.2.2013 23:25:53
 */
public final class BCsTestUserHelper {

	public static final BCiUserTestParameter SUPERVISOR_INTERNATIONAL = new BCcUserTestParameter(
			"supervisor",
			BCnUserRole.SUPERVISOR,
			null,
			BCsCommonConsts.INTERNATIONAL_MARKET_CODE);

	public static final BCiUserTestParameter SUPERVISOR_GERMANY = new BCcUserTestParameter(
			"supervisor",
			BCnUserRole.SUPERVISOR,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter SUPERVISOR_BELGIUM = new BCcUserTestParameter(
			"supervisor",
			BCnUserRole.SUPERVISOR,
			null,
			BCsCommonConsts.BELGIUM_MARKET_CODE);

	public static final BCiUserTestParameter SUPERVISOR_FA_INTERNATIONAL = new BCcUserTestParameter(
			"neumann",
			BCnUserRole.SUPERVISOR_FA,
			null,
			BCsCommonConsts.INTERNATIONAL_MARKET_CODE);

	public static final BCiUserTestParameter SUPERVISOR_FA_GERMANY = new BCcUserTestParameter(
			"neumann",
			BCnUserRole.SUPERVISOR_FA,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter SUPERVISOR_FA_BELGIUM = new BCcUserTestParameter(
			"neumann",
			BCnUserRole.SUPERVISOR_FA,
			null,
			BCsCommonConsts.BELGIUM_MARKET_CODE);

	public static final BCiUserTestParameter SUPERVISOR_CONFIDENTIAL_INTERNATIONAL = new BCcUserTestParameter(
			"meyer",
			BCnUserRole.SUPERVISOR_CONFIDENTIAL,
			null,
			BCsCommonConsts.INTERNATIONAL_MARKET_CODE);

	public static final BCiUserTestParameter SUPERVISOR_CONFIDENTIAL_GERMANY = new BCcUserTestParameter(
			"meyer",
			BCnUserRole.SUPERVISOR_CONFIDENTIAL,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter SUPERVISOR_CONFIDENTIAL_BELGIUM = new BCcUserTestParameter(
			"meyer",
			BCnUserRole.SUPERVISOR_CONFIDENTIAL,
			null,
			BCsCommonConsts.BELGIUM_MARKET_CODE);

	public static final BCiUserTestParameter ASSMANN_PEUGEOT = new BCcUserTestParameter(
			"assmann",
			BCnUserRole.NATIONAL_BACK_OFFICE,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter ASSMANN_CITROEN = new BCcUserTestParameter(
			"assmann",
			BCnUserRole.NATIONAL_BACK_OFFICE,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter BINNER_PEUGEOT = new BCcUserTestParameter(
			"binner",
			BCnUserRole.NATIONAL_BACK_OFFICE,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter MANNS_PEUGEOT = new BCcUserTestParameter(
			"manns",
			BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter MANNS_CITROEN = new BCcUserTestParameter(
			"manns",
			BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	// SalesArea: 22 (id:101)
	public static final BCiUserTestParameter KING_PEUGEOT = new BCcUserTestParameter(
			"tking",
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	// SalesArea: 22 (id:1)
	public static final BCiUserTestParameter KING_CITROEN = new BCcUserTestParameter(
			"tking",
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	// SalesArea: 34 (id:103)
	public static final BCiUserTestParameter TASSNER_PEUGEOT = new BCcUserTestParameter(
			"tassner",
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter TASSNER_CITROEN = new BCcUserTestParameter(
			"tassner",
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	// SalesArea: 24 (id:102)
	public static final BCiUserTestParameter MEYER_PEUGEOT = new BCcUserTestParameter(
			"cmeyer",
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter KNOBLOCH_CITROEN = new BCcUserTestParameter(
			"knobloch",
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter PFEIFFER_PEUGEOT = new BCcUserTestParameter(
			"pfeiffer",
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter BENNET_PEUGEOT = new BCcUserTestParameter(
			"bennett",
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			null,
			BCsCommonConsts.BELGIUM_MARKET_CODE);

	public static final BCiUserTestParameter RIEBER_PEUGEOT = new BCcUserTestParameter(
			"jrieber",
			BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter RIEBER_CITROEN = new BCcUserTestParameter(
			"jrieber",
			BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	// SalesArea: 34 (id:103)
	public static final BCiUserTestParameter ZIMMER_PEUGEOT = new BCcUserTestParameter(
			"zimmer",
			BCnUserRole.NATIONAL_ZONE_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter ZIMMER_CITROEN = new BCcUserTestParameter(
			"zimmer",
			BCnUserRole.NATIONAL_ZONE_MANAGER,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter TAUBE_PEUGEOT = new BCcUserTestParameter(
			"taube",
			BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER,
			BCnMandant.PEUGEOT,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter CARL_PEUGEOT = new BCcUserTestParameter(
			"carl",
			BCnUserRole.NATIONAL_F2M_LEASER,
			BCnMandant.PEUGEOT,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter BURNS_PEUGEOT = new BCcUserTestParameter(
			"burns",
			BCnUserRole.NATIONAL_F2M_LEASER,
			null,
			BCsCommonConsts.BELGIUM_MARKET_CODE);

	public static final BCiUserTestParameter ROBINSON_PEUGEOT = new BCcUserTestParameter(
			"robinson",
			BCnUserRole.NATIONAL_B2B_DIRECTOR,
			null,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	public static final BCiUserTestParameter HAMILTON_PEUGEOT = new BCcUserTestParameter(
			"hamilton",
			BCnUserRole.NATIONAL_B2B_DIRECTOR,
			null,
			BCsCommonConsts.BELGIUM_MARKET_CODE);

	// Dealer: Löwen-Automobile Waldeck-Frankenberg GmbH & Co. KG (id:1002)
	public static final BCiUserTestParameter SCHMIT_PEUGEOT = new BCcUserTestParameter(
			"schmit",
			BCnUserRole.DEALER,
			BCnMandant.PEUGEOT,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	// Dealer: Autohaus Pflanz GmbH (id:1001)
	public static final BCiUserTestParameter SCHWARZ_PEUGEOT = new BCcUserTestParameter(
			"schwarz",
			BCnUserRole.DEALER,
			BCnMandant.PEUGEOT,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	// Dealer: Autohaus Wolf GmbH (id:1003)
	public static final BCiUserTestParameter WOLF_PEUGEOT = new BCcUserTestParameter(
			"wolf",
			BCnUserRole.DEALER,
			BCnMandant.PEUGEOT,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	// Dealer: CITROEN Commerce GmbH (id:1)
	public static final BCiUserTestParameter KOPAL_CITROEN = new BCcUserTestParameter(
			"kopal",
			BCnUserRole.DEALER,
			BCnMandant.CITROEN,
			BCsCommonConsts.GERMANY_MARKET_CODE);

	/* HPTASK roman.kunovsky 27.08.2022 10:51 National user role can't access the international market. Remove/Correct? */
	public static final BCiUserTestParameter BECKER_INTERNATIONAL = new BCcUserTestParameter(
			"BECKER",
			BCnUserRole.NATIONAL_POA,
			null,
			BCsCommonConsts.INTERNATIONAL_MARKET_CODE);

	public static final BCiUserTestParameter ELLIS_PEUGEOT = new BCcUserTestParameter(
			"ellis",
			BCnUserRole.INTERNATIONAL_BRAND_LEADER,
			null,
			BCsCommonConsts.INTERNATIONAL_MARKET_CODE);

	public static final BCiUserTestParameter BRADLEY_PEUGEOT = new BCcUserTestParameter(
			"bradley",
			BCnUserRole.INTERNATIONAL_LCV_DIRECTOR,
			null,
			BCsCommonConsts.INTERNATIONAL_MARKET_CODE);

	public static final BCiUserTestParameter FRASER_PEUGEOT = new BCcUserTestParameter(
			"fraser",
			BCnUserRole.INTERNATIONAL_F2M_LEASER,
			null,
			BCsCommonConsts.INTERNATIONAL_MARKET_CODE);

	// public static final BCiUserTestParameter KOPPELMANN_PEUGEOT = new BCcUserTestParameter(
	// "koppelmann",
	// "1",
	// BCnUserRole.SALES_MANAGER,
	// BCnMandant.PEUGEOT);
	//
	// public static final BCiUserTestParameter TISCHLER_PEUGEOT = new BCcUserTestParameter(
	// "tischler",
	// "1",
	// BCnUserRole.SALESMAN,
	// BCnMandant.PEUGEOT);
	//
	// public static final BCiUserTestParameter NIEDERDREAING_PEUGEOT = new BCcUserTestParameter(
	// "niederdreaing",
	// "1",
	// BCnUserRole.MANAGING_CLERK,
	// BCnMandant.PEUGEOT);

	/**
	 * Constructs {@link BCsTestUserHelper}
	 */
	private BCsTestUserHelper() {
		super();
	}

}
