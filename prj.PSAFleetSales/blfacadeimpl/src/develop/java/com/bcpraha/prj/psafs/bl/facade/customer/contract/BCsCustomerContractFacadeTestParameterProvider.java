package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCustomerContractFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: The customer contract facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Apr 3, 2015 3:00:45 PM
 */
public class BCsCustomerContractFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 * @throws Exception exception
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() throws Exception {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiCustomerContractExpectedExceptions noExpectedExceptions = new BCcCustomerContractExpectedExceptions(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				null,
				null);

		BCcFilterBinaryCondition<BCnCustomerContractState> customerContractCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CONTRACT_STATE,
				BCnComparisonOperator.EQUALS,
				BCnCustomerContractState.CURRENTLY_APPLIED);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				BCnUserRole.KEY_ACCOUNT_MANAGER,
				null,
				customerContractCondition,
				1,
				BCsFacadeTestUtils.createCustomerContractId(1L),
				BCsFacadeTestUtils.createCustomerContractPeriodId(101L),
				BCsFacadeTestUtils.createCustomerId(1L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2017-07-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2017-09-30"),
				BCsFacadeTestUtils.createCustomerContractTypeId(38L),
				BCnCustomerContractState.BACK_OFFICE_PROCESSING,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
						null,
						null,
						null,
						null,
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
						AccessDeniedException.class)));

		// KAM

		// [1]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				BCnUserRole.KEY_ACCOUNT_MANAGER,
				BCsFacadeTestUtils.createUserId(2L),
				customerContractCondition,
				1,
				null,
				null,
				BCsFacadeTestUtils.createCustomerId(1L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-11-30"),
				BCsFacadeTestUtils.createCustomerContractTypeId(3L),
				BCnCustomerContractState.RECOMMENDED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				noExpectedExceptions));

		// [2]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				BCnUserRole.KEY_ACCOUNT_MANAGER,
				BCsFacadeTestUtils.createUserId(2L),
				customerContractCondition,
				1,
				BCsFacadeTestUtils.createCustomerContractId(1001L),
				BCsFacadeTestUtils.createCustomerContractPeriodId(100101L),
				BCsFacadeTestUtils.createCustomerId(1001L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-10-31"),
				BCsFacadeTestUtils.createCustomerContractTypeId(101L),
				BCnCustomerContractState.APPLIED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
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
						AccessDeniedException.class)));

		// BACK OFFICE

		// [3]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				BCnUserRole.B2B_SMALL_FLEET,
				null,
				customerContractCondition,
				1,
				null,
				null,
				BCsFacadeTestUtils.createCustomerId(2L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-06-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-10-31"),
				BCsFacadeTestUtils.createCustomerContractTypeId(3L),
				BCnCustomerContractState.SENT_TO_CUSTOMER,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				noExpectedExceptions));

		// [4]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				BCnUserRole.KEY_ACCOUNT_MANAGER,
				null,
				customerContractCondition,
				1,
				BCsFacadeTestUtils.createCustomerContractId(1001L),
				BCsFacadeTestUtils.createCustomerContractPeriodId(100101L),
				BCsFacadeTestUtils.createCustomerId(1001L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-10-31"),
				BCsFacadeTestUtils.createCustomerContractTypeId(101L),
				BCnCustomerContractState.APPLIED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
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
						AccessDeniedException.class)));

		// HEAD OF KAM

		// [5]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				BCnUserRole.KEY_ACCOUNT_MANAGER,
				null,
				customerContractCondition,
				1,
				null,
				null,
				BCsFacadeTestUtils.createCustomerId(2L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-06-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-10-31"),
				BCsFacadeTestUtils.createCustomerContractTypeId(3L),
				BCnCustomerContractState.RECOMMENDED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				noExpectedExceptions));

		// [6]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.MANNS_CITROEN,
				BCnUserRole.KEY_ACCOUNT_MANAGER,
				null,
				customerContractCondition,
				1,
				BCsFacadeTestUtils.createCustomerContractId(1001L),
				BCsFacadeTestUtils.createCustomerContractPeriodId(100101L),
				BCsFacadeTestUtils.createCustomerId(1001L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-10-31"),
				BCsFacadeTestUtils.createCustomerContractTypeId(101L),
				BCnCustomerContractState.APPLIED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// HEAD OF B2B

		// [7]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				BCnUserRole.B2B_SMALL_FLEET,
				BCsFacadeTestUtils.createUserId(11L),
				customerContractCondition,
				1,
				null,
				null,
				BCsFacadeTestUtils.createCustomerId(2L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-11-30"),
				BCsFacadeTestUtils.createCustomerContractTypeId(3L),
				BCnCustomerContractState.RELEASED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null)));

		// [8]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				BCnUserRole.B2B_SMALL_FLEET,
				BCsFacadeTestUtils.createUserId(11L),
				customerContractCondition,
				1,
				null,
				null,
				BCsFacadeTestUtils.createCustomerId(1L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-11-30"),
				BCsFacadeTestUtils.createCustomerContractTypeId(3L),
				BCnCustomerContractState.RELEASED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null)));

		// B2B

		// [9]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				BCnUserRole.B2B_SMALL_FLEET,
				BCsFacadeTestUtils.createUserId(11L),
				customerContractCondition,
				1,
				null,
				null,
				BCsFacadeTestUtils.createCustomerId(2L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-11-30"),
				BCsFacadeTestUtils.createCustomerContractTypeId(3L),
				BCnCustomerContractState.RECOMMENDED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null)));

		// [10]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				BCnUserRole.B2B_SMALL_FLEET,
				BCsFacadeTestUtils.createUserId(11L),
				customerContractCondition,
				1,
				null,
				null,
				BCsFacadeTestUtils.createCustomerId(1L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-11-30"),
				BCsFacadeTestUtils.createCustomerContractTypeId(3L),
				BCnCustomerContractState.RECOMMENDED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null)));

		// [11]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				BCnUserRole.KEY_ACCOUNT_MANAGER,
				null,
				customerContractCondition,
				1,
				BCsFacadeTestUtils.createCustomerContractId(1001L),
				BCsFacadeTestUtils.createCustomerContractPeriodId(100101L),
				BCsFacadeTestUtils.createCustomerId(1001L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-10-31"),
				BCsFacadeTestUtils.createCustomerContractTypeId(101L),
				BCnCustomerContractState.APPLIED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// DEALER

		// [12]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.SCHWARZ_PEUGEOT,
				null,
				null,
				customerContractCondition,
				1,
				null,
				null,
				BCsFacadeTestUtils.createCustomerId(1L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2017-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2017-10-31"),
				BCsFacadeTestUtils.createCustomerContractTypeId(38L),
				BCnCustomerContractState.APPLIED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
						? new BCcCustomerContractExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null)
						: new BCcCustomerContractExpectedExceptions(AccessDeniedException.class)));

		// [13]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				null,
				null,
				customerContractCondition,
				1,
				BCsFacadeTestUtils.createCustomerContractId(1001L),
				BCsFacadeTestUtils.createCustomerContractPeriodId(100101L),
				BCsFacadeTestUtils.createCustomerId(1001L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-10-31"),
				BCsFacadeTestUtils.createCustomerContractTypeId(101L),
				BCnCustomerContractState.APPLIED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
						? new BCcCustomerContractExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
						: new BCcCustomerContractExpectedExceptions(AccessDeniedException.class)));

		// [14]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.BERGMANN_PEUGEOT,
				null,
				null,
				customerContractCondition,
				0,
				BCsFacadeTestUtils.createCustomerContractId(1L),
				BCsFacadeTestUtils.createCustomerContractPeriodId(101L),
				BCsFacadeTestUtils.createCustomerId(1L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-10-31"),
				BCsFacadeTestUtils.createCustomerContractTypeId(1L),
				BCnCustomerContractState.APPLIED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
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
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [15]
		parameterBag.add(new BCcCustomerContractTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT,
				null,
				null,
				customerContractCondition,
				0,
				BCsFacadeTestUtils.createCustomerContractId(1L),
				BCsFacadeTestUtils.createCustomerContractPeriodId(101L),
				BCsFacadeTestUtils.createCustomerId(1L),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-08-01"),
				BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-10-31"),
				BCsFacadeTestUtils.createCustomerContractTypeId(1L),
				BCnCustomerContractState.APPLIED,
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				new BCcCustomerContractExpectedExceptions(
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
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		return parameterBag.getData();
	}
}
