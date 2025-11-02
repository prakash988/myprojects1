package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import java.math.BigDecimal;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVbMonitorErreichungStufeColumnOTO}
 * </p>
 * <p>
 * Description: Return values for Erreichung stufe column
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 13.08 15:56:20
 */
@PlTO
public interface BCiVbMonitorErreichungStufeColumnOTO extends BCiOutputDataObject {

	/**
	 * Color for column
	 *
	 * @return color
	 */
	String getColor();

	/**
	 * Name of column
	 *
	 * @return name
	 */
	String getName();

	/**
	 * List of percents. Represent one column
	 *
	 * @return List of bonus values
	 */
	List<BigDecimal> getValues();

}
