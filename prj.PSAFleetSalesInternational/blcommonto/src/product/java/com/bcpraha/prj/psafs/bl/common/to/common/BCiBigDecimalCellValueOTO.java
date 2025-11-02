package com.bcpraha.prj.psafs.bl.common.to.common;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBigDecimalCellValueOTO}
 * </p>
 * <p>
 * Description: The BigDecimal cell value OTO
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
public interface BCiBigDecimalCellValueOTO extends BCiCellValueOTO<BigDecimal> {

	/**
	 * @return the minimal value
	 */
	BigDecimal getMinValue();

	/**
	 * @return the maximal value
	 */
	BigDecimal getMaxValue();	
}
