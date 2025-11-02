package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVbMonitorZieleErreichungOTO}
 * </p>
 * <p>
 * Description: VB monitor ziele erreichung OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/16/2019 10:56 AM
 */
@PlTO
public interface BCiVbMonitorZieleErreichungOTO extends BCiOutputDataObject {

	/**
	 * @return name
	 */
	String getName();

	/**
	 * @return Ziel in EH = the target number of whole sales for past and current period
	 */
	Integer getTargetSales();

	/**
	 * @return Ist in EH = the reached number of whole sales for past and current period
	 */
	Integer getReachedSales();

	/**
	 * @return the reached achievement in percent
	 */
	BigDecimal getZielErreichungInPercent();

	/**
	 * @return the reached bonus level in percent to be displayed.
	 */
	BigDecimal getBonussatz();

}
