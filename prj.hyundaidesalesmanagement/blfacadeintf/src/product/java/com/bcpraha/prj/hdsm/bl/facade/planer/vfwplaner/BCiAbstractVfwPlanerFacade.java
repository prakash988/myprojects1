package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner;

import com.bcpraha.prj.hdsm.bl.facade.planer.BCiAbstractPlanerFacade;

/**
 * <p>
 * Title: {@link BCiAbstractVfwPlanerFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 02.05.2020 1:29
 */
public interface BCiAbstractVfwPlanerFacade extends BCiAbstractPlanerFacade {

	/**
	 * Recalculate VFW-Planer report in main thread
	 *
	 * @param aJahr Jahr for which data should be recalculated
	 * @return ID of document
	 */
	Long createVfwPlanerReportSync(Integer aJahr);

	/**
	 * Recalculate VFW-Planer report data in async task
	 *
	 * @param aJahr Jahr for which data should be recalculated
	 * @return ID of async process
	 */
	String createVfwPlanerReportAsync(Integer aJahr);

}
