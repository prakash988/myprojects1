package com.bcpraha.prj.hdsm.common.to.planer.detail;

import java.util.Date;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;

/**
 * <p>
 * Title: {@link BCiPlanerStichtagmessungEventOTO}
 * </p>
 * <p>
 * Description: Transfer object for stichtagmessung event
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 20.02 17:14:55
 */
@PlTO
public interface BCiPlanerStichtagmessungEventOTO extends BCiEventOTO {

	/**
	 * @return Stichtag
	 */
	Date getStichtag();
}
