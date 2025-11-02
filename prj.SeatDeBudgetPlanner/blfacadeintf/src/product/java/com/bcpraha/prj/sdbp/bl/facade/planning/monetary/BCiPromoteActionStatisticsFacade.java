package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsFacade}
 * </p>
 * <p>
 * Description: Promote action statistics facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 9:35 AM
 */
@Validated
public interface BCiPromoteActionStatisticsFacade {

	/* Promote action statistics */

	/**
		* @return promote action statistics overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionStatisticsOverviewOTO getPromoteActionStatisticsOverview();

	/**
	 * Gets promote action statistics
	 *
	 * @param aPromoteActionVersionId the identifier of the promote action plan version
	 * @param aPromoteActionCarBrand car brand
	 * @param aPrimaryGroupingType primary grouping type
	 * @param aSecondaryGroupingType secondary grouping type
	 * @param aIncludeForecast include forecast
	 * @return promote action statistics
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionStatisticsDataOTO getPromoteActionStatisticsData(
			@NotNull BCcDataId aPromoteActionVersionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			Boolean aIncludeForecast);

	/**
	 * @param aPromoteActionVersionId promote action plan version id
	 * @param aPromoteActionCarBrand car brand
	 * @param aPrimaryGroupingType primary grouping type
	 * @param aSecondaryGroupingType secondary grouping type
	 * @param aIncludeForecast include forecast
	 * @param aIncludeForecastWithPrognosis include forecast with prognosis
	 * @return document id identifying the stored document
	 */
	@NotNull
	String getPromoteActionStatisticsReportAsyncProcess(
			@NotNull BCcDataId aPromoteActionVersionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			@NotNull BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			@NotNull Boolean aIncludeForecast,
			@NotNull Boolean aIncludeForecastWithPrognosis);

	/**
	 * @param aPromoteActionVersionId promote action version id
	 * @param aPromoteActionCarBrand car brand
	 * @param aPrimaryGroupingType primary grouping type
	 * @param aSecondaryGroupingType secondary grouping type
	 * @param aIncludeForecast include forecast
	 * @param aIncludeForecastWithPrognosis include forecast with prognosis
	 * @return document id identifying the stored document
	 */
	@NotNull
	BCcDataId getPromoteActionStatisticsReport(
			@NotNull BCcDataId aPromoteActionVersionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			@NotNull BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			@NotNull Boolean aIncludeForecast,
			@NotNull Boolean aIncludeForecastWithPrognosis);

}
