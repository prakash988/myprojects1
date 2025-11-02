package com.bcpraha.prj.psafs.bl.common.to.common;

import java.util.Date;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiDateCellValueOTO}
 * </p>
 * <p>
 * Description: Date cell value
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.02.2022 11:18
 */
@PlTO
public interface BCiDateCellValueOTO extends BCiCellValueOTO<Date> {

	/**
	 * @return the minimal date value
	 */
	Date getMinValue();

	/**
	 * @return the maximal date value
	 */
	Date getMaxValue();

}
