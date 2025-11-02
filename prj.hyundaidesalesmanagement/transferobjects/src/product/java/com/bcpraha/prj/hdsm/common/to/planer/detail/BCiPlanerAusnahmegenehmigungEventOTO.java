package com.bcpraha.prj.hdsm.common.to.planer.detail;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;

/**
 * <p>
 * Title: {@link BCiPlanerAusnahmegenehmigungEventOTO}
 * </p>
 * <p>
 * Description: Special type of {@link BCiEventOTO} which is used to transfer Ausnahmegenehmigung ID.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.02 16:08:19
 */
@PlTO
public interface BCiPlanerAusnahmegenehmigungEventOTO extends BCiEventOTO {


	/* NPTASK ladislav.nagy 24.05.2020 0:28  Why do we have getIdAusnahmegenehmigung here? We have it already in Resource. It should be enough. */

	/**
	 * @return Unique identification of Ausnahmegenehmigung
	 */
	Long getIdAusnahmegenehmigung();

}
