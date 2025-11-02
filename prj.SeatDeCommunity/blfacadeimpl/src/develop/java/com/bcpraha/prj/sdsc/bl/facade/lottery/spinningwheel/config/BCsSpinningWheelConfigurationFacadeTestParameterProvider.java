package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.exception.BCxValidationException;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsSpinningWheelConfigurationFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Provides data for testing of the spinning wheel configuration facade in just the right format
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 9:30
 */
public final class BCsSpinningWheelConfigurationFacadeTestParameterProvider {
	/**
	 * Constructs {@link BCsSpinningWheelConfigurationFacadeTestParameterProvider}
	 */
	private BCsSpinningWheelConfigurationFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcDataId competitionId = BCsFacadeTestUtils.createCompetitionId(64L);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance();
		calendar.set(2024, Calendar.JUNE, 1);
		Date date = calendar.getTime();

		BCiSpinningWheelConfigurationModifiableDataExpectedExceptions noExpectedException = new BCcSpinningWheelConfigurationModifiableDataExpectedExceptions(
				null);

		BCiSpinningWheelConfigurationModifiableDataExpectedExceptions modificationExpectedException = new BCcSpinningWheelConfigurationModifiableDataExpectedExceptions(
				null, BCxValidationException.class);

		// [0]
		parameterBag.add(new BCcSpinningWheelConfigurationTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				competitionId,
				new BCcSpinningWheelPeriodTestParameter(
						BCsFacadeTestUtils.createLotteryPeriodId(2201L),
						date,
						1560,
						1,
						new BCcSpinningWheelPeriodExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								noExpectedException,
								noExpectedException)),
				new BCcSpinningWheelPrizeCategoryTestParameter(
						null,
						2,
						new BCcSpinningWheelPrizeCategoryExpectedExceptions(null)),
				new BCcSpinningWheelPrizeParameterTestParameter(
						null,
						new BCcExpectedExceptions(null)),
				new BCcLotteryRestrictionTestParameter(
						null,
						new BCcExpectedExceptions(null))));

		// [1]
		parameterBag.add(new BCcSpinningWheelConfigurationTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				competitionId,
				new BCcSpinningWheelPeriodTestParameter(
						BCsFacadeTestUtils.createLotteryPeriodId(2201L),
						date,
						60,
						1,
						new BCcSpinningWheelPeriodExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								noExpectedException,
								modificationExpectedException)),
				new BCcSpinningWheelPrizeCategoryTestParameter(
						null,
						2,
						new BCcSpinningWheelPrizeCategoryExpectedExceptions(null)),
				new BCcSpinningWheelPrizeParameterTestParameter(
						null,
						new BCcExpectedExceptions(null)),
				new BCcLotteryRestrictionTestParameter(
						null,
						new BCcExpectedExceptions(null))));

		return parameterBag.getData();
	}
}
