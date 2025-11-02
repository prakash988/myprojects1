package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelDataOTO;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningReportDataOTO}
 * </p>
 * <p>
 * Description: Potential Volume Planning Report Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 18.10.2021 10:39
 */
public interface BCiPotentialVolumePlanningReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return plan name
	 */
	String getPlanName();

	/**
	 * Gets car model data.
	 *
	 * @return the car model data
	 */
	BCiPotentialVolumePlanCarModelDataOTO getCarModelTotalData();

	/**
	 * @return section data list
	 */
	List<BCiPotentialVolumePlanningSectionReportDataOTO> getPotentialVolumePlanningSectionReportDataList();

}
