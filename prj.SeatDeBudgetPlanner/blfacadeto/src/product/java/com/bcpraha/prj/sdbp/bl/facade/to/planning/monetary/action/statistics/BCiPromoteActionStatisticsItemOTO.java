package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiTreeItemOTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsItemOTO}
 * </p>
 * <p>
 * Description: Promote action statistics item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2019 14:30
 */
@PlTO
public interface BCiPromoteActionStatisticsItemOTO extends BCiTreeItemOTO<BCiPromoteActionStatisticsItemOTO> {

	/**
	 * @return the name of the item
	 */
	@NotNull
	String getItemName();

	/**
	 * @return Item level - 0=leaf, maxLevel=root.
	 */
	Integer getItemLevel();

	/**
	 * Gets total volume value
	 *
	 * @return total volume value
	 */
	@NotNull
	Integer getTotalVolumeValue();

	/**
	 * Gets total volume value rate
	 *
	 * @return total volume value rate
	 */
	@NotNull
	BigDecimal getTotalVolumeValueRate();

	/**
	 * Gets actual volume value rate
	 *
	 * @return actual volume value rate
	 */
	@NotNull
	BigDecimal getActualVolumeValueRate();

	/**
	 * Gets planned upe
	 *
	 * @return planned upe
	 */
	BigDecimal getPlannedUpe();

	/**
	 * Gets actual upe
	 *
	 * @return actual upe
	 */
	@NotNull
	BigDecimal getActualUpe();

	/**
	 * @return the number of actual cars
	 */
	@NotNull
	Integer getActualCarCount();

	/**
	 * @return the actual amount
	 */
	@NotNull
	BigDecimal getActualAmount();

	/**
	 * @return the amount calculated per single car
	 */
	@NotNull
	BigDecimal getActualAmountPerCar();

	/**
	 * @return the number of "forecast" cars
	 */
	@NotNull
	Integer getForecastCarCount();

	/**
	 * @return the forecast amount
	 */
	@NotNull
	BigDecimal getForecastAmount();

	/**
	 * @return the forecast amount calculated per single car
	 */
	@NotNull
	BigDecimal getForecastAmountPerCar();

	/**
	 * @return the total number of cars
	 */
	@NotNull
	Integer getTotalCarCount();

	/**
	 * @return the total amount
	 */
	@NotNull
	BigDecimal getTotalAmount();

	/**
	 * @return the total amount calculated per single car
	 */
	@NotNull
	BigDecimal getTotalAmountPerCar();

	/**
	 * Gets forecast without prognosis car count
	 *
	 * @return forecast without prognosis car count
	 */
	@NotNull
	Integer getForecastWithoutPrognosisCarCount();

	/**
	 * Gets forecast without prognosis planned car count
	 *
	 * @return forecast without prognosis planned car count
	 */
	@NotNull
	Integer getForecastWithoutPrognosisPlannedCarCount();

	/**
	 * Gets forecast without prognosis planned budget
	 *
	 * @return forecast without prognosis planned budget
	 */
	@NotNull
	BigDecimal getForecastWithoutPrognosisPlannedBudget();

	/**
	 * Gets forecast without prognosis forecast amount
	 *
	 * @return forecast without prognosis forecast amount
	 */
	@NotNull
	BigDecimal getForecastWithoutPrognosisForecastAmount();

	/**
	 * Gets forecast without prognosis actual amount
	 *
	 * @return forecast without prognosis actual amount
	 */
	@NotNull
	BigDecimal getForecastWithoutPrognosisActualAmount();

	/**
	 * Gets forecast without prognosis delta forecast amount
	 *
	 * @return forecast without prognosis delta forecast amount
	 */
	@NotNull
	BigDecimal getForecastWithoutPrognosisDeltaForecastAmount();

	/**
	 * Gets forecast without prognosis delta actual amount
	 *
	 * @return forecast without prognosis delta actual amount
	 */
	@NotNull
	BigDecimal getForecastWithoutPrognosisDeltaActualAmount();

	/**
	 * Gets forecast with prognosis car count
	 *
	 * @return forecast with prognosis car count
	 */
	@NotNull
	Integer getForecastWithPrognosisCarCount();

	/**
	 * Gets forecast with prognosis planned car count
	 *
	 * @return forecast with prognosis planned car count
	 */
	@NotNull
	BigDecimal getForecastWithPrognosisPlannedCarCount();

	/**
	 * Gets forecast with prognosis actual car count
	 *
	 * @return forecast with prognosis actual car count
	 */
	@NotNull
	BigDecimal getForecastWithPrognosisActualCarCount();

	/**
	 * Gets forecast with prognosis planned budget
	 *
	 * @return forecast with prognosis planned budget
	 */
	@NotNull
	BigDecimal getForecastWithPrognosisPlannedBudget();

	/**
	 * Gets forecast with prognosis forecast amount
	 *
	 * @return forecast with prognosis forecast amount
	 */
	@NotNull
	BigDecimal getForecastWithPrognosisForecastAmount();

	/**
	 * Gets forecast with prognosis actual amount
	 *
	 * @return forecast with prognosis actual amount
	 */
	@NotNull
	BigDecimal getForecastWithPrognosisActualAmount();

	/**
	 * Gets forecast with prognosis delta forecast amount
	 *
	 * @return forecast with prognosis delta forecast amount
	 */
	@NotNull
	BigDecimal getForecastWithPrognosisDeltaForecastAmount();

	/**
	 * Gets forecast with prognosis delta actual amount
	 *
	 * @return forecast with prognosis delta actual amount
	 */
	@NotNull
	BigDecimal getForecastWithPrognosisDeltaActualAmount();

	/**
	 * @return the planned number of cars
	 */
	@NotNull
	Integer getPlannedCarCount();

	/**
	 * @return the planned amount
	 */
	@NotNull
	BigDecimal getPlannedAmount();

	/**
	 * @return the planned amount calculated per single car
	 */
	@NotNull
	BigDecimal getPlannedAmountPerCar();

	/**
	 * @return the difference between actual and planned number of cars
	 */
	@NotNull
	Integer getDeltaCarCount();

	/**
	 * @return the difference between actual and planned amount
	 */
	@NotNull
	BigDecimal getDeltaAmount();

	/**
	 * @return the difference between actual and planned amount calculated per single car
	 */
	@NotNull
	BigDecimal getDeltaAmountPerCar();

}
