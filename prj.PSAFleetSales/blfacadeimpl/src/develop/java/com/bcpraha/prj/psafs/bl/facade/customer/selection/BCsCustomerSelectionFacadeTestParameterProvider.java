package com.bcpraha.prj.psafs.bl.facade.customer.selection;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCustomerSelectionFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: The customer selection facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date Apr 3, 2015 3:13:59 PM
 * @version $Rev$
 */
public class BCsCustomerSelectionFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 * 
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiCustomerSelectionExpectedExceptions noExpectedExceptions = new BCcCustomerSelectionExpectedExceptions(null);
		BCiCustomerSelectionExpectedExceptions accessDeniedExpectedExceptions = new BCcCustomerSelectionExpectedExceptions(
				AccessDeniedException.class);

		BCcFilterBinaryCondition<Integer> customerCountCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_COUNT,
				BCnComparisonOperator.GREATER_THAN_OR_EQUALS,
				0);

		BCcFilterBinaryCondition<String> customerNameCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_NAME,
				BCnComparisonOperator.CONTAINS,
				"Gmbh");

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcCustomerSelectionTestParameter(
						customerCountCondition,
						1,
						BCsFacadeTestUtils.createCustomerSelectionId(1L),
						3,
						2,
						noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
						customerNameCondition,
						3,
						"Novak",
						BCsFacadeTestUtils.createCustomerSelectionMemberId(11L),
						noExpectedExceptions)));

		// [1]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_CITROEN,
				new BCcCustomerSelectionTestParameter(
						customerCountCondition,
						1,
						BCsFacadeTestUtils.createCustomerSelectionId(1001L),
						1,
						0,
						noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
						customerNameCondition,
						1,
						null,
						BCsFacadeTestUtils.createCustomerSelectionMemberId(10011L),
						noExpectedExceptions)));

		// KAM

		// [2]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.KING_PEUGEOT, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1L),
				3,
				2,
				noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				3,
				"Novak",
				BCsFacadeTestUtils.createCustomerSelectionMemberId(11L),
				noExpectedExceptions)));

		// [3]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.KING_CITROEN, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1001L),
				1,
				0,
				noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				1,
				null,
				BCsFacadeTestUtils.createCustomerSelectionMemberId(10011L),
				noExpectedExceptions)));

		// MANAGEMENT

		// [4]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(
				BCsTestUserHelper.TEKEDERELI_PEUGEOT,
				new BCcCustomerSelectionTestParameter(
						customerCountCondition,
						1,
						BCsFacadeTestUtils.createCustomerSelectionId(1L),
						3,
						2,
						noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
						customerNameCondition,
						3,
						"Novak",
						BCsFacadeTestUtils.createCustomerSelectionMemberId(11L),
						noExpectedExceptions)));

		// [5]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(
				BCsTestUserHelper.TEKEDERELI_CITROEN,
				new BCcCustomerSelectionTestParameter(
						customerCountCondition,
						1,
						BCsFacadeTestUtils.createCustomerSelectionId(1001L),
						1,
						0,
						noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
						customerNameCondition,
						1,
						null,
						BCsFacadeTestUtils.createCustomerSelectionMemberId(10011L),
						noExpectedExceptions)));

		// BACK OFFICE

		// [6]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.ASSMANN_PEUGEOT, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1L),
				3,
				2,
				noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				3,
				"Novak",
				BCsFacadeTestUtils.createCustomerSelectionMemberId(11L),
				noExpectedExceptions)));

		// [7]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.ASSMANN_CITROEN, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1001L),
				1,
				0,
				noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				1,
				null,
				BCsFacadeTestUtils.createCustomerSelectionMemberId(10011L),
				noExpectedExceptions)));

		// HEAD OF KAM

		// [8]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.MANNS_PEUGEOT, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1L),
				3,
				2,
				noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				3,
				"Novak",
				BCsFacadeTestUtils.createCustomerSelectionMemberId(11L),
				noExpectedExceptions)));

		// [9]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.MANNS_CITROEN, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1001L),
				1,
				0,
				noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				1,
				null,
				BCsFacadeTestUtils.createCustomerSelectionMemberId(10011L),
				noExpectedExceptions)));

		// HEAD OF B2B

		// [10]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.RIEBER_PEUGEOT, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1L),
				3,
				2,
				noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				3,
				"Novak",
				BCsFacadeTestUtils.createCustomerSelectionMemberId(11L),
				noExpectedExceptions)));

		// [11]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.RIEBER_CITROEN, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1001L),
				1,
				0,
				noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				1,
				null,
				BCsFacadeTestUtils.createCustomerSelectionMemberId(10011L),
				noExpectedExceptions)));

		// B2B

		// [12]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.ZIMMER_PEUGEOT, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1L),
				3,
				2,
				noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				3,
				"Novak",
				BCsFacadeTestUtils.createCustomerSelectionMemberId(11L),
				noExpectedExceptions)));

		// [13]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.ZIMMER_CITROEN, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1001L),
				1,
				0,
				noExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				1,
				null,
				BCsFacadeTestUtils.createCustomerSelectionMemberId(10011L),
				noExpectedExceptions)));

		// DEALER

		// [14]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.WOLF_PEUGEOT, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1L),
				3,
				2,
				accessDeniedExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				3,
				"Novak",
				BCsFacadeTestUtils.createCustomerSelectionMemberId(11L),
				accessDeniedExpectedExceptions)));

		// [15]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.KOPAL_CITROEN, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1001L),
				1,
				0,
				accessDeniedExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				1,
				null,
				BCsFacadeTestUtils.createCustomerSelectionMemberId(10011L),
				accessDeniedExpectedExceptions)));

		// CUSTOMER

		// [16]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.BERGMANN_PEUGEOT, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1001L),
				1,
				0,
				accessDeniedExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				1,
				null,
				BCsFacadeTestUtils.createCustomerSelectionMemberId(10011L),
				accessDeniedExpectedExceptions)));

		// [17]
		parameterBag.add(new BCcCustomerSelectionFacadeTestParameter(BCsTestUserHelper.WERNER_PEUGEOT, new BCcCustomerSelectionTestParameter(
				customerCountCondition,
				1,
				BCsFacadeTestUtils.createCustomerSelectionId(1L),
				3,
				2,
				accessDeniedExpectedExceptions), new BCcCustomerSelectionMemberTestParameter(
				customerNameCondition,
				3,
				"Novak",
				BCsFacadeTestUtils.createCustomerSelectionMemberId(11L),
				accessDeniedExpectedExceptions)));

		return parameterBag.getData();
	}
}
