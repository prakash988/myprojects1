package com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner;

import com.bcpraha.prj.hdsm.bl.facade.planer.BCiAbstractPlanerFacade;

/**
 * <p>
 * Title: {@link BCiAbstractVfwFillialenPlanerFacade}
 * </p>
 * <p>
 * Description: Abstract Vfw Fillialen Planer Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 15:46
 */
public interface BCiAbstractVfwFillialenPlanerFacade extends BCiAbstractPlanerFacade {

	/**
	 * Recalculate VFW-Planer report in main thread
	 *
	 * @param aJahr Jahr for which data should be recalculated
	 * @return ID of document
	 */
	Long createVfwFillialenPlanerReportSync(Integer aJahr);

	/**
	 * Recalculate VFW-Planer report data in async task
	 *
	 * @param aJahr Jahr for which data should be recalculated
	 * @return ID of async process
	 */
	String createVfwFillialenPlanerReportAsync(Integer aJahr);

}
