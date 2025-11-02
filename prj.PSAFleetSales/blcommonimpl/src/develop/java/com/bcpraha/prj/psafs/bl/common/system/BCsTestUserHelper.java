package com.bcpraha.prj.psafs.bl.common.system;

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
 * @date 6.2.2013 23:25:53
 * @version $Rev$
 */
public final class BCsTestUserHelper {

	public static final BCiUserTestParameter SUPERVISOR_PEUGEOT = new BCcUserTestParameter(
			"supervisor",
			"1",
			BCnUserRole.SUPERVISOR,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter SUPERVISOR_CITROEN = new BCcUserTestParameter(
			"supervisor",
			"1",
			BCnUserRole.SUPERVISOR,
			BCnMandant.CITROEN);

	public static final BCiUserTestParameter SUPERVISOR_DS = new BCcUserTestParameter(
			"supervisor",
			"1",
			BCnUserRole.SUPERVISOR,
			BCnMandant.DS);

	public static final BCiUserTestParameter TEKEDERELI_PEUGEOT = new BCcUserTestParameter(
			"tekedereli",
			"1",
			BCnUserRole.MANAGEMENT,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter TEKEDERELI_CITROEN = new BCcUserTestParameter(
			"tekedereli",
			"1",
			BCnUserRole.MANAGEMENT,
			BCnMandant.CITROEN);

	public static final BCiUserTestParameter ASSMANN_PEUGEOT = new BCcUserTestParameter(
			"assmann",
			"1",
			BCnUserRole.BACK_OFFICE,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter ASSMANN_CITROEN = new BCcUserTestParameter(
			"assmann",
			"1",
			BCnUserRole.BACK_OFFICE,
			BCnMandant.CITROEN);

	public static final BCiUserTestParameter BINNER_PEUGEOT = new BCcUserTestParameter(
			"binner",
			"1",
			BCnUserRole.BACK_OFFICE,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter MANNS_PEUGEOT = new BCcUserTestParameter(
			"manns",
			"1",
			BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter MANNS_CITROEN = new BCcUserTestParameter(
			"manns",
			"1",
			BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER,
			BCnMandant.CITROEN);

	// SalesArea: 22 (id:101)
	public static final BCiUserTestParameter KING_PEUGEOT = new BCcUserTestParameter(
			"tking",
			"1",
			BCnUserRole.KEY_ACCOUNT_MANAGER,
			BCnMandant.PEUGEOT);

	// SalesArea: 22 (id:1)
	public static final BCiUserTestParameter KING_CITROEN = new BCcUserTestParameter(
			"tking",
			"1",
			BCnUserRole.KEY_ACCOUNT_MANAGER,
			BCnMandant.CITROEN);

	// SalesArea: 34 (id:103)
	public static final BCiUserTestParameter TASSNER_PEUGEOT = new BCcUserTestParameter(
			"tassner",
			"1",
			BCnUserRole.KEY_ACCOUNT_MANAGER,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter TASSNER_CITROEN = new BCcUserTestParameter(
			"tassner",
			"1",
			BCnUserRole.KEY_ACCOUNT_MANAGER,
			BCnMandant.CITROEN);

	// SalesArea: 24 (id:102)
	public static final BCiUserTestParameter MEYER_PEUGEOT = new BCcUserTestParameter(
			"cmeyer",
			"1",
			BCnUserRole.KEY_ACCOUNT_MANAGER,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter KNOBLOCH_CITROEN = new BCcUserTestParameter(
			"knobloch",
			"1",
			BCnUserRole.KEY_ACCOUNT_MANAGER,
			BCnMandant.CITROEN);

	public static final BCiUserTestParameter PFEIFFER_PEUGEOT = new BCcUserTestParameter(
			"pfeiffer",
			"1",
			BCnUserRole.KEY_ACCOUNT_MANAGER,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter RIEBER_PEUGEOT = new BCcUserTestParameter(
			"jrieber",
			"1",
			BCnUserRole.HEAD_OF_B2B_SMALL_FLEET,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter RIEBER_CITROEN = new BCcUserTestParameter(
			"jrieber",
			"1",
			BCnUserRole.HEAD_OF_B2B_SMALL_FLEET,
			BCnMandant.CITROEN);

	// SalesArea: 34 (id:103)
	public static final BCiUserTestParameter ZIMMER_PEUGEOT = new BCcUserTestParameter(
			"zimmer",
			"1",
			BCnUserRole.B2B_SMALL_FLEET,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter ZIMMER_CITROEN = new BCcUserTestParameter(
			"zimmer",
			"1",
			BCnUserRole.B2B_SMALL_FLEET,
			BCnMandant.CITROEN);

	public static final BCiUserTestParameter SCHIEWALD_CITROEN = new BCcUserTestParameter(
			"schiewald",
			"1",
			BCnUserRole.HEAD_OF_MANDANT_DEALERS,
			BCnMandant.CITROEN);

	// Dealer: Löwen-Automobile Waldeck-Frankenberg GmbH & Co. KG (id:1002)
	public static final BCiUserTestParameter SCHMIT_PEUGEOT = new BCcUserTestParameter(
			"schmit",
			"1",
			BCnUserRole.SALES_MANAGER,
			BCnMandant.PEUGEOT);

	// Dealer: Autohaus Pflanz GmbH (id:1001)
	public static final BCiUserTestParameter SCHWARZ_PEUGEOT = new BCcUserTestParameter(
			"schwarz",
			"1",
			BCnUserRole.SALES_MANAGER,
			BCnMandant.PEUGEOT);

	// Dealer: Autohaus Wolf GmbH (id:1003)
	public static final BCiUserTestParameter WOLF_PEUGEOT = new BCcUserTestParameter("wolf", "1", BCnUserRole.SALESMAN, BCnMandant.PEUGEOT);

	// Dealer: CITROEN Commerce GmbH (id:1)
	public static final BCiUserTestParameter KOPAL_CITROEN = new BCcUserTestParameter("kopal", "1", BCnUserRole.SALESMAN, BCnMandant.CITROEN);

	// Customer: 102437
	public static final BCiUserTestParameter BERGMANN_PEUGEOT = new BCcUserTestParameter(
			"111111_BERGMANN",
			"1",
			BCnUserRole.MAIN_CUSTOMER_USER,
			BCnMandant.PEUGEOT);

	public static final BCiUserTestParameter WERNER_PEUGEOT = new BCcUserTestParameter(
			"111111_WERNER",
			"2",
			BCnUserRole.CUSTOMER_USER,
			BCnMandant.PEUGEOT);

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
