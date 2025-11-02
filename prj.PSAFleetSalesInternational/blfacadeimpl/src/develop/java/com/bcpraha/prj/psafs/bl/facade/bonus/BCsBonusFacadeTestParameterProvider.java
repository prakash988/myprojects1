package com.bcpraha.prj.psafs.bl.facade.bonus;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdBonusExclusionConditionItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionConditionItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdBonusExclusionConditionItemITO;

/**
 * <p>
 * Title: {@link BCsBonusFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: bonus facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 10:10 AM
 */
public final class BCsBonusFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		Date newValidSince;
		Date newValidUntil;
		Date newPaymentDate;
		try {
			newValidSince = BCsDateTimeUtils.parseDateStringInDefaultFormat("2021-12-01");
			newValidUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2021-12-31");
			newPaymentDate = BCsDateTimeUtils.parseDateStringInDefaultFormat("2021-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		BCcBonusExpectedExceptions expectedExceptions = new BCcBonusExpectedExceptions(null);

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCcBonusExpectedExceptions approvedBonusExpectedExceptions = new BCcBonusExpectedExceptions(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCxLocalizableException.class,
				null,
				AccessDeniedException.class,
				null,
				AccessDeniedException.class,
				null,
				AccessDeniedException.class,
				null,
				AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcBonusFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcBonusTestParameter(
						BCsFacadeTestUtils.createBonusId(101L),
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createCustomerId(5L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCnBonusType.LUMP,
						BCsFacadeTestUtils.createKamDistrictId(402L),
						BCnBonusPerimeter.INTERNATIONAL,
						newValidSince,
				newValidUntil,
				BCnBonusState.IN_PROCESS,
				newPaymentDate,
				new BigDecimal(10),
				BCnCarUtilizationType.COMMERCIAL_CAR,
				Collections.singletonList(BCsFacadeTestUtils.createCustomerId(1L)),
				Arrays.asList(BCsFacadeTestUtils.createProtocolId(101L), BCsFacadeTestUtils.createProtocolId(102L)),
				null,
				Collections.emptyList(), null,
				null, Arrays.asList(
				createBonusExclusionConditionItemITO(21088L, BCsFacadeTestUtils::createCarModelId, "test"),
				createBonusExclusionConditionItemITO(21062L, BCsFacadeTestUtils::createCarModelId, "fdadf ddsada54d")),
				3,
				approvedBonusExpectedExceptions),
				new BCcBonusPaymentTestParameter(
						null,
						null,
						null,
						dataFilterITO,
						0,
						new BCcBonusPaymentExpectedExceptions(null)),
				new BCcBonusPaymentExportSelectionTestParameter(
						null,
						null,
						null,
						dataFilterITO,
						0,
						new BCcBonusPaymentExportSelectionExpectedExceptions(null))));

		// [1]
		parameterBag.add(new BCcBonusFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcBonusTestParameter(
						BCsFacadeTestUtils.createBonusId(102L),
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createCustomerId(5L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCnBonusType.RANGE,
						BCsFacadeTestUtils.createKamDistrictId(402L),
						BCnBonusPerimeter.INTERNATIONAL,
						newValidSince,
						newValidUntil,
						BCnBonusState.IN_PROCESS,
						null,
						null,
						BCnCarUtilizationType.PASSENGER_CAR,
						Collections.singletonList(BCsFacadeTestUtils.createCustomerId(1L)),
						Arrays.asList(BCsFacadeTestUtils.createProtocolId(102L), BCsFacadeTestUtils.createProtocolId(101L)),
						null,
						Collections.emptyList(), null,
						null, Arrays.asList(
						createBonusExclusionConditionItemITO(10503L, BCsFacadeTestUtils::createCarModelId, "excluded car model"),
						createBonusExclusionConditionItemITO(21002L, BCsFacadeTestUtils::createCarModelId, null)),
						3,
						approvedBonusExpectedExceptions),
				new BCcBonusPaymentTestParameter(
						null,
						null,
						null,
						dataFilterITO,
						0,
						new BCcBonusPaymentExpectedExceptions(null)),
				new BCcBonusPaymentExportSelectionTestParameter(
						null,
						null,
						null,
						dataFilterITO,
						0,
						new BCcBonusPaymentExportSelectionExpectedExceptions(null))));

		// [2]
		parameterBag.add(new BCcBonusFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcBonusTestParameter(
						BCsFacadeTestUtils.createBonusId(401L),
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCnBonusType.LUMP,
						BCsFacadeTestUtils.createKamDistrictId(402L),
						BCnBonusPerimeter.INTERNATIONAL,
						newValidSince,
				newValidUntil,
				BCnBonusState.IN_PROCESS,
				null,
				null,
				BCnCarUtilizationType.PASSENGER_CAR,
				Collections.singletonList(BCsFacadeTestUtils.createCustomerId(4L)),
				List.of(BCsFacadeTestUtils.createProtocolId(401L)),
				BCsFacadeTestUtils.createCarModelId(21088L),
				Collections.emptyList(), null,
				List.of(createBonusExclusionConditionItemITO(1002L, BCsFacadeTestUtils::createCustomerId, "excluded customer")),
				null,
				3,
				expectedExceptions),
				new BCcBonusPaymentTestParameter(
						null,
						null,
						null,
						dataFilterITO,
						0,
						new BCcBonusPaymentExpectedExceptions(null)),
				new BCcBonusPaymentExportSelectionTestParameter(
						null,
						null,
						null,
						dataFilterITO,
						0,
						new BCcBonusPaymentExportSelectionExpectedExceptions(null))));

		// [3]
		parameterBag.add(new BCcBonusFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcBonusTestParameter(
				BCsFacadeTestUtils.createBonusId(401L),
				BCsFacadeTestUtils.createCustomerId(4L),
				BCsFacadeTestUtils.createCustomerId(4L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnBonusType.LUMP,
				BCsFacadeTestUtils.createKamDistrictId(402L),
				BCnBonusPerimeter.INTERNATIONAL,
				newValidSince,
				newValidUntil,
				BCnBonusState.IN_PROCESS,
				null,
				null,
				BCnCarUtilizationType.PASSENGER_CAR,
				Collections.singletonList(BCsFacadeTestUtils.createCustomerId(4L)),
				List.of(BCsFacadeTestUtils.createProtocolId(401L)),
				BCsFacadeTestUtils.createCarModelId(21088L),
				Collections.emptyList(), null,
				List.of(createBonusExclusionConditionItemITO(1002L, BCsFacadeTestUtils::createCustomerId, "excluded customer")),
				null,
				3,
				new BCcBonusExpectedExceptions(AccessDeniedException.class)),
				new BCcBonusPaymentTestParameter(
						null,
						null,
						null,
						dataFilterITO,
						0,
						new BCcBonusPaymentExpectedExceptions(AccessDeniedException.class)),
				new BCcBonusPaymentExportSelectionTestParameter(
						null,
						null,
						null,
						dataFilterITO,
						0,
						new BCcBonusPaymentExportSelectionExpectedExceptions(AccessDeniedException.class))));

		// [4]
		parameterBag.add(new BCcBonusFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcBonusTestParameter(
				BCsFacadeTestUtils.createBonusId(401L),
				BCsFacadeTestUtils.createCustomerId(4L),
				BCsFacadeTestUtils.createCustomerId(4L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnBonusType.LUMP,
				BCsFacadeTestUtils.createKamDistrictId(402L),
				BCnBonusPerimeter.INTERNATIONAL,
				newValidSince,
				newValidUntil,
				BCnBonusState.IN_PROCESS,
				null,
				null,
				BCnCarUtilizationType.PASSENGER_CAR,
				Collections.singletonList(BCsFacadeTestUtils.createCustomerId(4L)),
				List.of(BCsFacadeTestUtils.createProtocolId(401L)),
				BCsFacadeTestUtils.createCarModelId(21088L),
				Collections.emptyList(), null,
				List.of(createBonusExclusionConditionItemITO(1002L, BCsFacadeTestUtils::createCustomerId, "excluded customer")),
				null,
				3,
				new BCcBonusExpectedExceptions(AccessDeniedException.class)),
				new BCcBonusPaymentTestParameter(
						null,
						null,
						null,
						dataFilterITO,
						0,
						new BCcBonusPaymentExpectedExceptions(AccessDeniedException.class)),
				new BCcBonusPaymentExportSelectionTestParameter(
						null,
						null,
						null,
						dataFilterITO,
						0,
						new BCcBonusPaymentExportSelectionExpectedExceptions(AccessDeniedException.class))));

		return parameterBag.getData();
	}

	private static BCiBonusExclusionConditionItemITO createBonusExclusionConditionItemITO(
			Long aItemIdValue,
			Function<Long, BCcDataId> aIdFunction,
			String aDescription) {

		BCigdBonusExclusionConditionItemITO bonusExclusionConditionItemITO = new BCcgdBonusExclusionConditionItemITO();
		bonusExclusionConditionItemITO.setItemId(aIdFunction.apply(aItemIdValue));
		bonusExclusionConditionItemITO.setExclusionDescription(aDescription);

		return bonusExclusionConditionItemITO;
	}
}
