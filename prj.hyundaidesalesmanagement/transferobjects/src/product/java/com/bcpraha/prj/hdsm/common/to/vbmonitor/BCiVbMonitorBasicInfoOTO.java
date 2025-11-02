package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBasicInfoOTO;

/**
 * <p>
 * Title: {@link BCiVbMonitorBasicInfoOTO}
 * </p>
 * <p>
 * Description: VB monitor basic info for header
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/19/2019 12:54 PM
 */
@PlTO
@BlTO
public interface BCiVbMonitorBasicInfoOTO extends BCiOutputDataObject {

	/**
	 * @return Haendler basic info
	 */
	BCiHaendlerBasicInfoOTO getHaendlerBasicInfo();

}
