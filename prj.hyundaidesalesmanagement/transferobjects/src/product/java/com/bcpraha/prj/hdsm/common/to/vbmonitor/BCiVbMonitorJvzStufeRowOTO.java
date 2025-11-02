package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVbMonitorJvzStufeRowOTO}
 * </p>
 * <p>
 * Description: JVZ Stufe OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 13.08 15:38:56
 */
@PlTO
public interface BCiVbMonitorJvzStufeRowOTO extends BCiOutputDataObject {

	/**
	 * @return A title of the JVZ-Stufe.
	 */
	String getName();

	/**
	 * The minimal count of cars to be in the Stufe. It can be null at the lowest JVZ-Stufe.
	 * @return JVZ von value
	 */
	Integer getJvzVon();

	/**
	 * The maximal count of cars to be in the Stufe. It can be null at the highest JVZ-Stufe.
	 * @return JVZ bis value
	 */
	Integer getJvzBis();

}
