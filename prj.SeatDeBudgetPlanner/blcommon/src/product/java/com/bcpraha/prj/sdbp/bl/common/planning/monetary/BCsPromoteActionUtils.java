package com.bcpraha.prj.sdbp.bl.common.planning.monetary;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;

import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCsPromoteActionUtils}
 * </p>
 * <p>
 * Description: The promote action utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 05.04.2023 11:15
 */
public final class BCsPromoteActionUtils {

	/**
	 * Resolves promote action elapsed portion
	 *
	 * @param aActualDataReferenceDate the actual data reference date
	 * @param aValidSince the valid since date
	 * @param aValidUntil the valid until date
	 * @return {@code NULL} - when the reference date is not known or is before the validity period
	 * 		1.0 - when the whole validity period has passed (reference date is after validUntil)
	 * 		otherwise values between 0 and 1 with scale of 6
	 */
	public static BigDecimal resolvePromoteActionElapsedPortion(Date aActualDataReferenceDate, Date aValidSince, Date aValidUntil) {

		if (aActualDataReferenceDate == null
				|| aActualDataReferenceDate.before(aValidSince)) {
			return null;
		}
		if (aActualDataReferenceDate.after(aValidUntil)) {
			return BigDecimal.ONE;
		}

		long elapsedDaysCount = BCsCommonUtils.daysCountBetween(aValidSince, aActualDataReferenceDate);
		long validityPeriodDaysCount = BCsCommonUtils.daysCountBetween(aValidSince, aValidUntil) + 1;

		return BigDecimal.valueOf(elapsedDaysCount).divide(BigDecimal.valueOf(validityPeriodDaysCount), 6, RoundingMode.HALF_UP);
	}

	/**
	 * Calculates the "forecast with prognosis" car count
	 *
	 * @param aElapsedPeriodPortion the elapsed period portion
	 * @param aActualVolumeValue the actual volume value
	 * @return the calculated value
	 */
	public static int calculateForecastWithPrognosisCarCount(BigDecimal aElapsedPeriodPortion, Integer aActualVolumeValue) {

		if (aElapsedPeriodPortion == null || BCsCommonUtils.bigDecimalsEqual(aElapsedPeriodPortion, BigDecimal.ZERO)) {
			return 0;
		}
		else {
			if (aActualVolumeValue == null) {
				return 0;
			}

			return BigDecimal.valueOf(aActualVolumeValue).divide(
					aElapsedPeriodPortion,
					0,
					RoundingMode.HALF_UP).intValue();
		}
	}

	/**
	 * Calculates the "forecast with prognosis" planned car count
	 *
	 * @param aTotalVolumeValueRate the total volume value rate
	 * @param aForecastWithPrognosisCarCount the "forecast with prognosis" car count
	 * @return the calculated value
	 */
	public static BigDecimal calculateForecastWithPrognosisPlannedCarCount(
			BigDecimal aTotalVolumeValueRate,
			Integer aForecastWithPrognosisCarCount) {
		if (aTotalVolumeValueRate == null || aForecastWithPrognosisCarCount == null) {
			return null;
		}

		BigDecimal forecastWithPrognosisPlannedCarCount =
				aTotalVolumeValueRate.multiply(BigDecimal.valueOf(aForecastWithPrognosisCarCount))
						.divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
		return forecastWithPrognosisPlannedCarCount;
	}

	/**
	 * Calculates the "forecast with prognosis" planned actual count
	 *
	 * @param aActualVolumeValueRate the actual volume value rate
	 * @param aForecastWithPrognosisCarCount the "forecast with prognosis" car count
	 * @return the calculated value
	 */
	public static BigDecimal calculateForecastWithPrognosisActualCarCount(
			BigDecimal aActualVolumeValueRate,
			Integer aForecastWithPrognosisCarCount) {

		if (aActualVolumeValueRate == null || aForecastWithPrognosisCarCount == null) {
			return null;
		}

		BigDecimal forecastWithPrognosisActualCarCount =
				aActualVolumeValueRate.multiply(BigDecimal.valueOf(aForecastWithPrognosisCarCount))
						.divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
		return forecastWithPrognosisActualCarCount;
	}

	/**
	 * Calculates the "forecast with prognosis" actual amount
	 *
	 * @param aElapsedPeriodPortion the elapsed period portion
	 * @param aActualVolumeValue the actual volume value
	 * @param aForecastWithPrognosisCarCount the "forecast with prognosis" car count
	 * @param aActualAmount the actual amount
	 * @return the calculated value
	 */
	public static BigDecimal calculateForecastWithPrognosisActualAmount(BigDecimal aElapsedPeriodPortion, Integer aActualVolumeValue, Integer aForecastWithPrognosisCarCount, BigDecimal aActualAmount) {

		if (aActualVolumeValue == null || aForecastWithPrognosisCarCount == null || aActualAmount == null) {
			return null;
		}

		BigDecimal forecastWithPrognosisActualAmount;
		if (aElapsedPeriodPortion == null || aElapsedPeriodPortion.equals(BigDecimal.ZERO)) {
			forecastWithPrognosisActualAmount = BigDecimal.ZERO;
		}
		else {
			forecastWithPrognosisActualAmount = aActualVolumeValue.equals(0)
					? BigDecimal.ZERO
					: BigDecimal.valueOf(aForecastWithPrognosisCarCount)
							.multiply(aActualAmount)
							.divide(BigDecimal.valueOf(aActualVolumeValue), 2, RoundingMode.HALF_UP);
		}

		return forecastWithPrognosisActualAmount;
	}

}
