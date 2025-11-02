package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcVbMonitorGetVbMonitorBasicInfoTestTestParameter}
 * </p>
 * <p>
 * Description: Vb monitor basic info test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 8:53 AM
 */
public class BCcVbMonitorGetVbMonitorBasicInfoTestTestParameter extends BCcCommonTestParameter implements BCiVbMonitorGetVbMonitorBasicInfoTestParameter {

	/**
	 * Vb monitor request test parameter
	 */
	private final BCiVbMonitorRequestTestParameter vbMonitorRequestTestParameter;

	public BCcVbMonitorGetVbMonitorBasicInfoTestTestParameter(
			BCiBenutzerTestParameter aUserTestParameter,
			BCiVbMonitorRequestTestParameter aVbMonitorRequestTestParameter) {
		super(aUserTestParameter);
		vbMonitorRequestTestParameter = aVbMonitorRequestTestParameter;
	}

	/**
	 * @return the vbMonitorRequestTestParameter
	 */
	@Override
	public BCiVbMonitorRequestTestParameter getVbMonitorRequestTestParameter() {
		return vbMonitorRequestTestParameter;
	}
}
