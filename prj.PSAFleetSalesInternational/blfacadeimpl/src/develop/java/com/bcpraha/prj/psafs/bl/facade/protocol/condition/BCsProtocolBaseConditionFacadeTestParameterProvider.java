package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxValidationException;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCxCarModelOverlappingException;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsProtocolBaseConditionFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: protocol facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:33 AM
 */
public final class BCsProtocolBaseConditionFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsProtocolBaseConditionFacadeTestParameterProvider}}
	 */
	public BCsProtocolBaseConditionFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		/* Import condition file name */
		String peugeotProtocolConditionFileName = "car_model_set_contract_conditions_PEUGEOT_2.xlsx";

		Date newValidSince;
		Date newValidUntil;
		try {
			newValidSince = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-12-01");
			newValidUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		// [0]
		parameterBag.add(new BCcProtocolBaseConditionFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolBaseConditionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						null,
						newValidSince,
						newValidUntil,
						List.of(BCsFacadeTestUtils.createPromoCodeId(1001L)),
						BCsFacadeTestUtils.createCarModelSetId(1001L),
						BCsFacadeTestUtils.createProtocolTypeId(5001L),
						BCsFacadeTestUtils.createCarModelSetId(1001L),
						BCnDiscountType.DISCOUNT_WITH_OPTIONS,
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						List.of(BCsFacadeTestUtils.createPromoCodeId(1001L), BCsFacadeTestUtils.createPromoCodeId(1002L)),
						List.of(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						false,
						peugeotProtocolConditionFileName,
						null,
						173,
						new BCcProtocolBaseConditionExpectedExceptions(
								null,
								null,
								null,
								BCxValidationException.class,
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
								AccessDeniedException.class)),
				new BCcProtocolBaseConditionCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502001L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(502L),
						BCsFacadeTestUtils.createCarModelId(21005L),
						BCsFacadeTestUtils.createCarModelId(10502L),
						null,
						494,
						new BCcProtocolBaseConditionCarModelExpectedExceptions(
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
								BCxCarModelOverlappingException.class,
								null)
				),
				new BCcProtocolBaseConditionCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(502001L),
						null,
						1,
						new BCcExpectedExceptions(null)),
				new BCcProtocolBaseConditionOptionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						null,
						null,
						5,
						new BCcProtocolBaseConditionOptionExpectedExceptions(null)
				)));

		// [1]
		parameterBag.add(new BCcProtocolBaseConditionFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolBaseConditionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(1142L),
						null,
						newValidSince,
						newValidUntil,
						List.of(BCsFacadeTestUtils.createPromoCodeId(102L)),
						null,
						BCsFacadeTestUtils.createProtocolTypeId(137L),
						null,
						BCnDiscountType.DISCOUNT_WITHOUT_OPTIONS,
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(2L),
						List.of(BCsFacadeTestUtils.createPromoCodeId(102L)),
						List.of(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						true,
						null,
						null,
						173,
						new BCcProtocolBaseConditionExpectedExceptions(
								null,
								null,
								null,
								null,
								BCxInvalidDataException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolBaseConditionCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelId(10112L),
						null,
						4,
						new BCcProtocolBaseConditionCarModelExpectedExceptions(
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
								AccessDeniedException.class)
				),
				new BCcProtocolBaseConditionCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(null)
				),
				new BCcProtocolBaseConditionOptionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						null,
						null,
						5,
						new BCcProtocolBaseConditionOptionExpectedExceptions(null)
				)));

		// [2]
		parameterBag.add(new BCcProtocolBaseConditionFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolBaseConditionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(502L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						newValidSince,
						newValidUntil,
						List.of(BCsFacadeTestUtils.createPromoCodeId(1101L)),
						BCsFacadeTestUtils.createCarModelSetId(1101L),
						BCsFacadeTestUtils.createProtocolTypeId(5002L),
						BCsFacadeTestUtils.createCarModelSetId(1002L),
						BCnDiscountType.DISCOUNT_WITH_OPTIONS,
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						List.of(BCsFacadeTestUtils.createPromoCodeId(1001L), BCsFacadeTestUtils.createPromoCodeId(1002L)),
						List.of(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						false,
						null,
						null,
						173,
						new BCcProtocolBaseConditionExpectedExceptions(
								null,
								null,
								null,
								null,
								BCxValidationException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolBaseConditionCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createCarModelId(10501L),
						null,
						null,
						4,
						new BCcProtocolBaseConditionCarModelExpectedExceptions(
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
								AccessDeniedException.class)
				),
				new BCcProtocolBaseConditionCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						BCsFacadeTestUtils.createCarModelVersionId(12L),
						34,
						new BCcExpectedExceptions(null)
				),
				new BCcProtocolBaseConditionOptionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						null,
						null,
						5,
						new BCcProtocolBaseConditionOptionExpectedExceptions(null)
				)));

		// [3]
		parameterBag.add(new BCcProtocolBaseConditionFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcProtocolBaseConditionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(502L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						newValidSince,
						newValidUntil,
						List.of(BCsFacadeTestUtils.createPromoCodeId(1101L)),
						BCsFacadeTestUtils.createCarModelSetId(1101L),
						BCsFacadeTestUtils.createProtocolTypeId(5002L),
						BCsFacadeTestUtils.createCarModelSetId(1002L),
						BCnDiscountType.DISCOUNT_WITHOUT_OPTIONS,
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						List.of(BCsFacadeTestUtils.createPromoCodeId(1001L), BCsFacadeTestUtils.createPromoCodeId(1002L)),
						List.of(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						false,
						null,
						null,
						131,
						new BCcProtocolBaseConditionExpectedExceptions(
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
								null,
								BCxInvalidDataException.class,
								null)),
				new BCcProtocolBaseConditionCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createCarModelId(10501L),
						null,
						null,
						494,
						new BCcProtocolBaseConditionCarModelExpectedExceptions(AccessDeniedException.class)
				),
				new BCcProtocolBaseConditionCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						BCsFacadeTestUtils.createCarModelVersionId(13L),
						34,
						new BCcExpectedExceptions(AccessDeniedException.class)
				),
				new BCcProtocolBaseConditionOptionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						null,
						null,
						5,
						new BCcProtocolBaseConditionOptionExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null)
				)));

		// [4]
		parameterBag.add(new BCcProtocolBaseConditionFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcProtocolBaseConditionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(502L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						newValidSince,
						newValidUntil,
						List.of(BCsFacadeTestUtils.createPromoCodeId(1101L)),
						BCsFacadeTestUtils.createCarModelSetId(1101L),
						BCsFacadeTestUtils.createProtocolTypeId(5002L),
						BCsFacadeTestUtils.createCarModelSetId(1002L),
						BCnDiscountType.DISCOUNT_WITH_OPTIONS,
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						List.of(BCsFacadeTestUtils.createPromoCodeId(1001L), BCsFacadeTestUtils.createPromoCodeId(1002L)),
						List.of(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						false,
						null,
						null,
						141,
						new BCcProtocolBaseConditionExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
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
								BCxInvalidDataException.class,
								AccessDeniedException.class)),
				new BCcProtocolBaseConditionCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createCarModelId(10501L),
						null,
						null,
						4,
						new BCcProtocolBaseConditionCarModelExpectedExceptions(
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
								AccessDeniedException.class,
								AccessDeniedException.class)
				),
				new BCcProtocolBaseConditionCarModelVersionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionCarModelId(5011L),
						BCsFacadeTestUtils.createCarModelVersionId(15L),
						34,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null)
				),
				new BCcProtocolBaseConditionOptionTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						null,
						null,
						5,
						new BCcProtocolBaseConditionOptionExpectedExceptions(null)
				)));

		return parameterBag.getData();
	}
}
