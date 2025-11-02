package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCustomerFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Provides data for testing of the customer facade in just the right format
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 28. 11. 2013 19:26:22
 */
public final class BCsCustomerFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsCustomerFacadeTestParameterProvider}
	 */
	private BCsCustomerFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcFilterBinaryCondition<String> criteria = BCsFilterUtils.createCondition(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITY,
				BCnComparisonOperator.STARTS_WITH,
				"P");

		BCiExpectedExceptions noExpectedExceptions = new BCcExpectedExceptions(null);
		BCiExpectedExceptions accessDeniedExpectedExceptions = new BCcExpectedExceptions(AccessDeniedException.class);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(2L),
				null,
				null,
				criteria,
				5,
				BCsFacadeTestUtils.createDealerId(1001L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null)),
				new BCcCustomerPersonTestParameter(null, null, 1, false, noExpectedExceptions), new BCcCustomerDocumentTestParameter(
				null,
				null,
				0,
				noExpectedExceptions)));

		// [1]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1001L) },
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1003L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(11L), BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
						BCnComparisonOperator.EQUALS,
						"Herr"), 2, true, noExpectedExceptions), new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// [2]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1001L) },
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1003L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(12L), BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
						BCnComparisonOperator.EQUALS,
						"Herr"), 2, true, noExpectedExceptions), new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// [3]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(3L),
				null,
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1007L),
				false,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(301L), BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
						BCnComparisonOperator.EQUALS,
						"Herr"), 1, false, noExpectedExceptions), new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// [4]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(4L),
				null,
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1007L),
				false,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null)),
				new BCcCustomerPersonTestParameter(null, BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
						BCnComparisonOperator.EQUALS,
						"Herr"), 1, false, noExpectedExceptions), new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// [5]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1L) },
				null,
				criteria,
				1,
				BCsFacadeTestUtils.createDealerId(1L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null)),
				new BCcCustomerPersonTestParameter(null, null, 1, false, noExpectedExceptions), new BCcCustomerDocumentTestParameter(
				null,
				null,
				0,
				noExpectedExceptions)));

		// KAM

		// [6]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.KING_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1001L) },
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1003L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(11L), BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
						BCnComparisonOperator.EQUALS,
						"Frau"), 0, true, noExpectedExceptions), new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// [7]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.KING_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1L) },
				null,
				criteria,
				1,
				BCsFacadeTestUtils.createDealerId(1L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(null, null, 1, false, noExpectedExceptions), new BCcCustomerDocumentTestParameter(
				null,
				null,
				0,
				noExpectedExceptions)));

		// MANAGEMENT

		// [8]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.TEKEDERELI_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1001L) },
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1003L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(11L), BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
						BCnComparisonOperator.EQUALS,
						"Frau"), 0, true, noExpectedExceptions), new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// [9]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.TEKEDERELI_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1L) },
				null,
				criteria,
				1,
				BCsFacadeTestUtils.createDealerId(1L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(null, null, 1, false, noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(
						null,
						null,
						0,
						noExpectedExceptions)));

		// BACK OFFICE

		// [10]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1001L) },
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1003L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CITY,
								BCnComparisonOperator.EQUALS,
								"Kronberg"), 2, true, noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// [11]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1L) },
				null,
				criteria,
				1,
				BCsFacadeTestUtils.createDealerId(1L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CITY,
								BCnComparisonOperator.EQUALS,
								"DonkersBonkers"), 0, true,
						new BCcExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// HEAD OF KAM

		// [12]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1001L) },
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1003L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(null, null, 2, true, noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(
						null,
						null,
						0,
						noExpectedExceptions)));

		// [13]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.MANNS_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1L) },
				null,
				criteria,
				1,
				BCsFacadeTestUtils.createDealerId(1L),
				true,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.EMAIL,
								BCnComparisonOperator.EQUALS,
								"xyzž"), 0, true,
						new BCcExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// HEAD OF MANDANT DEALERS

		// [14]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.SCHIEWALD_CITROEN,
				new BCcCustomerTestParameter(
						BCsFacadeTestUtils.createCustomerId(1001L),
						new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1L) },
						null,
						criteria,
						0, // She is not a dealer person
						BCsFacadeTestUtils.createDealerId(1L),
						true,
						new BCcCustomerExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(null, null, 1, false, accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, accessDeniedExpectedExceptions)));

		// HEAD OF B2B

		// [15]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1001L) },
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1003L),
				false,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Herr"), 2, true, noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// [16]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(2L),
				null,
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1003L),
				false,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Herr"), 1, true, noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// B2B

		// [17]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1001L) },
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1003L),
				false,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Herr"), 2, true, noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// [18]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(2L),
				null,
				null,
				null,
				5,
				BCsFacadeTestUtils.createDealerId(1003L),
				false,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Herr"), 1, true, noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// [19]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1L) },
				null,
				criteria,
				1,
				BCsFacadeTestUtils.createDealerId(1L),
				false,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(null, null, 1, false, noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions)));

		// SALES MANAGER

		// [20]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.SCHWARZ_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				null,
				null,
				null,
				3,
				BCsFacadeTestUtils.createDealerId(1001L),
				false,
				BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
						? new BCcCustomerExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
						BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)
						: new BCcCustomerExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(null, null, 2, false,
						BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
								? new BCcExpectedExceptions(
								null,
								AccessDeniedException.class,
								null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null)
								: accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0,
						BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
								? new BCcExpectedExceptions(
								null,
								AccessDeniedException.class,
								null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null)
								: accessDeniedExpectedExceptions)));

		// [21]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.SCHMIT_PEUGEOT,
				new BCcCustomerTestParameter(
						BCsFacadeTestUtils.createCustomerId(2L),
						null,
						null,
						null,
						2,
						BCsFacadeTestUtils.createDealerId(1002L),
						false,
						BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
								? new BCcCustomerExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class)
								: new BCcCustomerExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(null, null, 1, false, accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, accessDeniedExpectedExceptions)));

		// SALESMAN

		// [22]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				new BCcCustomerTestParameter(
						BCsFacadeTestUtils.createCustomerId(3L),
						null,
						null,
						null,
						3,
						BCsFacadeTestUtils.createDealerId(1003L),
						false,
						BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
								? new BCcCustomerExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class)
								: new BCcCustomerExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(null, null, 1, false, accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, accessDeniedExpectedExceptions)));

		// [23]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				new BCcDataId[] { BCsFacadeTestUtils.createCustomerId(1L) },
				null,
				criteria,
				1,
				BCsFacadeTestUtils.createDealerId(1L),
				false,
				BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
						? new BCcCustomerExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
						BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)
						: new BCcCustomerExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(null, null, 1, false,
						BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
								? new BCcExpectedExceptions(
								null,
								AccessDeniedException.class,
								null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null)
								: accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0,
						BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
								? new BCcExpectedExceptions(
								null,
								AccessDeniedException.class,
								null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null,
								BCsCommonConsts.IS_DEALER_READONLY_ACCESS ? AccessDeniedException.class : null)
								: accessDeniedExpectedExceptions)));

		// CUSTOMER

		// [24]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.BERGMANN_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(3L),
				null,
				null,
				null,
				1,
				BCsFacadeTestUtils.createDealerId(1003L),
				false,
				new BCcCustomerExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, accessDeniedExpectedExceptions)));

		// [25]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(2L),
				null,
				null,
				null,
				1,
				BCsFacadeTestUtils.createDealerId(1002L),
				false,
				new BCcCustomerExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, accessDeniedExpectedExceptions)));

		return parameterBag.getData();
	}
}
