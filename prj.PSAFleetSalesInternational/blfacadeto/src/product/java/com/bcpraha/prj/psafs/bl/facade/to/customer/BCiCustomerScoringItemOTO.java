package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerScoringItemOTO}
 * </p>
 * <p>
 * Description: customer scoring item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.09.2023 9:14
 */
@PlTO
public interface BCiCustomerScoringItemOTO extends BCiOutputDataObject {

	/**
	 * Gets scoring kpi name.
	 *
	 * @return the scoring kpi name
	 */
	String getLabel();

	/**
	 * Gets volume.
	 *
	 * @return the volume
	 */
	Integer getVolume();

	/**
	 * Gets points.
	 *
	 * @return the points
	 */
	BigDecimal getPoints();
}
