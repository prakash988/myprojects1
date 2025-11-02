package com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner;

import com.bcpraha.prj.hdsm.bl.facade.planer.BCiAbstractPlanerFacade;

/**
 * <p>
 * Title: {@link BCiAbstractFbcVfwPlanerFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 19.10.2021 1:38
 */
public interface BCiAbstractFbcVfwPlanerFacade extends BCiAbstractPlanerFacade {

	/**
	 * Recalculate FBC-VFW-Planer report in main thread
	 *
	 * @param aJahr Jahr for which data should be recalculated
	 * @return ID of document
	 */
	Long createFbcVfwPlanerReportSync(Integer aJahr);

	/**
	 * Recalculate FBC-VFW-Planer report data in async task
	 *
	 * @param aJahr Jahr for which data should be recalculated
	 * @return ID of async process
	 */
	String createFbcVfwPlanerReportAsync(Integer aJahr);

}