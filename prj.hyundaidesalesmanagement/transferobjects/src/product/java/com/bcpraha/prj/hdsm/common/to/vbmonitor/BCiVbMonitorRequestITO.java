package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiVbMonitorRequestITO}
 * </p>
 * <p>
 * Description: Vb Monitor Request ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/14/2019 5:09 PM
 */
public interface BCiVbMonitorRequestITO extends BCiInputDataObject {

	/**
	 * @return the unique identifier of the Haendler
	 */
	Long getIdHaendler();

	/**
	 * @return JAHR for which monitor data should be calculated
	 */
	Integer getJahr();
}
