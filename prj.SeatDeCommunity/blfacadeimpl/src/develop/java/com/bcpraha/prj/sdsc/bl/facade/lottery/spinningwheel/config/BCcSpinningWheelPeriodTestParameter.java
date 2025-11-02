package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcSpinningWheelPeriodTestParameter}
 * </p>
 * <p>
 * Description: Spinning wheel period test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 9:18
 */
public class BCcSpinningWheelPeriodTestParameter implements BCiSpinningWheelPeriodTestParameter {

	private final BCcDataId spinningWheelPeriodId;
	private final Date spinningWheelPeriodValidSince;
	private final Integer noPrizeCount;
	private final Integer expectedSpinningWheelPeriodCount;
	private final BCiSpinningWheelPeriodExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcSpinningWheelPeriodTestParameter}
	 *
	 * @param aSpinningWheelPeriodId spinning wheel period id
	 * @param aSpinningWheelPeriodValidSince date from spinning wheel period is valid
	 * @param aNoPrizeCount no prize count
	 * @param aExpectedSpinningWheelPeriodCount spinning wheel period count
	 * @param aExpectedExceptions expected exception
	 */
	public BCcSpinningWheelPeriodTestParameter(
			BCcDataId aSpinningWheelPeriodId,
			Date aSpinningWheelPeriodValidSince,
			Integer aNoPrizeCount,
			Integer aExpectedSpinningWheelPeriodCount,
			BCiSpinningWheelPeriodExpectedExceptions aExpectedExceptions) {
		spinningWheelPeriodId = aSpinningWheelPeriodId;
		spinningWheelPeriodValidSince = aSpinningWheelPeriodValidSince;
		noPrizeCount = aNoPrizeCount;
		expectedSpinningWheelPeriodCount = aExpectedSpinningWheelPeriodCount;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return the spinningWheelPeriodId
	 */
	@Override
	public BCcDataId getSpinningWheelPeriodId() {
		return spinningWheelPeriodId;
	}

	@Override
	public Date getSpinningWheelPeriodValidSince() {
		return spinningWheelPeriodValidSince;
	}

	@Override
	public Integer getNoPrizeCount() {
		return noPrizeCount;
	}

	@Override
	public Integer getExpectedSpinningWheelPeriodCount() {
		return expectedSpinningWheelPeriodCount;
	}

	/**
	 * @return the spinningWheelPeriodExpectedExceptions
	 */
	@Override
	public BCiSpinningWheelPeriodExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
