package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsItemOTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsReportDataOTO}
 * </p>
 * <p>
 * Description: Promote action statistics report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.08.2019 12:39
 */
public interface BCiPromoteActionStatisticsReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return promote action name
	 */
	String getPromoteActionName();

	/**
	 * @return version number
	 */
	Integer getVersionNumber();

	/**
	 * Gets data source type
	 *
	 * @return data source type
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * @return is forecast included
	 */
	boolean isForecastIncluded();

	/**
	 * @return is forecast included
	 */
	boolean isForecastWithPrognosisIncluded();

	/**
	 * @return tree height
	 */
	Integer getTreeHeight();

	/**
	 * @return item list
	 */
	List<BCiPromoteActionStatisticsItemOTO> getItemList();
}
