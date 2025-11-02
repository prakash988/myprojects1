package com.bcpraha.prj.psafs.bl.facade.admin.customerorigin;

import java.util.Iterator;

import javax.validation.ConstraintViolationException;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.exception.BCxValidationException;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCustomerOriginFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Customer Origin Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30/04/2021 21:28
 */
public class BCsCustomerOriginFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiCustomerOriginExpectedExceptions readOnlyExpectedExceptions = new BCcCustomerOriginExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcCustomerOriginTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCustomerOriginId(20310L),
				"newOrigin",
				"999",
				"136",
				false,
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
				BCsFacadeTestUtils.createMarketId(2L),
				"Modified",
				"129",
				"136",
				true,  // can't be modified because the given customerOriginId is referenced by some customers
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
				14,   // determined by the market of the customer - German (2)
				new BCcCustomerOriginExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null)
		));
		// [1]
		parameterBag.add(new BCcCustomerOriginTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				BCsFacadeTestUtils.createCustomerOriginId(20302L),
				"test origin",
				"1001",
				null,
				true,
				null,
				BCsFacadeTestUtils.createMarketId(2L),
				"Kontakaufnahme durch Kunde",  // scenario with unmodified customerOriginEO fields
				"3",
				null,
				true,
				BCnCustomerCareType.DEALER,
				14,
				readOnlyExpectedExceptions
		));
		// [2]
		parameterBag.add(new BCcCustomerOriginTestParameter(
				BCsTestUserHelper.BINNER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerOriginId(20308L),
				"1018",
				"1018",
				null,
				false,
				BCnCustomerCareType.DEALER,
				BCsFacadeTestUtils.createMarketId(3L),
				"2",
				"5",
				"4",
				true,
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
				14,
				readOnlyExpectedExceptions
		));
		// [3]
		parameterBag.add(new BCcCustomerOriginTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				BCsFacadeTestUtils.createCustomerOriginId(20203L),
				null,  // arbitrary values because the given user has readOnly permissions
				null,
				null,
				true,
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
				BCsFacadeTestUtils.createMarketId(1L),
				null,
				null,
				null,
				true,
				BCnCustomerCareType.DEALER,
				14,
				readOnlyExpectedExceptions
		));
		// [4]
		parameterBag.add(new BCcCustomerOriginTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCustomerOriginId(20202L),
				"121",
				"1337",
				"007",
				false,
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
				BCsFacadeTestUtils.createMarketId(2L),
				"Transport",
				"108",
				null,
				true,
				BCnCustomerCareType.DEALER,
				14,
				new BCcCustomerOriginExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null)
		));
		// [5]
		parameterBag.add(new BCcCustomerOriginTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCustomerOriginId(20201L),
				"Urlaubtage",
				"11",  // duplicate
				null,
				true,
				BCnCustomerCareType.DEALER,
				BCsFacadeTestUtils.createMarketId(2L),
				"Reinigung",  // duplicate
				"250",
				"222",
				false,
				null,
				14,
				new BCcCustomerOriginExpectedExceptions(
						null,
						null,
						null,
						BCxValidationException.class,
						ConstraintViolationException.class,  // customerCareType can't be null
						null,
						null)
		));
		// [6]
		parameterBag.add(new BCcCustomerOriginTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCustomerOriginId(40111L),
				"Web-site",
				"132",
				"4445",
				true,
				BCnCustomerCareType.DEALER,
				BCsFacadeTestUtils.createMarketId(5L),
				"",
				"",
				"446",
				false,
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
				14,
				new BCcCustomerOriginExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,  // customerOrigin belongs to customerOriginGroup 401 (market 4)
						IllegalArgumentException.class,
						null,
						null,
						null)
		));
		// [7]
		parameterBag.add(new BCcCustomerOriginTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createCustomerOriginId(20101L),
				"NewOrigin-Name",
				"666",
				"",
				true,
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
				BCsFacadeTestUtils.createMarketId(2L),
				"changed origin name",
				"321",
				"333",
				false,
				BCnCustomerCareType.DEALER,
				14,
				new BCcCustomerOriginExpectedExceptions(
						null,
						null,
						null,
						null,
						BCxInvalidDataException.class,  // active field can't be modified - because customerOriginEO is referenced...
						AccessDeniedException.class,  // access is denied because of the customerOriginEO being referenced by some customers
						null)
		));

		// [8]
		parameterBag.add(new BCcCustomerOriginTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				BCsFacadeTestUtils.createCustomerOriginId(20101L),
				"NewOrigin-Name",
				"666",
				"",
				true,
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
				BCsFacadeTestUtils.createMarketId(2L),
				"changed origin name",
				"321",
				"333",
				false,
				BCnCustomerCareType.DEALER,
				14,
				new BCcCustomerOriginExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [9]
		parameterBag.add(new BCcCustomerOriginTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				BCsFacadeTestUtils.createCustomerOriginId(20101L),
				"NewOrigin-Name",
				"666",
				"",
				true,
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
				BCsFacadeTestUtils.createMarketId(2L),
				"changed origin name",
				"321",
				"333",
				false,
				BCnCustomerCareType.DEALER,
				14,
				new BCcCustomerOriginExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));


		return parameterBag.getData();
	}
}
