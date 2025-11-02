package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiVbMonitorGetVbMonitorBasicInfoTestParameter}
 * </p>
 * <p>
 * Description: VB monitor Basic info test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 8:55 AM
 */
public interface BCiVbMonitorGetVbMonitorBasicInfoTestParameter extends BCiCommonTestParameter {
	/**
	 * @return the vbMonitorRequestTestParameter
	 */
	BCiVbMonitorRequestTestParameter getVbMonitorRequestTestParameter();
}
