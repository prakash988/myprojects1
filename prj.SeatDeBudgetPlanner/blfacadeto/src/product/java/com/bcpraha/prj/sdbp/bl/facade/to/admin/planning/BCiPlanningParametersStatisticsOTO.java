package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanningParametersStatisticsOTO}
 * </p>
 * <p>
 * Description: Planning Parameters Statistics OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.11.2021 15:17
 */
@BlTO
@PlTO
public interface BCiPlanningParametersStatisticsOTO extends BCiOutputDataObject {

	/**
	 * Gets default transport planning parameter id.
	 *
	 * @return the default transport planning parameter id
	 */
	BCcDataId getDefaultTransportPlanningParameterId();

	/**
	 * @return parameter code
	 */
	String getDefaultTransportPlanningParameterCode();

	/**
	 * Gets default transport planning parameter car count.
	 *
	 * @return the default transport planning parameter car count
	 */
	Integer getDefaultTransportPlanningParameterCarCount();

	/**
	 * Gets default stock planning parameter id.
	 *
	 * @return the default stock planning parameter id
	 */
	BCcDataId getDefaultStockPlanningParameterId();

	/**
	 * @return parameter code
	 */
	String getDefaultStockPlanningParameterCode();

	/**
	 * Gets default stock planning parameter car count.
	 *
	 * @return the default stock planning parameter car count
	 */
	Integer getDefaultStockPlanningParameterCarCount();

}
