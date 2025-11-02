package com.bcpraha.prj.psafs.bl.common.to.common;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiIntegerCellValueOTO}
 * </p>
 * <p>
 * Description: The INTEGER cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 27. 6. 2016 14:28:50
 * @version $Rev$
 */
@PlTO
public interface BCiIntegerCellValueOTO extends BCiCellValueOTO<Integer> {

	/**
	 * @return the minimal integer value
	 */
	Integer getMinValue();

	/**
	 * @return the maximal integer value
	 */
	Integer getMaxValue();

}
