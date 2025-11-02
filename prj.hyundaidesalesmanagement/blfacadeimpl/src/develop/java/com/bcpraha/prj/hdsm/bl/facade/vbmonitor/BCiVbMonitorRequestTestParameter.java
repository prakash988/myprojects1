package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCiVbMonitorRequestTestParameter}
 * </p>
 * <p>
 * Description: VB Monitor Request Test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 8:07 AM
 */
public interface BCiVbMonitorRequestTestParameter extends BCiCommonTestParameter {

	/**
	 * @return ID-haendler
	 */
	Long getIdHaendler();

	/**
	 * @return Jahr
	 */
	Integer getJahr();

	/**
	 * @return the vbMonitorBenutzerTestParameter
	 */
	BCiVbMonitorBenutzerTestParameter getVbMonitorBenutzerTestParameter();

	/**
	 * @return the benutzerTestParameter
	 */
	BCiBenutzerTestParameter getBenutzerTestParameter();
}
