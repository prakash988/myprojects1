package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import java.math.BigDecimal;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelRemovalType;

/**
 * <p>
 * Title: {@link BCsProtocolDiscountFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: protocol discount facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:20 AM
 */
public final class BCsProtocolDiscountFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsProtocolDiscountFacadeTestParameterProvider}}
	 */
	public BCsProtocolDiscountFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcProtocolDiscountFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolDiscountTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						new BCcProtocolDiscountExpectedExceptions(null)),
				new BCcProtocolCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						BCsFacadeTestUtils.createProtocolCarModelId(1011L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCnProtocolCarModelRemovalType.DELETION,
						false,
						false,
						null,
						null,
						4,
						new BCcProtocolCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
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
								IllegalArgumentException.class,
								null,
								null,
								null)),
				new BCcProtocolCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						BCsFacadeTestUtils.createProtocolCarModelId(1011L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCsFacadeTestUtils.createCarModelOptionId(105012L),
						new BigDecimal(10),
						new BigDecimal(10),
						5,
						new BCcExpectedExceptions(null)),
				new BCcProtocolCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						BCsFacadeTestUtils.createProtocolCarModelId(1011L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						true,
						10,
						34,
						new BCcExpectedExceptions(null))));

		// [1]
		parameterBag.add(new BCcProtocolDiscountFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolDiscountTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						new BCcProtocolDiscountExpectedExceptions(null)),
				new BCcProtocolCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						BCsFacadeTestUtils.createProtocolCarModelId(1011L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCnProtocolCarModelRemovalType.DELETION,
						false,
						false,
						null,
						null,
						4,
						new BCcProtocolCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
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
								IllegalArgumentException.class,
								null,
								null,
								null)),
				new BCcProtocolCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						BCsFacadeTestUtils.createProtocolCarModelId(1011L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCsFacadeTestUtils.createCarModelOptionId(105012L),
						BigDecimal.TEN,
						BigDecimal.TEN,
						5,
						new BCcExpectedExceptions(null)),
				new BCcProtocolCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						BCsFacadeTestUtils.createProtocolCarModelId(1011L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						false,
						10,
						34,
						new BCcExpectedExceptions(null))));

		// [2]
		parameterBag.add(new BCcProtocolDiscountFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolDiscountTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						new BCcProtocolDiscountExpectedExceptions(null)),
				new BCcProtocolCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCnProtocolCarModelRemovalType.DELETION,
						false,
						false,
						null,
						null,
						4,
						new BCcProtocolCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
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
								null,
								IllegalArgumentException.class,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCsFacadeTestUtils.createCarModelOptionId(105012L),
						new BigDecimal(10),
						new BigDecimal(10),
						5,
						new BCcExpectedExceptions(null)),
				new BCcProtocolCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						true,
						10,
						34,
						new BCcExpectedExceptions(null))));

		// [3]
		parameterBag.add(new BCcProtocolDiscountFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolDiscountTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						new BCcProtocolDiscountExpectedExceptions(null)),
				new BCcProtocolCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCnProtocolCarModelRemovalType.DELETION,
						false,
						false,
						null,
						null,
						4,
						new BCcProtocolCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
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
								null,
								IllegalArgumentException.class,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCsFacadeTestUtils.createCarModelOptionId(105012L),
						BigDecimal.TEN,
						null,
						5,
						new BCcExpectedExceptions(null)),
				new BCcProtocolCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5012L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						false,
						10,
						34,
						new BCcExpectedExceptions(null))));

		// [4]
		parameterBag.add(new BCcProtocolDiscountFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolDiscountTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						new BCcProtocolDiscountExpectedExceptions(null)),
				new BCcProtocolCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCnProtocolCarModelRemovalType.DELETION,
						false,
						false,
						null,
						null,
						1,
						new BCcProtocolCarModelExpectedExceptions(null)),
				new BCcProtocolCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelOptionId(210012L),
						new BigDecimal(10),
						new BigDecimal(10),
						5,
						new BCcExpectedExceptions(null)),
				new BCcProtocolCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelVersionId(1L),
						true,
						10,
						1,
						new BCcExpectedExceptions(null))));

		// [5]
		parameterBag.add(new BCcProtocolDiscountFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolDiscountTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						new BCcProtocolDiscountExpectedExceptions(null)),
				new BCcProtocolCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCnProtocolCarModelRemovalType.DELETION,
						false,
						false,
						null,
						null,
						1,
						new BCcProtocolCarModelExpectedExceptions(
								null)),
				new BCcProtocolCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelOptionId(210012L),
						BigDecimal.TEN,
						BigDecimal.TEN,
						5,
						new BCcExpectedExceptions(null)),
				new BCcProtocolCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelVersionId(1L),
						false,
						10,
						1,
						new BCcExpectedExceptions(null))));

		// [6]
		parameterBag.add(new BCcProtocolDiscountFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolDiscountTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						new BCcProtocolDiscountExpectedExceptions(null)),
				new BCcProtocolCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCnProtocolCarModelRemovalType.DELETION,
						false,
						false,
						null,
						null,
						1,
						new BCcProtocolCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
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
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelOptionId(210012L),
						new BigDecimal(10),
						new BigDecimal(10),
						5,
						new BCcExpectedExceptions(null)),
				new BCcProtocolCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelVersionId(1L),
						true,
						10,
						0,
						new BCcExpectedExceptions(null))));

		// [7]
		parameterBag.add(new BCcProtocolDiscountFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolDiscountTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						new BCcProtocolDiscountExpectedExceptions(null)),
				new BCcProtocolCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCnProtocolCarModelRemovalType.DELETION,
						false,
						false,
						null,
						null,
						1,
						new BCcProtocolCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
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
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelOptionId(210012L),
						BigDecimal.TEN,
						null,
						5,
						new BCcExpectedExceptions(null)),
				new BCcProtocolCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						null,
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelVersionId(1L),
						false,
						10,
						0,
						new BCcExpectedExceptions(null))));

		// [8]
		parameterBag.add(new BCcProtocolDiscountFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcProtocolDiscountTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						new BCcProtocolDiscountExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCnProtocolCarModelRemovalType.DELETION,
						false,
						false,
						null,
						null,
						1,
						new BCcProtocolCarModelExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelOptionId(210012L),
						new BigDecimal(10),
						new BigDecimal(10),
						5,
						new BCcExpectedExceptions(null)),
				new BCcProtocolCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelVersionId(1L),
						true,
						10,
						0,
						new BCcExpectedExceptions(null))));

		// [9]
		parameterBag.add(new BCcProtocolDiscountFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcProtocolDiscountTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						new BCcProtocolDiscountExpectedExceptions(null)),
				new BCcProtocolCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCnProtocolCarModelRemovalType.DELETION,
						false,
						false,
						null,
						null,
						1,
						new BCcProtocolCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null)),
				new BCcProtocolCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelOptionId(210012L),
						new BigDecimal(10),
						new BigDecimal(10),
						5,
						new BCcExpectedExceptions(null)),
				new BCcProtocolCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolId(502L),
						BCsFacadeTestUtils.createProtocolCarModelId(5021L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502004L),
						BCsFacadeTestUtils.createCarModelVersionId(1L),
						true,
						10,
						0,
						new BCcExpectedExceptions(null))));

		return parameterBag.getData();
	}
}
