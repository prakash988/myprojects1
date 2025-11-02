package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsProtocolRequestFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: protocol request facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 10:16 AM
 */
public final class BCsProtocolRequestFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsProtocolRequestFacadeTestParameterProvider}}
	 */
	public BCsProtocolRequestFacadeTestParameterProvider() {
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
		parameterBag.add(new BCcProtocolRequestFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolRequestTestParameter(
						null,
						BCsFacadeTestUtils.createProtocolId(106L),
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createUserId(1L),
						BCnProtocolRequestState.REJECTED,
						null,
						0,
						new BCcProtocolRequestExpectedExceptions(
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
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolRequestAssignmentTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolTypeId(5001L),
						Collections.singletonList(BCsFacadeTestUtils.createPromoCodeId(1001L)),
						false,
						new BCcProtocolRequestAssignmentExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolRequestCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40111L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						null,
						2,
						false,
						false,
						new BCcProtocolRequestCarModelExpectedExceptions(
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
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								IllegalArgumentException.class,
								null,
								IllegalArgumentException.class,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolRequestCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40111L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						BCsFacadeTestUtils.createCarModelOptionId(105012L),
						new BigDecimal(10),
						new BigDecimal(10),
						0,
						new BCcExpectedExceptions(null)),
				new BCcProtocolRequestCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40111L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						true,
						10,
						34,
						new BCcExpectedExceptions(null))));

		// [1]
		parameterBag.add(
				new BCcProtocolRequestFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcProtocolRequestTestParameter(
								null,
								BCsFacadeTestUtils.createProtocolId(106L),
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								BCsFacadeTestUtils.createUserId(1L),
								BCnProtocolRequestState.REJECTED,
								null,
								0,
								new BCcProtocolRequestExpectedExceptions(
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
										AccessDeniedException.class,
										null,
										AccessDeniedException.class,
										null,
										null,
										null,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class)),
						new BCcProtocolRequestAssignmentTestParameter(
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								null,
								null,
								false,
								new BCcProtocolRequestAssignmentExpectedExceptions(AccessDeniedException.class)),
						new BCcProtocolRequestCarModelTestParameter(
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
								BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
								null,
								2,
								false,
								false,
								new BCcProtocolRequestCarModelExpectedExceptions(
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
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										AccessDeniedException.class)),
						new BCcProtocolRequestCarModelOptionTestParameter(
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								null,
								BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
								BCsFacadeTestUtils.createCarModelOptionId(105012L),
								new BigDecimal(10),
								new BigDecimal(10),
								5,
								new BCcExpectedExceptions(null)),
						new BCcProtocolRequestCarModelVersionTestParameter(
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								null,
								BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
								BCsFacadeTestUtils.createCarModelVersionId(11L),
								true,
								10,
								0,
								new BCcExpectedExceptions(null))));

		// [2]
		parameterBag.add(
				new BCcProtocolRequestFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcProtocolRequestTestParameter(
								null,
								BCsFacadeTestUtils.createProtocolId(106L),
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								BCsFacadeTestUtils.createUserId(1L),
								BCnProtocolRequestState.REJECTED,
								null,
								0,
								new BCcProtocolRequestExpectedExceptions(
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
										AccessDeniedException.class,
										null,
										AccessDeniedException.class,
										null,
										null,
										null,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class)),
						new BCcProtocolRequestAssignmentTestParameter(
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								null,
								null,
								false,
								new BCcProtocolRequestAssignmentExpectedExceptions(AccessDeniedException.class)),
						new BCcProtocolRequestCarModelTestParameter(
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
								BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
								null,
								2,
								false,
								false,
								new BCcProtocolRequestCarModelExpectedExceptions(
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
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										AccessDeniedException.class)),
						new BCcProtocolRequestCarModelOptionTestParameter(
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
								BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
								BCsFacadeTestUtils.createCarModelOptionId(105012L),
								new BigDecimal(10),
								new BigDecimal(10),
								0,
								new BCcExpectedExceptions(null)),
						new BCcProtocolRequestCarModelVersionTestParameter(
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
								BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
								BCsFacadeTestUtils.createCarModelVersionId(11L),
								true,
								10,
								0,
								new BCcExpectedExceptions(null))));

		// [3]
		parameterBag.add(new BCcProtocolRequestFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolRequestTestParameter(
						BCsFacadeTestUtils.createCustomerId(4L),
						null,
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createUserId(1L),
						BCnProtocolRequestState.REJECTED,
						null,
						1,
						new BCcProtocolRequestExpectedExceptions(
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
								AccessDeniedException.class,
								null,
								AccessDeniedException.class, null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolRequestAssignmentTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						null,
						null,
						false,
						new BCcProtocolRequestAssignmentExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolRequestCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
						null,
						2,
						false,
						false,
						new BCcProtocolRequestCarModelExpectedExceptions(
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
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolRequestCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
						BCsFacadeTestUtils.createCarModelOptionId(105012L),
						new BigDecimal(10),
						new BigDecimal(10),
						0,
						new BCcExpectedExceptions(null)),
				new BCcProtocolRequestCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						true,
						10,
						0,
						new BCcExpectedExceptions(null))));

		// [4]
		parameterBag.add(new BCcProtocolRequestFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcProtocolRequestTestParameter(
						BCsFacadeTestUtils.createCustomerId(4L),
						null,
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createUserId(1L),
						BCnProtocolRequestState.REJECTED,
						null,
						1,
						new BCcProtocolRequestExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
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
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolRequestAssignmentTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						null,
						null,
						false,
						new BCcProtocolRequestAssignmentExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolRequestCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
						null,
						2,
						false,
						false,
						new BCcProtocolRequestCarModelExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)),
				new BCcProtocolRequestCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
						BCsFacadeTestUtils.createCarModelOptionId(105012L),
						new BigDecimal(10),
						new BigDecimal(10),
						0,
						new BCcExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null)),
				new BCcProtocolRequestCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						true,
						10,
						0,
						new BCcExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null)
				)));

		// [5]
		parameterBag.add(new BCcProtocolRequestFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcProtocolRequestTestParameter(
						BCsFacadeTestUtils.createCustomerId(4L),
						null,
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createUserId(1L),
						BCnProtocolRequestState.REJECTED,
						null,
						0,
						new BCcProtocolRequestExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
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
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolRequestAssignmentTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						null,
						null,
						false,
						new BCcProtocolRequestAssignmentExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolRequestCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
						null,
						2,
						false,
						false,
						new BCcProtocolRequestCarModelExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)),
				new BCcProtocolRequestCarModelOptionTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
						BCsFacadeTestUtils.createCarModelOptionId(105012L),
						new BigDecimal(10),
						new BigDecimal(10),
						0,
						new BCcExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null)),
				new BCcProtocolRequestCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolRequestId(4011L),
						BCsFacadeTestUtils.createProtocolRequestCarModelId(40112L),
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5013L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						true,
						10,
						0,
						new BCcExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null))));

		return parameterBag.getData();
	}
}
