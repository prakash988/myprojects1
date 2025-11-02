package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionStatisticsReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsTOResolver}
 * </p>
 * <p>
 * Description: Promote action statistics TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 11:26 AM
 */
public interface BCiPromoteActionStatisticsTOResolver {

	/**
	 * Resolves the promote action statistics report data
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aPromoteActionCarBrand promote action statistics car brand
	 * @param aPrimaryGroupingType primary grouping type
	 * @param aSecondaryGroupingType secondary grouping type
	 * @param aIncludeForecast include forecast
	 * @param aIncludeForecastWithPrognosis include forecast with prognosis
	 * @return promote action statistics report data
	 */
	BCiPromoteActionStatisticsReportDataOTO resolvePromoteActionStatisticsReportData(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			Boolean aIncludeForecast,
			Boolean aIncludeForecastWithPrognosis);

	/**
	 * Resolves the promote action statistics item list
	 *
	 * @param aPromoteActionVersionEO promote action version
	 * @param aPromoteActionCarBrand promote action brand
	 * @param aPrimaryGroupingType primary grouping type
	 * @param aSecondaryGroupingType secondary grouping type
	 * @param aIncludeForecast include forecast
	 * @return promote action statistics item list
	 */
	List<BCiPromoteActionStatisticsItemOTO> resolvePromoteActionStatisticsItemList(
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			Boolean aIncludeForecast);

}
